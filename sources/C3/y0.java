package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1639k;

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    public final void b() {
        int currentFocusMode = ((StreetModule) this.f1067a).getCurrentFocusMode();
        StringBuilder sb2 = new StringBuilder("aeState:");
        sb2.append(Hg.g.h(Integer.valueOf(this.f1636h)));
        sb2.append(" afState:");
        sb2.append(Hg.g.i(Integer.valueOf(this.f1635g)));
        sb2.append(" awbState:");
        sb2.append(Hg.g.j(Integer.valueOf(this.f1637i)));
        sb2.append(" mAeDelay:");
        sb2.append(this.f1638j);
        sb2.append(" mAfDelay:");
        Log.d("Waiting3AConvergedMultipleASD", A.O.c(sb2, this.f1639k, currentFocusMode, " focusMode:"), new Object[0]);
        ((StreetModule) this.f1067a).setAdditionDelay(Math.max(this.f1638j, this.f1639k));
        if (2 == this.f1636h && 2 == this.f1637i) {
            if (2 == this.f1635g || currentFocusMode == 0) {
                ((StreetModule) this.f1067a).volumeDoubleClickAndCapture();
            }
        }
    }

    @Override // B3.d
    public final boolean c() {
        return ((StreetModule) this.f1067a).getLunchResource() != null;
    }

    @Override // B3.d
    public final int d() {
        return 0;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "Waiting3AConvergedMultipleASD";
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
        n(CaptureResult.CONTROL_AE_STATE);
        n(CaptureResult.CONTROL_AF_STATE);
        n(CaptureResult.CONTROL_AWB_STATE);
        n(d6.I.f20843s2.a());
        n(d6.I.f20846t2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1636h = ((Integer) r(0, 0)).intValue();
        this.f1635g = ((Integer) r(1, 0)).intValue();
        this.f1637i = ((Integer) r(2, 0)).intValue();
        this.f1638j = ((Integer) r(3, 0)).intValue();
        this.f1639k = ((Integer) r(4, 0)).intValue();
    }
}
