package Me;

import A.S2;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.android.camera.ui.e0;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.lang.ref.WeakReference;
import o5.C3085a;
import rc.C3240f;

/* JADX INFO: renamed from: Me.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0934a extends t {
    public I d;
    public L e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CandySDK f5386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CandySDK f5387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0937d f5388h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5391k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ce.a f5389i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5390j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Fe.a f5392l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f5393m = null;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1943W;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("AnimationRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        this.d.b(kVar);
        this.e.b(kVar);
        this.f5388h.b(kVar);
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        if (((De.d) aVar.b) != De.d.f1943W) {
            LogRE.e("AnimationRenderer", "onAttributeUpdate exception, unsupported attr type:" + ((De.d) aVar.b));
        } else {
            Fe.a aVar2 = (Fe.a) aVar;
            this.f5392l = aVar2;
            this.f5393m = aVar2.e;
            LogRE.d("AnimationRenderer", "onAttributeUpdate");
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("AnimationRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        I i10 = this.d;
        if (i10 != null) {
            i10.d();
            this.d = null;
        }
        L l8 = this.e;
        if (l8 != null) {
            l8.d();
            this.e = null;
        }
        C0937d c0937d = this.f5388h;
        if (c0937d != null) {
            c0937d.d();
            this.f5388h = null;
        }
        Ce.a aVar = this.f5389i;
        if (aVar != null) {
            aVar.e();
            this.f5389i = null;
        }
        CandySDK candySDK = this.f5386f;
        if (candySDK != null) {
            candySDK.e();
            this.f5386f = null;
        }
        CandySDK candySDK2 = this.f5387g;
        if (candySDK2 != null) {
            candySDK2.e();
            this.f5387g = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        int iC;
        MIGL.checkGlErrorAndExit("clear error!");
        switch (lVar.f1170h.ordinal()) {
            case 1:
                if (SystemClock.uptimeMillis() - this.f5391k <= 300) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.f5390j == 0) {
                        i(lVar.f1168f.width(), lVar.f1168f.height(), true);
                        g(lVar, this.f5389i.f1717a);
                    }
                    j(lVar);
                    LogRE.v("AnimationRenderer", "switchModeAnimRender renderParams=" + lVar + " count=" + this.f5390j + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    iC = this.f5389i.f1717a.b[0];
                } else {
                    LogRE.d("AnimationRenderer", "switchModeAnimRender done");
                    iC = -1;
                }
                break;
            case 2:
                if (SystemClock.uptimeMillis() - this.f5391k <= 60) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (this.f5390j == 0) {
                        g(lVar, lVar.f1167c);
                    }
                    C0937d c0937d = this.f5388h;
                    c0937d.e = Color.argb(178, 0, 0, 0);
                    c0937d.f5402f = null;
                    this.f5388h.e(lVar);
                    LogRE.v("AnimationRenderer", "normalCaptureAnimRender renderParams=" + lVar + " count=" + this.f5390j + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                    iC = lVar.d.c();
                } else {
                    LogRE.d("AnimationRenderer", "normalCaptureAnimRender done");
                    iC = -1;
                }
                break;
            case 3:
            case 4:
                long j10 = this.f5392l != null ? r2.f2906c : 60L;
                if (SystemClock.uptimeMillis() - this.f5391k <= j10) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (this.f5390j == 0) {
                        g(lVar, lVar.f1167c);
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis() - this.f5391k;
                    Fe.a aVar = this.f5392l;
                    float f10 = aVar != null ? aVar.d : 0.7f;
                    float fMin = f10 - Math.min((jUptimeMillis * f10) / j10, f10);
                    C0937d c0937d2 = this.f5388h;
                    c0937d2.e = Color.argb((int) (255.0f * fMin), 0, 0, 0);
                    c0937d2.f5402f = null;
                    this.f5388h.e(lVar);
                    LogRE.v("AnimationRenderer", "nightCaptureAnimRender renderParams=" + lVar + " count=" + this.f5390j + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis3) + " darkLevel=" + fMin);
                    iC = lVar.d.c();
                } else {
                    LogRE.d("AnimationRenderer", "nightCaptureAnimRender done");
                    iC = -1;
                }
                break;
            case 5:
                if (this.f5556c.f1133K) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    if (this.f5390j == 0) {
                        i(lVar.f1168f.width(), lVar.f1168f.height(), true);
                        g(lVar, this.f5389i.f1717a);
                    }
                    h(lVar);
                    GLES20.glFlush();
                    Ce.b bVar = this.f5389i.f1717a;
                    this.f5393m = C3240f.a(bVar.f1719c[0], Ec.a.g(bVar.d.getWidth(), this.f5389i.f1717a.d.getHeight()));
                    LogRE.v("AnimationRenderer", "lastFrameBlurRender renderParams=" + lVar + " count=" + this.f5390j + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis4));
                }
                iC = -1;
                break;
            case 6:
                if (this.f5390j == 0) {
                    i(lVar.f1168f.width(), lVar.f1168f.height(), true);
                }
                g(lVar, this.f5389i.f1717a);
                h(lVar);
                iC = this.f5389i.f1717a.b[0];
                break;
            case 7:
                if (SystemClock.uptimeMillis() - this.f5391k <= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    if (this.f5390j == 0) {
                        i(lVar.f1168f.width(), lVar.f1168f.height(), true);
                        g(lVar, this.f5389i.f1717a);
                        h(lVar);
                        GLES20.glFlush();
                        Ce.b bVar2 = this.f5389i.f1717a;
                        this.f5393m = C3240f.a(bVar2.f1719c[0], Ec.a.g(bVar2.d.getWidth(), this.f5389i.f1717a.d.getHeight()));
                    }
                    j(lVar);
                    LogRE.v("AnimationRenderer", "jumpGalleryAnimRender renderParams=" + lVar + " count=" + this.f5390j + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis5));
                    iC = this.f5389i.f1717a.b[0];
                } else {
                    LogRE.d("AnimationRenderer", "switchModeAnimRender done");
                    iC = -1;
                }
                break;
            case 8:
                if (SystemClock.uptimeMillis() - this.f5391k <= 30) {
                    if (this.f5390j == 0) {
                        i(lVar.f1168f.width(), lVar.f1168f.height(), false);
                        g(lVar, this.f5389i.f1717a);
                    }
                    Ce.a aVar2 = this.f5389i;
                    lVar.f1167c = aVar2.f1717a;
                    lVar.d = aVar2.b;
                    C0937d c0937d3 = this.f5388h;
                    c0937d3.e = Color.argb(178, 0, 0, 0);
                    c0937d3.f5402f = null;
                    this.f5388h.e(lVar);
                    LogRE.v("AnimationRenderer", "recordCaptureAnimRender params=" + lVar + " count=" + this.f5390j);
                    iC = lVar.d.c();
                } else {
                    LogRE.d("AnimationRenderer", "recordCaptureAnimRender done");
                    iC = -1;
                }
                break;
            default:
                iC = -1;
                break;
        }
        MIGL.checkGlErrorAndExit("check error");
        this.f5390j++;
        return iC;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Be.l lVar, Ce.b bVar) {
        boolean zD;
        S2 s22;
        Be.k kVar = this.f5556c;
        C3085a c3085a = kVar.f1157s;
        if (!kVar.f1133K || c3085a == null) {
            zD = false;
        } else {
            WeakReference weakReference = (WeakReference) c3085a.f27113a;
            if (weakReference.get() != null && (s22 = ((e0) weakReference.get()).B().f83y) != null && s22.isNeedCopyPreviewFromExternal()) {
                MIGL.glBindFramebuffer(bVar.a());
                zD = c3085a.d(bVar.d(), bVar.b(), true, null);
            }
        }
        if (zD) {
            return;
        }
        if (!lVar.f1173k) {
            this.f5556c.f1160v.a(lVar.f1166a.b, lVar.b, bVar.a(), lVar.e, bVar.d(), bVar.b(), lVar.f1171i, new Rect(0, 0, bVar.d(), bVar.b()), lVar.f1172j);
            return;
        }
        Ce.b bVar2 = lVar.f1167c;
        if (bVar2 != bVar) {
            this.f5556c.f1161w.a(bVar2.c(), lVar.e, bVar.a(), lVar.e, bVar.d(), bVar.b(), lVar.f1171i, new Rect(0, 0, bVar.d(), bVar.b()), lVar.f1172j);
        }
    }

    public final void h(Be.l lVar) {
        lVar.c(this.f5389i.f1717a.d(), this.f5389i.f1717a.b());
        int currentFboId = MIGLUtil.getCurrentFboId();
        Rect rect = lVar.f1168f;
        float[] fArr = {0.0f, 0.0f, rect.width(), rect.height()};
        if (this.f5387g == null) {
            CandySDK candySDK = new CandySDK(6);
            this.f5387g = candySDK;
            candySDK.a("TiltBlurEffect;level=3");
        }
        this.f5387g.i("TiltBlurEffect;;BlurRadius=4.0");
        CandySDK candySDK2 = this.f5387g;
        Ce.a aVar = this.f5389i;
        Ce.b bVar = aVar.f1717a;
        candySDK2.d(lVar.f1172j.e, bVar.b[0], aVar.b.f1719c[0], bVar.d(), this.f5389i.f1717a.b(), fArr);
        MIGL.glBindFramebuffer(currentFboId);
        MIGL.checkGlError("CandySDK");
        Ce.a aVar2 = this.f5389i;
        lVar.f1167c = aVar2.f1717a;
        lVar.d = aVar2.b;
        aVar2.f();
    }

    public final void i(int i10, int i11, boolean z4) {
        if (z4) {
            while (i10 * i11 > 200000) {
                i10 /= 2;
                i11 /= 2;
            }
        }
        Ce.a aVar = this.f5389i;
        if (aVar == null) {
            this.f5389i = new Ce.a(i10, i11);
            LogRE.d("AnimationRenderer", "new double buffer, size:" + i10 + "x" + i11);
            return;
        }
        if (aVar.f1717a.d() == i10 && this.f5389i.f1717a.b() == i11) {
            return;
        }
        this.f5389i.e();
        this.f5389i = new Ce.a(i10, i11);
        LogRE.d("AnimationRenderer", "resize double buffer to " + i10 + "x" + i11);
    }

    public final void j(Be.l lVar) {
        lVar.c(this.f5389i.f1717a.d(), this.f5389i.f1717a.b());
        int currentFboId = MIGLUtil.getCurrentFboId();
        Rect rect = lVar.f1168f;
        float[] fArr = {0.0f, 0.0f, rect.width(), rect.height()};
        if (this.f5386f == null) {
            CandySDK candySDK = new CandySDK(6);
            this.f5386f = candySDK;
            candySDK.a("TiltBlurEffect;level=3");
        }
        this.f5386f.i("TiltBlurEffect;;BlurRadius=1.0");
        CandySDK candySDK2 = this.f5386f;
        Ce.a aVar = this.f5389i;
        Ce.b bVar = aVar.f1717a;
        candySDK2.d(lVar.f1172j.e, bVar.b[0], aVar.b.f1719c[0], bVar.d(), this.f5389i.f1717a.b(), fArr);
        MIGL.glBindFramebuffer(currentFboId);
        MIGL.checkGlError("CandySDK");
        Ce.a aVar2 = this.f5389i;
        lVar.f1167c = aVar2.f1717a;
        lVar.d = aVar2.b;
        aVar2.f();
    }
}
