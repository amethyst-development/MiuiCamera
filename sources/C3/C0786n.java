package C3;

import A.C0576j;
import A3.C0682f1;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1087o0;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import androidx.annotation.NonNull;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;

/* JADX INFO: renamed from: C3.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0786n extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f1541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f1542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f1544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f1545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Face[] f1546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MeteringRectangle[] f1548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f1549o;

    @Override // B3.d
    public final void a() {
        boolean z4 = false;
        LogC.v("AutoFocusMultipleASD", V1.A.g(new StringBuilder("acceptResult multi roi result: "), this.f1541g), new Object[0]);
        if (this.f1544j.intValue() <= 0) {
            this.f1545k.intValue();
        }
        Face[] faceArr = this.f1546l;
        if (faceArr != null && faceArr.length > 0) {
            z4 = true;
        }
        this.f1547m = z4;
    }

    @Override // B3.d
    public final void b() {
        boolean z4 = this.f1067a.getModuleState().z();
        if (!z4) {
            if (this.f1067a.needShowAfGridView(this.f1547m)) {
                int[] iArr = this.f1541g;
                if (iArr[0] == 0 || iArr[1] == 0) {
                    return;
                }
                int[] iArr2 = this.f1541g;
                int i10 = iArr2[0];
                int i11 = iArr2[1];
                this.f1549o = new Rect(i10, i11, iArr2[2] + i10, iArr2[3] + i11);
                LogC.v("AutoFocusMultipleASD", "af grid rect: " + this.f1549o, new Object[0]);
            } else {
                this.f1549o = this.f1548n[0].getRect();
                LogC.v("AutoFocusMultipleASD", "af region rect: " + this.f1549o, new Object[0]);
            }
        }
        InterfaceC1087o0.impl().ifPresent(new C0682f1(this, z4, 1));
    }

    @Override // B3.d
    public final boolean c() {
        return ((Boolean) V3.Z.impl().map(new C0576j(2)).orElse(Boolean.FALSE)).booleanValue() || this.f1067a.getModuleIndex() == 228;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "AutoFocusMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1543i = C0998h.J3(this.b);
        this.f1542h = C0998h.d(this.b);
        C0996g c0996g = this.b;
        if (c0996g != null && c0996g.B0(d6.I.f20746Q1.b())) {
            BaseModule baseModule = this.f1067a;
            if (!baseModule.getCameraManager().x0() && baseModule.getModuleIndex() != 204) {
                return true;
            }
        }
        return false;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20746Q1.a());
        n(d5.l.f20679h.a());
        n(d5.l.e.a());
        n(CaptureResult.STATISTICS_FACES);
        n(CaptureResult.CONTROL_AF_REGIONS);
    }

    @Override // B3.j
    public final void s() {
        int[] iArr = (int[]) r(0, null);
        if (iArr != null && iArr.length > 0) {
            this.f1541g = iArr;
        }
        this.f1544j = (Integer) r(1, -1);
        this.f1545k = (Integer) r(2, -1);
        this.f1546l = (Face[]) r(3, null);
        this.f1548n = (MeteringRectangle[]) r(4, null);
    }
}
