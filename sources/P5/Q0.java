package P5;

import A.C0570h3;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.MiCameraCompat;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import d6.C2215h;
import r9.C3232c;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class Q0 extends J0 {
    public final CaptureRequest.Builder J() throws IllegalStateException, CameraAccessException {
        Surface surface;
        C0996g c0996g;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        boolean zR2 = z4.r2();
        G0 g02 = z4.f6868D;
        if (zR2) {
            surface = g02.f6530i.get(Integer.valueOf(z4.H())).getSurface();
            Size sizeD = Xb.E.d(surface);
            this.f7486u = sizeD;
            z4.f6871F.f6521a.e(sizeD);
        } else if (com.android.camera.data.data.m.j()) {
            H h10 = z4.f6871F.f6521a;
            surface = !h10.f6622R2 ? g02.f6544w.getSurface() : h10.f6626S2 == 1 ? g02.b.getSurface() : g02.f6525a.getSurface();
        } else {
            surface = g02.f6525a.getSurface();
        }
        builderA.addTarget(surface);
        String str = "capture: add target for pic " + Xb.E.a(surface);
        String str2 = this.f7441a;
        LogK.d(str2, str);
        d6.K.e(builderA, d6.s.f21205A3, Boolean.valueOf(z4.f6871F.f6521a.f6638W == 1212500294));
        Surface surface2 = g02.f6528g.getSurface();
        builderA.addTarget(surface2);
        LogK.d(str2, "capture: add target for quickview " + Xb.E.a(surface2));
        if ((z4.f6874I & 1) != 0) {
            Surface surface3 = g02.f6533l.getSurface();
            builderA.addTarget(surface3);
            LogK.d(str2, "capture: add target for raw " + Xb.E.a(surface3));
        }
        Surface surface4 = g02.e.getSurface();
        if (surface4 != null) {
            LogK.d(str2, "capture: add target for tuning " + Xb.E.a(surface4));
            builderA.addTarget(surface4);
        } else {
            Log.w(str2, "capture: tuning surface is not available!", new Object[0]);
        }
        if (this.f6790M == 175 && (c0996g = z4.f6870E) != null) {
            if (c0996g.f7434z5 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20984V3;
                if (c0996g.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                    c0996g.f7434z5 = Boolean.valueOf(num != null && num.intValue() == 1);
                } else {
                    c0996g.f7434z5 = Boolean.FALSE;
                }
            }
            if (c0996g.f7434z5.booleanValue()) {
                Surface surface5 = g02.f6535n;
                builderA.addTarget(surface5);
                LogK.d(str2, "capture: add target for preview " + Xb.E.a(surface5));
            }
        }
        z4.D1(builderA, 3);
        K.i(builderA, 3, z4.f6871F.f6521a);
        int i10 = z4.f6871F.f6521a.f6635V0;
        int i11 = C3232c.f27877a;
        switch (i10) {
            case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
            case -10:
            case SplitInstallErrorCode.SERVICE_DIED /* -9 */:
            case -7:
            case -6:
            case -5:
            case -3:
            case -2:
                Log.d(str2, "set third part snapshot to true", new Object[0]);
                MiCameraCompat.instance().applyThirdPartSnapshot(builderA, true);
            case -8:
            case -4:
            default:
                return builderA;
        }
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
        return "OfflineSingleYuvShot";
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
        String str;
        try {
            CaptureRequest.Builder builderJ = J();
            this.f6780B = a();
            A();
            if (C0998h.t2(this.b.f6870E) && (str = this.f6785G) != null) {
                K.m0(builderJ, this.b.f6870E, str);
            }
            CaptureRequest captureRequestBuild = builderJ.build();
            P0 p02 = new P0(this);
            O0.a.a("shotstill for camera " + this.b.f6950a, captureRequestBuild);
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            MIVICaptureManager.addListener(this.f6785G, this.f6793P);
            int iCapture = this.b.q().capture(captureRequestBuild, p02, this.f7442c);
            LogK.d(this.f7441a, "capture: sequenceId=" + iCapture);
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
