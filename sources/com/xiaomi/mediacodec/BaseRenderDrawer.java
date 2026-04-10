package com.xiaomi.mediacodec;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRenderDrawer {
    protected final int VertexCount;
    protected int height;
    private FloatBuffer mBackTextureBuffer;
    protected int mBackTextureBufferId;
    private FloatBuffer mDisplayTextureBuffer;
    protected int mDisplayTextureBufferId;
    private FloatBuffer mFrameTextureBuffer;
    protected int mFrameTextureBufferId;
    private FloatBuffer mFrontTextureBuffer;
    protected int mFrontTextureBufferId;
    protected int mProgram;
    private FloatBuffer mVertexBuffer;
    protected int mVertexBufferId;
    protected float[] vertexData;
    protected int width;
    protected float[] frontTextureData = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    protected float[] backTextureData = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    protected float[] displayTextureData = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    protected float[] frameBufferData = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    protected final int CoordsPerVertexCount = 2;
    protected final int VertexStride = 8;
    protected final int CoordsPerTextureCount = 2;
    protected final int TextureStride = 8;

    public BaseRenderDrawer() {
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        this.vertexData = fArr;
        this.VertexCount = fArr.length / 2;
    }

    public void clear() {
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 0.0f);
        GLES20.glClear(16640);
    }

    public void create() {
        this.mProgram = GlesUtil.createProgram(getVertexSource(), getFragmentSource());
        initVertexBufferObjects();
        onCreated();
    }

    public void cropSize(int i10, int i11, int i12, int i13, int i14, int i15) {
        onCroped(i10, i11, i12, i13, i14, i15);
    }

    public void destroy() {
        releaseVertexBufferObjects();
        int i10 = this.mProgram;
        if (i10 != 0) {
            GlesUtil.DestoryProgram(i10);
        }
    }

    public void draw(long j10, float[] fArr) {
        clear();
        useProgram();
        viewPort(0, 0, this.width, this.height);
        onDraw();
    }

    public abstract String getFragmentSource();

    public abstract int getOutputTextureId();

    public abstract String getVertexSource();

    public void initVertexBufferObjects() {
        int[] iArr = new int[5];
        GLES20.glGenBuffers(5, iArr, 0);
        FloatBuffer floatBufferPut = ByteBuffer.allocateDirect(this.vertexData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.vertexData);
        this.mVertexBuffer = floatBufferPut;
        floatBufferPut.position(0);
        int i10 = iArr[0];
        this.mVertexBufferId = i10;
        GLES20.glBindBuffer(34962, i10);
        GLES20.glBufferData(34962, this.vertexData.length * 4, this.mVertexBuffer, 35044);
        FloatBuffer floatBufferPut2 = ByteBuffer.allocateDirect(this.backTextureData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.backTextureData);
        this.mBackTextureBuffer = floatBufferPut2;
        floatBufferPut2.position(0);
        int i11 = iArr[1];
        this.mBackTextureBufferId = i11;
        GLES20.glBindBuffer(34962, i11);
        GLES20.glBufferData(34962, this.backTextureData.length * 4, this.mBackTextureBuffer, 35044);
        FloatBuffer floatBufferPut3 = ByteBuffer.allocateDirect(this.frontTextureData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.frontTextureData);
        this.mFrontTextureBuffer = floatBufferPut3;
        floatBufferPut3.position(0);
        int i12 = iArr[2];
        this.mFrontTextureBufferId = i12;
        GLES20.glBindBuffer(34962, i12);
        GLES20.glBufferData(34962, this.frontTextureData.length * 4, this.mFrontTextureBuffer, 35044);
        FloatBuffer floatBufferPut4 = ByteBuffer.allocateDirect(this.displayTextureData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.displayTextureData);
        this.mDisplayTextureBuffer = floatBufferPut4;
        floatBufferPut4.position(0);
        int i13 = iArr[3];
        this.mDisplayTextureBufferId = i13;
        GLES20.glBindBuffer(34962, i13);
        GLES20.glBufferData(34962, this.displayTextureData.length * 4, this.mDisplayTextureBuffer, 35044);
        FloatBuffer floatBufferPut5 = ByteBuffer.allocateDirect(this.frameBufferData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.frameBufferData);
        this.mFrameTextureBuffer = floatBufferPut5;
        floatBufferPut5.position(0);
        int i14 = iArr[4];
        this.mFrameTextureBufferId = i14;
        GLES20.glBindBuffer(34962, i14);
        GLES20.glBufferData(34962, this.frameBufferData.length * 4, this.mFrameTextureBuffer, 35044);
        GLES20.glBindBuffer(34962, 0);
    }

    public abstract void onChanged(int i10, int i11);

    public abstract void onCreated();

    public abstract void onCroped(int i10, int i11, int i12, int i13, int i14, int i15);

    public abstract void onDraw();

    public abstract void release();

    public void releaseVertexBufferObjects() {
        GLES20.glDeleteBuffers(1, new int[]{this.mVertexBufferId}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.mBackTextureBufferId}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.mFrontTextureBufferId}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.mDisplayTextureBufferId}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.mFrameTextureBufferId}, 0);
        this.mVertexBuffer = null;
        this.mBackTextureBuffer = null;
        this.mFrontTextureBuffer = null;
        this.mFrameTextureBuffer = null;
    }

    public abstract void setInputTextureId(int i10);

    public abstract void setReserverResolution(boolean z4);

    public void surfaceChangedSize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
        onChanged(i10, i11);
    }

    public void useProgram() {
        GLES20.glUseProgram(this.mProgram);
    }

    public void viewPort(int i10, int i11, int i12, int i13) {
        GLES20.glViewport(i10, i11, i12, i13);
    }
}
