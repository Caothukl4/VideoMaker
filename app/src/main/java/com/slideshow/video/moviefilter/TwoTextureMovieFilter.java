package com.slideshow.video.moviefilter;

import android.graphics.Bitmap;
import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.filter.GLHelper;
import com.slideshow.video.opengl.FboTexture;
import com.slideshow.video.record.gles.GlUtil;
import com.slideshow.video.util.AppResources;
import com.slideshow.video.util.GLUtil;


public class TwoTextureMovieFilter extends BaseMovieFilter {

    public int prewedding_mTexture2CoordinateAttribute;
    public int prewedding_mTexture2Uniform2;
    public int prewedding_mTexture2Id = GLUtil.NO_TEXTURE;
    private FloatBuffer prewedding_mTexture2CoordinatesBuffer;

    public TwoTextureMovieFilter() {
        super(AppResources.loadShaderFromAssets("shader/two_vertex.glsl"), AppResources.loadShaderFromAssets("shader/two_fragment.glsl"));
    }

    public TwoTextureMovieFilter(String vertexShader, String fragmentShader) {
        super(vertexShader, fragmentShader);
    }

    public Bitmap prewedding_mBitmap;

    @Override
    public void loadVertex() {
        super.loadVertex();
        prewedding_mTexture2CoordinatesBuffer = ByteBuffer.allocateDirect(TEXTURE_CUBE.length * 4)
                .order(ByteOrder.nativeOrder())
                .asFloatBuffer();
        prewedding_mTexture2CoordinatesBuffer.put(TEXTURE_CUBE).position(0);
    }

    public void prewedding_setBitmap(Bitmap bitmap) {
        prewedding_mBitmap = bitmap;
    }

    @Override
    public void initShader() {
        super.initShader();
        prewedding_mTexture2CoordinateAttribute = GLES20.glGetAttribLocation(getProgram(), "inputTextureCoordinate2");
        prewedding_mTexture2Uniform2 = GLES20.glGetUniformLocation(getProgram(), "inputImageTexture2");

    }

    @Override
    public void drawFrame(PhotoMovie photoMovie, int elapsedTime, FboTexture inputTexture) {
        if (!mIsInitialized) {
            return;
        }
        GLHelper.checkGlError();
        if (!GLES20.glIsProgram(mProgId)) {
            initShader();
            GlUtil.checkGlError("initShader");
        }
        GLES20.glUseProgram(mProgId);

        prewedding_loadBitmap();
        onPreDraw(photoMovie, elapsedTime, inputTexture);

        FloatBuffer cubeBuffer = mCubeBuffer;
        FloatBuffer textureCubeBuffer = mTextureCubeBuffer;

        if (mIsOpaque) {
            GLES20.glDisable(GLES20.GL_BLEND);
        } else {
            GLES20.glEnable(GLES20.GL_BLEND);
        }

        cubeBuffer.position(0);
        GLES20.glVertexAttribPointer(mAttribPosition, 2, GLES20.GL_FLOAT, false, 0, cubeBuffer);
        GLES20.glEnableVertexAttribArray(mAttribPosition);

        textureCubeBuffer.position(0);
        GLES20.glVertexAttribPointer(mAttribTexCoord, 2, GLES20.GL_FLOAT, false, 0,
                textureCubeBuffer);
        GLES20.glEnableVertexAttribArray(mAttribTexCoord);

        int glTextureId = inputTexture.getId();
        if (glTextureId != GLHelper.NO_TEXTURE) {
            GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, glTextureId);
            GLES20.glUniform1i(mUniformTexture, 0);
        }
        if (prewedding_mTexture2CoordinateAttribute >= 0) {
            GLES20.glEnableVertexAttribArray(prewedding_mTexture2CoordinateAttribute);
            prewedding_mTexture2CoordinatesBuffer.position(0);
            GLES20.glVertexAttribPointer(prewedding_mTexture2CoordinateAttribute, 2, GLES20.GL_FLOAT, false, 0, prewedding_mTexture2CoordinatesBuffer);
        }

        if (prewedding_mTexture2Id >= 0) {
            GLES20.glActiveTexture(GLES20.GL_TEXTURE3);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, prewedding_mTexture2Id);
            GLES20.glUniform1i(prewedding_mTexture2Uniform2, 3);
        }


        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4);

        GLES20.glDisableVertexAttribArray(mAttribPosition);
        GLES20.glDisableVertexAttribArray(mAttribTexCoord);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private void prewedding_loadBitmap() {
        if (prewedding_mTexture2Id == GLUtil.NO_TEXTURE) {
            if (prewedding_mTexture2Id != GLUtil.NO_TEXTURE) {
                GLES20.glDeleteTextures(1, new int[]{prewedding_mTexture2Id}, 0);
            }
            prewedding_mTexture2Id = GLUtil.loadTexture(prewedding_mBitmap, GLUtil.NO_TEXTURE, false);
        }
    }

    @Override
    public void release() {
        super.release();
        GLES20.glDeleteTextures(1, new int[]{
                prewedding_mTexture2Id
        }, 0);
        prewedding_mTexture2Id = GLUtil.NO_TEXTURE;
    }
}
