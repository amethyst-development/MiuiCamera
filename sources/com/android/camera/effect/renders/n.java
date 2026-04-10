package com.android.camera.effect.renders;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.android.camera.log.Log;
import f6.C2336a;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    private static final String TAG = "Render";
    private a mFrameBufferCallback;
    protected InterfaceC2342g mGLCanvas;
    protected int mId;
    protected int mJpegOrientation;
    protected boolean mMirror;
    protected int mOldViewportHeight;
    protected int mOldViewportWidth;
    protected int mOrientation;
    protected int mParentFrameBufferId = 0;
    protected int mPreviewHeight;
    protected int mPreviewWidth;
    protected float mShootRotation;
    protected int mSnapshotOriginHeight;
    protected int mSnapshotOriginWidth;
    protected int mViewportHeight;
    protected int mViewportWidth;

    public interface a {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(InterfaceC2342g interfaceC2342g) {
        this.mId = -1;
        this.mGLCanvas = interfaceC2342g;
        this.mId = hashCode();
    }

    public void deleteBuffer() {
    }

    public abstract void destroy();

    public abstract boolean draw(Q0.b bVar);

    public a getFrameBufferCallback() {
        synchronized (this) {
        }
        return null;
    }

    public int getId() {
        return this.mId;
    }

    public void setDarkEffectEnable(boolean z4) {
    }

    public void setEffectRangeAttribute(P0.c cVar) {
    }

    public void setFrameBufferCallback(a aVar, int i10) {
        if (i10 == this.mId || i10 < 0) {
            Log.v(TAG, "setFrameBufferCallback: id=0x" + Integer.toHexString(i10));
            synchronized (this) {
            }
        }
    }

    public void setJpegOrientation(int i10) {
        this.mJpegOrientation = i10;
    }

    public void setKaleidoscope(String str) {
    }

    public void setMirror(boolean z4) {
        this.mMirror = z4;
    }

    public void setOrientation(int i10) {
        this.mOrientation = i10;
    }

    public void setParentFrameBufferId(int i10) {
        this.mParentFrameBufferId = i10;
    }

    public void setPreviewSize(int i10, int i11) {
        this.mPreviewWidth = i10;
        this.mPreviewHeight = i11;
    }

    public void setPreviousFrameBufferInfo(int i10, int i11, int i12) {
    }

    public void setRenderBlock(RectF rectF) {
    }

    public void setShootRotation(float f10) {
        this.mShootRotation = f10;
    }

    public void setSnapshotSize(int i10, int i11) {
        this.mSnapshotOriginWidth = i10;
        this.mSnapshotOriginHeight = i11;
    }

    public void setSticker(String str) {
    }

    public void setViewportSize(int i10, int i11) {
        this.mViewportWidth = i10;
        this.mViewportHeight = i11;
        if (this.mOldViewportWidth == 0) {
            this.mOldViewportWidth = i10;
            this.mOldViewportHeight = i11;
        }
    }

    public void updateViewport() {
        GLES20.glViewport(0, 0, this.mViewportWidth, this.mViewportHeight);
        Matrix.orthoM(((C2336a) this.mGLCanvas).f21996c.d, 0, 0.0f, this.mViewportWidth, 0.0f, this.mViewportHeight, -1.0f, 1.0f);
    }

    public n(InterfaceC2342g interfaceC2342g, int i10) {
        this.mGLCanvas = interfaceC2342g;
        this.mId = i10;
    }
}
