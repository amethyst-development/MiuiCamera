package P5;

import A.C0644w3;
import P5.AbstractC0984a;
import android.hardware.camera2.CaptureResult;
import android.media.Image;
import android.os.Handler;
import android.util.Size;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.core.EffectData;
import java.util.Optional;
import java.util.function.Consumer;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: renamed from: P5.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1001i0<T> {
    public final Z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f7442c;
    public int d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0984a.i f7444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l4.j f7445h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7448k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7450m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Size f7452o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C3497a f7455r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7441a = f();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7446i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f7449l = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7451n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f7453p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7454q = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7456s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7457t = -1;
    public int e = 0;

    public AbstractC1001i0(Z z4) {
        this.f7447j = false;
        this.f7448k = false;
        this.b = z4;
        this.f7442c = z4.f6910s;
        this.d = z4.f6870E.C();
        this.f7447j = false;
        this.f7448k = false;
    }

    public final P9.o a() {
        Size size;
        boolean z4 = this.f7450m;
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar == null) {
            Log.e(this.f7441a, "null callback is not allowed!", new Object[0]);
            return null;
        }
        Z z7 = this.b;
        String strA = z7.f6871F.f6521a.a();
        this.f7449l = strA;
        H h10 = z7.f6871F.f6521a;
        P9.o oVar = new P9.o(strA, 0L, h10.f6650Z0, z7.f6950a, h10.f6635V0);
        oVar.f7765f0 = z7.f6871F.f6521a.f6689i0;
        oVar.f7791s0 = Eg.E0.e();
        oVar.f7793t0 = new EffectData(EffectController.q().w(), EffectController.q().c());
        H h11 = z7.f6871F.f6521a;
        Size size2 = h11.f6688i;
        if (h11.f6647Y0 && (h11.f6622R2 ? !(h11.f6626S2 != 1 || (size = h11.f6703l) == null) : (size = h11.f6707m) != null)) {
            size2 = size;
        }
        N n5 = new N();
        n5.b = size2;
        n5.f6805a = new W0(this.f7443f, z4, true, false, null);
        n5.f6806c = this.f7457t;
        return iVar.onCaptureStart(oVar, n5);
    }

    @JacocoIgnore(ignore = false, key = "isSupportParallelImageName", type = 2)
    public final String b() {
        String str = this.f7449l;
        if (str == null) {
            return null;
        }
        return this.f7449l.substring(str.lastIndexOf("/") + 1);
    }

    public long c() {
        return -1L;
    }

    public final int d(int i10) {
        int i11;
        int i12;
        int iX = C0998h.X(this.b.f6870E);
        String str = this.f7441a;
        Log.d(str, C0644w3.i("original soundTime is ", iX), new Object[0]);
        if (iX <= 2) {
            return iX;
        }
        if (i10 == 1) {
            i11 = iX >> 2;
        } else {
            if (i10 != 3) {
                i12 = iX & 3;
                Log.d(str, C0644w3.i("final soundTime is ", i12), new Object[0]);
                return i12;
            }
            i11 = iX >> 4;
        }
        i12 = i11 & 3;
        Log.d(str, C0644w3.i("final soundTime is ", i12), new Object[0]);
        return i12;
    }

    public long e() {
        return -1L;
    }

    public abstract String f();

    @JacocoIgnore(ignore = false, key = "isSupportedQcfa", type = 2)
    public final boolean g() {
        if (C0998h.u3(this.b.f6870E)) {
            int i10 = this.d;
            if (i10 != 32775 && i10 != 33013 && i10 != 33011) {
                boolean z4 = C3593b.f29847h;
                if ((!C3593b.C0436b.f29857a.y0() || this.d != 36871) && this.d != 36868) {
                }
            }
            return true;
        }
        return false;
    }

    @JacocoForceIgnore
    public boolean h() {
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public void i() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(true, this.f7450m, true, false, null));
        }
    }

    public abstract void j(Image image, int i10);

    public abstract void k();

    @JacocoIgnore(ignore = false, key = "isSupportAnchorFrame", type = 2)
    public final void l(CaptureResult captureResult, boolean z4) {
        AbstractC0984a.i iVar;
        Z z7 = this.b;
        if (z7 == null || (z7.f6873H & 16) == 0 || !this.f7453p || !this.f7450m) {
            return;
        }
        Long l8 = (Long) d6.K.j(captureResult, d6.I.f20826o1, 47806);
        final long jLongValue = l8 == null ? -1L : l8.longValue();
        Log.d(this.f7441a, V1.A.c(jLongValue, "partial begin to choose anchor frame "), new Object[0]);
        if (this.f7454q && jLongValue < 0) {
            Log.e(this.f7441a, "Anchor frame lost !!! Read pixel and play sound now.", new Object[0]);
            jLongValue = 0;
        }
        boolean z10 = !z4 && this.f7451n == 0;
        if (jLongValue <= 0) {
            if (jLongValue != 0 || (iVar = this.f7444g) == null) {
                return;
            }
            this.f7453p = false;
            iVar.onCaptureProgress(new W0(this.f7443f, true, z10, true, this.f7455r), captureResult);
            return;
        }
        AbstractC0984a.i iVar2 = this.f7444g;
        if (iVar2 != null) {
            this.f7453p = false;
            if (z10) {
                iVar2.onCaptureProgress(new W0(this.f7443f, true, true, false, this.f7455r), captureResult);
            }
            Z z11 = this.b;
            if (z11 != null) {
                Optional.ofNullable(z11.f6961o).ifPresent(new Consumer() { // from class: P5.h0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        AbstractC0984a.b bVar = (AbstractC0984a.b) obj;
                        AbstractC1001i0 abstractC1001i0 = this.f7439a;
                        bVar.a(jLongValue, abstractC1001i0.f7452o.getWidth(), abstractC1001i0.f7452o.getHeight(), String.valueOf(System.currentTimeMillis()), abstractC1001i0.f7455r);
                    }
                });
            }
        }
    }

    public abstract void m();

    public final void n() {
        String str = this.f7441a;
        LogK.i(str, "startShot: this=" + this);
        Z z4 = this.b;
        long j10 = z4.f6891a0;
        if (j10 == 0) {
            long j11 = z4.f6890Z;
            if (j11 != 0) {
                j10 = z4.f6888X - j11;
            }
        }
        z4.f6871F.f6521a.f6704l0 = j10;
        z4.f6890Z = 0L;
        z4.f6891a0 = 0L;
        k();
        long j12 = z4.f6889Y;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h7() || j12 == 0) {
            z4.f6871F.f6521a.f6764y = 0L;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - j12;
            Log.i(str, V1.A.c(jCurrentTimeMillis, "startShot: torch time before shot = "), new Object[0]);
            z4.f6871F.f6521a.f6764y = jCurrentTimeMillis;
        }
        try {
            m();
        } catch (NullPointerException e) {
            Log.w(str, "startShot: cameraDevice has been released", e);
        }
        this.e = 1;
    }
}
