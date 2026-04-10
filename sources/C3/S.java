package C3;

import P5.C0998h;
import V3.O0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends T {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B3.c<Byte> f1397l;

    @Override // C3.T, B3.d
    public final void a() {
    }

    @Override // C3.T, B3.d
    @JacocoForceIgnore
    public final void b() {
        v(2, this.f1067a, this.f1402j);
        boolean isButtonEnable = ((LongExposureModule) this.f1067a).getIsButtonEnable();
        if (this.f1397l.f1065a.byteValue() == LongExposureModule.LONG_EXPOSURE_SHOOTING.byteValue() && !isButtonEnable && this.f1067a.isRecording()) {
            ((LongExposureModule) this.f1067a).setIsButtonEnable(true);
            O0.impl().ifPresent(new P.a(23));
        }
    }

    @Override // C3.T, B3.d
    public final boolean c() {
        return true;
    }

    @Override // C3.T, B3.d
    public final boolean g() {
        if (this.f1067a.getModuleIndex() != 191) {
            return false;
        }
        float fY = C0998h.y(this.b);
        T.t("mi algo asd version:" + fY);
        return fY >= 2.0f;
    }

    @Override // B3.d
    public final boolean l() {
        return true;
    }

    @Override // C3.T, B3.j
    public final void q() {
        super.q();
        this.f1397l = m(d6.I.f20700B2.a());
    }
}
