package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter;

import android.content.Context;
import android.opengl.GLES20;

import com.coremedia.iso.boxes.apple.AppleWaveBox;
import com.daasuu.mp4compose.filter.GlFilter;

import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
public class GlitchGpuFilter extends GlFilter {
    Context context;
    private float height;
    private float scaleX;
    private float scaleY;
    String string;
    private float width;
    int filterType = 0;
    private float offset = 0.0f;
    private float offset2 = 0.0f;
    private float random1 = 0.0f;
    int type = 1;
    float[] wave = new float[120];

    public GlitchGpuFilter(Context context) {
        super("attribute highp vec4 aPosition;\nattribute highp vec4 aTextureCoord;\nvarying highp vec2 vTextureCoord;\nvoid main() {\ngl_Position = aPosition;\nvTextureCoord = aTextureCoord.xy;\n}\n", "");
        this.context = context;
        try {
            setFragmentShaderSource("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform int type;\nuniform float wave[120];\nuniform float scalex;\nuniform float scaley;\nuniform float offset;\nuniform float offset2;\nuniform float random1;\nuniform int filterType;\nconst float amount = 0.035;\nconst float speed = 4.0;\nvec2 crt_coords(vec2 uv, float bend)\n{\n    uv -= 0.5;\n    uv *= 2.;\n    uv.x *= 1. + pow(abs(uv.y)/bend, 2.);\n    uv.y *= 1. + pow(abs(uv.x)/bend, 2.);\n    uv /= 2.5;\n    return uv + .5;\n}\nlowp float vignette(vec2 uv, float size, float smoothness, float edgeRounding)\n{\n    uv -= .5;\n    uv *= size;\n    lowp float amount = sqrt(pow(abs(uv.x), edgeRounding) + pow(abs(uv.y), edgeRounding));\n    amount = 1. - amount;\n    return smoothstep(0., smoothness, amount);\n}\nlowp float scanline(vec2 uv, float lines, float speed, float time)\n{\n    return sin(uv.y * lines + time * speed);\n}\nlowp float random(vec2 uv, float time)\n{\n    return fract(sin(dot(uv, vec2(15.5151, 42.2561))) * 12341.14122 * sin(time * 0.03));\n}\nlowp float noise(vec2 uv, float time)\n{\n    vec2 i = floor(uv);\n    vec2 f = fract(uv);\n    lowp float a = random(i, time);\n    lowp float b = random(i + vec2(1., 0.), time);\n    lowp float c = random(i + vec2(0., 1.), time);\n    lowp float d = random(i + vec2(1.), time);\n    vec2 u = smoothstep(0., 1., f);\n    return mix(a, b, u.x) + (c - a) * u.y * (1. - u.x) + (d - b) * u.x * u.y;\n}\nlowp float random1d(float x) {\n    return fract(sin(x)*100000.0);\n}\n\nlowp float noise1d(float x)\n{\n    lowp float i = floor(x);\n    lowp  float f = fract(x);\n    return mix(random1d(i), random1d(i + 1.0), smoothstep(0., 1., f));\n}\nlowp float random2d (vec2 st) {\n    return fract(sin(dot(st.xy,\n    vec2(12.9898, 78.233)))*\n    43758.5453123);\n}\nlowp float rand(in vec2 co, in float seed){\n    lowp float a = 12.9898;\n    lowp float b = 78.233;\n    lowp float c = 43758.5453;\n    lowp float dt= dot(co.xy, vec2(a, b));\n    lowp float sn= mod(dt, 3.14);\n    return fract(sin(sn) * c * seed);\n}\nvoid main() {\nvec2 coordUsed = vTextureCoord;\nint finalType = type;\nif (scalex<1.0){\n    coordUsed.x = coordUsed.x+((coordUsed.x-0.5)/scalex * (1.0-scalex));\n    if (coordUsed.x<0.0 || coordUsed.x>1.0){\n        finalType=99;\n    }\n}\nif (scaley<1.0){\n    coordUsed.y = coordUsed.y+((coordUsed.y-0.5)/scaley * (1.0-scaley));\n    if (coordUsed.y<0.0 || coordUsed.y>1.0){\n        finalType=99;\n    }\n}\nlowp vec4 textureColor = texture2D(sTexture, coordUsed);\nfloat r = textureColor.r;\nfloat g = textureColor.g;\nfloat b = textureColor.b;\nfloat r_shift = 0.0;\nfloat g_shift = 0.0;\nfloat b_shift = 0.0;\nif (finalType==0){\n    float r = textureColor.r;\n    float g = textureColor.g;\n    float b = textureColor.b;\n}\nelse if (finalType==99){\n    r = 0.0;\n    g = 0.0;\n    b = 0.0;\n}\nelse if (finalType==100){\n    r = 0.0;\n    g = 0.0;\n    b = 0.0;\n}\nelse if (finalType==1){\n    for (int i=0;i<120;i+=6){\n        if (coordUsed.x>wave[i]-offset && coordUsed.x<wave[i+1]+offset && coordUsed.y>wave[i+2] && coordUsed.y<wave[i+3]){\n            if (wave[i+5]<0.3){\n                r_shift+=wave[i+4];\n                g_shift-=wave[i+4];\n                b_shift-=wave[i+4];\n            }\n            else if (wave[i+5]<0.6){\n                r_shift-=wave[i+4];\n                g_shift+=wave[i+4];\n                b_shift-=wave[i+4];\n            }\n            else {\n                r_shift-=wave[i+4];\n                g_shift-=wave[i+4];\n                b_shift+=wave[i+4];\n            }\n            break;\n        }\n    }\n    lowp vec2 wavecord_r = coordUsed+vec2(r_shift, 0.00);\n    lowp vec2 wavecord_g = coordUsed+vec2(g_shift, 0.00);\n    lowp vec2 wavecord_b = coordUsed+vec2(b_shift, 0.00);\n    lowp vec4 tc_r = texture2D(sTexture, wavecord_r);\n    lowp vec4 tc_g = texture2D(sTexture, wavecord_g);\n    lowp vec4 tc_b = texture2D(sTexture, wavecord_b);\n    r = tc_r.r;\n    g = tc_g.g;\n    b = tc_b.b;\n}\nelse if (finalType==3){\n    r_shift = (wave[4])/2.0;\n    for (int i=0;i<120;i+=6){\n        if (coordUsed.y>wave[i+2] && coordUsed.y<wave[i+3]){\n            if (wave[i+5]<0.3){\n                r_shift=wave[i+4];\n                g_shift=wave[i+4];\n                b_shift=wave[i+4];\n                break;\n            }\n        }\n    }\n    lowp vec2 wavecord_r = coordUsed+vec2(r_shift, 0.00);\n    lowp vec2 wavecord_g = coordUsed+vec2(g_shift, 0.00);\n    lowp vec2 wavecord_b = coordUsed+vec2(b_shift, 0.00);\n    lowp vec4 tc_r = texture2D(sTexture, wavecord_r);\n    lowp vec4 tc_g = texture2D(sTexture, wavecord_g);\n    lowp vec4 tc_b = texture2D(sTexture, wavecord_b);\n    r = tc_r.r;\n    g = tc_g.g;\n    b = tc_b.b;\n}\nelse if (finalType==4){\n    g_shift = (offset2/50.0);\n    for (int i=0;i<120;i+=6){\n        if (coordUsed.y>wave[i+2]+offset && coordUsed.y<wave[i+3]+offset){\n            if (wave[i+5]<0.3){\n                r_shift=wave[i+4];\n                g_shift=wave[i+4];\n                b_shift=wave[i+4];\n                break;\n            }\n        }\n    }\n    lowp vec2 wavecord_r = coordUsed+vec2(r_shift, 0.00);\n    lowp vec2 wavecord_g = coordUsed+vec2(g_shift, 0.00);\n    lowp vec2 wavecord_b = coordUsed+vec2(b_shift, 0.00);\n    lowp vec4 tc_r = texture2D(sTexture, wavecord_r);\n    lowp vec4 tc_g = texture2D(sTexture, wavecord_g);\n    lowp vec4 tc_b = texture2D(sTexture, wavecord_b);\n    r = tc_r.r;\n    g = tc_g.g;\n    b = tc_b.b;\n}\nelse if (finalType==5){\n    lowp vec2 wavecord_r = coordUsed+vec2(r_shift, 0.00);\n    lowp vec2 wavecord_g = coordUsed+vec2(g_shift, 0.00);\n    lowp vec2 wavecord_b = coordUsed+vec2(b_shift, 0.00);\n    lowp vec4 tc_r = texture2D(sTexture, wavecord_r);\n    lowp vec4 tc_g = texture2D(sTexture, wavecord_g);\n    lowp vec4 tc_b = texture2D(sTexture, wavecord_b);\n    r = tc_r.r;\n    g = tc_g.g;\n    b = tc_b.b;\n    float a = mod(offset, 0.02);\n    if (mod(coordUsed.y+offset, 0.02)<0.01){\n        r-=0.1;\n        g-=0.1;\n        b-=0.1;\n    }\n}\nelse if (finalType==7){\n    float sx2 = offset;\n    float sy2 = offset;\n    vec2 coordUsedZoom = vec2(0.0, 0.0);\n    coordUsedZoom.x = coordUsed.x+((coordUsed.x-0.5)/sx2 * (1.0-sx2));\n    coordUsedZoom.y = coordUsed.y+((coordUsed.y-0.5)/sy2 * (1.0-sy2));\n    lowp vec4 tca = texture2D(sTexture, coordUsedZoom);\n    r = tca.r + (r*(1.0-offset2));\n    g = tca.g + (g*(1.0-offset2));\n    b = tca.b + (b*(1.0-offset2));\n\n}\nelse if (finalType==8){\n    float sx = offset;\n    float sy = offset;\n    float sx2 = offset2;\n    float sy2 = offset2;\n    vec2 coordUsedR = vec2(0.0, 0.0);\n    vec2 coordUsedA = vec2(0.0, 0.0);\n    coordUsedA.x = coordUsed.x+((coordUsed.x-0.5)/sx * (1.0-sx));\n    coordUsedA.y = coordUsed.y+((coordUsed.y-0.5)/sy * (1.0-sy));\n    coordUsedR.x = coordUsed.x+((coordUsed.x-0.5)/sx2 * (1.0-sx2));\n    coordUsedR.y = coordUsed.y+((coordUsed.y-0.5)/sy2 * (1.0-sy2));\n    lowp vec2 wavecord_r = coordUsedR+vec2(r_shift, 0.00);\n    lowp vec2 wavecord_g = coordUsedA+vec2(g_shift, 0.00);\n    lowp vec2 wavecord_b = coordUsedA+vec2(b_shift, 0.00);\n    lowp vec4 tc_r = texture2D(sTexture, wavecord_r);\n    lowp vec4 tc_g = texture2D(sTexture, wavecord_g);\n    lowp vec4 tc_b = texture2D(sTexture, wavecord_b);\n    r = tc_r.r;\n    g = tc_g.g;\n    b = tc_b.b;\n}else if (finalType==10){\n    for (int i=0;i<120;i+=6){\n        if (coordUsed.y>wave[i+2]+offset && coordUsed.y<wave[i+3]+offset){\n            lowp float startY = wave[i+2]+offset;\n            lowp float endY = wave[i+3]+offset;\n            lowp float shiftRadius = wave[i+3];\n            lowp float shiftFactor = wave[i+4];\n            lowp float x = coordUsed.x;\n            lowp float y = coordUsed.y;\n            lowp float max = endY-startY;\n            lowp float perc = ((y-startY)/max);\n            lowp float ang = perc*3.14*2.0;\n            lowp float sinVal = sin(ang);\n            lowp float shiftX = sinVal*shiftFactor*2.0;\n            lowp vec2 shiftXcoord1 = vec2(shiftX, 0.00);\n            lowp vec2 shiftXcoord2 = vec2(shiftX*0.75, 0.00);\n            lowp vec2 shiftXcoord3 = vec2(shiftX*0.5, 0.00);\n            lowp vec2 shiftPos1 = coordUsed - shiftXcoord1;\n            lowp vec2 shiftPos2 = coordUsed - shiftXcoord2;\n            lowp vec2 shiftPos3 = coordUsed - shiftXcoord3;\n            lowp vec4 tc1 = texture2D(sTexture, shiftPos1);\n            lowp vec4 tc2 = texture2D(sTexture, shiftPos2);\n            lowp vec4 tc3 = texture2D(sTexture, shiftPos3);\n            r = tc2.r;\n            g = tc1.g;\n            b = tc1.b;\n        }\n    }\n}\nelse if (finalType==11){\n    for (int i=0;i<120;i+=6){\n        if (coordUsed.y>wave[i+2] && coordUsed.y<wave[i+3]){\n            lowp float startY = wave[i+2]+offset;\n            lowp float endY = wave[i+3]+offset;\n            lowp float shiftRadius = wave[i+3];\n            lowp float shiftFactor = wave[i+4];\n            lowp float x = coordUsed.x;\n            lowp float y = coordUsed.y;\n            lowp float max = endY-startY;\n            lowp float perc = ((y-startY)/max);\n            lowp float ang = perc*3.14*2.0;\n            lowp float sinVal = sin(ang);\n            lowp float shiftX = sinVal*shiftFactor*2.0;\n            lowp vec2 shiftXcoord1 = vec2(shiftX, 0.00);\n            lowp vec2 shiftXcoord2 = vec2(shiftX*0.75, 0.00);\n            lowp vec2 shiftXcoord3 = vec2(shiftX*0.5, 0.00);\n            lowp vec2 shiftPos1 = coordUsed - shiftXcoord1;\n            lowp vec2 shiftPos2 = coordUsed - shiftXcoord2;\n            lowp vec2 shiftPos3 = coordUsed - shiftXcoord3;\n            lowp vec4 tc1 = texture2D(sTexture, shiftPos1);\n            lowp vec4 tc2 = texture2D(sTexture, shiftPos2);\n            lowp vec4 tc3 = texture2D(sTexture, shiftPos3);\n            r = tc2.r;\n            g = tc1.g;\n            b = tc1.b;\n        }\n    }\n}\nelse if (finalType==12){\n    lowp float x = coordUsed.x;\n    lowp float y_1 = coordUsed.y-offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp float randval = 0.1;\n    lowp float factor2 = offset2+(randval/5.0)+y_1/5.0;\n    if (mod((1.0-y_1), factor2)<factor2/2.0 && (mod(y_1, 0.005)<0.002)){\n        r+=0.7;\n        g+=0.7;\n        b+=0.7;\n    }\n}\nelse if (finalType==13){\n    lowp float x = coordUsed.x;\n    lowp float y_1 = coordUsed.y-offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp float randval = rand(coordUsed.xy, random1);\n    lowp float factor2 = offset2+(randval/5.0)+y_1/5.0;\n    if (mod((1.0-y_1), factor2)<factor2/2.0 && (mod(y_1, 0.005)<0.002)){\n        r+=0.7;\n        g+=0.7;\n        b+=0.7;\n    }\n}\nelse if (finalType==14){\n    lowp float L = distance(coordUsed, vec2(0.5, 0.5));\n    lowp float beta = atan((coordUsed.y-0.5), (coordUsed.x-0.5));\n    lowp float teta = beta + random1;\n    lowp float y_d = 0.5+L*sin(teta);\n    lowp float x_d = 0.5+L*cos(teta);\n    lowp vec2 shiftPos3 = vec2(x_d, y_d);\n    lowp vec4 tc3 = texture2D(sTexture, shiftPos3);\n    r = tc3.r;\n    g = tc3.g;\n    b = tc3.b;\n}\nelse if (finalType==15){\n    lowp float L = distance(coordUsed, vec2(0.5, 0.5));\n    lowp float beta = atan((coordUsed.y-0.5), (coordUsed.x-0.5));\n    lowp float teta = beta + random1;\n    lowp float y_d = 0.5+L*sin(teta);\n    lowp float x_d = 0.5+L*cos(teta);\n    lowp vec2 shiftPos3 = vec2(x_d, y_d);\n    lowp vec4 tc3 = texture2D(sTexture, shiftPos3);\n    lowp float teta2 = beta + random1/2.0;\n    lowp float y_d2 = 0.5+L*sin(teta2);\n    lowp float x_d2 = 0.5+L*cos(teta2);\n    lowp vec2 shiftPos2 = vec2(x_d2, y_d2);\n    lowp vec4 tc2 = texture2D(sTexture, shiftPos2);\n    r = tc3.r;\n    g = tc2.g;\n    b = tc2.b;\n}\nelse if (finalType==16){\n    lowp float y_1 = coordUsed.y-offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp vec4 tc2 = texture2D(sTexture, vec2(coordUsed.x, y_1));\n    r = tc2.r;\n    g = tc2.g;\n    b = tc2.b;\n    y_1 = coordUsed.y+offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp float randval = rand(coordUsed.xy, random1);\n    lowp float factor2 = offset2+(randval/5.0)+y_1/5.0;\n    if (mod((1.0-y_1), factor2)<factor2/2.0 && (mod(y_1, 0.005)<0.002)){\n        r+=0.7;\n        g+=0.7;\n        b+=0.7;\n    }\n}\nelse if (finalType==17){\n    lowp float y_1 = coordUsed.y-offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp vec4 tc1 = texture2D(sTexture, vec2(coordUsed.x, y_1));\n    lowp vec4 tc2 = texture2D(sTexture, vec2(coordUsed.x+random1, y_1));\n    r = tc1.r;\n    g = tc2.g;\n    b = tc1.b;\n    y_1 = coordUsed.y+offset;\n    if (y_1<0.0){\n        y_1 = 1.0+y_1;\n    }\n    lowp float randval = rand(coordUsed.xy, random1);\n    lowp float factor2 = offset2+(randval/5.0)+y_1/5.0;\n    if (mod((1.0-y_1), factor2)<factor2/2.0 && (mod(y_1, 0.005)<0.002)){\n        r+=0.7;\n        g+=0.7;\n        b+=0.7;\n    }\n}\nelse if (finalType==18){\n    lowp float L = distance(coordUsed, vec2(0.0, offset));\n    r+=0.5*L;\n    g+=0.25*L;\n    L*=L;\n    r+=0.5*L;\n}\nelse if (finalType==19){\n    lowp float L = distance(coordUsed, vec2(0.0, offset));\n    L=1.0-L;\n    r+=0.5*L;\n    g+=0.25*L;\n    L*=L;\n    r+=0.5*L;\n} else if (finalType==20){\n    vec2 uvRed = coordUsed;\n    vec2 uvBlue = coordUsed;\n    float s = abs(sin(offset * speed)) * amount;\n    uvRed.x += s;\n    uvBlue.x -= s;\n    vec4 colR = texture2D(sTexture, uvRed);\n    vec4 colB = texture2D(sTexture, uvBlue);\n    r = colR.r;\n    b = colB.b;\n}\n    if (filterType==1){\n        r = 0.5 * sin (r*3.14 - 1.57) + 0.5;\n    }\n    if (filterType==2){\n        r = 0.25 * tan (r*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==3){\n        g = 0.5 * sin (g*3.14 - 1.57) + 0.5;\n    }\n    if (filterType==4){\n        g = 0.25 * tan (g*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==5){\n        b = 0.5 * sin (b*3.14 - 1.57) + 0.5;\n    }\n    if (filterType==6){\n        b = 0.25 * tan (b*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==7){\n        r = 0.5 * sin (r*3.14 - 1.57) + 0.5;\n        b = 0.25 * tan (b*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==8){\n        r = 0.5 * sin (r*3.14 - 1.57) + 0.5;\n        g = 0.25 * tan (g*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==9){\n        g = 0.5 * sin (g*3.14 - 1.57) + 0.5;\n        r = 0.25 * tan (r*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==10){\n        g = 0.5 * sin (g*3.14 - 1.57) + 0.5;\n        b = 0.25 * tan (b*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==11){\n        b = 0.5 * sin (b*3.14 - 1.57) + 0.5;\n        r = 0.25 * tan (r*3.14 -1.57)/1.4 + 0.5;\n    }\n    if (filterType==12){\n        b = 0.5 * sin (b*3.14 - 1.57) + 0.5;\n        g = 0.25 * tan (g*3.14 -1.57)/1.4 + 0.5;\n    }\n    gl_FragColor = vec4(r, g, b, 1.0);\n}".replaceAll("samplerExternalOES", "sampler2D"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String readFileAsString(Context context, String str) {
        try {
            InputStream open = context.getAssets().open(str);
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            return new String(bArr);
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override
    public void onDraw() {
        int handle = getHandle(AppleWaveBox.TYPE);
        float[] fArr = this.wave;
        GLES20.glUniform1fv(handle, fArr.length, FloatBuffer.wrap(fArr));
        GLES20.glUniform1i(getHandle("type"), this.type);
        GLES20.glUniform1i(getHandle("filterType"), this.filterType);
        GLES20.glUniform1f(getHandle("scalex"), this.scaleX);
        GLES20.glUniform1f(getHandle("scaley"), this.scaleY);
        GLES20.glUniform1f(getHandle("offset"), this.offset);
        GLES20.glUniform1f(getHandle("offset2"), this.offset2);
        GLES20.glUniform1f(getHandle("random1"), this.random1);
    }

    public void setWave(float[] fArr) {
        this.wave = fArr;
    }

    public float[] getWave() {
        return this.wave;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setScaleX(float f) {
        this.scaleX = f;
    }

    public void setScaleY(float f) {
        this.scaleY = f;
    }

    public void setOffset(float f) {
        this.offset = f;
    }

    public void setOffset2(float f) {
        this.offset2 = f;
    }

    public void setRandom1(float f) {
        this.random1 = f;
    }

    public void setFilterType(int i) {
        this.filterType = i;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float f) {
        this.height = f;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float f) {
        this.width = f;
    }
}
