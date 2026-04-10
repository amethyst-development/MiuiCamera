package C3;

import A.C0593m1;
import P5.Z0;
import V3.c1;
import V3.e1;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.video.SlowMotionModule;
import d6.C2217j;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends B3.j<SlowMotionModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B3.c<Integer> f1591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B3.c<Integer> f1592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1593i;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z4;
        Object obj;
        Integer num = this.f1591g.f1065a;
        int iIntValue = num == null ? -1 : num.intValue();
        boolean z7 = false;
        if (iIntValue != -1) {
            z4 = (iIntValue & 1) != 0;
        } else {
            if (this.f1592h.f1065a != null) {
                Log.d("ThermalOverheat", "showThermalOverheatTipNeeded : " + this.f1592h.f1065a, new Object[0]);
                if (this.f1592h.f1065a.intValue() > 0) {
                }
            }
        }
        if (z4) {
            BaseModule baseModule = this.f1067a;
            if (((SlowMotionModule) baseModule).mUserRecordSetting.b != 5 && ((SlowMotionModule) baseModule).mUserRecordSetting.b != 6) {
                if (z4 && ((SlowMotionModule) this.f1067a).getCameraManager().N().b != null && ((SlowMotionModule) this.f1067a).mUserRecordSetting.h()) {
                    Z0 z02 = ((SlowMotionModule) this.f1067a).getCameraManager().N().b;
                    d6.J<CaptureRequest.Key<float[]>> j10 = C2217j.b;
                    synchronized (z02) {
                        obj = z02.b.get(j10);
                    }
                    z7 = ((float[]) obj) == null;
                } else {
                    z7 = z4;
                }
            }
        }
        this.f1593i = z7;
    }

    @Override // B3.d
    public final void b() {
        if (((SlowMotionModule) this.f1067a).getModuleIndex() == 172) {
            ((SlowMotionModule) this.f1067a).showHighTemperatureTips();
        } else if (this.f1593i) {
            this.f1593i = false;
            final boolean zBooleanValue = ((Boolean) e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue();
            c1.impl().ifPresent(new Consumer() { // from class: C3.s0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    c1 c1Var = (c1) obj;
                    t0 t0Var = this.f1590a;
                    t0Var.getClass();
                    if (zBooleanValue) {
                        return;
                    }
                    c1Var.alertVideoOverheatHint(0);
                    ((SlowMotionModule) t0Var.f1067a).setOverheatTipAlreadyShown(true);
                }
            });
        }
    }

    @Override // B3.d
    public final boolean c() {
        return (this.f1591g.f1066c || this.f1592h.f1066c) && !((SlowMotionModule) this.f1067a).isOverheatTipAlreadyShown() && ((SlowMotionModule) this.f1067a).isRecording();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ThermalOverheat";
    }

    @Override // B3.d
    public final boolean g() {
        return ((SlowMotionModule) this.f1067a).getModuleIndex() != 208;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        this.f1591g = m(d6.I.f20776a1.a());
        this.f1592h = m(d6.I.f20760V0.a());
    }

    @Override // B3.j
    public final void s() {
    }
}
