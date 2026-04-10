package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import b0.A0;
import b0.F0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1469l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final WeakReference<R3.g> f1474q;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f1471n = 125000000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F0 f1470m = (F0) Z.a.a().v(F0.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A0 f1472o = (A0) Z.a.a().v(A0.class);

    public f0(R3.c cVar) {
        this.f1474q = new WeakReference<>(cVar);
        e0.q qVarF = Z.a.f();
        this.f1473p = qVarF.B(qVarF.f21573r);
    }

    @Override // B3.d
    public final void a() {
        F0 f02 = this.f1470m;
        int i10 = -1;
        if (f02.e) {
            if (Long.parseLong(this.f1472o.getComponentValue(this.f1473p)) > this.f1471n) {
                this.f1465h = Hg.g.n((int) ((((long) ((this.f1466i * this.f1468k) / 100)) / (r3 / r5)) * this.f1469l));
            } else {
                this.f1465h = Hg.g.n((this.f1466i * this.f1468k) / 100);
            }
            int i11 = this.f1465h;
            if (i11 > 0 && i11 != f02.d) {
                f02.d = i11;
                this.f1467j = this.f1466i;
                i10 = 17;
            }
        }
        this.f1464g = i10;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        R3.g gVar = this.f1474q.get();
        if (gVar == null || (i10 = this.f1464g) != 17) {
            return;
        }
        gVar.n(i10, this.f1465h);
    }

    @Override // B3.d
    public final boolean c() {
        return this.f1067a.getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return 1000;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ProParamISOASD";
    }

    @Override // B3.d
    public final boolean g() {
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.SENSOR_SENSITIVITY);
        n(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        n(d6.I.f20755T1.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1466i = ((Integer) r(0, Integer.valueOf(this.f1467j))).intValue();
        this.f1468k = ((Integer) r(1, 100)).intValue();
        this.f1469l = ((Float) r(2, Float.valueOf(1.0f))).floatValue();
    }
}
