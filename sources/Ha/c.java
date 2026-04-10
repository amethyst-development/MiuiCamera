package Ha;

import A3.H2;
import V1.A;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGLDisplay f3335a;
    public EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGLSurface f3336c;
    public Surface d;

    public static void a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            throw new RuntimeException(A.b(iEglGetError, H2.i(str, ": EGL error: 0x")));
        }
    }

    public final void b() {
        if (!Objects.equals(this.f3335a, EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglDestroySurface(this.f3335a, this.f3336c);
            EGL14.eglDestroyContext(this.f3335a, this.b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f3335a);
        }
        this.d.release();
        this.f3335a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.f3336c = EGL14.EGL_NO_SURFACE;
        this.d = null;
    }
}
