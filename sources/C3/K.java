package C3;

import P5.AbstractC0984a;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogC;
import com.android.camera.module.Camera2Module;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference<AbstractC0984a.g> f1370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Byte f1371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f1372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Byte f1373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f1374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f1375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1376m;

    public K(AbstractC0984a.g gVar) {
        this.f1370g = new WeakReference<>(gVar);
    }

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
        boolean z4;
        boolean z7;
        boolean z10;
        e6.f fVarB;
        AbstractC0984a.g gVar = this.f1370g.get();
        if (gVar == null) {
            return;
        }
        boolean z11 = false;
        if (!gVar.b()) {
            gVar.onHdrSceneChanged(false);
            return;
        }
        Byte b = this.f1373j;
        boolean z12 = b != null && b.byteValue() == 1;
        if (z12) {
            Byte b4 = this.f1371h;
            if (b4 != null) {
                z4 = b4.byteValue() != 0;
                gVar.d(z4);
            } else {
                z4 = false;
            }
            Integer num = this.f1372i;
            if (num != null) {
                z7 = num.intValue() > 0;
                gVar.a(z7);
            } else {
                z7 = false;
            }
            z10 = this.f1376m && !com.android.camera.data.data.v.e0() && (fVarB = e6.f.b(this.f1375l)) != null && fVarB.a() && com.android.camera.data.data.h.l0();
        } else {
            z4 = false;
            z7 = false;
            z10 = false;
        }
        LogC.v("FunctionParseAsdHdr", "apply() called with: mHdrDetected = " + this.f1373j + ", mHdrMode=" + this.f1374k + ", isMotionDetected = " + z4 + ", depthExpandTriggered = " + z10 + ", isHighTemperature = " + z7, new Object[0]);
        if (gVar.c(this.f1374k.intValue())) {
            if (z12 && !z4 && !z7 && !z10) {
                z11 = true;
            }
            gVar.onHdrSceneChanged(z11);
        }
    }

    @Override // B3.d
    public final boolean c() {
        AbstractC0984a.g gVar = this.f1370g.get();
        if (gVar == null) {
            return false;
        }
        if (gVar.b()) {
            return ((Camera2Module) this.f1067a).getCameraManager().D() != 3;
        }
        gVar.onHdrSceneChanged(false);
        return false;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "FunctionParseAsdHdr";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1376m = ((Camera2Module) this.f1067a).getModuleIndex() == 163 && C0998h.K1(this.b) && com.android.camera.data.data.o.H();
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20728K0.a());
        n(d6.I.f20766X0.a());
        n(d6.I.f20744Q.a());
        n(d6.I.f20795g0.a());
        n(d6.I.f20812k2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1371h = (Byte) r(0, null);
        this.f1372i = (Integer) r(1, null);
        this.f1373j = (Byte) r(2, null);
        this.f1374k = (Integer) r(3, 0);
        this.f1375l = (byte[]) r(4, null);
    }
}
