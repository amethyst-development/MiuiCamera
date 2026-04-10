package com.android.camera.ui;

import A3.H2;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.TextureView;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.arcsoft.camera.wideselfie.WideSelfieEngine;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k f16286n = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16287a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<GLTextureView> f16288c;
    public j d;
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GLSurfaceView.Renderer f16289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f16291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f16292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f16293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16296m;

    public abstract class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f16297a;

        public a(int[] iArr) {
            int i10 = GLTextureView.this.f16295l;
            if (i10 == 2 || i10 == 3) {
                int length = iArr.length;
                int[] iArr2 = new int[length + 2];
                int i11 = length - 1;
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                iArr2[i11] = 12352;
                if (GLTextureView.this.f16295l == 2) {
                    iArr2[length] = 4;
                } else {
                    iArr2[length] = 64;
                }
                iArr2[length + 1] = 12344;
                iArr = iArr2;
            }
            this.f16297a = iArr;
        }
    }

    public class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f16298c;
        public final int d;
        public final int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f16299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f16300g;

        public b(int i10) {
            super(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 0, 12325, i10, 12326, 0, 12344});
            this.f16298c = new int[1];
            this.d = 8;
            this.e = 8;
            this.f16299f = 8;
            this.f16300g = i10;
        }

        public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) {
            int[] iArr = this.f16298c;
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, iArr)) {
                return iArr[0];
            }
            return 0;
        }
    }

    public class c implements f {
        public c() {
        }
    }

    public static class d implements h {
    }

    public interface e {
    }

    public interface f {
    }

    public interface g {
        EGLContext a();
    }

    public interface h {
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<GLTextureView> f16303a;
        public EGL10 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public EGLDisplay f16304c;
        public EGLSurface d;
        public EGLConfig e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public EGLContext f16305f;

        public static String e(String str, int i10) {
            String strB;
            StringBuilder sbI = H2.i(str, " failed");
            switch (i10) {
                case 12288:
                    strB = "EGL_SUCCESS";
                    break;
                case WideSelfieEngine.HORIZ_FLIP /* 12289 */:
                    strB = "EGL_NOT_INITIALIZED";
                    break;
                case WideSelfieEngine.VERT_FLIP /* 12290 */:
                    strB = "EGL_BAD_ACCESS";
                    break;
                case 12291:
                    strB = "EGL_BAD_ALLOC";
                    break;
                case 12292:
                    strB = "EGL_BAD_ATTRIBUTE";
                    break;
                case 12293:
                    strB = "EGL_BAD_CONFIG";
                    break;
                case 12294:
                    strB = "EGL_BAD_CONTEXT";
                    break;
                case 12295:
                    strB = "EGL_BAD_CURRENT_SURFACE";
                    break;
                case 12296:
                    strB = "EGL_BAD_DISPLAY";
                    break;
                case 12297:
                    strB = "EGL_BAD_MATCH";
                    break;
                case 12298:
                    strB = "EGL_BAD_NATIVE_PIXMAP";
                    break;
                case 12299:
                    strB = "EGL_BAD_NATIVE_WINDOW";
                    break;
                case 12300:
                    strB = "EGL_BAD_PARAMETER";
                    break;
                case 12301:
                    strB = "EGL_BAD_SURFACE";
                    break;
                case 12302:
                    strB = "EGL_CONTEXT_LOST";
                    break;
                default:
                    strB = V1.A.b(i10, new StringBuilder("0x"));
                    break;
            }
            sbI.append(strB);
            return sbI.toString();
        }

        public final GL a() {
            GL gl = this.f16305f.getGL();
            GLTextureView gLTextureView = this.f16303a.get();
            if (gLTextureView == null) {
                return gl;
            }
            k kVar = GLTextureView.f16286n;
            int i10 = gLTextureView.f16294k;
            if ((i10 & 3) != 0) {
                return GLDebugHelper.wrap(gl, (i10 & 1) == 0 ? 0 : 1, (i10 & 2) != 0 ? new m() : null);
            }
            return gl;
        }

        public final boolean b() {
            Log.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId(), new Object[0]);
            if (this.b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f16304c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            c();
            GLTextureView gLTextureView = this.f16303a.get();
            EGLSurface eGLSurfaceEglCreateWindowSurface = null;
            if (gLTextureView != null) {
                h hVar = gLTextureView.f16293j;
                EGL10 egl10 = this.b;
                EGLDisplay eGLDisplay = this.f16304c;
                EGLConfig eGLConfig = this.e;
                SurfaceTexture surfaceTexture = gLTextureView.getSurfaceTexture();
                ((d) hVar).getClass();
                try {
                    eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, surfaceTexture, null);
                } catch (IllegalArgumentException e) {
                    Log.e("GLTextureView", "eglCreateWindowSurface", e);
                }
                this.d = eGLSurfaceEglCreateWindowSurface;
            } else {
                this.d = null;
            }
            EGLSurface eGLSurface = this.d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.", new Object[0]);
                }
                return false;
            }
            if (this.b.eglMakeCurrent(this.f16304c, eGLSurface, eGLSurface, this.f16305f)) {
                return true;
            }
            Log.w("EglHelper", e("eglMakeCurrent", this.b.eglGetError()), new Object[0]);
            return false;
        }

        public final void c() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.b.eglMakeCurrent(this.f16304c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLTextureView gLTextureView = this.f16303a.get();
            if (gLTextureView != null) {
                h hVar = gLTextureView.f16293j;
                EGL10 egl10 = this.b;
                EGLDisplay eGLDisplay = this.f16304c;
                EGLSurface eGLSurface3 = this.d;
                ((d) hVar).getClass();
                egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
            }
            this.d = null;
        }

        public final void d() {
            Log.w("EglHelper", "finish() tid=" + Thread.currentThread().getId(), new Object[0]);
            EGLContext eGLContext = this.f16305f;
            EGLDisplay eGLDisplay = this.f16304c;
            if (eGLContext != null) {
                GLTextureView gLTextureView = this.f16303a.get();
                if (gLTextureView != null && eGLDisplay != null) {
                    f fVar = gLTextureView.f16292i;
                    EGL10 egl10 = this.b;
                    ((c) fVar).getClass();
                    if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                        Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext, new Object[0]);
                        throw new RuntimeException(e("eglDestroyContex", egl10.eglGetError()));
                    }
                }
                this.f16305f = null;
            }
            if (eGLDisplay != null) {
                this.b.eglTerminate(eGLDisplay);
                this.f16304c = null;
            }
        }

        public final void f() {
            EGLConfig eGLConfig;
            Log.w("EglHelper", "start() tid=" + Thread.currentThread().getId(), new Object[0]);
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f16304c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            GLTextureView gLTextureView = this.f16303a.get();
            if (gLTextureView == null) {
                this.e = null;
                this.f16305f = null;
            } else {
                e eVar = gLTextureView.f16291h;
                EGL10 egl102 = this.b;
                EGLDisplay eGLDisplay = this.f16304c;
                a aVar = (a) eVar;
                int[] iArr = new int[1];
                if (!egl102.eglChooseConfig(eGLDisplay, aVar.f16297a, null, 0, iArr)) {
                    throw new IllegalArgumentException("eglChooseConfig failed");
                }
                int i10 = iArr[0];
                if (i10 <= 0) {
                    throw new IllegalArgumentException("No configs match configSpec");
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[i10];
                if (!egl102.eglChooseConfig(eGLDisplay, aVar.f16297a, eGLConfigArr, i10, iArr)) {
                    throw new IllegalArgumentException("eglChooseConfig#2 failed");
                }
                b bVar = (b) aVar;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        eGLConfig = null;
                        break;
                    }
                    eGLConfig = eGLConfigArr[i11];
                    int iA = bVar.a(egl102, eGLDisplay, eGLConfig, 12325);
                    int iA2 = bVar.a(egl102, eGLDisplay, eGLConfig, 12326);
                    if (iA >= bVar.f16300g && iA2 >= 0) {
                        int iA3 = bVar.a(egl102, eGLDisplay, eGLConfig, 12324);
                        int iA4 = bVar.a(egl102, eGLDisplay, eGLConfig, 12323);
                        int iA5 = bVar.a(egl102, eGLDisplay, eGLConfig, 12322);
                        int iA6 = bVar.a(egl102, eGLDisplay, eGLConfig, 12321);
                        if (iA3 == bVar.d && iA4 == bVar.e && iA5 == bVar.f16299f && iA6 == 0) {
                            break;
                        }
                    }
                    i11++;
                }
                if (eGLConfig == null) {
                    throw new IllegalArgumentException("No config chosen");
                }
                this.e = eGLConfig;
                g gVar = gLTextureView.e;
                EGLContext eGLContextA = gVar == null ? null : gVar.a();
                f fVar = gLTextureView.f16292i;
                EGL10 egl103 = this.b;
                EGLDisplay eGLDisplay2 = this.f16304c;
                EGLConfig eGLConfig2 = this.e;
                int i12 = GLTextureView.this.f16295l;
                int[] iArr2 = {12440, i12, 12344};
                if (eGLContextA == null) {
                    eGLContextA = EGL10.EGL_NO_CONTEXT;
                }
                if (i12 == 0) {
                    iArr2 = null;
                }
                this.f16305f = egl103.eglCreateContext(eGLDisplay2, eGLConfig2, eGLContextA, iArr2);
            }
            EGLContext eGLContext = this.f16305f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f16305f = null;
                throw new RuntimeException(e("createContext", this.b.eglGetError()));
            }
            Log.w("EglHelper", "createContext " + this.f16305f + " tid=" + Thread.currentThread().getId(), new Object[0]);
            this.d = null;
        }
    }

    @SuppressLint({"ThreadUsage"})
    public static class j extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16306a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f16307c;
        public boolean d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f16310h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f16311i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f16312j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f16313k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f16314l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f16315m;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f16318p;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public i f16321s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final WeakReference<GLTextureView> f16322t;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final ArrayList<Runnable> f16319q = new ArrayList<>();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f16320r = true;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f16317o = true;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f16316n = 1;

        public j(WeakReference<GLTextureView> weakReference, int i10, int i11) {
            this.f16314l = i10;
            this.f16315m = i11;
            this.f16322t = weakReference;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:221:0x0155 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() throws InterruptedException {
            boolean z4;
            Runnable runnable;
            boolean z7;
            boolean z10;
            boolean z11;
            boolean z12;
            WeakReference<GLTextureView> weakReference = this.f16322t;
            i iVar = new i();
            iVar.f16303a = weakReference;
            this.f16321s = iVar;
            this.f16310h = false;
            this.f16311i = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            int i10 = 0;
            int i11 = 0;
            GL10 gl10 = null;
            Runnable runnableRemove = null;
            while (true) {
                try {
                    try {
                        synchronized (GLTextureView.f16286n) {
                            while (true) {
                                try {
                                    if (!this.f16319q.isEmpty()) {
                                        runnableRemove = this.f16319q.remove(0);
                                        z4 = z13;
                                        runnable = null;
                                        break;
                                    }
                                    if (this.f16306a) {
                                        synchronized (GLTextureView.f16286n) {
                                            g();
                                            f();
                                        }
                                        return;
                                    }
                                    boolean z21 = this.d;
                                    boolean z22 = this.f16307c;
                                    if (z21 != z22) {
                                        this.d = z22;
                                        GLTextureView.f16286n.notifyAll();
                                    } else {
                                        z22 = false;
                                    }
                                    if (this.f16313k) {
                                        g();
                                        f();
                                        this.f16313k = false;
                                        z15 = true;
                                    }
                                    if (z13) {
                                        g();
                                        f();
                                        z13 = false;
                                    }
                                    if (z22 && this.f16311i) {
                                        g();
                                    }
                                    if (z22 && this.f16310h) {
                                        GLTextureView gLTextureView = this.f16322t.get();
                                        if (!(gLTextureView == null ? false : gLTextureView.f16296m) || GLTextureView.f16286n.b()) {
                                            f();
                                        }
                                    }
                                    if (z22 && GLTextureView.f16286n.c()) {
                                        this.f16321s.d();
                                    }
                                    if (!this.e && !this.f16309g) {
                                        if (this.f16311i) {
                                            g();
                                        }
                                        this.f16309g = true;
                                        this.f16308f = false;
                                        GLTextureView.f16286n.notifyAll();
                                    }
                                    if (this.e && this.f16309g) {
                                        this.f16309g = false;
                                        GLTextureView.f16286n.notifyAll();
                                    }
                                    if (z14) {
                                        this.f16318p = true;
                                        GLTextureView.f16286n.notifyAll();
                                        z14 = false;
                                        z20 = false;
                                    }
                                    if (c()) {
                                        if (this.f16310h) {
                                            z4 = z13;
                                        } else {
                                            if (z15) {
                                                z4 = z13;
                                                runnable = null;
                                                z15 = false;
                                            } else {
                                                k kVar = GLTextureView.f16286n;
                                                j jVar = kVar.e;
                                                if (jVar == this || jVar == null) {
                                                    z4 = z13;
                                                    kVar.e = this;
                                                    kVar.notifyAll();
                                                } else {
                                                    z4 = z13;
                                                    if (!kVar.f16323a) {
                                                        kVar.f16324c = true;
                                                        kVar.f16323a = true;
                                                    }
                                                    if (!kVar.f16324c) {
                                                        if (jVar != null) {
                                                            jVar.f16313k = true;
                                                            kVar.notifyAll();
                                                        }
                                                        z12 = false;
                                                    }
                                                    if (!z12) {
                                                        try {
                                                            this.f16321s.f();
                                                            this.f16310h = true;
                                                            kVar.notifyAll();
                                                            runnable = null;
                                                            z16 = true;
                                                        } catch (RuntimeException e) {
                                                            k kVar2 = GLTextureView.f16286n;
                                                            if (kVar2.e == this) {
                                                                kVar2.e = null;
                                                            }
                                                            kVar2.notifyAll();
                                                            throw e;
                                                        }
                                                    }
                                                }
                                                z12 = true;
                                                if (!z12) {
                                                }
                                            }
                                            if (this.f16310h && !this.f16311i) {
                                                this.f16311i = true;
                                                z17 = true;
                                                z18 = true;
                                                z19 = true;
                                            }
                                            if (this.f16311i) {
                                                if (this.f16320r) {
                                                    i10 = this.f16314l;
                                                    i11 = this.f16315m;
                                                    z11 = false;
                                                    this.f16320r = false;
                                                    z17 = true;
                                                    z19 = true;
                                                    z20 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                this.f16317o = z11;
                                                GLTextureView.f16286n.notifyAll();
                                            }
                                        }
                                        runnable = null;
                                        if (this.f16310h) {
                                            this.f16311i = true;
                                            z17 = true;
                                            z18 = true;
                                            z19 = true;
                                        }
                                        if (this.f16311i) {
                                        }
                                    } else {
                                        z4 = z13;
                                    }
                                    GLTextureView.f16286n.wait();
                                    z13 = z4;
                                } finally {
                                }
                            }
                        }
                        if (runnableRemove != null) {
                            runnableRemove.run();
                            runnableRemove = runnable;
                        } else {
                            if (z17) {
                                if (this.f16321s.b()) {
                                    k kVar3 = GLTextureView.f16286n;
                                    synchronized (kVar3) {
                                        this.f16312j = true;
                                        kVar3.notifyAll();
                                    }
                                    z17 = false;
                                } else {
                                    k kVar4 = GLTextureView.f16286n;
                                    synchronized (kVar4) {
                                        this.f16312j = true;
                                        this.f16308f = true;
                                        kVar4.notifyAll();
                                    }
                                }
                            }
                            if (z18) {
                                GL10 gl102 = (GL10) this.f16321s.a();
                                GLTextureView.f16286n.a(gl102);
                                gl10 = gl102;
                                z18 = false;
                            }
                            if (z16) {
                                GLTextureView gLTextureView2 = this.f16322t.get();
                                if (gLTextureView2 != null) {
                                    gLTextureView2.f16289f.onSurfaceCreated(gl10, this.f16321s.e);
                                }
                                z16 = false;
                            }
                            if (z19) {
                                GLTextureView gLTextureView3 = this.f16322t.get();
                                if (gLTextureView3 != null) {
                                    gLTextureView3.f16289f.onSurfaceChanged(gl10, i10, i11);
                                }
                                z19 = false;
                            }
                            GLTextureView gLTextureView4 = this.f16322t.get();
                            if (gLTextureView4 != null) {
                                gLTextureView4.f16289f.onDrawFrame(gl10);
                            }
                            i iVar2 = this.f16321s;
                            int iEglGetError = !iVar2.b.eglSwapBuffers(iVar2.f16304c, iVar2.d) ? iVar2.b.eglGetError() : 12288;
                            if (iEglGetError == 12288) {
                                z7 = true;
                                z10 = false;
                            } else if (iEglGetError != 12302) {
                                z10 = false;
                                Log.w("GlHandlerThread", i.e("eglSwapBuffers", iEglGetError), new Object[0]);
                                k kVar5 = GLTextureView.f16286n;
                                synchronized (kVar5) {
                                    z7 = true;
                                    this.f16308f = true;
                                    kVar5.notifyAll();
                                }
                            } else {
                                z7 = true;
                                z10 = false;
                                z4 = true;
                            }
                            if (z20) {
                                z14 = z7;
                            }
                            z13 = z4;
                        }
                        z13 = z4;
                    } catch (Throwable th2) {
                        synchronized (GLTextureView.f16286n) {
                            g();
                            f();
                            throw th2;
                        }
                    }
                } catch (RuntimeException e2) {
                    Log.w("GlHandlerThread", "render loop exit due to exception", e2);
                    synchronized (GLTextureView.f16286n) {
                        g();
                        f();
                        return;
                    }
                }
            }
        }

        public final void b(int i10, int i11) {
            k kVar = GLTextureView.f16286n;
            synchronized (kVar) {
                this.f16314l = i10;
                this.f16315m = i11;
                this.f16320r = true;
                this.f16317o = true;
                this.f16318p = false;
                kVar.notifyAll();
                while (!this.b && !this.d && !this.f16318p && this.f16310h && this.f16311i && c()) {
                    try {
                        GLTextureView.f16286n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public final boolean c() {
            return !this.d && this.e && !this.f16308f && this.f16314l > 0 && this.f16315m > 0 && (this.f16317o || this.f16316n == 1);
        }

        public final void d() {
            k kVar = GLTextureView.f16286n;
            synchronized (kVar) {
                Log.i("GlHandlerThread", "request exit: E", new Object[0]);
                this.f16306a = true;
                kVar.notifyAll();
                while (!this.b) {
                    try {
                        GLTextureView.f16286n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                Log.i("GlHandlerThread", "request exit: X", new Object[0]);
            }
        }

        public final void e(int i10) {
            if (i10 < 0 || i10 > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            k kVar = GLTextureView.f16286n;
            synchronized (kVar) {
                this.f16316n = i10;
                kVar.notifyAll();
            }
        }

        public final void f() {
            if (this.f16310h) {
                this.f16321s.d();
                this.f16310h = false;
                k kVar = GLTextureView.f16286n;
                if (kVar.e == this) {
                    kVar.e = null;
                }
                kVar.notifyAll();
            }
        }

        public final void g() {
            if (this.f16311i) {
                this.f16311i = false;
                i iVar = this.f16321s;
                iVar.getClass();
                Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId(), new Object[0]);
                iVar.c();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            setName("GlHandlerThread " + getId());
            Log.i("GlHandlerThread", "starting tid=" + getId(), new Object[0]);
            try {
                a();
            } catch (InterruptedException unused) {
                k kVar = GLTextureView.f16286n;
            } catch (Throwable th2) {
                k kVar2 = GLTextureView.f16286n;
                GLTextureView.f16286n.d(this);
                throw th2;
            }
            GLTextureView.f16286n.d(this);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16323a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f16324c;
        public boolean d;
        public j e;

        public final synchronized void a(GL10 gl10) {
            if (!this.b) {
                if (!this.f16323a) {
                    this.f16324c = true;
                    this.f16323a = true;
                }
                this.f16324c = !gl10.glGetString(7937).startsWith("Q3Dimension MSM7500 ");
                notifyAll();
                this.d = !this.f16324c;
                this.b = true;
            }
        }

        public final synchronized boolean b() {
            return this.d;
        }

        public final synchronized boolean c() {
            if (!this.f16323a) {
                this.f16324c = true;
                this.f16323a = true;
            }
            return !this.f16324c;
        }

        public final synchronized void d(j jVar) {
            try {
                Log.i("GLThreadManager", "exiting tid=" + jVar.getId(), new Object[0]);
                jVar.b = true;
                if (this.e == jVar) {
                    this.e = null;
                }
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public interface l {
    }

    public static class m extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final StringBuilder f16325a = new StringBuilder();

        public final void a() {
            StringBuilder sb2 = this.f16325a;
            if (sb2.length() > 0) {
                LogC.v("GLTextureView", sb2.toString(), new Object[0]);
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            a();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c6 = cArr[i10 + i12];
                if (c6 == '\n') {
                    a();
                } else {
                    this.f16325a.append(c6);
                }
            }
        }
    }

    public class n extends b {
        public n(boolean z4) {
            super(z4 ? 16 : 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GLTextureView(Context context) {
        super(context);
        this.f16288c = new WeakReference<>(this);
        setSurfaceTextureListener(this);
    }

    public final void a() {
        if (this.d != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public final void b() {
        j jVar = this.d;
        jVar.getClass();
        k kVar = f16286n;
        synchronized (kVar) {
            jVar.f16307c = true;
            kVar.notifyAll();
            while (!jVar.b && !jVar.d) {
                try {
                    f16286n.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final void c() {
        j jVar = this.d;
        jVar.getClass();
        k kVar = f16286n;
        synchronized (kVar) {
            jVar.f16307c = false;
            jVar.f16317o = true;
            jVar.f16318p = false;
            kVar.notifyAll();
            while (!jVar.b && jVar.d && !jVar.f16318p) {
                try {
                    f16286n.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final void d() {
        j jVar = this.d;
        if (jVar == null) {
            Log.w("GLTextureView", "ignore requestRender, mGLThread is null", new Object[0]);
            return;
        }
        jVar.getClass();
        k kVar = f16286n;
        synchronized (kVar) {
            jVar.f16317o = true;
            kVar.notifyAll();
        }
    }

    public final void finalize() throws Throwable {
        try {
            j jVar = this.d;
            if (jVar != null) {
                jVar.d();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f16294k;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f16296m;
    }

    public int getRenderMode() {
        int i10;
        j jVar = this.d;
        jVar.getClass();
        synchronized (f16286n) {
            i10 = jVar.f16316n;
        }
        return i10;
    }

    public GLSurfaceView.Renderer getRenderer() {
        return this.f16289f;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        int i10;
        super.onAttachedToWindow();
        Log.d("GLTextureView", "onAttachedToWindow reattach =" + this.f16290g, new Object[0]);
        if (this.f16290g && this.f16289f != null) {
            j jVar = this.d;
            if (jVar != null) {
                synchronized (f16286n) {
                    i10 = jVar.f16316n;
                }
            } else {
                i10 = 1;
            }
            j jVar2 = new j(this.f16288c, this.f16287a, this.b);
            this.d = jVar2;
            if (i10 != 1) {
                jVar2.e(i10);
            }
            this.d.start();
        }
        this.f16290g = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Log.d("GLTextureView", "onDetachedFromWindow", new Object[0]);
        j jVar = this.d;
        if (jVar != null) {
            jVar.d();
        }
        this.f16290g = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f16287a = i10;
        this.b = i11;
        this.d.b(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        j jVar = this.d;
        jVar.getClass();
        k kVar = f16286n;
        synchronized (kVar) {
            jVar.e = true;
            jVar.f16312j = false;
            kVar.notifyAll();
            while (jVar.f16309g && !jVar.f16312j && !jVar.b) {
                try {
                    f16286n.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        j jVar = this.d;
        jVar.getClass();
        k kVar = f16286n;
        synchronized (kVar) {
            jVar.e = false;
            kVar.notifyAll();
            while (!jVar.f16309g && !jVar.b) {
                try {
                    f16286n.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f16287a = i10;
        this.b = i11;
        this.d.b(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setDebugFlags(int i10) {
        this.f16294k = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setEGLConfigChooser(e eVar) {
        a();
        this.f16291h = eVar;
    }

    public void setEGLContextClientVersion(int i10) {
        a();
        this.f16295l = i10;
    }

    public void setEGLContextFactory(f fVar) {
        a();
        this.f16292i = fVar;
    }

    public void setEGLShareContextGetter(g gVar) {
        this.e = gVar;
    }

    public void setEGLWindowSurfaceFactory(h hVar) {
        a();
        this.f16293j = hVar;
    }

    public void setGLWrapper(l lVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z4) {
        this.f16296m = z4;
    }

    public void setRenderMode(int i10) {
        this.d.e(i10);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        a();
        if (this.f16291h == null) {
            this.f16291h = new n(true);
        }
        if (this.f16292i == null) {
            this.f16292i = new c();
        }
        if (this.f16293j == null) {
            this.f16293j = new d();
        }
        this.f16289f = renderer;
        j jVar = new j(this.f16288c, this.f16287a, this.b);
        this.d = jVar;
        jVar.start();
    }

    public void setEGLConfigChooser(boolean z4) {
        setEGLConfigChooser(new n(z4));
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16288c = new WeakReference<>(this);
        setSurfaceTextureListener(this);
    }
}
