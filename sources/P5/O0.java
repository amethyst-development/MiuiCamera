package P5;

import A.O1;
import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.util.Size;
import android.view.Surface;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.compat.MiCameraCompatBaseImpl;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import java.nio.ByteBuffer;
import java.util.Map;
import v3.C3477u;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class O0 extends J0 {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final Surface f6825S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f6826T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final boolean f6827U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f6828V;

    public O0(Z z4, boolean z7, Surface surface) {
        super(z4, null);
        this.f6825S = surface;
        this.f6827U = z7;
    }

    public static void J(O0 o02, boolean z4, int i10) {
        o02.getClass();
        String str = o02.f7441a;
        LogK.d(str, "onRepeatingEnd: " + z4);
        Z z7 = o02.b;
        z7.f6871F.i(false);
        z7.q0();
        if (-1 != i10) {
            AbstractC0984a.i iVar = o02.f7444g;
            if (iVar != null) {
                iVar.onPictureTakenFinished(z4, 0L, 0);
            } else {
                Log.w(str, "onRepeatingEnd: null picture callback", new Object[0]);
            }
            z7.A2(o02, z4);
            o02.f7442c.post(new O1(o02, 10));
        }
    }

    public final CaptureRequest.Builder K() throws IllegalStateException, CameraAccessException {
        Surface surface;
        Surface surface2;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        MiCameraCompat.instance().applyCShotFeatureCapture(builderA, true);
        MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
        boolean z7 = this.f6828V;
        G0 g02 = z4.f6868D;
        String str = this.f7441a;
        if (z7) {
            if (z4.r2()) {
                surface2 = g02.f6531j.get(Integer.valueOf(z4.H())).getSurface();
                Size sizeD = Xb.E.d(surface2);
                this.f7486u = sizeD;
                z4.f6871F.f6521a.e(sizeD);
            } else {
                surface2 = g02.f6526c.getSurface();
            }
            builderA.addTarget(surface2);
            LogK.d(str, "capture: add target for pic " + Xb.E.a(surface2));
        } else {
            if (z4.r2()) {
                surface = g02.f6530i.get(Integer.valueOf(z4.H())).getSurface();
                Size sizeD2 = Xb.E.d(surface);
                this.f7486u = sizeD2;
                z4.f6871F.f6521a.e(sizeD2);
            } else {
                surface = g02.f6525a.getSurface();
            }
            builderA.addTarget(surface);
            LogK.d(str, "capture: add target for pic " + Xb.E.a(surface));
            Surface surface3 = g02.e.getSurface();
            if (surface3 != null) {
                LogK.d(str, "capture: add target for tuning " + Xb.E.a(surface3));
                builderA.addTarget(surface3);
            } else {
                Log.w(str, "capture: tuning surface is not available!", new Object[0]);
            }
        }
        Surface surface4 = g02.f6535n;
        builderA.addTarget(surface4);
        LogK.d(str, "capture: add target for preview " + Xb.E.a(surface4));
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 4);
        MiCameraCompat.instance().applyMfnrEnable(builderA, false);
        MiCameraCompat.instance().applyHDR(builderA, false);
        MiCameraCompat.instance().applySuperResolution(builderA, false);
        MiCameraCompat.instance().applyAiASDEnable(builderA, false);
        H h10 = z4.f6871F.f6521a;
        if (h10.f6771z1) {
            h10.f6771z1 = false;
        }
        C1497p c1497p = new C1497p();
        c1497p.f13720a = "i:0";
        MiCameraCompatBaseImpl miCameraCompatBaseImplInstance = MiCameraCompat.instance();
        Map<String, d6.J<CaptureRequest.Key<Integer>>> map = Wb.a.f9859a;
        C0996g c0996g = z4.f6870E;
        miCameraCompatBaseImplInstance.applyBeautyParameter(builderA, map, c0996g.f7278f, c1497p);
        MiCameraCompat.instance().applyZsl(builderA, false);
        StringBuilder sb2 = new StringBuilder("generateRequestBuilder: isCaptureDownScene: ");
        boolean z10 = this.f6827U;
        sb2.append(z10);
        Log.d(str, sb2.toString(), new Object[0]);
        d6.K.e(builderA, d6.s.f21249J3, Byte.valueOf(z10 ? (byte) 1 : (byte) 0));
        MiCameraCompat.instance().applyAiASDEnable(builderA, false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
        if (C0998h.C1(c0996g)) {
            MiCameraCompat.instance().applyBurstHint(builderA, 1);
        }
        AbstractC0984a.i iVar = this.f7444g;
        if (this.f6826T == null && iVar != null && (iVar instanceof C3477u.b)) {
            String strA = ((C3477u.b) iVar).a();
            String strSubstring = strA.substring(0, strA.lastIndexOf("BURST") + 5);
            this.f6826T = strSubstring;
            K.m0(builderA, c0996g, strSubstring);
            Log.d(str, "generateRequestBuilder: baseBurstTile: " + this.f6826T, new Object[0]);
        }
        d6.K.d(builderA, d6.s.f21286R2, 1);
        return builderA;
    }

    public final void L(P9.o oVar) {
        String str = this.f7441a;
        Log.i(str, "onImageReceived[FINAL]: ParallelTaskData: " + oVar + ", timestamp: " + oVar.e + ", savePath: " + oVar.f7786q + ", frameNumber: " + oVar.f7759b0, new Object[0]);
        I(oVar.f7768h, oVar);
        StringBuilder sb2 = new StringBuilder("onImageReceived[FINAL]: dataLen: ");
        byte[] bArr = oVar.f7772j;
        sb2.append(bArr == null ? "null" : Integer.valueOf(bArr.length));
        sb2.append(", timeStamp: ");
        sb2.append(oVar.e);
        StringBuilder sbJ = A.N.j(str, sb2.toString(), new Object[0], "onImageReceived[FINAL]: path: ");
        sbJ.append(oVar.f7786q);
        LogK.d(str, sbJ.toString());
        oVar.j(oVar.f7772j);
        l4.j jVar = this.f7445h;
        if (jVar == null) {
            Log.w(str, "onImageReceived[FINAL]: null parallel callback", new Object[0]);
            return;
        }
        jVar.p(oVar, oVar.f7768h, null, null, null);
        OfflineImageDataZipper.getInstance().removeParallelTaskData(oVar.e);
        MIVICaptureManager.removeJpegListener(oVar.f7759b0, oVar.f7753W);
    }

    @Override // P5.AbstractC1001i0
    public final long e() {
        return this.f7456s;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "OfflineRepeatingShot";
    }

    @Override // P5.J0, P5.AbstractC1013o0, P5.AbstractC1001i0
    public final void j(Image image, int i10) {
        byte[] bArr;
        if (!this.f6828V) {
            super.j(image, i10);
            return;
        }
        String str = "onImageReceived: " + image.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + image.getHeight() + " resultType=" + i10 + " imageformat =" + image.getFormat();
        String str2 = this.f7441a;
        LogK.d(str2, str);
        if (i10 == 0) {
            P9.o parallelTaskData = OfflineImageDataZipper.getInstance().getParallelTaskData(image.getTimestamp());
            if (parallelTaskData == null) {
                image.close();
                Log.e(str2, "onImageReceived[FINAL]: parallelTaskData is null", new Object[0]);
                return;
            }
            Image.Plane[] planes = image.getPlanes();
            if (planes.length > 0) {
                ByteBuffer buffer = planes[0].getBuffer();
                bArr = new byte[buffer.remaining()];
                buffer.get(bArr);
            } else {
                bArr = null;
            }
            image.close();
            parallelTaskData.a(i10, bArr);
            if (parallelTaskData.f7738G) {
                Log.w(str2, "onImageReceived[FINAL]: data is abandoned", new Object[0]);
            } else {
                L(parallelTaskData);
            }
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        Z z4 = this.b;
        H h10 = z4.f6871F.f6521a;
        if (!h10.f6582H0) {
            h10.f6582H0 = true;
        }
        this.f6828V = C0998h.m2(z4.f6870E);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Log.d(str, "startSessionCapture: ", new Object[0]);
        Z z4 = this.b;
        z4.j0();
        try {
            N0 n02 = new N0(this);
            CaptureRequest.Builder builderK = K();
            Surface surface = this.f6825S;
            if (surface != null) {
                builderK.addTarget(surface);
            }
            O0.a.a("mtk mivi repeating for camera ".concat(z4.f6916v.c()), builderK.build());
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().c("shot_prepare_capture");
            LogK.i(str, "burst: sequenceId=" + z4.q().setRepeatingRequest(builderK.build(), n02, this.f7442c));
            this.f7456s = System.currentTimeMillis();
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
}
