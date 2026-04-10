package com.faceunity.pta_helper.video;

import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.text.TextUtils;
import android.view.Surface;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.faceunity.pta_helper.gles.core.EglCore;
import com.faceunity.pta_helper.gles.core.Program;
import com.faceunity.pta_helper.gles.core.WindowSurface;

/* JADX INFO: loaded from: classes2.dex */
public final class RenderHandler implements Runnable {
    private static final boolean DEBUG = false;
    private static final String TAG = "RenderHandler";
    private EglCore mEglCore;
    private Program mFullScreen;
    private WindowSurface mInputWindowSurface;
    private boolean mIsRecordable;
    private int mRequestDraw;
    private boolean mRequestRelease;
    private boolean mRequestSetEglContext;
    private EGLContext mShard_context;
    private Surface mSurface;
    private int mTexId;
    private final Object mLock = new Object();
    private float[] mtx = new float[16];
    private float[] mvp = new float[16];

    public static final RenderHandler createHandler(String str) {
        RenderHandler renderHandler = new RenderHandler();
        synchronized (renderHandler.mLock) {
            if (TextUtils.isEmpty(str)) {
                str = TAG;
            }
            new Thread(renderHandler, str).start();
            try {
                renderHandler.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
        return renderHandler;
    }

    private final void internalPrepare() {
        internalRelease();
        this.mEglCore = new EglCore(this.mShard_context, 1);
        WindowSurface windowSurface = new WindowSurface(this.mEglCore, this.mSurface, true);
        this.mInputWindowSurface = windowSurface;
        windowSurface.makeCurrent();
        this.mFullScreen = new ProgramTexture2d();
        this.mSurface = null;
        this.mLock.notifyAll();
    }

    private final void internalRelease() {
        WindowSurface windowSurface = this.mInputWindowSurface;
        if (windowSurface != null) {
            windowSurface.release();
            this.mInputWindowSurface = null;
        }
        Program program = this.mFullScreen;
        if (program != null) {
            program.release();
            this.mFullScreen = null;
        }
        EglCore eglCore = this.mEglCore;
        if (eglCore != null) {
            eglCore.release();
            this.mEglCore = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void draw(int i10) {
        draw(i10, this.mtx, this.mvp);
    }

    public boolean isValid() {
        boolean z4;
        synchronized (this.mLock) {
            try {
                z4 = this.mSurface == null || this.mSurface.isValid();
            } finally {
            }
        }
        return z4;
    }

    public final void release() {
        synchronized (this.mLock) {
            try {
                if (this.mRequestRelease) {
                    return;
                }
                this.mRequestRelease = true;
                this.mLock.notifyAll();
                try {
                    this.mLock.wait();
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0033, code lost:
    
        if (r4 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0037, code lost:
    
        if (r5.mEglCore == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003b, code lost:
    
        if (r5.mTexId <= 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003d, code lost:
    
        r5.mInputWindowSurface.makeCurrent();
        android.opengl.GLES20.glClearColor(1.0f, 1.0f, 0.0f, 1.0f);
        android.opengl.GLES20.glClear(16384);
        r5.mFullScreen.drawFrame(r5.mTexId, r5.mtx, r5.mvp);
        r5.mInputWindowSurface.swapBuffers();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        r0 = r5.mLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        r5.mLock.wait();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0068, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x007e, code lost:
    
        throw r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        synchronized (this.mLock) {
            this.mRequestRelease = false;
            this.mRequestSetEglContext = false;
            this.mRequestDraw = 0;
            this.mLock.notifyAll();
        }
        while (true) {
            synchronized (this.mLock) {
                try {
                    if (this.mRequestRelease) {
                        break;
                    }
                    if (this.mRequestSetEglContext) {
                        this.mRequestSetEglContext = false;
                        internalPrepare();
                    }
                    int i10 = this.mRequestDraw;
                    boolean z4 = i10 > 0;
                    if (z4) {
                        this.mRequestDraw = i10 - 1;
                    }
                    synchronized (this.mLock) {
                        this.mRequestRelease = true;
                        internalRelease();
                        this.mLock.notifyAll();
                    }
                    return;
                } finally {
                }
            }
        }
        synchronized (this.mLock) {
        }
    }

    public final void setEglContext(EGLContext eGLContext, Surface surface, boolean z4) {
        synchronized (this.mLock) {
            try {
                if (this.mRequestRelease) {
                    return;
                }
                this.mShard_context = eGLContext;
                this.mSurface = surface;
                this.mIsRecordable = z4;
                this.mRequestSetEglContext = true;
                Matrix.setIdentityM(this.mtx, 0);
                Matrix.setIdentityM(this.mvp, 0);
                this.mLock.notifyAll();
                try {
                    this.mLock.wait();
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void draw(int i10, float[] fArr) {
        draw(i10, fArr, this.mvp);
    }

    public final void draw(int i10, float[] fArr, float[] fArr2) {
        synchronized (this.mLock) {
            try {
                if (this.mRequestRelease) {
                    return;
                }
                this.mTexId = i10;
                this.mtx = fArr;
                this.mvp = fArr2;
                this.mRequestDraw++;
                this.mLock.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
