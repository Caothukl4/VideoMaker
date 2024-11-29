package com.slideshow.video.record;

import android.media.AudioFormat;
import android.media.AudioRecord;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


class PcmToWavUtil {
    private final int prewedding_mBufferSize;
    private int prewedding_mSampleRate = 8000;
    private int prewedding_mChannelConfig = AudioFormat.CHANNEL_IN_STEREO;
    private int prewedding_mChannelCount = 2;
    private int prewedding_mEncoding = AudioFormat.ENCODING_PCM_16BIT;

    public PcmToWavUtil() {
        this.prewedding_mBufferSize = AudioRecord.getMinBufferSize(prewedding_mSampleRate, prewedding_mChannelConfig, prewedding_mEncoding);
    }


    public PcmToWavUtil(int sampleRate, int channelConfig, int channelCount, int encoding) {
        this.prewedding_mSampleRate = sampleRate;
        this.prewedding_mChannelConfig = channelConfig;
        this.prewedding_mChannelCount = channelCount;
        this.prewedding_mEncoding = encoding;
        this.prewedding_mBufferSize = AudioRecord.getMinBufferSize(prewedding_mSampleRate, prewedding_mChannelConfig, prewedding_mEncoding);
    }


    public void pcmToWav(String inFilename, String outFilename) {
        FileInputStream prewedding_in;
        FileOutputStream prewedding_out;
        long prewedding_totalAudioLen;
        long prewedding_totalDataLen;
        long prewedding_longSampleRate = prewedding_mSampleRate;
        int channels = prewedding_mChannelCount;
        long byteRate = 16L * prewedding_mSampleRate * channels / 8;
        byte[] data = new byte[prewedding_mBufferSize];
        try {
            prewedding_in = new FileInputStream(inFilename);
            prewedding_out = new FileOutputStream(outFilename);
            prewedding_totalAudioLen = prewedding_in.getChannel().size();
            prewedding_totalDataLen = prewedding_totalAudioLen + 36;

            writeWaveFileHeader(prewedding_out, prewedding_totalAudioLen, prewedding_totalDataLen,
                    prewedding_longSampleRate, channels, byteRate);
            while (prewedding_in.read(data) != -1) {
                prewedding_out.write(data);
            }
            prewedding_in.close();
            prewedding_out.close();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void writeWaveFileHeader(FileOutputStream out, long totalAudioLen,
                                     long totalDataLen, long longSampleRate, int channels, long byteRate)
            throws IOException {
        byte[] header = new byte[44];
        header[0] = 'R'; 
        header[1] = 'I';
        header[2] = 'F';
        header[3] = 'F';
        header[4] = (byte) (totalDataLen & 0xff);
        header[5] = (byte) ((totalDataLen >> 8) & 0xff);
        header[6] = (byte) ((totalDataLen >> 16) & 0xff);
        header[7] = (byte) ((totalDataLen >> 24) & 0xff);
        header[8] = 'W';
        header[9] = 'A';
        header[10] = 'V';
        header[11] = 'E';
        header[12] = 'f';
        header[13] = 'm';
        header[14] = 't';
        header[15] = ' ';
        header[16] = 16;
        header[17] = 0;
        header[18] = 0;
        header[19] = 0;
        header[20] = 1;
        header[21] = 0;
        header[22] = (byte) channels;
        header[23] = 0;
        header[24] = (byte) (longSampleRate & 0xff);
        header[25] = (byte) ((longSampleRate >> 8) & 0xff);
        header[26] = (byte) ((longSampleRate >> 16) & 0xff);
        header[27] = (byte) ((longSampleRate >> 24) & 0xff);
        header[28] = (byte) (byteRate & 0xff);
        header[29] = (byte) ((byteRate >> 8) & 0xff);
        header[30] = (byte) ((byteRate >> 16) & 0xff);
        header[31] = (byte) ((byteRate >> 24) & 0xff);
        header[32] = (byte) (2 * 16 / 8);
        header[33] = 0;
        header[34] = 16;
        header[35] = 0;
        header[36] = 'd';
        header[37] = 'a';
        header[38] = 't';
        header[39] = 'a';
        header[40] = (byte) (totalAudioLen & 0xff);
        header[41] = (byte) ((totalAudioLen >> 8) & 0xff);
        header[42] = (byte) ((totalAudioLen >> 16) & 0xff);
        header[43] = (byte) ((totalAudioLen >> 24) & 0xff);
        out.write(header, 0, 44);
    }
}
