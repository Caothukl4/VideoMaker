package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.util;

import android.media.MediaCodecInfo;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.util.Log;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util.NumberUtil;


public class MediaUtil {


    public static final String KEY_ROTATION = "rotation-degrees";

    public static final String MIME_TYPE_MP4 = "video/avc";
    public static final int FRAME_RATE = 20;
    public static final int I_FRAME_INTERVAL = 1;

    public static final String MIME_TYPE_AAC = "audio/mp4a-latm";
    public static final int AUDIO_BIT_RATE = 96000;


    public static final int BUFFER_SIZE = 256 * 1024;


    private static int align16(int size) {
        if (size % 16 > 0) {
            size = (size / 16) * 16 + 16;
        }
        return size;
    }


    public static MediaFormat createVideoFormat(int w, int h) {
        return createVideoFormat(align16(w), align16(h), MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);
    }


    public static MediaFormat createVideoFormat(int w, int h, int colorFormat) {
        return createVideoFormat(align16(w), align16(h), (int) (0.2 * FRAME_RATE * w * h), colorFormat);
    }


    public static MediaFormat createVideoFormat(int w, int h, int bitrate, int colorFormat) {
        MediaFormat format = MediaFormat.createVideoFormat(MIME_TYPE_MP4, w, h);

        format.setInteger(MediaFormat.KEY_COLOR_FORMAT, colorFormat);

        format.setInteger(MediaFormat.KEY_BIT_RATE, bitrate);

        format.setInteger(MediaFormat.KEY_FRAME_RATE, FRAME_RATE);

        format.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, I_FRAME_INTERVAL);
        return format;
    }


    public static MediaFormat createAudioFormat(int sampleRate, int channelMask, int channelCount) {
        MediaFormat format = MediaFormat.createAudioFormat(MIME_TYPE_AAC, sampleRate, channelCount);
        format.setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC);

        format.setInteger(MediaFormat.KEY_CHANNEL_MASK, channelMask);

        format.setInteger(MediaFormat.KEY_CHANNEL_COUNT, channelCount);

        format.setInteger(MediaFormat.KEY_BIT_RATE, AUDIO_BIT_RATE);

        format.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, BUFFER_SIZE);
        return format;
    }


    public static Track getFirstTrack(MediaExtractor extractor) {
        Track track = new Track();
        track.videoTrackIndex = -1;
        track.audioTrackIndex = -1;
        int trackCount = extractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat format = extractor.getTrackFormat(i);
            String mime = format.getString(MediaFormat.KEY_MIME);
            if (track.videoTrackIndex < 0 && mime.startsWith("video/")) {
                track.videoTrackIndex = i;
                track.videoTrackMime = mime;
                track.videoTrackFormat = format;
            } else if (track.audioTrackIndex < 0 && mime.startsWith("audio/")) {
                track.audioTrackIndex = i;
                track.audioTrackMime = mime;
                track.audioTrackFormat = format;
            }
            if (track.videoTrackIndex >= 0 && track.audioTrackIndex >= 0) break;
        }

        if (track.videoTrackIndex < 0 && track.audioTrackIndex < 0) {

            Log.e("MediaUtil", "Not found video/audio track.");
            return null;
        } else {
            return track;
        }
    }


    public static Metadata getMetadata(String input) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(input);
            String duration = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            String width = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH);
            String height = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT);
            String bitrate = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_BITRATE);
            String mimeType = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_MIMETYPE);
            String rotation = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
            String tracks = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_NUM_TRACKS);

            Metadata metadata = new Metadata();
            metadata.duration = NumberUtil.parseLong(duration);
            metadata.width = NumberUtil.parseInt(width);
            metadata.height = NumberUtil.parseInt(height);
            metadata.bitrate = NumberUtil.parseInt(bitrate, 1);
            metadata.rotation = NumberUtil.parseInt(rotation);
            metadata.tracks = NumberUtil.parseInt(tracks);
            metadata.mimeType = mimeType;
            return metadata;
        } catch (RuntimeException e) {
            e.printStackTrace();
        } finally {
              try {
            retriever.release();
        } catch (Exception e) {
            Log.e("TAG", "getVideoResolution: " + e);
        }
        }
        return new Metadata();
    }


    public static class Track {

        private Track() {
        }

        public int videoTrackIndex;
        public String videoTrackMime;
        public MediaFormat videoTrackFormat;

        public int audioTrackIndex;
        public String audioTrackMime;
        public MediaFormat audioTrackFormat;
    }


    public static class Metadata {

        public String mimeType;
        public int width;
        public int height;

        public long duration;
        public int rotation;
        public int tracks;
        public int bitrate;

        @Override
        public String toString() {
            return "Metadata{" +
                    "mimeType='" + mimeType + '\'' +
                    ", width=" + width +
                    ", height=" + height +
                    ", duration=" + duration +
                    ", rotation=" + rotation +
                    ", tracks=" + tracks +
                    ", bitrate=" + bitrate +
                    '}';
        }
    }
}
