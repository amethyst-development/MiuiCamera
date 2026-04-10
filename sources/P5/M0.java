package P5;

import A.C0570h3;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class M0 extends J0 {
    public final CaptureRequest.Builder J() throws IllegalStateException, CameraAccessException {
        String str;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        G0 g02 = z4.f6868D;
        Surface surface = g02.f6525a.getSurface();
        builderA.addTarget(surface);
        String str2 = "capture: add target " + Xb.E.a(surface);
        String str3 = this.f7441a;
        LogK.d(str3, str2);
        Surface surface2 = g02.f6537p.getSurface();
        builderA.addTarget(surface2);
        LogK.d(str3, "capture: add target " + Xb.E.a(surface2));
        Surface surface3 = g02.d.getSurface();
        builderA.addTarget(surface3);
        LogK.d(str3, "capture: add target " + Xb.E.a(surface3));
        Surface surface4 = g02.f6528g.getSurface();
        builderA.addTarget(surface4);
        LogK.d(str3, "capture: add target " + Xb.E.a(surface4));
        Surface surface5 = g02.e.getSurface();
        if (surface5 != null) {
            LogK.d(str3, "capture: add target " + Xb.E.a(surface5));
            builderA.addTarget(surface5);
        } else {
            Log.w(str3, "capture: tuning surface is not available!", new Object[0]);
        }
        z4.D1(builderA, 3);
        K.i(builderA, 3, z4.f6871F.f6521a);
        A();
        C0996g c0996g = z4.f6870E;
        if (C0998h.t2(c0996g) && (str = this.f6785G) != null) {
            K.m0(builderA, c0996g, str);
        }
        return builderA;
    }

    @Override // P5.AbstractC1001i0
    public final long c() {
        return this.f7491z;
    }

    @Override // P5.AbstractC1001i0
    public final long e() {
        return this.f7456s;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "OfflineDualYuvShot";
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        this.f7450m = false;
        this.f7451n = 1;
        H h10 = this.b.f6871F.f6521a;
        this.f7452o = h10.f6683h;
        this.f7486u = h10.f6688i;
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        try {
            this.f6780B = a();
            CaptureRequest captureRequestBuild = J().build();
            L0 l02 = new L0(this);
            O0.a.a("shotstill for camera " + this.b.f6950a, captureRequestBuild);
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            MIVICaptureManager.addListener(this.f6785G, this.f6793P);
            int iCapture = this.b.q().capture(captureRequestBuild, l02, this.f7442c);
            LogK.i(this.f7441a, "capture: sequenceId=" + iCapture);
            this.f7456s = System.currentTimeMillis();
            this.f7489x = iCapture + "_" + hashCode();
            C0570h3.a(this.b.hashCode(), 1);
        } catch (CameraAccessException e) {
            Log.e(this.f7441a, e.getMessage(), new Object[0]);
            this.b.c0(e.getReason());
        } catch (IllegalStateException e2) {
            Log.e(this.f7441a, e2.getMessage(), new Object[0]);
            this.b.c0(256);
        }
    }
}
