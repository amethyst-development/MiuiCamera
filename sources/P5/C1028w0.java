package P5;

import A.C0644w3;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.MiCameraCompat;
import defpackage.C0491;
import j6.C2801f;
import java.util.Locale;
import w7.C3593b;
import w7.C3594c;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1028w0 extends AbstractC1013o0<byte[]> {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final /* synthetic */ int f7558F = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TotalCaptureResult f7559B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f7560C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NonNull
    public final v9.d f7561D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Surface f7562E;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        long j10 = C2801f.f23014a;
        C0491 c0491 = c3593b.e;
        if (j10 >= 6 || c0491.C0() <= 0) {
            c0491.getClass();
        }
    }

    public C1028w0(Z z4, Surface surface) {
        super(z4, null);
        this.f7560C = true;
        this.f7561D = v9.d.b;
        this.f7562E = surface;
    }

    public static void w(C1028w0 c1028w0, boolean z4, int i10) {
        Z z7 = c1028w0.b;
        z7.f6871F.i(false);
        z7.q0();
        if (-1 != i10) {
            AbstractC0984a.i iVar = c1028w0.f7444g;
            if (iVar != null) {
                iVar.onPictureTakenFinished(z4, 0L, 0);
            } else {
                Log.w(c1028w0.f7441a, "onRepeatingEnd: null picture callback", new Object[0]);
            }
            z7.A2(c1028w0, z4);
        }
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ParallelRepeating";
    }

    @Override // P5.AbstractC1013o0, P5.AbstractC1001i0
    @JacocoForceIgnore
    public final void j(Image image, int i10) {
        if (image != null) {
            image.close();
            Log.e(this.f7441a, "Iamge close Error", new Object[0]);
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        H h10 = this.b.f6871F.f6521a;
        if (!h10.f6582H0) {
            h10.f6582H0 = true;
        }
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Z z4 = this.b;
        StringBuilder sb2 = new StringBuilder("startSessionCapture: ");
        boolean z7 = this.f7560C;
        sb2.append(z7);
        String string = sb2.toString();
        String str = this.f7441a;
        LogK.i(str, string);
        if (z7) {
            L3.l.g().c("algo_prepare_capture");
        }
        try {
            C1026v0 c1026v0 = new C1026v0(this);
            CaptureRequest.Builder builderX = x();
            Surface surface = this.f7562E;
            if (surface != null) {
                builderX.addTarget(surface);
            }
            int repeatingRequest = z4.q().setRepeatingRequest(builderX.build(), c1026v0, this.f7442c);
            this.f7489x = repeatingRequest + "_" + hashCode();
            StringBuilder sb3 = new StringBuilder("repeating sequenceId: ");
            sb3.append(repeatingRequest);
            Log.d(str, sb3.toString(), new Object[0]);
        } catch (CameraAccessException e) {
            Log.w(str, e);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, "Failed to capture a still picture, IllegalArgument", e2);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, "Failed to capture burst, IllegalState", e4);
            z4.c0(256);
        }
    }

    public final CaptureRequest.Builder x() throws IllegalStateException, CameraAccessException {
        CaptureRequest.Builder builderA;
        Surface surfaceN;
        boolean z4 = C3594c.f29863i;
        Z z7 = this.b;
        String str = this.f7441a;
        if (!z4) {
            builderA = z7.f6916v.a(EnumC3628c.b, z7.f6871F.b);
        } else if (C0998h.C0(z7.f6870E)) {
            builderA = z7.f6916v.a(EnumC3628c.b, z7.f6871F.b);
            MiCameraCompat.instance().applyCShotFeatureCapture(builderA, true);
            MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
        } else {
            builderA = z7.f6916v.a(EnumC3628c.f30012a, z7.f6871F.b);
            Log.d(str, "applyPanoramaP2SEnabled true", new Object[0]);
            MiCameraCompat.instance().applyPanoramaP2SEnabled(builderA, true);
        }
        boolean zQ2 = z7.q2();
        G0 g02 = z7.f6868D;
        if (zQ2 || z7.U()) {
            int iG = z7.G();
            this.f7457t = iG;
            Surface surfaceK = g02.k(iG, z7.r2());
            Size sizeD = Xb.E.d(surfaceK);
            Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surfaceK, sizeD), new Object[0]);
            builderA.addTarget(surfaceK);
            int i10 = surfaceK == g02.n(0) ? 3 : 513;
            Log.d(str, C0644w3.i("combinationMode: ", i10), new Object[0]);
            this.f7485A = q(sizeD, 35, i10);
        } else {
            for (Surface surface : Y5.d.c(g02.m())) {
                if (surface != g02.n(15) && surface != g02.n(34) && surface != g02.n(16) && surface != g02.n(17)) {
                    Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.d(surface)), new Object[0]);
                    builderA.addTarget(surface);
                }
            }
            this.f7486u = z7.f6871F.f6521a.f6688i;
        }
        Surface surface2 = g02.f6535n;
        if (surface2 != null) {
            builderA.addTarget(surface2);
            Log.d(str, "add preview surface to capture request, size is: %s", Xb.E.d(surface2));
        } else {
            Log.w(str, "preview surface is null", new Object[0]);
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.B1() && (surfaceN = g02.n(17)) != null) {
            Log.d(str, "add tuning surface to capture request, size is: %s", Xb.E.d(surfaceN));
            builderA.addTarget(surfaceN);
        }
        K.h(builderA, ((Integer) z7.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z7.D1(builderA, 3);
        MiCameraCompat.instance().applyMfnrEnable(builderA, false);
        MiCameraCompat.instance().applyHDR(builderA, false);
        MiCameraCompat.instance().applySuperResolution(builderA, false);
        MiCameraCompat.instance().applyAiASDEnable(builderA, false);
        H h10 = z7.f6871F.f6521a;
        if (h10.f6771z1) {
            h10.f6771z1 = false;
        }
        C0996g c0996g = z7.f6870E;
        K.N(3, c0996g, h10, builderA);
        C1497p c1497p = new C1497p();
        c1497p.f13720a = "i:0";
        MiCameraCompat.instance().applyBeautyParameter(builderA, Wb.a.f9859a, c0996g.f7278f, c1497p);
        boolean z11 = C3594c.f29863i;
        if (z11 && C0998h.C0(c0996g)) {
            Log.d(str, "isBurstCaptureSupportRepeating: applyZsl false", new Object[0]);
            MiCameraCompat.instance().applyZsl(builderA, false);
        }
        if (z7.q2() && !z11) {
            K.w0(c0996g, builderA, false);
            K.p0(c0996g, builderA, false);
        }
        MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
        if (C0998h.C1(c0996g)) {
            MiCameraCompat.instance().applyBurstHint(builderA, 1);
        }
        if (c3593b.e.h() && c0996g.B0(d6.s.f21211C.b())) {
            MiCameraCompat.instance().applyCaptureInSensorZoomMode(builderA, 0);
        }
        if (com.android.camera.data.data.h.w0()) {
            d6.K.d(builderA, d6.s.f21281Q2, (byte) 1);
        }
        d6.K.d(builderA, d6.s.f21286R2, 1);
        return builderA;
    }
}
