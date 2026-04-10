package C3;

import A3.C0718p1;
import P5.C0998h;
import V3.c1;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import j6.C2797b;

/* JADX INFO: renamed from: C3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0778f extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f1460g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f1461h = Integer.valueOf(com.android.camera.data.data.j.d());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1462i = C2797b.f22970N;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Face[] f1463j;

    public static int t(int i10) {
        if (i10 == 0) {
            return R.string.f1o;
        }
        if (i10 == 1) {
            return R.string.f1m;
        }
        if (i10 == 2) {
            return R.string.f1k;
        }
        if (i10 == 3) {
            return R.string.f1n;
        }
        if (i10 != 4) {
            return -1;
        }
        return R.string.f1l;
    }

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
        if (!o() || this.f1460g.intValue() == -1) {
            if (Z.a.f().J()) {
                return;
            }
            Face[] faceArr = this.f1463j;
            u(faceArr != null && faceArr.length > 0);
            return;
        }
        Log.d("AiBeautySimpleASD", "updateBeauty beautyScene: " + this.f1460g + ",lastBeautyMode: " + this.f1461h, new Object[0]);
        Face[] faceArr2 = this.f1463j;
        boolean z4 = faceArr2 != null && faceArr2.length > 0;
        u(z4);
        V3.B.impl().ifPresent(new C0777e(this, z4));
        com.android.camera.data.data.j.k0(this.f1460g.intValue());
        this.f1461h = this.f1460g;
    }

    @Override // B3.d
    public final boolean c() {
        if (!this.f1462i) {
            return com.android.camera.data.data.j.A();
        }
        if (!com.android.camera.data.data.j.A()) {
            return true;
        }
        com.android.camera.data.data.j.l0(false);
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 1000;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AiBeautySimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.N3(this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return com.android.camera.data.data.j.d() != this.f1460g.intValue();
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20814l0.a());
        n(CaptureResult.STATISTICS_FACES);
    }

    @Override // B3.j
    public final void s() {
        if (this.f1462i) {
            this.f1460g = Integer.valueOf(Wb.f.e("camera.debug.ai.beauty.scence", ((Integer) r(0, -1)).intValue()));
        } else {
            this.f1460g = (Integer) r(0, -1);
        }
        this.f1463j = (Face[]) r(1, null);
    }

    public final void u(boolean z4) {
        if (!z4) {
            c1.impl().ifPresent(new C0718p1(t(this.f1461h.intValue()), 1));
        } else {
            int iT = t(this.f1460g.intValue());
            if (iT != -1) {
                c1.impl().ifPresent(new C0776d(iT, 0));
            }
        }
    }
}
