package com.faceunity.toolbox.program.core;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import com.faceunity.toolbox.utils.FUGLUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class FUEglSurfaceBase {
    protected static final String TAG = "KIT_FUGLUtils";
    protected FUEglCore mEglCore;
    private EGLSurface mEGLSurface = EGL14.EGL_NO_SURFACE;
    private int mWidth = -1;
    private int mHeight = -1;

    public FUEglSurfaceBase(FUEglCore fUEglCore) {
        this.mEglCore = fUEglCore;
    }

    public void createOffscreenSurface(int i10, int i11) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        this.mEGLSurface = this.mEglCore.createOffscreenSurface(i10, i11);
        this.mWidth = i10;
        this.mHeight = i11;
    }

    public void createWindowSurface(Object obj) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        this.mEGLSurface = this.mEglCore.createWindowSurface(obj);
    }

    public int getHeight() {
        int i10 = this.mHeight;
        return i10 < 0 ? this.mEglCore.querySurface(this.mEGLSurface, 12374) : i10;
    }

    public int getWidth() {
        int i10 = this.mWidth;
        return i10 < 0 ? this.mEglCore.querySurface(this.mEGLSurface, 12375) : i10;
    }

    public void makeCurrent() {
        this.mEglCore.makeCurrent(this.mEGLSurface);
    }

    public void makeCurrentReadFrom(FUEglSurfaceBase fUEglSurfaceBase) {
        this.mEglCore.makeCurrent(this.mEGLSurface, fUEglSurfaceBase.mEGLSurface);
    }

    public void releaseEglSurface() {
        this.mEglCore.releaseSurface(this.mEGLSurface);
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        this.mHeight = -1;
        this.mWidth = -1;
    }

    public void saveFrame(File file) throws Throwable {
        if (!this.mEglCore.isCurrent(this.mEGLSurface)) {
            throw new RuntimeException("Expected EGL context/surface is not current");
        }
        String string = file.toString();
        int width = getWidth();
        int height = getHeight();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(width * height * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferAllocateDirect);
        FUGLUtils.checkGlError("glReadPixels");
        byteBufferAllocateDirect.rewind();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(string));
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 90, bufferedOutputStream2);
                bitmapCreateBitmap.recycle();
                bufferedOutputStream2.close();
                Log.d("KIT_FUGLUtils", "Saved " + width + "x" + height + " frame as '" + string + "'");
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void setPresentationTime(long j10) {
        this.mEglCore.setPresentationTime(this.mEGLSurface, j10);
    }

    public boolean swapBuffers() {
        boolean zSwapBuffers = this.mEglCore.swapBuffers(this.mEGLSurface);
        if (!zSwapBuffers) {
            Log.d("KIT_FUGLUtils", "WARNING: swapBuffers() failed");
        }
        return zSwapBuffers;
    }
}
