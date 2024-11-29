package com.slideshow.videomaker.photoeditor;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

class VideoMaker_PreWedding_TextureRenderer {

    private static final String prewedding_FRAGMENT_SHADER = "precision mediump float;\nuniform sampler2D tex_sampler;\nvarying vec2 v_texcoord;\nvoid main() {\n  gl_FragColor = texture2D(tex_sampler, v_texcoord);\n}\n";
    private static final float[] prewedding_POS_VERTICES = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    private static final float[] prewedding_TEX_VERTICES = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private static final String prewedding_VERTEX_SHADER = "attribute vec4 a_position;\nattribute vec2 a_texcoord;\nvarying vec2 v_texcoord;\nvoid main() {\n  gl_Position = a_position;\n  v_texcoord = a_texcoord;\n}\n";
    private int prewedding_mPosCoordHandle;
    private FloatBuffer prewedding_mPosVertices;
    private int prewedding_mProgram;
    private int prewedding_mTexCoordHandle;
    private int prewedding_mTexHeight;
    private int prewedding_mTexSamplerHandle;
    private FloatBuffer prewedding_mTexVertices;
    private int prewedding_mTexWidth;
    private int prewedding_mViewHeight;
    private int prewedding_mViewWidth;

    VideoMaker_PreWedding_TextureRenderer() {
    }

    public void prewedding_init() {
        int prewedding_createProgram = VideoMaker_PreWedding_GLToolbox.createProgram(prewedding_VERTEX_SHADER, prewedding_FRAGMENT_SHADER);
        this.prewedding_mProgram = prewedding_createProgram;
        this.prewedding_mTexSamplerHandle = GLES20.glGetUniformLocation(prewedding_createProgram, "tex_sampler");
        this.prewedding_mTexCoordHandle = GLES20.glGetAttribLocation(this.prewedding_mProgram, "a_texcoord");
        this.prewedding_mPosCoordHandle = GLES20.glGetAttribLocation(this.prewedding_mProgram, "a_position");
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(prewedding_TEX_VERTICES.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.prewedding_mTexVertices = asFloatBuffer;
        asFloatBuffer.put(prewedding_TEX_VERTICES).position(0);
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(prewedding_POS_VERTICES.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.prewedding_mPosVertices = asFloatBuffer2;
        asFloatBuffer2.put(prewedding_POS_VERTICES).position(0);
    }

    public void tearDown() {
        GLES20.glDeleteProgram(this.prewedding_mProgram);
    }

    public void prewedding_updateTextureSize(int i, int i2) {
        this.prewedding_mTexWidth = i;
        this.prewedding_mTexHeight = i2;
        prewedding_computeOutputVertices();
    }

    public void prewedding_updateViewSize(int i, int i2) {
        this.prewedding_mViewWidth = i;
        this.prewedding_mViewHeight = i2;
        prewedding_computeOutputVertices();
    }

    public void prewedding_renderTexture(int i) {
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(this.prewedding_mProgram);
        VideoMaker_PreWedding_GLToolbox.checkGlError("glUseProgram");
        GLES20.glViewport(0, 0, this.prewedding_mViewWidth, this.prewedding_mViewHeight);
        VideoMaker_PreWedding_GLToolbox.checkGlError("glViewport");
        GLES20.glDisable(3042);
        GLES20.glVertexAttribPointer(this.prewedding_mTexCoordHandle, 2, 5126, false, 0, this.prewedding_mTexVertices);
        GLES20.glEnableVertexAttribArray(this.prewedding_mTexCoordHandle);
        GLES20.glVertexAttribPointer(this.prewedding_mPosCoordHandle, 2, 5126, false, 0, this.prewedding_mPosVertices);
        GLES20.glEnableVertexAttribArray(this.prewedding_mPosCoordHandle);
        VideoMaker_PreWedding_GLToolbox.checkGlError("vertex attribute setup");
        GLES20.glActiveTexture(33984);
        VideoMaker_PreWedding_GLToolbox.checkGlError("glActiveTexture");
        GLES20.glBindTexture(3553, i);
        VideoMaker_PreWedding_GLToolbox.checkGlError("glBindTexture");
        GLES20.glUniform1i(this.prewedding_mTexSamplerHandle, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void prewedding_computeOutputVertices() {
        float f;
        if (this.prewedding_mPosVertices != null) {
            float f2 = (((float) this.prewedding_mViewWidth) / ((float) this.prewedding_mViewHeight)) / (((float) this.prewedding_mTexWidth) / ((float) this.prewedding_mTexHeight));
            float f3 = -1.0f;
            float f4 = 1.0f;
            if (f2 > 1.0f) {
                f4 = 1.0f / f2;
                f3 = -1.0f / f2;
                f2 = 1.0f;
                f = -1.0f;
            } else {
                f = -f2;
            }
            this.prewedding_mPosVertices.put(new float[]{f3, f, f4, f, f3, f2, f4, f2}).position(0);
        }
    }
}
