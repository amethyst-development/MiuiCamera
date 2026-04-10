package u3;

import android.annotation.SuppressLint;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.android.camera.effect.renders.o;
import com.android.camera.effect.renders.v;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.InterfaceC2342g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import u3.C3406b;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Runnable {
    public EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28728c;
    public Surface d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f28733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3406b f28735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3406b.C0406b f28736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public P0.h f28737n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28727a = new Object();
    public final ArrayList<Q0.b> e = new ArrayList<>();

    public h(int i10, int i11) {
        this.f28729f = i10;
        this.f28730g = i11;
    }

    @SuppressLint({"ThreadUsage"})
    public static final h a(int i10, int i11, String str) {
        Locale locale = Locale.ENGLISH;
        Log.v("RenderHandler", "init: previewSize=" + i10 + "x" + i11);
        h hVar = new h(i10, i11);
        synchronized (hVar.f28727a) {
            try {
                hVar.f28731h = false;
                if (TextUtils.isEmpty(str)) {
                    str = "RenderHandler";
                }
                new Thread(hVar, str).start();
                while (!hVar.f28731h) {
                    try {
                        hVar.f28727a.wait();
                    } catch (InterruptedException e) {
                        Log.e("RenderHandler", e.getMessage(), e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }

    public final void b(ArrayList arrayList) {
        synchronized (this.f28727a) {
            try {
                if (this.f28733j) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.e.add((Q0.b) it.next());
                }
                this.f28734k++;
                this.f28727a.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean c() {
        Log.v("RenderHandler", "internalPrepare");
        d();
        try {
            C3406b c3406b = new C3406b(this.b, this.f28728c);
            this.f28735l = c3406b;
            Surface surface = this.d;
            Log.v("EGLBase", "createFromSurface");
            C3406b.C0406b c0406b = new C3406b.C0406b(c3406b, surface);
            c0406b.a();
            this.f28736m = c0406b;
            c0406b.a();
            P0.h hVar = new P0.h();
            hVar.f21995a = new o(hVar);
            hVar.b = new v(hVar);
            hVar.e();
            this.f28737n = hVar;
            hVar.g(this.f28729f, this.f28730g);
            this.d = null;
            this.f28727a.notifyAll();
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public final void d() {
        Log.v("RenderHandler", "internalRelease");
        this.e.clear();
        C3406b.C0406b c0406b = this.f28736m;
        if (c0406b != null) {
            Log.v("EGLBase", "EglSurface:release");
            EGLSurface eGLSurface = c0406b.b;
            C3406b c3406b = c0406b.f28682a;
            c3406b.getClass();
            Log.v("EGLBase", "destroySurface>>>");
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(c3406b.f28681c, eGLSurface);
            }
            Log.v("EGLBase", "destroySurface<<<");
            c0406b.b = EGL14.EGL_NO_SURFACE;
            this.f28736m = null;
        }
        P0.h hVar = this.f28737n;
        if (hVar != null) {
            hVar.f21995a.deleteBuffer();
            hVar.b.deleteBuffer();
            hVar.f21995a.destroy();
            hVar.b.destroy();
            this.f28737n.f();
            this.f28737n = null;
        }
        C3406b c3406b2 = this.f28735l;
        if (c3406b2 != null) {
            Log.v("EGLBase", "release");
            if (c3406b2.f28681c != EGL14.EGL_NO_DISPLAY) {
                Log.v("EGLBase", "makeDefault");
                MIGL.eglMakeNoCurrent(c3406b2.f28681c);
                Log.v("EGLBase", "destroyContext");
                if (!EGL14.eglDestroyContext(c3406b2.f28681c, c3406b2.b)) {
                    Log.e("EGLBase", "destroyContext: display=" + c3406b2.f28681c + " context=" + c3406b2.b, new Object[0]);
                    StringBuilder sb2 = new StringBuilder("destroyContext: err=");
                    sb2.append(EGL14.eglGetError());
                    Log.e("EGLBase", sb2.toString(), new Object[0]);
                }
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                c3406b2.b = eGLContext;
                EGLContext eGLContext2 = c3406b2.d;
                if (eGLContext2 != eGLContext) {
                    if (!EGL14.eglDestroyContext(c3406b2.f28681c, eGLContext2)) {
                        Log.e("EGLBase", "destroyDefaultContext: display=" + c3406b2.f28681c + " context=" + c3406b2.d, new Object[0]);
                        StringBuilder sb3 = new StringBuilder("destroyDefaultContext: err=");
                        sb3.append(EGL14.eglGetError());
                        Log.e("EGLBase", sb3.toString(), new Object[0]);
                    }
                    c3406b2.d = EGL14.EGL_NO_CONTEXT;
                }
                EGL14.eglTerminate(c3406b2.f28681c);
                EGL14.eglReleaseThread();
            }
            c3406b2.f28681c = EGL14.EGL_NO_DISPLAY;
            c3406b2.b = EGL14.EGL_NO_CONTEXT;
            this.f28735l = null;
        }
    }

    public final void e() {
        Log.v("RenderHandler", "release");
        synchronized (this.f28727a) {
            try {
                if (this.f28733j) {
                    return;
                }
                this.f28733j = true;
                this.f28727a.notifyAll();
                try {
                    this.f28727a.wait();
                } catch (InterruptedException e) {
                    Log.e("RenderHandler", e.getMessage(), new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(EGLContext eGLContext, Surface surface) {
        Log.v("RenderHandler", "setEglContext");
        if (surface == null && !(surface instanceof SurfaceHolder)) {
            throw new RuntimeException("unsupported window type:" + surface);
        }
        synchronized (this.f28727a) {
            try {
                if (this.f28733j) {
                    return;
                }
                this.b = eGLContext;
                this.d = surface;
                this.f28728c = true;
                this.f28732i = true;
                this.f28727a.notifyAll();
                try {
                    this.f28727a.wait();
                } catch (InterruptedException e) {
                    Log.e("RenderHandler", e.getMessage(), e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        synchronized (this.f28727a) {
            while (!this.e.isEmpty()) {
                this.f28727a.notifyAll();
                try {
                    this.f28727a.wait();
                } catch (InterruptedException e) {
                    Log.w("RenderHandler", e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:8:0x001f, B:10:0x0023, B:14:0x0029, B:16:0x002d, B:18:0x0035, B:20:0x0038, B:25:0x0041, B:27:0x0047, B:29:0x004b, B:31:0x0053, B:32:0x0061, B:34:0x0067, B:35:0x0073, B:37:0x0086, B:40:0x00aa, B:38:0x00a0, B:39:0x00a5, B:42:0x00ad), top: B:59:0x001f, inners: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Log.d("RenderHandler", "renderHandlerThread>>>", new Object[0]);
        synchronized (this.f28727a) {
            this.f28732i = false;
            this.f28733j = false;
            this.f28734k = 0;
            this.f28731h = true;
            this.f28727a.notifyAll();
        }
        while (true) {
            synchronized (this.f28727a) {
                try {
                    if (!this.f28733j) {
                        if (this.f28732i) {
                            this.f28732i = false;
                            if (c()) {
                                int i10 = this.f28734k;
                                boolean z4 = i10 > 0;
                                if (z4) {
                                    this.f28734k = i10 - 1;
                                }
                                if (!z4) {
                                    this.f28727a.notifyAll();
                                    try {
                                        this.f28727a.wait();
                                    } catch (InterruptedException unused) {
                                    }
                                } else if (this.f28735l != null && !this.e.isEmpty()) {
                                    this.f28736m.a();
                                    InterfaceC2342g.a();
                                    Iterator<Q0.b> it = this.e.iterator();
                                    while (it.hasNext()) {
                                        this.f28737n.b(it.next());
                                    }
                                    this.e.clear();
                                    C3406b.C0406b c0406b = this.f28736m;
                                    if (!EGL14.eglSwapBuffers(c0406b.f28682a.f28681c, c0406b.b)) {
                                        Log.w("EGLBase", "swap: err=" + EGL14.eglGetError(), new Object[0]);
                                    }
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }
        synchronized (this.f28727a) {
            this.f28733j = true;
            d();
            this.f28727a.notifyAll();
        }
        Log.d("RenderHandler", "renderHandlerThread<<<", new Object[0]);
    }
}
