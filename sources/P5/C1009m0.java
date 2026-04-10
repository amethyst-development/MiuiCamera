package P5;

import A.C0570h3;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.ArrayList;
import java.util.Locale;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1009m0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public e6.t f7473B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f7474C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f7475D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7476E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f7477F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f7478G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f7479H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f7480I;

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ShotDualRawBokeh";
    }

    @Override // P5.AbstractC1001i0
    public final boolean h() {
        return this.f7491z != -1;
    }

    @Override // P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public final void i() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(true, this.f7450m, false, false, this.f7455r));
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        this.f7490y = true;
        f0.t0 t0Var = (f0.t0) Z.a.i().v(f0.t0.class);
        if (t0Var != null) {
            this.f7473B = t0Var.d;
            Log.d(this.f7441a, "prepare: " + this.f7473B.toString(), new Object[0]);
        } else {
            byte[] bArrI = M.i(this.f7488w);
            String strA = Wb.f.a("camera.debug.superlowlight");
            boolean z4 = C3593b.f29847h;
            this.f7473B = e6.t.a(bArrI, strA, C3593b.C0436b.f29857a.e.P0(Z.a.f().K()));
            Log.d(this.f7441a, "prepare: " + this.f7473B.toString() + ", debugEv = " + strA, new Object[0]);
        }
        int i10 = this.f7473B.f21646a;
        this.f7474C = i10;
        this.f7475D = i10;
        Z z7 = this.b;
        H h10 = z7.f6871F.f6521a;
        this.f7479H = z7.e2(h10.c());
        this.f7480I = this.b.f2(h10.c());
        this.f7452o = h10.f6683h;
        this.f7450m = false;
        this.f7453p = false;
        int iD = d(this.f7478G);
        this.f7451n = iD;
        String str = this.f7441a;
        Locale locale = Locale.ENGLISH;
        Log.d(str, "prepare: captureNum=" + this.f7474C + " anchor=" + this.f7450m + " soundTime=" + iD, new Object[0]);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Z z4 = this.b;
        String str = this.f7441a;
        try {
            C1007l0 c1007l0 = new C1007l0(this);
            CaptureRequest.Builder builderX = x();
            ArrayList arrayList = new ArrayList();
            Log.d(str, "startSessionCapture: sequenceNum = " + this.f7474C, new Object[0]);
            for (int i10 = 0; i10 < this.f7474C; i10++) {
                w(builderX, i10);
                arrayList.add(builderX.build());
            }
            Log.d(str, "startSessionCapture: requestNum = " + arrayList.size(), new Object[0]);
            this.f7489x = z4.q().captureBurst(arrayList, c1007l0, this.f7442c) + "_" + hashCode();
            C0570h3.a(z4.hashCode(), this.f7474C);
        } catch (CameraAccessException e) {
            Log.e(str, "Failed to captureBurst, CameraAccessException", e);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, "Failed to captureBurst, IllegalArgument", e2);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, "Failed to captureBurst, IllegalState", e4);
            z4.c0(256);
        }
    }

    public final void w(CaptureRequest.Builder builder, int i10) {
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f7473B.b[i10]), false);
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7474C);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7475D);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, false);
        K.x0(this.b.f6870E, builder, true);
    }

    public final CaptureRequest.Builder x() throws IllegalStateException, CameraAccessException {
        String strB;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        G0 g02 = z4.f6868D;
        Surface surface = g02.f6535n;
        if (surface != null) {
            builderA.addTarget(surface);
        }
        Surface surfaceN = g02.n(32);
        if (surfaceN == null) {
            throw new RuntimeException("main raw surface is null");
        }
        builderA.addTarget(surfaceN);
        Surface surfaceN2 = g02.n(33);
        if (surfaceN2 == null) {
            throw new RuntimeException("sub raw surface is null");
        }
        builderA.addTarget(surfaceN2);
        z4.D1(builderA, 3);
        K.i(builderA, 3, z4.f6871F.f6521a);
        this.f7449l = z4.f6871F.f6521a.a();
        C0996g c0996g = z4.f6870E;
        if (C0998h.t2(c0996g) && (strB = b()) != null) {
            K.m0(builderA, c0996g, strB);
        }
        this.f7486u = z4.f6871F.f6521a.f6688i;
        return builderA;
    }
}
