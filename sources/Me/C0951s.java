package Me;

import A.O1;
import Ge.a;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Me.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0951s extends t {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f5538v = {12344};
    public Ge.f d;
    public Ge.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ge.a f5539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Surface f5540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5543j;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f5551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0934a f5552s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5544k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5545l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f5546m = new Rect();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f5547n = new Rect();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f5548o = new Rect();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ReentrantLock f5549p = new ReentrantLock();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f5550q = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f5553t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f5554u = new ArrayList();

    public C0951s() {
        this.f5555a = true;
        a.C0042a c0042a = Ge.a.f3097a;
        this.e = c0042a;
        this.f5539f = c0042a;
    }

    public static void g(float[] fArr, Size size, Size size2, int i10) {
        int width;
        int height;
        float f10;
        if (i10 == 0 || i10 == 180) {
            width = size2.getWidth();
            height = size2.getHeight();
        } else {
            width = size2.getHeight();
            height = size2.getWidth();
        }
        float width2 = size.getWidth() / size.getHeight();
        float f11 = width / height;
        float f12 = width2 / f11;
        if (Math.abs(f12 - 1.0f) > 0.01f) {
            if (f11 > width2) {
                f10 = 1.0f;
            } else {
                f10 = f11 / width2;
                f12 = 1.0f;
            }
            Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
            Matrix.scaleM(fArr, 0, f10, f12, 1.0f);
            Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        }
    }

    @Override // Me.t
    public final De.d a() {
        return De.d.f1973y;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("PreviewRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        C0934a c0934a = (C0934a) this.f5556c.f1123A.b(De.d.f1943W);
        this.f5552s = c0934a;
        Be.k kVar2 = this.f5556c;
        c0934a.f5556c = kVar2;
        c0934a.d = (I) kVar2.f1123A.b(De.d.b);
        c0934a.e = (L) c0934a.f5556c.f1123A.b(De.d.f1949c);
        c0934a.f5388h = (C0937d) c0934a.f5556c.f1123A.b(De.d.d);
        this.f5552s.b(kVar);
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("PreviewRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        this.f5552s.d();
        this.f5550q = false;
        k();
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        int iL;
        Trace.beginSection("PreviewRenderer::onRender");
        int iC = lVar.f1167c.c();
        De.a aVar = lVar.f1170h;
        De.a aVar2 = De.a.f1929a;
        Rect rect = this.f5546m;
        if (aVar != aVar2) {
            iL = this.f5552s.e(lVar);
            if (iL > 0) {
                De.a aVar3 = lVar.f1170h;
                De.a aVar4 = De.a.b;
                if (aVar3 == aVar4 && this.f5544k) {
                    rect = this.f5548o;
                }
                Rect rect2 = rect;
                Ge.a aVar5 = aVar3 == aVar4 ? this.f5539f : this.e;
                LogRE.c("PreviewRenderer", "onRender: animType=" + lVar.f1170h + ", rect=" + rect2);
                iL = l(lVar, false, iL, rect2, aVar5);
            }
        } else {
            LogRE.c("PreviewRenderer", "onRender: drawTexId=" + iC + ", previewArea=" + rect);
            iL = l(lVar, lVar.f1173k ^ true, iC, this.f5546m, this.e);
        }
        Trace.endSection();
        return iL;
    }

    public final int[] h(Ge.a aVar) {
        this.f5556c.getClass();
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 4) {
            if (iOrdinal != 6) {
                if (iOrdinal == 7) {
                    LogRE.d("PreviewRenderer", "getEglWindowSurfaceAttributes: BT2020_PQ");
                    return new int[]{12445, aVar.a(), 12344};
                }
                if (iOrdinal == 8 && MIGLUtil.checkExtensions(aVar.b())) {
                    LogRE.d("PreviewRenderer", "getEglWindowSurfaceAttributes: BT2020_LINEAR");
                    return new int[]{12445, aVar.a(), 12344};
                }
            } else if (MIGLUtil.checkExtensions(aVar.b())) {
                LogRE.d("PreviewRenderer", "getEglWindowSurfaceAttributes: BT2020_HLG");
                return new int[]{12445, aVar.a(), 12344};
            }
        } else if (MIGLUtil.checkExtensions(aVar.b())) {
            LogRE.d("PreviewRenderer", "getEglWindowSurfaceAttributes: WCG");
            return new int[]{12445, aVar.a(), 12344};
        }
        LogRE.d("PreviewRenderer", "getEglWindowSurfaceAttributes: NONE");
        return f5538v;
    }

    public final Ge.f i() {
        if (!this.f5550q) {
            return null;
        }
        if (this.f5551r) {
            if (j()) {
                return null;
            }
            this.f5551r = false;
        }
        return this.d;
    }

    public final boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogRE.d("PreviewRenderer", "getWindowSurface start, updated=" + this.f5551r);
        this.f5549p.lock();
        try {
            Surface surface = this.f5540g;
            if (surface == null || !surface.isValid()) {
                this.f5549p.unlock();
                return true;
            }
            k();
            LogRE.d("PreviewRenderer", "getWindowSurface surface:" + this.f5540g + ", colorspace: " + this.e);
            this.d = new Ge.f(this.f5556c.f1144f, this.f5540g, h(this.e));
            this.f5539f = this.e;
            this.f5549p.unlock();
            LogRE.d("PreviewRenderer", "getWindowSurface end, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return false;
        } catch (Throwable th2) {
            this.f5549p.unlock();
            throw th2;
        }
    }

    public final void k() {
        ReentrantLock reentrantLock = this.f5549p;
        reentrantLock.lock();
        Ge.f fVar = this.d;
        if (fVar != null) {
            fVar.d();
            this.d = null;
        }
        reentrantLock.unlock();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0142, code lost:
    
        if (java.lang.Math.abs((java.lang.Math.max(r3.getWidth(), r3.getHeight()) / java.lang.Math.min(r3.getWidth(), r3.getHeight())) - (java.lang.Math.max(r8.getWidth(), r8.getHeight()) / java.lang.Math.min(r8.getWidth(), r8.getHeight()))) < 0.05d) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l(Be.l lVar, boolean z4, int i10, Rect rect, Ge.a aVar) {
        De.a aVar2;
        String str;
        Ge.f fVarI = i();
        if (fVarI == null) {
            LogRE.w("PreviewRenderer", "skip preview render, window surface not ready yet!");
            return -1;
        }
        fVarI.g();
        MIGL.checkGlErrorAndExit("clear error!");
        MIGL.glBindFramebuffer(0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        if (MIGL.checkGlError("glClear") != 0) {
            return -1;
        }
        float[] fArr = lVar.f1171i;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        Rect rect2 = lVar.f1168f;
        Size size = new Size(rect2.width(), rect2.height());
        Rect rect3 = this.f5547n;
        g(fArrCopyOf, size, new Size(rect3.width(), rect3.height()), this.f5543j);
        boolean z7 = this.f5544k;
        De.a aVar3 = De.a.f1929a;
        if (!z7) {
            Size size2 = new Size(fVarI.b(), fVarI.a());
            if (!size2.equals(new Size(this.f5541h, this.f5542i))) {
                LogRE.d("PreviewRenderer", "checkDataAndEnv: EGL size not match callback size");
            } else if (size2.getWidth() != rect.width()) {
                LogRE.d("PreviewRenderer", "checkDataAndEnv: EGL size not match preview area");
            } else if (lVar.f1170h == aVar3 && this.f5556c.f1132J.get() < this.f5545l) {
                float fMax = Math.max(size2.getWidth(), size2.getHeight());
                if (Math.min(size2.getWidth(), size2.getHeight()) == 0.0f || Math.abs((fMax / r4) - 2.39f) >= 0.02d) {
                    Size size3 = this.f5556c.f1147i;
                    if (size3 != null && size3.getWidth() != 0 && size3.getHeight() != 0 && size2.getWidth() != 0 && size2.getHeight() != 0) {
                    }
                    str = "PreviewRenderer";
                    LogRE.d(str, "checkDataAndEnv: texture size not match egl size");
                    LogRE.d(str, "skip preview render, env not ready yet!");
                    return -1;
                }
            }
            str = "PreviewRenderer";
            LogRE.d(str, "skip preview render, env not ready yet!");
            return -1;
        }
        if (z4) {
            aVar2 = aVar3;
            this.f5556c.f1160v.a(lVar.f1166a.b, lVar.b, 0, aVar, this.f5541h, this.f5542i, fArrCopyOf, rect, lVar.f1172j);
        } else {
            aVar2 = aVar3;
            lVar.f1172j.e();
            Matrix.setIdentityM(lVar.f1172j.e, 0);
            g(lVar.f1172j.e, new Size(rect2.width(), rect2.height()), new Size(rect3.width(), rect3.height()), this.f5543j);
            this.f5556c.f1161w.a(i10, lVar.e, 0, aVar, this.f5541h, this.f5542i, lVar.f1171i, rect, lVar.f1172j);
            lVar.f1172j.d();
        }
        if (lVar.f1170h == aVar2) {
            for (t tVar : this.f5553t) {
                if (tVar.f5555a) {
                    tVar.f(lVar, fArrCopyOf, this.f5542i, this.f5546m);
                }
            }
        }
        MIGL.checkGlErrorAndExit("check error");
        Iterator it = this.f5554u.iterator();
        while (it.hasNext()) {
            ((C) it.next()).a(aVar, this.f5540g, this.f5541h, this.f5542i, this.f5556c.b);
        }
        Be.k kVar = this.f5556c;
        O1 o12 = new O1(fVarI, 8);
        Handler handler = kVar.e;
        if (handler == null) {
            LogRE.w("PreviewRenderEngine", "postToGL: GL handler released!");
        } else {
            handler.postAtFrontOfQueue(o12);
        }
        return z4 ? lVar.f1166a.b : i10;
    }
}
