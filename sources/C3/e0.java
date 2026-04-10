package C3;

import A.C0535a3;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import b0.A0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A0 f1458j = (A0) Z.a.a().v(A0.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference<R3.f> f1459k;

    public e0(R3.a aVar) {
        this.f1459k = new WeakReference<>(aVar);
    }

    @Override // B3.d
    public final void a() {
        BaseModule baseModule = this.f1067a;
        if (baseModule != null) {
            baseModule.getModuleIndex();
        } else {
            e0.q qVarF = Z.a.f();
            qVarF.B(qVarF.f21573r);
        }
        A0 a02 = this.f1458j;
        int i10 = -1;
        if (a02.e) {
            int[] iArrL = C0535a3.l(this.f1456h);
            if (!Arrays.equals(iArrL, a02.f11173g)) {
                if (A0.l(iArrL)) {
                    a02.f11173g = iArrL;
                }
                long j10 = A0.l(iArrL) ? (((long) iArrL[0]) * 1000000000) / ((long) iArrL[1]) : 0L;
                this.f1457i = j10;
                a02.f11172f = j10;
                i10 = 16;
            }
        }
        this.f1455g = i10;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        R3.f fVar = this.f1459k.get();
        if (fVar == null || (i10 = this.f1455g) != 16) {
            return;
        }
        fVar.n(i10, this.f1456h);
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
        return "ProParamETASD";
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
        n(CaptureResult.SENSOR_EXPOSURE_TIME);
    }

    @Override // B3.j
    public final void s() {
        this.f1456h = ((Long) r(0, Long.valueOf(this.f1457i))).longValue();
    }
}
