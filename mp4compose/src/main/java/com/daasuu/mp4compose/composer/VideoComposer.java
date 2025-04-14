
package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.FillModeCustomItem;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.SampleType;
import com.daasuu.mp4compose.filter.GlFilter;
import com.daasuu.mp4compose.logger.Logger;

import java.io.IOException;
import java.util.concurrent.TimeUnit;



class VideoComposer {
    private static final String TAG = "VideoComposer";
    private static final int DRAIN_STATE_NONE = 0;
    private static final int DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY = 1;
    private static final int DRAIN_STATE_CONSUMED = 2;

    private final MediaExtractor mediaExtractor;
    private final int trackIndex;
    private final MediaFormat outputFormat;
    private final MuxRender muxRender;
    private final MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private MediaCodec decoder;
    private MediaCodec encoder;
    private MediaFormat actualOutputFormat;
    private DecoderSurface decoderSurface;
    private EncoderSurface encoderSurface;
    private boolean isExtractorEOS;
    private boolean isDecoderEOS;
    private boolean isEncoderEOS;
    private boolean decoderStarted;
    private boolean encoderStarted;
    private long writtenPresentationTimeUs;
    private final float timeScale;
    private final long trimStartUs;
    private final long trimEndUs;
    private final Logger logger;

    VideoComposer(@NonNull MediaExtractor mediaExtractor, int trackIndex,
                  @NonNull MediaFormat outputFormat, @NonNull MuxRender muxRender, float timeScale,
                  final long trimStartMs, final long trimEndMs, @NonNull Logger logger) {
        this.mediaExtractor = mediaExtractor;
        this.trackIndex = trackIndex;
        this.outputFormat = outputFormat;
        this.muxRender = muxRender;
        this.timeScale = timeScale;
        this.trimStartUs = TimeUnit.MILLISECONDS.toMicros(trimStartMs);
        this.trimEndUs = trimEndMs == -1 ? trimEndMs : TimeUnit.MILLISECONDS.toMicros(trimEndMs);
        this.logger = logger;
    }
    void setUp(GlFilter filter,
               Rotation rotation,
               Size outputResolution,
               Size inputResolution,
               FillMode fillMode,
               FillModeCustomItem fillModeCustomItem,
               final boolean flipVertical,
               final boolean flipHorizontal,
               final EGLContext shareContext) {

        MediaFormat inputFormat = null;
        int trackIndex = -1;

        try {
            // Kiểm tra outputFormat trước khi sử dụng
            if (outputFormat == null || !outputFormat.containsKey(MediaFormat.KEY_MIME) ||
                    !outputFormat.containsKey(MediaFormat.KEY_WIDTH) ||
                    !outputFormat.containsKey(MediaFormat.KEY_HEIGHT)) {
                throw new IllegalArgumentException("outputFormat thiếu thông tin cần thiết.");
            }

            String mimeType = outputFormat.getString(MediaFormat.KEY_MIME);
            int width = outputFormat.getInteger(MediaFormat.KEY_WIDTH);
            int height = outputFormat.getInteger(MediaFormat.KEY_HEIGHT);

            Log.d("MediaCodec", "MIME: " + mimeType + ", Width: " + width + ", Height: " + height);

            encoder = MediaCodec.createEncoderByType(mimeType);
            encoder.configure(outputFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            encoderSurface = new EncoderSurface(encoder.createInputSurface(), shareContext);
            encoderSurface.makeCurrent();
            encoder.start();
            encoderStarted = true;

            // Kiểm tra mediaExtractor trước khi sử dụng
            if (mediaExtractor == null) {
                throw new IllegalStateException("mediaExtractor chưa được khởi tạo!");
            }

            int numTracks = mediaExtractor.getTrackCount();
            Log.d("MediaExtractor", "Total tracks: " + numTracks);

            // Tìm track video hợp lệ
            for (int i = 0; i < numTracks; i++) {
                MediaFormat format = mediaExtractor.getTrackFormat(i);
                String trackMime = format.getString(MediaFormat.KEY_MIME);
                Log.d("MediaExtractor", "Track " + i + ": " + trackMime);
                if (trackMime != null && trackMime.startsWith("video/")) {
                    trackIndex = i;
                    inputFormat = format;
                    break;
                }
            }

            if (trackIndex == -1 || inputFormat == null) {
                throw new IllegalStateException("Không tìm thấy track video hợp lệ!");
            }

            mediaExtractor.selectTrack(trackIndex);
            mediaExtractor.seekTo(trimStartUs, MediaExtractor.SEEK_TO_CLOSEST_SYNC);

        } catch (IOException e) {
            Log.e("MediaCodec", "Lỗi khi tạo encoder: " + e.getMessage(), e);
            throw new IllegalStateException(e);
        } catch (IllegalArgumentException e) {
            Log.e("MediaCodec", "Lỗi cấu hình outputFormat: " + e.getMessage(), e);
            throw new IllegalStateException(e);
        } catch (Exception e) {
            Log.e("MediaCodec", "Lỗi không xác định: " + e.getMessage(), e);
            throw new IllegalStateException(e);
        }

        // Xử lý trường hợp inputFormat bị null
        if (inputFormat == null) {
            throw new IllegalStateException("Không thể lấy inputFormat từ mediaExtractor cho trackIndex: " + trackIndex);
        }

        // Xóa thông tin xoay video nếu có
        if (inputFormat.containsKey("rotation-degrees")) {
            inputFormat.setInteger("rotation-degrees", 0);
        }

        decoderSurface = new DecoderSurface(filter, logger);
        decoderSurface.setRotation(rotation);
        decoderSurface.setOutputResolution(outputResolution);
        decoderSurface.setInputResolution(inputResolution);
        decoderSurface.setFillMode(fillMode);
        decoderSurface.setFillModeCustomItem(fillModeCustomItem);
        decoderSurface.setFlipHorizontal(flipHorizontal);
        decoderSurface.setFlipVertical(flipVertical);
        decoderSurface.completeParams();

        try {
            String decoderMime = inputFormat.getString(MediaFormat.KEY_MIME);
            if (decoderMime == null || !decoderMime.startsWith("video/")) {
                throw new IllegalArgumentException("MIME type không hợp lệ cho video: " + decoderMime);
            }
            decoder = MediaCodec.createDecoderByType(decoderMime);
            decoder.configure(inputFormat, decoderSurface.getSurface(), null, 0);
            decoder.start();
            decoderStarted = true;
        } catch (IOException e) {
            Log.e("MediaCodec", "Lỗi khi tạo decoder: " + e.getMessage(), e);
            throw new IllegalStateException(e);
        }
    }



//    void setUp(GlFilter filter,
//               Rotation rotation,
//               Size outputResolution,
//               Size inputResolution,
//               FillMode fillMode,
//               FillModeCustomItem fillModeCustomItem,
//               final boolean flipVertical,
//               final boolean flipHorizontal,
//               final EGLContext shareContext) {
//
////        try {
////            encoder = MediaCodec.createEncoderByType(outputFormat.getString(MediaFormat.KEY_MIME));
////        } catch (IOException e) {
////            throw new IllegalStateException(e);
////        }
////        encoder.configure(outputFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
////        encoderSurface = new EncoderSurface(encoder.createInputSurface(), shareContext);
////        encoderSurface.makeCurrent();
////        encoder.start();
////        encoderStarted = true;
////
////        MediaFormat inputFormat = mediaExtractor.getTrackFormat(trackIndex);
////        mediaExtractor.seekTo(trimStartUs, MediaExtractor.SEEK_TO_PREVIOUS_SYNC);
//        MediaFormat inputFormat = null;
//        try {
//            // Kiểm tra outputFormat trước khi tạo encoder
//            if (!outputFormat.containsKey(MediaFormat.KEY_MIME) ||
//                    !outputFormat.containsKey(MediaFormat.KEY_WIDTH) ||
//                    !outputFormat.containsKey(MediaFormat.KEY_HEIGHT)) {
//                throw new IllegalArgumentException("outputFormat thiếu thông tin cần thiết.");
//            }
//
//            String mimeType = outputFormat.getString(MediaFormat.KEY_MIME);
//            int width = outputFormat.getInteger(MediaFormat.KEY_WIDTH);
//            int height = outputFormat.getInteger(MediaFormat.KEY_HEIGHT);
//
//            Log.d("MediaCodec", "MIME: " + mimeType + ", Width: " + width + ", Height: " + height);
//
//            encoder = MediaCodec.createEncoderByType(mimeType);
//
//            // Cấu hình codec
//            encoder.configure(outputFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
//            encoderSurface = new EncoderSurface(encoder.createInputSurface(), shareContext);
//            encoderSurface.makeCurrent();
//            encoder.start();
//            encoderStarted = true;
//
//            // Kiểm tra mediaExtractor trước khi dùng
//            if (mediaExtractor == null) {
//                throw new IllegalStateException("mediaExtractor chưa được khởi tạo!");
//            }
//
//            inputFormat = mediaExtractor.getTrackFormat(trackIndex);
//            mediaExtractor.seekTo(trimStartUs, MediaExtractor.SEEK_TO_PREVIOUS_SYNC);
//
//        } catch (IOException e) {
//            Log.e("MediaCodec", "Lỗi khi tạo encoder: " + e.getMessage());
//            throw new IllegalStateException(e);
//        } catch (IllegalArgumentException e) {
//            Log.e("MediaCodec", "Lỗi cấu hình outputFormat: " + e.getMessage());
//        } catch (Exception e) {
//            Log.e("MediaCodec", "Lỗi không xác định: " + e.getMessage());
//        }
//        if (inputFormat.containsKey("rotation-degrees")) {
//
//
//            inputFormat.setInteger("rotation-degrees", 0);
//        }
//        decoderSurface = new DecoderSurface(filter, logger);
//        decoderSurface.setRotation(rotation);
//        decoderSurface.setOutputResolution(outputResolution);
//        decoderSurface.setInputResolution(inputResolution);
//        decoderSurface.setFillMode(fillMode);
//        decoderSurface.setFillModeCustomItem(fillModeCustomItem);
//        decoderSurface.setFlipHorizontal(flipHorizontal);
//        decoderSurface.setFlipVertical(flipVertical);
//        decoderSurface.completeParams();
//
//        try {
//            decoder = MediaCodec.createDecoderByType(inputFormat.getString(MediaFormat.KEY_MIME));
//        } catch (IOException e) {
//            throw new IllegalStateException(e);
//        }
//        decoder.configure(inputFormat, decoderSurface.getSurface(), null, 0);
//        decoder.start();
//        decoderStarted = true;
//    }

    boolean stepPipeline() {
        boolean busy = false;

        int status;
        while (drainEncoder() != DRAIN_STATE_NONE) {
            busy = true;
        }
        do {
            status = drainDecoder();
            if (status != DRAIN_STATE_NONE) {
                busy = true;
            }

        } while (status == DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY);
        while (drainExtractor() != DRAIN_STATE_NONE) {
            busy = true;
        }

        return busy;
    }

    long getWrittenPresentationTimeUs() {
        return (long)(writtenPresentationTimeUs * timeScale);
    }

    boolean isFinished() {
        return isEncoderEOS;
    }

    void release() {
        if (decoderSurface != null) {
            decoderSurface.release();
            decoderSurface = null;
        }
        if (encoderSurface != null) {
            encoderSurface.release();
            encoderSurface = null;
        }
        if (decoder != null) {
            if (decoderStarted) decoder.stop();
            decoder.release();
            decoder = null;
        }
        if (encoder != null) {
            if (encoderStarted) encoder.stop();
            encoder.release();
            encoder = null;
        }
    }

    private int drainExtractor() {
        if (isExtractorEOS) return DRAIN_STATE_NONE;
        int trackIndex = mediaExtractor.getSampleTrackIndex();
        logger.debug(TAG, "drainExtractor trackIndex:" +trackIndex);
        if (trackIndex >= 0 && trackIndex != this.trackIndex) {
            return DRAIN_STATE_NONE;
        }
        int result = decoder.dequeueInputBuffer(0);
        if (result < 0) return DRAIN_STATE_NONE;
        if (trackIndex < 0 || (writtenPresentationTimeUs >= trimEndUs && trimEndUs != -1)) {
            isExtractorEOS = true;
            decoder.queueInputBuffer(result, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
            mediaExtractor.unselectTrack(this.trackIndex);
            return DRAIN_STATE_NONE;
        }
        int sampleSizeCompat = mediaExtractor.readSampleData(decoder.getInputBuffer(result), 0);
        boolean isKeyFrame = (mediaExtractor.getSampleFlags() & MediaExtractor.SAMPLE_FLAG_SYNC) != 0;
        decoder.queueInputBuffer(result, 0, sampleSizeCompat, (long)(mediaExtractor.getSampleTime() / timeScale), isKeyFrame ? MediaCodec.BUFFER_FLAG_KEY_FRAME : 0);
        mediaExtractor.advance();
        return DRAIN_STATE_CONSUMED;
    }

    private int drainDecoder() {
        if (isDecoderEOS) return DRAIN_STATE_NONE;
        int result = decoder.dequeueOutputBuffer(bufferInfo, 0);
        switch (result) {
            case MediaCodec.INFO_TRY_AGAIN_LATER:
                return DRAIN_STATE_NONE;
            case MediaCodec.INFO_OUTPUT_FORMAT_CHANGED:
                return DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY;
            case MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED:
                return DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY;
        }
        if ((bufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
            encoder.signalEndOfInputStream();
            isDecoderEOS = true;
            bufferInfo.size = 0;
        }
        final boolean doRender = (bufferInfo.size > 0
                && bufferInfo.presentationTimeUs >= trimStartUs
                && (bufferInfo.presentationTimeUs <= trimEndUs || trimEndUs == -1));


        decoder.releaseOutputBuffer(result, doRender);
        if (doRender) {
            decoderSurface.awaitNewImage();
            decoderSurface.drawImage();
            encoderSurface.setPresentationTime(bufferInfo.presentationTimeUs * 1000);
            encoderSurface.swapBuffers();
        } else if (bufferInfo.presentationTimeUs != 0) {
            writtenPresentationTimeUs = bufferInfo.presentationTimeUs;
        }
        return DRAIN_STATE_CONSUMED;
    }

    private int drainEncoder() {
        if (isEncoderEOS) return DRAIN_STATE_NONE;
        int result = encoder.dequeueOutputBuffer(bufferInfo, 0);
        switch (result) {
            case MediaCodec.INFO_TRY_AGAIN_LATER:
                return DRAIN_STATE_NONE;
            case MediaCodec.INFO_OUTPUT_FORMAT_CHANGED:
                if (actualOutputFormat != null) {
                    throw new RuntimeException("Video output format changed twice.");
                }
                actualOutputFormat = encoder.getOutputFormat();
                muxRender.setOutputFormat(SampleType.VIDEO, actualOutputFormat);
                muxRender.onSetOutputFormat();
                return DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY;
            case MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED:
                return DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY;
        }
        if (actualOutputFormat == null) {
            throw new RuntimeException("Could not determine actual output format.");
        }

        if ((bufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
            isEncoderEOS = true;
            bufferInfo.set(0, 0, 0, bufferInfo.flags);
        }
        if ((bufferInfo.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) != 0) {

            encoder.releaseOutputBuffer(result, false);
            return DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY;
        }
        muxRender.writeSampleData(SampleType.VIDEO, encoder.getOutputBuffer(result), bufferInfo);
        writtenPresentationTimeUs = bufferInfo.presentationTimeUs;
        encoder.releaseOutputBuffer(result, false);
        return DRAIN_STATE_CONSUMED;
    }
}
