package P5;

import A.B2;
import A.C0570h3;
import A.C0644w3;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.PreProcessData;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Locale;
import x9.C3627b;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class T0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f6836B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6837C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f6838D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f6839E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int[] f6840F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f6841G;

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "CVLENSFetcher";
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        boolean zA0;
        this.f7490y = true;
        Z z4 = this.b;
        boolean z7 = z4.f6871F.f6521a.f6560C2;
        C0996g c0996g = z4.f6870E;
        String str = this.f7441a;
        if (z7) {
            boolean zI = Z.a.f().I();
            int i10 = !zI ? 1 : 0;
            zA0 = zI ? C0998h.A0(i10, 5, c0996g) : C0998h.A0(i10, 102, c0996g);
            Log.i(str, A.O.b("anchorFrame = ", zA0), new Object[0]);
        } else {
            Log.d(str, "anchor frame do not enable", new Object[0]);
            zA0 = false;
        }
        this.f7450m = zA0;
        this.f7451n = d(this.f6839E);
        Log.i(str, "prepare: anchorFrame = " + this.f7450m + ", soundTime = " + this.f7451n, new Object[0]);
        this.f7452o = z4.f6871F.f6521a.f6683h;
        this.f6841G = M.o(this.f7488w);
        Log.i(str, "prepare: isZslHdrEnable = " + this.f6841G, new Object[0]);
        if (c0996g.f7082D2 == null) {
            int[] iArr = (int[]) d6.K.g(c0996g.d, C2215h.f21021d1, 47806);
            if (iArr == null) {
                iArr = new int[0];
            }
            c0996g.f7082D2 = iArr;
        }
        int[] iArr2 = c0996g.f7082D2;
        this.f6840F = iArr2;
        if (iArr2 != null) {
            Log.d(str, V1.A.g(new StringBuilder("prepare, MDEvList: "), this.f6840F), new Object[0]);
        }
        if (this.f6840F == null) {
            this.f6840F = new int[]{0, -24};
            Log.d(str, V1.A.g(new StringBuilder("prepare, default  MDEvList: "), this.f6840F), new Object[0]);
        }
        this.f6836B = this.f6840F.length;
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            S0 s02 = new S0(this);
            CaptureRequest.Builder builderX = x();
            if (builderX == null) {
                Log.e(str, "startSessionCapture: null capture request builder", new Object[0]);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f6836B; i10++) {
                w(builderX, i10);
                arrayList.add(builderX.build());
            }
            PreProcessData preProcessDataR = r(builderX.build(), new BufferFormat(this.f7486u.getWidth(), this.f7486u.getHeight(), 32), C0998h.i(z4.f6870E));
            if (preProcessDataR != null) {
                u(preProcessDataR);
            }
            L3.l.g().c("algo_prepare_capture");
            L3.l.g().m("algo_device_capture");
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            this.f7489x = z4.q().captureBurst(arrayList, s02, this.f7442c) + "_" + hashCode();
            C0570h3.a(z4.hashCode(), this.f6836B);
        } catch (CameraAccessException e) {
            Log.e(str, e.getMessage(), new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalStateException e2) {
            Log.e(str, e2.getMessage(), new Object[0]);
            z4.c0(256);
        }
    }

    public final void w(CaptureRequest.Builder builder, int i10) {
        if (i10 > this.f6836B) {
            throw new IllegalArgumentException(C0644w3.i("wrong request index ", i10));
        }
        Locale locale = Locale.ENGLISH;
        Log.d(this.f7441a, B2.e(i10, this.f6840F[i10], "applyCvLensParameter: request[", "].ev = "), new Object[0]);
        K.a(builder, true);
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f6840F[i10]), false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f6840F.length);
        MiCameraCompat.instance().applyMfnrEnable(builder, this.f6840F[i10] == 0);
        MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
    }

    public final CaptureRequest.Builder x() throws IllegalStateException, CameraAccessException {
        Z z4 = this.b;
        C3627b c3627b = z4.f6916v;
        boolean z7 = c3627b.b;
        String str = this.f7441a;
        if (z7) {
            Log.w(str, "camera device closed", new Object[0]);
            return null;
        }
        CaptureRequest.Builder builderA = c3627b.a(EnumC3628c.b, z4.f6871F.b);
        G0 g02 = z4.f6868D;
        builderA.addTarget(g02.f6535n);
        Surface surfaceN = g02.n(1);
        Surface surfaceN2 = g02.n(6);
        StringBuilder sbJ = A.N.j(str, "add surface getPreviewSurface = " + g02.f6535n, new Object[0], "add surface  mainSurface = ");
        sbJ.append(surfaceN.toString());
        StringBuilder sbJ2 = A.N.j(str, sbJ.toString(), new Object[0], "add surface subSufface = ");
        sbJ2.append(surfaceN2.toString());
        Log.d(str, sbJ2.toString(), new Object[0]);
        builderA.addTarget(surfaceN);
        builderA.addTarget(surfaceN2);
        Size sizeD = Xb.E.d(surfaceN);
        Log.i(str, String.format(Locale.ENGLISH, "add yuv surface %s to capture request, size is: %s", surfaceN, sizeD), new Object[0]);
        int i10 = 1 == this.f7457t ? 3 : 513;
        Log.i(str, C0644w3.i("combinationMode: ", i10), new Object[0]);
        this.f7485A = q(sizeD, 35, i10);
        z4.D1(builderA, 3);
        this.f7449l = z4.f6871F.f6521a.a();
        String strB = b();
        if (strB != null) {
            K.m0(builderA, z4.f6870E, strB);
        }
        return builderA;
    }
}
