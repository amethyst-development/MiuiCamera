package P5;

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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class V0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f6845B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6846C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f6847D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f6848E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int[] f6849F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f6850G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f6851H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f6852I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f6853J;

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "QcomRawHdrFetcher";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f1  */
    @Override // P5.AbstractC1001i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        boolean zA0;
        int[] iArrG;
        this.f7490y = true;
        Z z4 = this.b;
        boolean z7 = z4.f6871F.f6521a.f6560C2;
        String str = this.f7441a;
        if (z7) {
            C0996g c0996g = z4.f6870E;
            if (c0996g != null) {
                boolean zI = Z.a.f().I();
                int i10 = 1 ^ (zI ? 1 : 0);
                zA0 = zI ? C0998h.A0(i10, 5, c0996g) : C0998h.A0(i10, 102, c0996g);
            }
            this.f7450m = zA0;
            this.f7451n = d(this.f6848E);
            Log.i(str, "prepare: anchorFrame = " + this.f7450m + ", soundTime = " + this.f7451n, new Object[0]);
            this.f7452o = z4.f6871F.f6521a.f6683h;
            this.f6852I = M.o(this.f7488w);
            Log.i(str, "prepare: isZslHdrEnable = " + this.f6852I, new Object[0]);
            byte[] bArrG = M.g(this.f7488w);
            if (!Z.a.f().K()) {
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.R() != null) {
                    iArrG = c3593b.e.R();
                } else {
                    boolean z11 = C3593b.f29847h;
                    iArrG = C3593b.C0436b.f29857a.e.G();
                }
            }
            e6.h hVar = new e6.h(bArrG, iArrG);
            this.f6845B = hVar.b;
            this.f6849F = hVar.f21619c;
            this.f6850G = M.f(this.f7488w);
            this.f6851H = M.e(this.f7488w);
            StringBuilder sb2 = new StringBuilder("prepare: scene = ");
            sb2.append(this.f6850G);
            sb2.append(",adrc = ");
            sb2.append(this.f6851H);
            sb2.append(",EvValue = ");
            int[] iArr = this.f6849F;
            sb2.append(iArr == null ? Arrays.toString(iArr) : null);
            Log.i(str, sb2.toString(), new Object[0]);
        }
        Log.d(str, "anchor frame do not enable", new Object[0]);
        zA0 = false;
        this.f7450m = zA0;
        this.f7451n = d(this.f6848E);
        Log.i(str, "prepare: anchorFrame = " + this.f7450m + ", soundTime = " + this.f7451n, new Object[0]);
        this.f7452o = z4.f6871F.f6521a.f6683h;
        this.f6852I = M.o(this.f7488w);
        Log.i(str, "prepare: isZslHdrEnable = " + this.f6852I, new Object[0]);
        byte[] bArrG2 = M.g(this.f7488w);
        if (!Z.a.f().K()) {
        }
        e6.h hVar2 = new e6.h(bArrG2, iArrG);
        this.f6845B = hVar2.b;
        this.f6849F = hVar2.f21619c;
        this.f6850G = M.f(this.f7488w);
        this.f6851H = M.e(this.f7488w);
        StringBuilder sb22 = new StringBuilder("prepare: scene = ");
        sb22.append(this.f6850G);
        sb22.append(",adrc = ");
        sb22.append(this.f6851H);
        sb22.append(",EvValue = ");
        int[] iArr2 = this.f6849F;
        sb22.append(iArr2 == null ? Arrays.toString(iArr2) : null);
        Log.i(str, sb22.toString(), new Object[0]);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            U0 u02 = new U0(this);
            CaptureRequest.Builder builderX = x();
            if (builderX == null) {
                Log.e(str, "startSessionCapture: null capture request builder", new Object[0]);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f6845B; i10++) {
                w(builderX, i10);
                arrayList.add(builderX.build());
            }
            PreProcessData preProcessDataR = r(builderX.build(), new BufferFormat(this.f7486u.getWidth(), this.f7486u.getHeight(), 32), C0998h.i(z4.f6870E));
            if (preProcessDataR != null) {
                u(preProcessDataR);
            }
            Log.i(str, "startSessionCapture: requestNum = " + arrayList.size(), new Object[0]);
            L3.l.g().c("algo_prepare_capture");
            L3.l.g().m("algo_device_capture");
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            this.f7489x = z4.q().captureBurst(arrayList, u02, this.f7442c) + "_" + hashCode();
            C0570h3.a(z4.hashCode(), this.f6845B);
        } catch (CameraAccessException e) {
            Log.e(str, e.getMessage(), new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalStateException e2) {
            Log.e(str, e2.getMessage(), new Object[0]);
            z4.c0(256);
        }
    }

    public final void w(CaptureRequest.Builder builder, int i10) {
        if (i10 > this.f6845B) {
            throw new RuntimeException(C0644w3.i("wrong request index ", i10));
        }
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, this.f6845B);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f6845B);
        MiCameraCompat.instance().applyHdrParameter(builder, Integer.valueOf(this.f6850G), Integer.valueOf(this.f6851H));
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMiHDRSR(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applyRawHDR(builder, true);
        MiCameraCompat.instance().applyZslHdrEnabled(builder, this.f6852I);
        int[] iArr = this.f6849F;
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iArr != null ? iArr[i10] : 0), false);
        Z z4 = this.b;
        if (C0998h.N2(z4.f6870E)) {
            MiCameraCompat.instance().applySnapshotReqInfo(builder, L.e(z4.f6870E, this.f7488w));
        }
    }

    public final CaptureRequest.Builder x() throws IllegalStateException, CameraAccessException {
        String strB;
        Z z4 = this.b;
        boolean z7 = z4.f6916v.b;
        String str = this.f7441a;
        if (z7) {
            Log.w(str, "camera device closed", new Object[0]);
            return null;
        }
        this.f7457t = z4.G();
        this.f6853J = z4.H();
        Log.i(str, "satCameraId=%d, physicalCameraId=%d", Integer.valueOf(this.f7457t), Integer.valueOf(this.f6853J));
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        int i10 = this.f7457t;
        G0 g02 = z4.f6868D;
        Surface surfaceO = g02.o(i10);
        builderA.addTarget(surfaceO);
        Size sizeD = Xb.E.d(g02.k(this.f7457t, z4.r2()));
        Log.i(str, String.format(Locale.ENGLISH, "add raw surface %s to capture request, size is: %s", surfaceO, sizeD), new Object[0]);
        Log.d(str, "previewCallbackType=0x%x", Integer.valueOf(z4.f6873H));
        int i11 = 1 == this.f7457t ? 3 : 513;
        Log.i(str, C0644w3.i("combinationMode: ", i11), new Object[0]);
        this.f7485A = q(sizeD, 35, i11);
        z4.D1(builderA, 3);
        this.f7449l = z4.f6871F.f6521a.a();
        C0996g c0996g = z4.f6870E;
        if (C0998h.t2(c0996g) && (strB = b()) != null) {
            K.m0(builderA, c0996g, strB);
        }
        return builderA;
    }
}
