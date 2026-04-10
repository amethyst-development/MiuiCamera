package Ma;

import A.F;
import A.G;
import A.S;
import Be.m;
import F1.C0868g;
import Fe.b;
import Ge.h;
import Ge.i;
import He.e;
import Me.C0939f;
import Me.C0945l;
import Me.C0949p;
import Me.u;
import Na.d;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES30;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.texture.jni.JniGraphicBuffer;
import f6.InterfaceC2342g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ThreadUsage"})
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5205a;
    public final EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ma.a f5206c;
    public C0868g d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Surface f5207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f5212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f5213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f5214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f5215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f5216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h f5217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5218q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5219r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f5220s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5221t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f5222u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5223w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5224x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5225y;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f5226a;

        public a(Looper looper, b bVar) {
            super(looper);
            this.f5226a = new WeakReference<>(bVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            e eVar;
            e eVar2;
            b bVar = this.f5226a.get();
            if (bVar == null) {
                return;
            }
            int i10 = message.what;
            boolean z4 = true;
            if (i10 != 16) {
                if (i10 != 32) {
                    if (i10 == 48 && !bVar.f5214m) {
                        bVar.f5214m = true;
                        bVar.g();
                        Looper.myLooper().quit();
                        return;
                    }
                    return;
                }
                d dVar = (d) message.obj;
                C0075b c0075b = dVar.f5743c;
                long j10 = dVar.d;
                long j11 = dVar.e;
                dVar.a();
                if (bVar.f5225y || bVar.f5214m || !bVar.f5215n || !bVar.j()) {
                    return;
                }
                Trace.beginSection("RenderThread::doDraw");
                if (bVar.f5206c == null || (eVar2 = bVar.f5220s) == null || eVar2.f3527w != m.b) {
                    return;
                }
                bVar.d.c();
                if (j10 >= 0) {
                    C0868g c0868g = bVar.d;
                    EGLExt.eglPresentationTimeANDROID(((Ma.a) c0868g.f2605a).f5203a, (EGLSurface) c0868g.b, j10);
                }
                Fe.b bVar2 = c0075b.f5228B.f2925a;
                Fe.b bVar3 = new Fe.b();
                bVar3.f2919p = bVar2.f2919p;
                synchronized (c0075b.f5245z) {
                    try {
                        if (!bVar.f5225y && bVar.f5210i > 0 && bVar.f5211j > 0 && c0075b.f5227A != null) {
                            Surface surface = bVar.f5207f;
                            if (surface != null && surface.isValid()) {
                                bVar.f5217p.e();
                                InterfaceC2342g.a();
                                if (j11 > 0) {
                                    GLES30.glClientWaitSync(j11, 1, 15000000L);
                                    GLES30.glDeleteSync(j11);
                                }
                                e eVar3 = bVar.f5220s;
                                eVar3.f3526v = bVar.f5217p;
                                eVar3.c(bVar3, c0075b.f5227A);
                                bVar.d.d();
                                bVar.f5217p.d();
                            }
                            return;
                        }
                        Trace.endSection();
                        return;
                    } finally {
                    }
                }
            }
            d dVar2 = (d) message.obj;
            C0075b c0075b2 = dVar2.f5743c;
            long j12 = dVar2.d;
            dVar2.a();
            if (bVar.f5225y || bVar.f5214m || !bVar.f5215n || !bVar.j()) {
                return;
            }
            Trace.beginSection("RenderThread::doDraw");
            if (bVar.f5206c == null || (eVar = bVar.f5220s) == null || eVar.f3527w != m.b) {
                return;
            }
            bVar.d.c();
            if (j12 >= 0) {
                C0868g c0868g2 = bVar.d;
                EGLExt.eglPresentationTimeANDROID(((Ma.a) c0868g2.f2605a).f5203a, (EGLSurface) c0868g2.b, j12);
            }
            bVar.f5217p.e();
            bVar.b(c0075b2);
            InterfaceC2342g.a();
            float[] fArr = (float[]) c0075b2.f7955c.clone();
            if (!c0075b2.f5230k) {
                i.e(1, -1, fArr);
            } else if (c0075b2.f5229j % 180 == 0) {
                i.e(-1, -1, fArr);
            }
            bVar.f5220s.f(bVar.f5210i, bVar.f5211j);
            bVar.f5220s.getClass();
            bVar.f5220s.l(c0075b2.d.b(), fArr, c0075b2.f7956f, c0075b2.f7957g);
            Fe.b bVar4 = c0075b2.f5228B.f2925a;
            Fe.b bVar5 = new Fe.b();
            bVar5.f2907a = bVar4.f2907a;
            bVar5.f2911h = bVar4.f2911h;
            bVar5.f2912i = bVar4.f2912i;
            bVar5.f2919p = bVar4.f2919p;
            bVar5.f2923t = bVar4.f2923t;
            Fe.c cVar = bVar4.f2924u;
            boolean z7 = bVar4.f2913j;
            bVar5.f2924u = cVar;
            cVar.d = z7;
            bVar5.b = bVar4.b;
            bVar5.f2914k = c0075b2.f7956f;
            bVar5.f2915l = c0075b2.f7957g;
            bVar5.f2916m = fArr;
            bVar5.f2920q = false;
            if (!c0075b2.f5243x && bVar4.d) {
                z4 = false;
            }
            bVar5.e = z4;
            int i11 = bVar.f5210i;
            bVar5.f2921r = i11;
            int i12 = bVar.f5211j;
            bVar5.f2922s = i12;
            if (!bVar.f5225y && i11 > 0 && i12 > 0) {
                e eVar4 = bVar.f5220s;
                eVar4.f3526v = bVar.f5217p;
                eVar4.g(bVar5);
                bVar.d.d();
            }
            bVar.f5217p.d();
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: Ma.b$b, reason: collision with other inner class name */
    public static class C0075b extends Q0.e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public Ce.b f5227A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public b.a f5228B;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5229j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f5230k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f5231l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f5232m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Bitmap f5233n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f5234o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f5235p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Size f5236q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Rect f5237r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public ArrayList f5238s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f5239t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f5240u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f5241v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Image f5242w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f5243x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f5244y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f5245z;
    }

    public b(String str, EGLContext eGLContext, Surface surface, int i10, int i11, boolean z4) {
        super(str);
        this.f5205a = new Object();
        this.f5213l = false;
        this.f5214m = false;
        this.f5215n = false;
        Rect rect = new Rect();
        this.f5216o = rect;
        this.f5221t = false;
        this.f5224x = false;
        this.f5225y = false;
        this.f5210i = i10;
        this.f5211j = i11;
        this.f5208g = i10;
        this.f5209h = i11;
        rect.set(0, 0, i10, i11);
        this.b = eGLContext;
        this.f5207f = surface;
        this.e = true;
        this.f5217p = new h();
        this.f5222u = z4;
    }

    public static void a(C0075b c0075b) {
        Image image;
        if (c0075b == null || (image = c0075b.f5242w) == null) {
            return;
        }
        try {
            image.close();
        } catch (Exception unused) {
            Log.w("RenderThread", "closeImage Err", new Object[0]);
        }
    }

    public final void b(C0075b c0075b) {
        if (c0075b.f5231l) {
            int i10 = c0075b.f5229j;
            int i11 = this.f5210i;
            int i12 = this.f5211j;
            float f10 = (i10 == 270 || i10 == 90) ? i12 / i11 : 1.0f;
            if (i10 != 0) {
                h hVar = this.f5217p;
                hVar.h(i11 / 2.0f, i12 / 2.0f);
                hVar.f(f10, f10);
                float f11 = 360 - c0075b.f5229j;
                if (f11 != 0.0f) {
                    Matrix.rotateM(hVar.b, 0, f11, 0.0f, 0.0f, 1.0f);
                }
                hVar.h((-i11) / 2.0f, (-i12) / 2.0f);
            }
        }
    }

    public final void c(C0075b c0075b, long j10) {
        e eVar;
        Bitmap bitmap;
        if (this.f5225y || this.f5214m) {
            a(c0075b);
            return;
        }
        if (!this.f5215n) {
            a(c0075b);
            return;
        }
        if (!j()) {
            a(c0075b);
            return;
        }
        Trace.beginSection("RenderThread::doWMDraw");
        if (this.f5206c == null || (eVar = this.f5220s) == null || eVar.f3527w != m.b) {
            return;
        }
        synchronized (this.f5207f) {
            try {
                if (this.f5221t) {
                    k();
                    this.f5221t = false;
                }
                this.d.c();
                if (j10 >= 0) {
                    C0868g c0868g = this.d;
                    EGLExt.eglPresentationTimeANDROID(((Ma.a) c0868g.f2605a).f5203a, (EGLSurface) c0868g.b, j10);
                }
                if (c0075b.f5228B == null) {
                    a(c0075b);
                    return;
                }
                this.f5217p.e();
                b(c0075b);
                InterfaceC2342g.a();
                Fe.b bVar = c0075b.f5228B.f2925a;
                Fe.b bVar2 = new Fe.b();
                bVar2.f2907a = bVar.f2907a;
                bVar2.f2911h = bVar.f2911h;
                bVar2.f2912i = bVar.f2912i;
                bVar2.f2919p = bVar.f2919p;
                bVar2.f2923t = bVar.f2923t;
                Fe.c cVar = bVar.f2924u;
                bVar2.f2924u = cVar;
                cVar.d = false;
                bVar2.b = bVar.b;
                bVar2.f2916m = (float[]) c0075b.f7955c.clone();
                bVar2.f2914k = c0075b.f7956f;
                bVar2.f2915l = c0075b.f7957g;
                bVar2.f2920q = c0075b.f5239t;
                bVar2.e = true;
                bVar2.f2910g = c0075b.f5232m;
                bVar2.f2909f = c0075b.f5230k;
                bVar2.f2918o = c0075b.f5238s;
                bVar2.f2917n = c0075b.f5240u;
                bVar2.f2921r = this.f5210i;
                bVar2.f2922s = this.f5211j;
                this.f5220s.getClass();
                this.f5220s.f(this.f5210i, this.f5211j);
                this.f5220s.b(c0075b.f5242w.getHardwareBuffer(), bVar2);
                boolean z4 = c0075b.f5239t;
                boolean z7 = z4 && (c0075b.f5234o || this.f5220s.f3513i == null);
                boolean z10 = z4 && c0075b.f5235p;
                if (z7 && (bitmap = c0075b.f5233n) != null) {
                    this.f5220s.j(bitmap, c0075b.f5236q, c0075b.f5237r, c0075b.f5241v, bVar2);
                    c0075b.f5234o = false;
                    c0075b.f5233n = null;
                }
                if (z10) {
                    this.f5220s.h(c0075b.f5238s, c0075b.f5236q);
                    c0075b.f5235p = false;
                }
                if (!this.f5225y && this.f5210i > 0 && this.f5211j > 0) {
                    e eVar2 = this.f5220s;
                    eVar2.f3526v = this.f5217p;
                    eVar2.g(bVar2);
                    long jGlFenceSync = GLES30.glFenceSync(37143, 0);
                    GLES30.glClientWaitSync(jGlFenceSync, 1, 15000000L);
                    GLES30.glDeleteSync(jGlFenceSync);
                    this.d.d();
                }
                JniGraphicBuffer.releaseEglImageKHR(this.f5220s.f3520p);
                a(c0075b);
                this.f5217p.d();
                Trace.endSection();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(C0075b c0075b, long j10, long j11) {
        d dVar;
        Trace.beginSection("RenderThread::syncDraw");
        c0075b.b.set(this.f5216o);
        Message messageObtainMessage = c0075b.f5244y ? this.f5212k.obtainMessage(32) : this.f5212k.obtainMessage(16);
        synchronized (d.f5741h) {
            try {
                int i10 = d.f5740g;
                if (i10 > 0) {
                    dVar = d.f5739f;
                    d.f5739f = dVar.f5742a;
                    dVar.f5742a = null;
                    dVar.b = false;
                    d.f5740g = i10 - 1;
                } else {
                    Log.d("SomeArgs", "obtain new obj", new Object[0]);
                    dVar = new d();
                }
            } finally {
            }
        }
        dVar.f5743c = c0075b;
        dVar.d = j10;
        dVar.e = j11;
        messageObtainMessage.obj = dVar;
        messageObtainMessage.sendToTarget();
        Trace.endSection();
    }

    public final void e() {
        int i10 = this.e ? 3 : 2;
        boolean z4 = this.f5222u;
        EGLContext eGLContext = this.b;
        if (!z4 || this.f5223w) {
            this.f5206c = new Ma.a(eGLContext, i10);
        } else {
            this.f5206c = new c(eGLContext, i10);
        }
        C0868g c0868g = new C0868g(this.f5206c);
        this.d = c0868g;
        c0868g.a(this.f5207f);
        this.d.c();
        this.f5220s = new e(Global.getContext(), this.f5212k, this.f5222u, this.f5223w, this.f5224x);
    }

    public final void f() {
        Log.d("RenderThread", "quit", new Object[0]);
        this.f5225y = true;
        this.f5212k.obtainMessage(48).sendToTarget();
    }

    public final void g() {
        Log.d("RenderThread", "release: E", new Object[0]);
        e eVar = this.f5220s;
        if (eVar != null) {
            LogRE.d("LivePhotoRenderEngine", "release start");
            LogRE.d("LivePhotoRenderEngine", "release start on PicGL Thread");
            eVar.f3527w = m.f1180a;
            ArrayList arrayList = eVar.b;
            if (arrayList != null) {
                arrayList.forEach(new F(20));
                arrayList.clear();
            }
            C0939f c0939f = eVar.d;
            if (c0939f != null) {
                c0939f.d();
                eVar.d = null;
            }
            C0949p c0949p = eVar.f3510f;
            if (c0949p != null) {
                c0949p.d();
                eVar.f3510f = null;
            }
            C0945l c0945l = eVar.e;
            if (c0945l != null) {
                c0945l.d();
                eVar.e = null;
            }
            ArrayList arrayList2 = eVar.f3509c;
            if (arrayList2 != null) {
                arrayList2.forEach(new G(22));
                arrayList2.clear();
            }
            u uVar = eVar.f3508a;
            if (uVar != null) {
                uVar.a();
            }
            Ke.a aVar = eVar.f3525u;
            if (aVar != null) {
                aVar.d();
                eVar.f3525u = null;
            }
            Ce.a aVar2 = eVar.f3512h;
            if (aVar2 != null) {
                aVar2.e();
            }
            Ce.a aVar3 = eVar.f3513i;
            if (aVar3 != null) {
                aVar3.e();
                eVar.f3513i = null;
            }
            Ce.a aVar4 = eVar.f3514j;
            if (aVar4 != null) {
                aVar4.e();
                eVar.f3514j = null;
            }
            int[] iArr = eVar.f3518n;
            if (iArr != null) {
                MIGL.glDeleteTextures(iArr, "LivePhotoRenderEngine");
                iArr[0] = 0;
            }
            int[] iArr2 = eVar.f3517m;
            if (iArr2 != null) {
                MIGL.glDeleteTextures(iArr2, "LivePhotoRenderEngine");
                iArr2[0] = 0;
            }
            int[] iArr3 = eVar.f3515k;
            if (iArr3 != null) {
                MIGL.glDeleteTextures(iArr3, "LivePhotoRenderEngine");
                Arrays.fill(eVar.f3515k, 0);
            }
            int[] iArr4 = eVar.f3516l;
            if (iArr4 != null) {
                MIGL.glDeleteTextures(iArr4, "LivePhotoRenderEngine");
                Arrays.fill(eVar.f3516l, 0);
            }
            LogRE.d("LivePhotoRenderEngine", "release end");
            this.f5220s = null;
        }
        C0868g c0868g = this.d;
        if (c0868g != null) {
            MIGL.eglMakeNoCurrent(((Ma.a) c0868g.f2605a).f5203a);
            C0868g c0868g2 = this.d;
            EGL14.eglDestroySurface(((Ma.a) c0868g2.f2605a).f5203a, (EGLSurface) c0868g2.b);
            c0868g2.b = EGL14.EGL_NO_SURFACE;
            this.d = null;
        }
        Ma.a aVar5 = this.f5206c;
        if (aVar5 != null) {
            aVar5.c();
            this.f5206c = null;
        }
        Log.d("RenderThread", "release: X", new Object[0]);
    }

    public final void h(float f10) {
        Log.d("RenderThread", S.e(f10, "setFpsReduction: "), new Object[0]);
        synchronized (this.f5205a) {
            try {
                long j10 = this.f5218q;
                if (f10 <= 0.0f) {
                    this.f5218q = Long.MAX_VALUE;
                } else {
                    this.f5218q = (long) (TimeUnit.SECONDS.toNanos(1L) / f10);
                }
                if (this.f5218q != j10) {
                    this.f5219r = System.nanoTime();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(int i10, int i11) {
        int i12;
        if (i10 == this.f5208g && i11 == this.f5209h) {
            return;
        }
        this.f5208g = i10;
        this.f5209h = i11;
        float f10 = i10 / i11;
        int i13 = this.f5210i;
        float f11 = i13;
        int i14 = this.f5211j;
        float f12 = i14;
        int i15 = 0;
        if (Math.abs((f10 / (f11 / f12)) - 1.0f) <= 0.01f) {
            i12 = 0;
        } else if (this.f5208g <= this.f5209h) {
            int i16 = (int) (f11 / f10);
            i12 = -((int) ((i16 - i14) / 2.0f));
            i14 = i16;
        } else {
            i12 = 0;
            i15 = -((int) ((r8 - i13) / 2.0f));
            i13 = (int) (f12 * f10);
        }
        this.f5216o.set(i15, i12, i13 + i15, i14 + i12);
    }

    public final boolean j() {
        boolean z4;
        synchronized (this.f5205a) {
            try {
                long j10 = this.f5218q;
                z4 = false;
                if (j10 == Long.MAX_VALUE) {
                    Log.d("RenderThread", "Dropping frame - rendering is paused.", new Object[0]);
                } else if (j10 <= 0) {
                    z4 = true;
                } else {
                    long jNanoTime = System.nanoTime();
                    long j11 = this.f5219r;
                    if (jNanoTime < j11) {
                        Log.d("RenderThread", "Dropping frame - fps reduction is active.", new Object[0]);
                    } else {
                        long j12 = j11 + this.f5218q;
                        this.f5219r = j12;
                        this.f5219r = Math.max(j12, jNanoTime);
                        z4 = true;
                    }
                }
            } finally {
            }
        }
        return z4;
    }

    public final void k() {
        Log.d("RenderThread", "updateEglWKSurface E ", new Object[0]);
        C0868g c0868g = this.d;
        if (c0868g != null) {
            MIGL.eglMakeNoCurrent(((Ma.a) c0868g.f2605a).f5203a);
            C0868g c0868g2 = this.d;
            EGL14.eglDestroySurface(((Ma.a) c0868g2.f2605a).f5203a, (EGLSurface) c0868g2.b);
            c0868g2.b = EGL14.EGL_NO_SURFACE;
        }
        C0868g c0868g3 = new C0868g(this.f5206c);
        this.d = c0868g3;
        c0868g3.a(this.f5207f);
        this.d.c();
        Log.d("RenderThread", "updateEglWKSurface X", new Object[0]);
    }

    public final void l() {
        synchronized (this.f5205a) {
            while (!this.f5213l) {
                try {
                    this.f5205a.wait();
                } catch (InterruptedException e) {
                    Log.e("RenderThread", "waitUntilReady() interrupted: " + e, new Object[0]);
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Looper.prepare();
        Process.setThreadPriority(-19);
        this.f5212k = new a(Looper.myLooper(), this);
        Log.d("RenderThread", "prepare render thread: E " + this.f5208g + ", " + this.f5209h, new Object[0]);
        try {
            this.f5215n = false;
            e();
            this.f5215n = true;
        } catch (Exception e) {
            Log.d("RenderThread", "FATAL: failed to prepare render thread " + getName(), e);
            g();
        }
        synchronized (this.f5205a) {
            this.f5213l = true;
            this.f5205a.notifyAll();
        }
        Looper.loop();
        synchronized (this.f5205a) {
            this.f5213l = false;
            this.f5212k = null;
        }
        Log.d("RenderThread", "prepare render thread: X", new Object[0]);
    }
}
