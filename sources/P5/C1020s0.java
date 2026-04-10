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

/* JADX INFO: renamed from: P5.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1020s0 extends AbstractC1013o0<byte[]> {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f7530J = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TotalCaptureResult f7531B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7532C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f7533D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7534E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f7535F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f7536G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @NonNull
    public final v9.d f7537H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Surface f7538I;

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

    public C1020s0(Z z4, int i10, Surface surface) {
        super(z4, null);
        this.f7532C = true;
        this.f7535F = i10;
        this.f7537H = v9.d.b;
        this.f7538I = surface;
    }

    public static void w(C1020s0 c1020s0, boolean z4, int i10) {
        Z z7 = c1020s0.b;
        z7.f6871F.i(false);
        z7.q0();
        if (-1 != i10) {
            AbstractC0984a.i iVar = c1020s0.f7444g;
            if (iVar != null) {
                iVar.onPictureTakenFinished(z4, 0L, 0);
            } else {
                Log.w(c1020s0.f7441a, "onRepeatingEnd: null picture callback", new Object[0]);
            }
            z7.A2(c1020s0, z4);
        }
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ParallelCShotBurst";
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
        int i10 = this.f7536G;
        int i11 = this.f7535F;
        if (i10 >= i11) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("startSessionCapture: ");
        sb2.append(this.f7532C);
        sb2.append("  isSupportP2done: ");
        Z z4 = this.b;
        sb2.append(C0998h.r2(z4.f6870E));
        String string = sb2.toString();
        String str = this.f7441a;
        LogK.i(str, string);
        if (this.f7532C) {
            L3.l.g().c("algo_prepare_capture");
        }
        if (!C0998h.r2(z4.f6870E)) {
            z4.j0();
        }
        try {
            C1018r0 c1018r0 = new C1018r0(this);
            CaptureRequest.Builder builderX = x();
            Surface surface = this.f7538I;
            if (surface != null) {
                builderX.addTarget(surface);
            }
            int i12 = this.f7532C ? 3 : 1;
            this.f7532C = false;
            for (int i13 = 0; i13 < i12; i13++) {
                int iCapture = z4.q().capture(builderX.build(), c1018r0, this.f7442c);
                int i14 = this.f7536G + 1;
                this.f7536G = i14;
                this.f7533D = iCapture;
                if (i14 == i11) {
                    this.f7534E = iCapture;
                    Log.d(str, "mtk cshot repeating latestSequenceId: " + this.f7534E, new Object[0]);
                }
                Log.d(str, "mtk cshot repeating sequenceId: " + iCapture + " captureRequestNum=" + this.f7536G, new Object[0]);
            }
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
        Surface surfaceN;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        if (C3594c.f29863i) {
            MiCameraCompat.instance().applyCShotFeatureCapture(builderA, true);
            MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
        }
        boolean zQ2 = z4.q2();
        G0 g02 = z4.f6868D;
        String str = this.f7441a;
        if (zQ2 || z4.U()) {
            int iG = z4.G();
            this.f7457t = iG;
            Surface surfaceK = g02.k(iG, z4.r2());
            Size sizeD = Xb.E.d(surfaceK);
            Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surfaceK, sizeD), new Object[0]);
            builderA.addTarget(surfaceK);
            int i10 = surfaceK == g02.n(0) ? 3 : 513;
            Log.d(str, C0644w3.i("combinationMode: ", i10), new Object[0]);
            this.f7485A = q(sizeD, 35, i10);
        } else {
            for (Surface surface : Y5.d.c(g02.m())) {
                if (surface != g02.n(15) && g02.n(34) != surface && surface != g02.n(16) && surface != g02.n(17)) {
                    Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.d(surface)), new Object[0]);
                    builderA.addTarget(surface);
                }
            }
            this.f7486u = z4.f6871F.f6521a.f6688i;
        }
        C0996g c0996g = z4.f6870E;
        if (!C0998h.r2(c0996g)) {
            builderA.addTarget(g02.f6535n);
        }
        if (C3593b.C0436b.f29857a.B1() && (surfaceN = g02.n(17)) != null) {
            Log.d(str, "add tuning surface to capture request, size is: %s", Xb.E.d(surfaceN));
            builderA.addTarget(surfaceN);
        }
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 3);
        MiCameraCompat.instance().applyMfnrEnable(builderA, false);
        MiCameraCompat.instance().applyHDR(builderA, false);
        MiCameraCompat.instance().applySuperResolution(builderA, false);
        MiCameraCompat.instance().applyAiASDEnable(builderA, false);
        H h10 = z4.f6871F.f6521a;
        if (h10.f6771z1) {
            h10.f6771z1 = false;
        }
        K.N(3, c0996g, h10, builderA);
        C1497p c1497p = new C1497p();
        c1497p.f13720a = "i:0";
        MiCameraCompat.instance().applyBeautyParameter(builderA, Wb.a.f9859a, c0996g.f7278f, c1497p);
        if (!C0998h.r2(c0996g)) {
            Log.d(str, "not isSupportP2done: applyZsl false", new Object[0]);
            MiCameraCompat.instance().applyZsl(builderA, false);
        }
        if (z4.q2() && !C3594c.f29863i) {
            K.w0(c0996g, builderA, false);
            K.p0(c0996g, builderA, false);
        }
        MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
        if (C0998h.C1(c0996g)) {
            MiCameraCompat.instance().applyBurstHint(builderA, 1);
        }
        if (com.android.camera.data.data.h.w0()) {
            d6.K.d(builderA, d6.s.f21281Q2, (byte) 1);
        }
        d6.K.d(builderA, d6.s.f21286R2, 1);
        return builderA;
    }
}
