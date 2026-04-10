package o5;

import A.A1;
import A.B2;
import A.C0597n0;
import A.C0644w3;
import A.J2;
import A.M2;
import A.P;
import A.RunnableC0568h1;
import A.RunnableC0640w;
import A.S2;
import A3.C0737w0;
import A3.q2;
import Be.k;
import Be.n;
import C3.r;
import Me.A;
import Me.C0934a;
import Me.C0951s;
import Me.t;
import Xb.C1115e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.EGL14;
import android.opengl.Matrix;
import android.os.Handler;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import androidx.core.view.ViewCompat;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera.ui.d0;
import com.android.camera.ui.e0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.renderengine.log.LogRE;
import f6.C2341f;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import l4.w;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: renamed from: o5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
public final class C3090f implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27120a;
    public final WeakReference<d0> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27121c;
    public int d;
    public InterfaceC3087c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Surface f27123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3091g f27124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public J2 f27126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BaseModule f27127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3093i f27128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3085a f27129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public O5.d f27131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k f27132p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Ge.k f27135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3086b f27136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Ge.a f27137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Ge.a f27138v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Size f27125i = new Size(-1, -1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f27133q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Size f27134r = new Size(0, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f27139w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Q0.g f27140x = new Q0.g(0, new Rect(), false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Q0.e f27141y = new Q0.e(null, null, new Rect());

    public C3090f(ActivityBase activityBase) {
        Context context = Global.getContext();
        this.f27120a = context;
        this.b = new WeakReference<>(activityBase);
        this.f27121c = activityBase.f11995o;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        k kVar = new k(context, C2797b.f22973Q);
        this.f27132p = kVar;
        kVar.f1141T = true;
        Log.d("RenderEngineV2", "Created", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(Rect rect) {
        Rect rect2;
        int i10 = 1;
        int i11 = 0;
        if (this.f27132p != null) {
            if (C3294f.z() && C3299k.g()) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.O0()) {
                    rect2 = C3294f.B(((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(i10)).map(new C0737w0(5)).orElse(0)).intValue(), rect, C3294f.j());
                }
                if (!rect2.equals(rect)) {
                }
                boolean z7 = C3593b.f29847h;
                boolean zO0 = true ^ C3593b.C0436b.f29857a.o0();
                k kVar = this.f27132p;
                kVar.getClass();
                LogRE.d("PreviewRenderEngine", "setFixedSurfaceView:" + zO0);
                kVar.k(new Be.g(kVar, zO0, i11));
                k kVar2 = this.f27132p;
                kVar2.getClass();
                LogRE.d("PreviewRenderEngine", "setPreviewDisplayArea:" + rect2.toString());
                kVar2.k(new Be.f(i11, kVar2, rect2));
            } else {
                rect2 = (C3294f.f28108n && C3299k.g()) ? new Rect(rect.top, rect.left, rect.bottom, rect.right) : rect;
                if (!rect2.equals(rect)) {
                    Log.d("RenderEngineV2", "setCameraPreviewRect origin " + rect + "->" + rect2, new Object[0]);
                }
                boolean z72 = C3593b.f29847h;
                boolean zO02 = true ^ C3593b.C0436b.f29857a.o0();
                k kVar3 = this.f27132p;
                kVar3.getClass();
                LogRE.d("PreviewRenderEngine", "setFixedSurfaceView:" + zO02);
                kVar3.k(new Be.g(kVar3, zO02, i11));
                k kVar22 = this.f27132p;
                kVar22.getClass();
                LogRE.d("PreviewRenderEngine", "setPreviewDisplayArea:" + rect2.toString());
                kVar22.k(new Be.f(i11, kVar22, rect2));
            }
        }
        J2 j22 = this.f27126j;
        if (j22 != null) {
            j22.e = rect;
            Log.d("STScreenNail", B2.f(rect, "setDisplayArea "), new Object[0]);
            j22.f64f = rect.left;
            j22.f65g = rect.top;
            j22.f66h = rect.width();
            j22.f67i = rect.height();
            j22.d();
            J2 j23 = this.f27126j;
            int iWidth = rect.width();
            int iHeight = rect.height();
            synchronized (j23.f82x) {
                Locale locale = Locale.ENGLISH;
                Log.d("CameraScreenNail", "setPreviewFrameLayoutSize: " + iWidth + "x" + iHeight, new Object[0]);
                j23.f69k = iWidth;
                j23.f70l = iHeight;
                j23.h();
            }
        }
    }

    @Override // com.android.camera.ui.e0
    public final J2 B() {
        return this.f27126j;
    }

    public final void C(Ge.a aVar) {
        Log.d("RenderEngineV2", "V2: setDisplayColorSpace: " + aVar, new Object[0]);
        C0951s c0951s = this.f27132p.f1129G;
        ReentrantLock reentrantLock = c0951s.f5549p;
        reentrantLock.lock();
        try {
            if (c0951s.e != aVar) {
                LogRE.d("PreviewRenderer", "setDisplayColorSpace: " + aVar);
                c0951s.e = aVar;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void D(S2 s22) {
        J2 j22 = this.f27126j;
        if (j22 != null) {
            j22.f83y = s22;
            if (j22.f83y == null) {
                j22.f56A = null;
                j22.f84z = false;
            }
        }
        k kVar = this.f27132p;
        C3085a c3085a = s22 != null ? this.f27129m : null;
        kVar.f1157s = c3085a;
        LogRE.d("PreviewRenderEngine", "setExternalRenderer: " + c3085a);
    }

    public final void E(K k10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f27125i.getHeight(), this.f27125i.getWidth(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
        if (k10 != null) {
            k10.Gd(bitmapCreateBitmap);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: o5.j */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F(InterfaceC3094j interfaceC3094j) {
        t(new r(this, interfaceC3094j));
        this.f27127k = (BaseModule) interfaceC3094j;
    }

    @Override // com.android.camera.ui.e0
    public final void G(boolean z4) {
        StringBuilder sbH = P.h("setDrawBlackFrame to ", "  from : ", z4);
        sbH.append(DumpTrace.getCallers(5));
        LogRE.d("RenderEngineV2", sbH.toString());
        this.f27132p.f1137P = z4;
    }

    @Override // com.android.camera.ui.e0
    public final Rect a() {
        return this.f27132p.f1129G.f5546m;
    }

    @Override // com.android.camera.ui.e0
    public final t b(De.d dVar) {
        k kVar = this.f27132p;
        t tVarB = kVar.f1123A.b(dVar);
        if (tVarB != null) {
            kVar.k(new RunnableC0640w(1, kVar, tVarB));
        } else {
            LogRE.w("PreviewRenderEngine", "addLocalRenderer fail, unknown renderer:" + dVar);
        }
        return tVarB;
    }

    @Override // com.android.camera.ui.e0
    public final float[] c() {
        float[] fArr = (float[]) this.f27132p.f1155q.d.clone();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.T()) {
            int iK = C3294f.k(q().getDisplayRotation());
            if (C3299k.g() && C3294f.z()) {
                Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
                Matrix.rotateM(fArr, 0, iK, 0.0f, 0.0f, 1.0f);
                Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
            }
        }
        return fArr;
    }

    @Override // com.android.camera.ui.e0
    public final void d(De.d dVar, Object... objArr) {
        int iOrdinal = dVar.ordinal();
        k kVar = this.f27132p;
        if (iOrdinal == 4) {
            Fe.c cVar = new Fe.c(dVar);
            cVar.f2926c = (String) objArr[0];
            cVar.d = ((Boolean) objArr[1]).booleanValue();
            cVar.e = ((Integer) objArr[2]).intValue();
            cVar.f2927f = ((Integer) objArr[3]).intValue();
            cVar.f2928g = ((Boolean) objArr[4]).booleanValue();
            cVar.f2929h = ((Boolean) objArr[5]).booleanValue();
            cVar.f2930i = ((Boolean) objArr[6]).booleanValue();
            cVar.f2931j = (float[]) objArr[7];
            cVar.f2932k = ((Boolean) objArr[8]).booleanValue();
            cVar.f2937p = ((Integer) objArr[9]).intValue();
            kVar.n(cVar);
        }
        if (iOrdinal == 14) {
            Fe.c cVar2 = new Fe.c(dVar);
            cVar2.f2926c = (String) objArr[0];
            cVar2.d = ((Boolean) objArr[1]).booleanValue();
            cVar2.e = ((Integer) objArr[2]).intValue();
            cVar2.f2927f = ((Integer) objArr[3]).intValue();
            cVar2.f2931j = (float[]) objArr[4];
            kVar.n(cVar2);
            return;
        }
        if (iOrdinal == 26) {
            Fe.a aVar = new Fe.a(1, false);
            aVar.e = null;
            aVar.b = dVar;
            aVar.f2906c = 0;
            aVar.d = 1.0f;
            aVar.f2906c = ((Integer) objArr[0]).intValue();
            aVar.d = ((Float) objArr[1]).floatValue();
            aVar.e = (Bitmap) objArr[2];
            kVar.n(aVar);
            return;
        }
        if (iOrdinal == 35) {
            Fe.g gVar = new Fe.g(1, false);
            gVar.b = dVar;
            gVar.f2940c = null;
            gVar.d = false;
            gVar.f2941f = 0;
            gVar.e = 0;
            gVar.f2940c = (String) objArr[0];
            gVar.d = ((Boolean) objArr[1]).booleanValue();
            gVar.e = ((Integer) objArr[2]).intValue();
            gVar.f2941f = ((Integer) objArr[3]).intValue();
            kVar.n(gVar);
            return;
        }
        if (iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8) {
            Fe.f fVar = new Fe.f(1, false);
            fVar.b = dVar;
            fVar.f2939c = false;
            fVar.f2939c = ((Boolean) objArr[0]).booleanValue();
            kVar.n(fVar);
            return;
        }
        switch (iOrdinal) {
            case 10:
            case 11:
                P0.c cVar3 = (P0.c) objArr[0];
                Fe.h hVar = new Fe.h(1, false);
                RectF rectF = new RectF();
                hVar.f2942c = rectF;
                PointF pointF = new PointF();
                hVar.d = pointF;
                PointF pointF2 = new PointF();
                hVar.e = pointF2;
                hVar.b = dVar;
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                pointF.set(0.0f, 0.0f);
                pointF2.set(0.0f, 0.0f);
                hVar.f2944g = 0.0f;
                hVar.f2945h = 0.0f;
                rectF.set(cVar3.f6462a);
                pointF.set(cVar3.b);
                pointF2.set(cVar3.f6463c);
                hVar.f2944g = cVar3.e;
                hVar.f2943f = cVar3.d;
                hVar.f2945h = ((Float) objArr[1]).floatValue();
                kVar.n(hVar);
                break;
            case 12:
                Fe.d dVar2 = new Fe.d(1, false);
                dVar2.b = dVar;
                dVar2.f2938c = null;
                dVar2.f2938c = (String) objArr[0];
                kVar.n(dVar2);
                break;
            default:
                switch (iOrdinal) {
                    case 21:
                    case 22:
                        Fe.c cVar4 = new Fe.c(dVar);
                        cVar4.f2926c = (String) objArr[0];
                        cVar4.e = ((Integer) objArr[1]).intValue();
                        cVar4.f2927f = ((Integer) objArr[2]).intValue();
                        cVar4.f2931j = (float[]) objArr[3];
                        kVar.n(cVar4);
                        break;
                    case 23:
                        Fe.c cVar5 = new Fe.c(dVar);
                        cVar5.f2926c = (String) objArr[0];
                        cVar5.e = ((Integer) objArr[1]).intValue();
                        cVar5.f2927f = ((Integer) objArr[2]).intValue();
                        cVar5.d = ((Boolean) objArr[3]).booleanValue();
                        cVar5.f2928g = ((Boolean) objArr[4]).booleanValue();
                        cVar5.f2931j = (float[]) objArr[5];
                        cVar5.f2932k = ((Boolean) objArr[6]).booleanValue();
                        kVar.n(cVar5);
                        break;
                    default:
                        Log.w("RenderEngineV2", "setRendererAttribute fail, unsupported type", new Object[0]);
                        break;
                }
                break;
        }
    }

    @Override // com.android.camera.ui.e0
    public final boolean e() {
        return this.f27132p.f1133K;
    }

    @Override // com.android.camera.ui.e0
    public final void f() {
        Log.d("RenderEngineV2", "releaseCameraScreenNail", new Object[0]);
        k kVar = this.f27132p;
        kVar.getClass();
        LogRE.d("PreviewRenderEngine", "onCameraClosed start");
        Oe.a aVar = kVar.f1155q;
        aVar.getClass();
        LogRE.d("SurfaceTextureWrapper", "resetTimestamp");
        aVar.f6268i = System.currentTimeMillis();
        A a10 = kVar.f1128F;
        synchronized (a10.f5261f) {
            a10.d.clear();
            LogRE.d("ScreenshotRenderer", "clearScreenshotRequestList");
        }
        LogRE.d("PreviewRenderEngine", "onCameraClosed end");
        d0 d0VarQ = q();
        if (d0VarQ != null) {
            d0VarQ.v4();
        }
        this.f27136t = null;
        this.f27124h = null;
    }

    @Override // com.android.camera.ui.e0
    public final void g(De.d dVar) {
        k kVar = this.f27132p;
        t tVarB = kVar.f1123A.b(dVar);
        if (tVarB != null) {
            kVar.k(new Be.j(0, kVar, tVarB, dVar));
            return;
        }
        LogRE.w("PreviewRenderEngine", "removeLocalRenderer fail, unknown renderer:" + dVar);
    }

    @Override // com.android.camera.ui.e0
    public final Oe.a getSurfaceTexture() {
        return this.f27132p.f1155q;
    }

    @Override // com.android.camera.ui.e0
    public final C2341f h() {
        Oe.b bVar = this.f27132p.f1155q.f6267h;
        C2341f c2341f = new C2341f(0);
        c2341f.f22022g = bVar;
        int width = this.f27125i.getWidth();
        int height = this.f27125i.getHeight();
        c2341f.f22005c = width;
        c2341f.d = height;
        return c2341f;
    }

    @Override // com.android.camera.ui.e0
    public final void i(De.d dVar, boolean z4) {
        k kVar = this.f27132p;
        t tVarB = kVar.f1123A.b(dVar);
        if (tVarB != null) {
            kVar.k(new Be.c(tVarB, z4, 0));
            LogRE.d("PreviewRenderEngine", "Set renderer " + tVarB + " enabled: " + z4);
        }
    }

    @Override // com.android.camera.ui.e0
    public final O5.d j() {
        return this.f27131o;
    }

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    public final void k(De.d dVar, Fe.k kVar) {
        k kVar2 = this.f27132p;
        if (kVar2.f1129G != null) {
            kVar2.k(new q2(1, dVar, kVar2, kVar));
        }
    }

    public final void l(n nVar) {
        J2 j22 = this.f27126j;
        if (j22 != null) {
            j22.c(nVar);
        }
        synchronized (this.f27133q) {
            this.f27139w.add(nVar);
        }
    }

    public final void m(float f10, float f11) {
        if (x()) {
            return;
        }
        k kVar = this.f27132p;
        kVar.f1155q.e.set(f10, f11);
        kVar.f1155q.f6265f.set(0.0f, 0.0f);
    }

    public final Bitmap n() {
        C0934a c0934a;
        Log.d("RenderEngineV2", "getAnimationResult: " + De.a.f1931f, new Object[0]);
        C0951s c0951s = this.f27132p.f1129G;
        if (c0951s == null || (c0934a = c0951s.f5552s) == null) {
            return null;
        }
        return c0934a.f5393m;
    }

    public final String o() {
        Ge.c cVar;
        k kVar = this.f27132p;
        return (kVar == null || (cVar = kVar.f1144f) == null) ? "" : EGL14.eglQueryString(cVar.f3130a, 12372);
    }

    public final Surface p() {
        d0 d0VarQ = q();
        return (d0VarQ == null || !d0VarQ.isPurePreview()) ? this.f27132p.f1155q.a() : this.f27123g;
    }

    public final d0 q() {
        return this.b.get();
    }

    public final long r() {
        return this.f27132p.f1155q.f6268i;
    }

    @Override // com.android.camera.ui.e0
    public final void requestRender() {
        k kVar = this.f27132p;
        C3085a c3085a = kVar.f1157s;
        if (c3085a == null || !c3085a.c()) {
            return;
        }
        kVar.k(new RunnableC0568h1(1, kVar, c3085a));
    }

    public final void s() {
        Log.d("RenderEngineV2", "onResume start", new Object[0]);
        J2 j22 = this.f27126j;
        S2 s22 = j22 != null ? j22.f83y : null;
        if (s22 != null) {
            s22.onSurfaceViewResume();
        }
        Log.d("RenderEngineV2", "onResume end", new Object[0]);
    }

    public final void t(Runnable runnable) {
        this.f27132p.k(runnable);
    }

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    public final void u(De.d dVar) {
        C0951s c0951s = this.f27132p.f1129G;
        if (c0951s != null) {
            t tVarB = c0951s.f5556c.f1123A.b(dVar);
            if (tVarB != null) {
                c0951s.f5556c.k(new A1(3, c0951s, tVarB));
                return;
            }
            LogRE.w("PreviewRenderer", "removeExtraRenderer fail, unknown renderer:" + dVar);
        }
    }

    public final void v(n nVar) {
        J2 j22 = this.f27126j;
        if (j22 != null) {
            synchronized (j22.f82x) {
                try {
                    if (j22.f59D.contains(nVar)) {
                        j22.f59D.remove(nVar);
                    } else {
                        Log.w("CameraScreenNail", "param is null or not exists, returning.", new Object[0]);
                    }
                } finally {
                }
            }
        }
        synchronized (this.f27133q) {
            this.f27139w.remove(nVar);
        }
    }

    public final void w(De.c cVar, Object... objArr) {
        De.c cVar2 = De.c.e;
        k kVar = this.f27132p;
        if (cVar != cVar2 && cVar != De.c.f1940f) {
            this.f27122f = ((Boolean) objArr[0]).booleanValue();
            kVar.m(cVar, cVar == De.c.b, De.b.f1936a);
            return;
        }
        d0 d0VarQ = q();
        if (d0VarQ == null || !d0VarQ.isPurePreview()) {
            kVar.m(cVar, ((Boolean) objArr[0]).booleanValue(), (De.b) objArr[1]);
            return;
        }
        final boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        final De.b bVar = (De.b) objArr[1];
        Handler handler = kVar.e;
        final int height = this.f27125i.getHeight();
        final int width = this.f27125i.getWidth();
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(height, width, Bitmap.Config.ARGB_8888);
        PixelCopy.request(p(), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: o5.e
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                C3090f c3090f = this.f27117a;
                c3090f.getClass();
                if (i10 != 0) {
                    Log.e("RenderEngineV2", C0644w3.i("copyPreviewBuffer: failed. error=", i10), new Object[0]);
                    return;
                }
                Log.d("RenderEngineV2", "copyPreviewBuffer: succeed.", new Object[0]);
                InterfaceC3087c interfaceC3087c = c3090f.e;
                if (interfaceC3087c != null) {
                    De.b bVar2 = De.b.b;
                    De.b bVar3 = bVar;
                    Bitmap bitmapN = C1115e.n(bitmapCreateBitmap, 0, 0.0f, bVar2 == bVar3, De.b.f1937c == bVar3, false, 51);
                    if (zBooleanValue && bitmapN != null) {
                        int width2 = bitmapN.getWidth();
                        int height2 = bitmapN.getHeight();
                        if (width2 < height2) {
                            int i11 = (int) ((width2 - (height2 / 2.39f)) / 2.0f);
                            int[] iArr = new int[height2 * i11];
                            Arrays.fill(iArr, ViewCompat.MEASURED_STATE_MASK);
                            bitmapN.setPixels(iArr, 0, i11, 0, 0, i11, height2);
                            bitmapN.setPixels(iArr, 0, i11, width2 - i11, 0, i11, height2);
                        } else {
                            int i12 = (int) ((height2 - (width2 / 2.39f)) / 2.0f);
                            int[] iArr2 = new int[width2 * i12];
                            Arrays.fill(iArr2, ViewCompat.MEASURED_STATE_MASK);
                            bitmapN.setPixels(iArr2, 0, width2, 0, 0, width2, i12);
                            bitmapN.setPixels(iArr2, 0, width2, 0, height2 - i12, width2, i12);
                        }
                    }
                    interfaceC3087c.a(bitmapN, height, width, c3090f.f27121c);
                }
            }
        }, handler);
    }

    public final boolean x() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W4() && com.android.camera.data.data.h.y0(L.f15593a)) {
            return false;
        }
        k kVar = this.f27132p;
        kVar.f1155q.e.set(1.0f, 1.0f);
        kVar.f1155q.f6265f.set(0.0f, 0.0f);
        return true;
    }

    public final void y(De.a aVar) {
        k kVar = this.f27132p;
        kVar.getClass();
        kVar.k(new Be.i(0, kVar, aVar));
        C0951s c0951s = kVar.f1129G;
        if (c0951s.e != c0951s.f5539f && aVar == De.a.f1929a) {
            kVar.f1151m = true;
        }
        Locale locale = Locale.ENGLISH;
        M2.g("RenderEngineV2", "setAnimationType: " + aVar);
    }

    public final void z(final De.a aVar, boolean z4) {
        Surface surfaceA;
        k kVar = this.f27132p;
        Handler handler = kVar.e;
        if (aVar == De.a.b || aVar == De.a.f1933h || aVar == De.a.f1931f) {
            if (z4) {
                surfaceA = this.f27123g;
                if (surfaceA == null) {
                    Log.d("RenderEngineV2", "setAnimationTypeForPure pure surface is null", new Object[0]);
                    return;
                }
            } else {
                surfaceA = kVar.f1155q.a();
            }
            if (!surfaceA.isValid()) {
                Log.d("RenderEngineV2", "setAnimationTypeForPure pure surface is null", new Object[0]);
                return;
            } else if (this.f27125i.getHeight() < 0 || this.f27125i.getWidth() < 0) {
                Log.d("RenderEngineV2", "setAnimationTypeForPure mPreviewSize is no init", new Object[0]);
                return;
            } else {
                final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f27125i.getHeight(), this.f27125i.getWidth(), Bitmap.Config.ARGB_8888);
                PixelCopy.request(surfaceA, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: o5.d
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i10) {
                        C3090f c3090f = this.f27115a;
                        c3090f.getClass();
                        if (i10 != 0) {
                            Log.e("RenderEngineV2", "setAnimationTypeForPure failed. because pixel copy fail!", new Object[0]);
                            return;
                        }
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, Math.round(r3.getWidth() * 0.4f), Math.round(r3.getHeight() * 0.4f), false);
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                        RenderScript renderScriptCreate = RenderScript.create(c3090f.f27120a);
                        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap2);
                        scriptIntrinsicBlurCreate.setRadius(25.0f);
                        int i11 = 0;
                        while (i11 < 8) {
                            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap2);
                            Optional.ofNullable(c3090f.q()).ifPresent(new w(bitmapCreateBitmap2, 3));
                            i11++;
                            Allocation allocation = allocationCreateFromBitmap2;
                            allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                            allocationCreateFromBitmap = allocation;
                        }
                        De.a aVar2 = De.a.f1931f;
                        De.a aVar3 = aVar;
                        if (aVar3 == aVar2 || aVar3 == De.a.f1933h) {
                            c3090f.d(De.d.f1943W, 0, Float.valueOf(0.0f), bitmapCreateBitmap2);
                        }
                        Log.d("RenderEngineV2", C0644w3.i("onPixelCopyFinished result:", i10), new Object[0]);
                    }
                }, handler);
            }
        }
        Log.d("RenderEngineV2", "setAnimationTypeForPure: " + aVar + " pure surface:" + this.f27123g, new Object[0]);
    }
}
