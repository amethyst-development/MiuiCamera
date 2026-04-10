package u3;

import A.X;
import V1.A;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import java.util.Locale;

/* JADX INFO: renamed from: u3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3406b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EGLConfig f28680a;
    public EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGLDisplay f28681c;
    public EGLContext d = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: u3.b$a */
    @JacocoForceIgnore
    public static class a extends RuntimeException {
    }

    /* JADX INFO: renamed from: u3.b$b, reason: collision with other inner class name */
    public static class C0406b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3406b f28682a;
        public EGLSurface b;

        public C0406b(C3406b c3406b, Surface surface) {
            EGLSurface eGLSurfaceEglCreateWindowSurface;
            this.b = EGL14.EGL_NO_SURFACE;
            Log.v("EGLBase", "EglSurface");
            if (surface == null && !(surface instanceof SurfaceHolder)) {
                throw new IllegalArgumentException("unsupported surface");
            }
            this.f28682a = c3406b;
            Log.v("EGLBase", "createWindowSurface: nativeWindow=" + surface);
            try {
                eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c3406b.f28681c, c3406b.f28680a, surface, new int[]{12344}, 0);
            } catch (IllegalArgumentException e) {
                Log.e("EGLBase", "eglCreateWindowSurface", e);
                eGLSurfaceEglCreateWindowSurface = null;
            }
            this.b = eGLSurfaceEglCreateWindowSurface;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(this.f28682a.f28681c, eGLSurfaceEglCreateWindowSurface, 12375, iArr, 0);
            int i10 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(this.f28682a.f28681c, this.b, 12374, iArr2, 0);
            int i11 = iArr2[0];
            Locale locale = Locale.ENGLISH;
            Log.v("EGLBase", X.g(i10, i11, "EglSurface: size(", ", ", ")"));
        }

        public final void a() {
            EGLSurface eGLSurface = this.b;
            C3406b c3406b = this.f28682a;
            if (c3406b.f28681c == null) {
                Log.e("EGLBase", "makeCurrent: eglDisplay not initialized", new Object[0]);
            }
            if (eGLSurface != null && eGLSurface != EGL14.EGL_NO_SURFACE) {
                MIGL.eglMakeCurrent(c3406b.f28681c, eGLSurface, eGLSurface, c3406b.b);
            } else if (EGL14.eglGetError() == 12299) {
                Log.e("EGLBase", "makeCurrent: returned EGL_BAD_NATIVE_WINDOW.", new Object[0]);
            }
        }
    }

    public C3406b(EGLContext eGLContext, boolean z4) {
        EGLConfig eGLConfig = null;
        this.f28680a = null;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.f28681c = EGL14.EGL_NO_DISPLAY;
        Log.v("EGLBase", "EGLBase");
        Log.v("EGLBase", "init");
        if (this.f28681c != EGL14.EGL_NO_DISPLAY) {
            throw new IllegalStateException("EGL has already been set up");
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f28681c = eGLDisplayEglGetDisplay;
        if (!(eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY)) {
            throw new a("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new a("eglInitialize failed");
        }
        EGLContext eGLContext2 = eGLContext != null ? eGLContext : EGL14.EGL_NO_CONTEXT;
        if (this.b == EGL14.EGL_NO_CONTEXT) {
            int[] iArr2 = new int[17];
            iArr2[0] = 12352;
            iArr2[1] = 4;
            iArr2[2] = 12324;
            iArr2[3] = 8;
            iArr2[4] = 12323;
            iArr2[5] = 8;
            iArr2[6] = 12322;
            iArr2[7] = 8;
            iArr2[8] = 12321;
            iArr2[9] = 8;
            int i10 = 10;
            iArr2[10] = 12344;
            iArr2[11] = 12344;
            iArr2[12] = 12344;
            iArr2[13] = 12344;
            iArr2[14] = 12344;
            iArr2[15] = 12344;
            iArr2[16] = 12344;
            if (z4) {
                iArr2[10] = 12610;
                iArr2[11] = 1;
                i10 = 12;
            }
            for (int i11 = 16; i11 >= i10; i11--) {
                iArr2[i11] = 12344;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(this.f28681c, iArr2, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                eGLConfig = eGLConfigArr[0];
            } else {
                Log.w("EGLBase", "unable to find RGBA8888 /  EGLConfig", new Object[0]);
            }
            this.f28680a = eGLConfig;
            if (!(eGLConfig != null)) {
                throw new a("chooseConfig failed");
            }
            Log.v("EGLBase", "createContext");
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f28681c, this.f28680a, eGLContext2, new int[]{12440, 2, 12344}, 0);
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError != 12288) {
                throw new IllegalStateException(A.b(iEglGetError, new StringBuilder("eglCreateContext: EGL error: 0x")));
            }
            this.b = eGLContextEglCreateContext;
        }
        int[] iArr3 = new int[1];
        EGL14.eglQueryContext(this.f28681c, this.b, 12440, iArr3, 0);
        Log.d("EGLBase", "EGLContext created, client version " + iArr3[0], new Object[0]);
        Log.v("EGLBase", "makeDefault");
        MIGL.eglMakeNoCurrent(this.f28681c);
    }
}
