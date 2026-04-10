package com.xiaomi.mediacodec;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.xiaomi.mediacodec.EglBase10;
import com.xiaomi.mediacodec.EglBase14;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EglBase {
    private static final int EGL_OPENGL_ES2_BIT = 4;
    public static final Object lock = new Object();
    static final int[] CONFIG_PLAIN = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 8, 12352, 4, 12344};

    public static class Context {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EglBase create(Context context, int[] iArr) {
        return (!EglBase14.isEGL14Supported() || (context instanceof EglBase10.Context)) ? new EglBase10((EglBase10.Context) context, iArr) : new EglBase14((EglBase14.Context) context, iArr);
    }

    public static Context getCurrentContext() {
        return EglBase14.isEGL14Supported() ? EglBase14.getCurrentContext14() : EglBase10.getCurrentContext10();
    }

    public abstract void createPbufferSurface(int i10, int i11);

    public abstract void createSurface(SurfaceTexture surfaceTexture);

    public abstract void createSurface(Surface surface);

    public abstract void detachCurrent();

    public abstract Context getEglBaseContext();

    public abstract int getSurfaceHeight();

    public abstract int getSurfaceWidth();

    public abstract boolean hasSurface();

    public abstract void makeCurrent();

    public abstract void release();

    public abstract void releaseSuface();

    public abstract void setPresentTime(long j10);

    public abstract void swapBuffers();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static EglBase create() {
        return create(null, CONFIG_PLAIN);
    }

    public static EglBase create(Context context) {
        return create(context, CONFIG_PLAIN);
    }
}
