package P5;

import P5.AbstractC0984a;
import V0.c;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.gl.texture.CameraNativeTool;
import defpackage.C0491;
import java.io.File;
import w7.C3593b;
import w7.C3594c;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends AbstractC1001i0<P9.o> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CaptureResult f6506A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public P9.i f6507B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f6508C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public P9.o f6510v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6511w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TotalCaptureResult f6512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6513y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6514z;

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2ShotStill";
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r3.f7780n != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r3.f7774k != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (r3.f7778m != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008f, code lost:
    
        if (r3.f7776l != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0094, code lost:
    
        if (r3.f7772j != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0096, code lost:
    
        com.android.camera.log.Log.e(r1, A.C0644w3.i("image has been filled ", r15), new java.lang.Object[0]);
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        return;
     */
    @Override // P5.AbstractC1001i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Image image, int i10) {
        byte[] bArrH;
        boolean zF;
        AbstractC0984a.i iVar = this.f7444g;
        String str = this.f7441a;
        if (iVar == null || this.f6510v == null) {
            Log.w(str, "onImageReceived: something wrong happened when image received: " + image.getTimestamp() + " callback = " + iVar + " mCurrentParallelTaskData = " + this.f6510v, new Object[0]);
            image.close();
            return;
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        Z z4 = this.b;
        if (iB == 173 && Z.a.f().K() && z4.f6871F.f6521a.f6635V0 == 0) {
            z4.z2(this, true);
        }
        if (iVar.onPictureTakenImageConsumed(image, this.f6512x)) {
            image.close();
            iVar.onPictureTakenFinished(true, this.f6510v.e, 0);
            return;
        }
        if (0 == this.f6510v.e) {
            Log.w(str, "onImageReceived: image arrived first", new Object[0]);
            this.f6510v.e = image.getTimestamp();
        }
        if (this.f6510v.e != image.getTimestamp()) {
            P9.o oVar = this.f6510v;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 6) {
                                oVar.getClass();
                            }
                        }
                    }
                }
            }
        }
        Log.d(str, "onImageReceived mCurrentParallelTaskData timestamp:" + this.f6510v.e + " image timestamp:" + image.getTimestamp(), new Object[0]);
        if (C3594c.f29866l && this.f6508C) {
            this.f6507B.a(this.f6510v, image, 0, false, c.a.f8872a.a());
            bArrH = r9.e.g(image, CameraNativeTool.isNv21(image.getHardwareBuffer()));
        } else {
            bArrH = r9.e.h(image);
        }
        StringBuilder sb2 = new StringBuilder("onImageReceived: dataLen=");
        sb2.append(bArrH == null ? "null" : Integer.valueOf(bArrH.length));
        sb2.append(" resultType = ");
        sb2.append(i10);
        sb2.append(" timeStamp=");
        sb2.append(image.getTimestamp());
        sb2.append(" holder=");
        sb2.append(hashCode());
        Log.d(str, sb2.toString(), new Object[0]);
        image.close();
        this.f6510v.a(i10, bArrH);
        if (this.f6513y) {
            P9.o oVar2 = this.f6510v;
            zF = oVar2.f7760c != 14 ? !(!oVar2.f() || this.f6512x == null) : !(!oVar2.g("RAW") || this.f6512x == null);
        } else {
            zF = this.f6510v.f();
        }
        if (zF) {
            if (this.f6511w) {
                p(this.f6510v, null, null);
                P9.o oVar3 = this.f6510v;
                if (oVar3.f7760c != 14) {
                    iVar.onPictureTakenFinished(true, oVar3.e, 0);
                    return;
                }
                return;
            }
            P9.o oVar4 = this.f6510v;
            if (oVar4.f7760c != 14) {
                iVar.onPictureTakenFinished(true, oVar4.e, 0);
            }
            P9.o oVar5 = this.f6510v;
            TotalCaptureResult totalCaptureResult = this.f6512x;
            C0996g c0996g = z4.f6870E;
            p(oVar5, totalCaptureResult, c0996g != null ? c0996g.d : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    @Override // P5.AbstractC1001i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        Z z4 = this.b;
        G g2 = z4.f6871F;
        H h10 = g2.f6521a;
        this.f7452o = h10.f6683h;
        if (h10.f6734r1) {
            g2.i(true);
        }
        if (C3594c.f29866l && this.f6508C) {
            this.f6513y = true;
        }
        int i10 = z4.f6871F.f6521a.f6635V0;
        if (i10 == -3) {
            this.f6509u = true;
            this.f6511w = true;
        } else if (i10 == -2) {
            this.f6511w = true;
        } else if (i10 == 1) {
            this.f6513y = true;
            this.f6514z = true;
        } else if (i10 == 2) {
            this.f6509u = true;
        } else if (i10 == 14) {
        }
        this.f7451n = d(0);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            P9.o oVarA = a();
            this.f6510v = oVarA;
            if (oVarA == null) {
                Log.w(str, "startSessionCapture: null task data", new Object[0]);
                return;
            }
            H h10 = z4.f6871F.f6521a;
            boolean z7 = h10.f6632U0;
            if (oVarA.f7757a != z7) {
                oVarA.f7757a = z7;
            }
            boolean z10 = h10.f6549A1;
            if (oVarA.b != z10) {
                oVarA.b = z10;
            }
            String str2 = oVarA.f7786q;
            if (str2 != null) {
                this.f6510v.d = l4.C.t(Xb.t.g(new File(str2)));
            }
            B0 b02 = new B0(this);
            CaptureRequest.Builder builderO = o();
            O0.a.a("shotstill for camera " + z4.f6950a, builderO.build());
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            z4.q().capture(builderO.build(), b02, this.f7442c);
        } catch (CameraAccessException e) {
            Log.w(str, e);
            Log.e(str, "Cannot capture a still picture", new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, "Failed to capture a still picture, IllegalArgument", e2);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, "Failed to capture a still picture, IllegalState", e4);
            z4.c0(256);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder o() throws IllegalStateException, CameraAccessException {
        boolean zBooleanValue;
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        int i10 = z4.f6871F.f6521a.f6635V0;
        C0996g c0996g = z4.f6870E;
        G0 g02 = z4.f6868D;
        String str = this.f7441a;
        if (i10 == 14) {
            Surface surfaceN = g02.n(1);
            if (surfaceN != null) {
                builderA.addTarget(surfaceN);
                Log.d(str, "parallel size=" + Xb.E.d(surfaceN), new Object[0]);
            }
            MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
            if (C0998h.t2(c0996g)) {
                String strB = b();
                this.f6510v.f7753W = strB;
                if (strB != null) {
                    K.m0(builderA, c0996g, strB);
                }
            }
        } else {
            if (C3594c.f29866l && this.f6508C) {
                g02.getClass();
                throw null;
            }
            ImageReader imageReader = g02.f6525a;
            builderA.addTarget(imageReader.getSurface());
            Log.d(str, "size=" + imageReader.getWidth() + "x" + imageReader.getHeight(), new Object[0]);
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.z1() && z4.f6871F.f6521a.f6559C1 != 3 && (!g() || F3.f.T().f() == z4.f6950a)) {
            builderA.addTarget(g02.f6535n);
        }
        if ((z4.f6874I & 1) != 0) {
            builderA.addTarget(g02.f6533l.getSurface());
        }
        if (this.f6509u) {
            builderA.addTarget(g02.f6537p.getSurface());
            builderA.addTarget(g02.f6538q.getSurface());
        }
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 3);
        if (com.android.camera.data.data.j.Z()) {
            if (C3594c.f29863i) {
                Log.d(str, "enable remosaic capture hint", new Object[0]);
                MiCameraCompat.instance().applyRemosaicHint(builderA, true);
            }
            Log.d(str, "apply remosaic capture request: true", new Object[0]);
            MiCameraCompat.instance().applyRemosaicEnabled(builderA, true);
        }
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (c0491.h7() && z4.W()) {
            z4.j0();
        }
        boolean z10 = L.f6802a;
        CaptureResult captureResult = this.f6506A;
        if (captureResult == null || c0996g == null) {
            Log.w("CaptureResultParser", "isSwMfnrDisabled, capture result is null", new Object[0]);
        } else {
            d6.J<CaptureResult.Key<Boolean>> j10 = d6.I.f20705D;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.j(captureResult, j10, 57005);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                if (zBooleanValue) {
                    MiCameraCompat.instance().applySwMfnrEnable(builderA, false);
                }
                if (z4.f6871F.f6521a.f6697j3) {
                    MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
                }
                return builderA;
            }
            Log.w("CaptureResultParser", "isSwMfnrDisabled, tag not define", new Object[0]);
        }
        zBooleanValue = false;
        if (zBooleanValue) {
        }
        if (z4.f6871F.f6521a.f6697j3) {
        }
        return builderA;
    }

    public final void p(P9.o oVar, @Nullable CaptureResult captureResult, @Nullable CameraCharacteristics cameraCharacteristics) {
        l4.j jVar = this.f7445h;
        String str = this.f7441a;
        if (jVar == null) {
            Log.w(str, "notifyResultData: null parallel callback", new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        P9.o oVar2 = this.f6510v;
        oVar2.f7790s = this.f7446i;
        if (oVar2.f7760c == 14) {
            jVar.p(oVar, captureResult, cameraCharacteristics, "RAW", null);
        } else {
            jVar.p(oVar, captureResult, cameraCharacteristics, null, null);
        }
        Log.d(str, V1.A.d(System.currentTimeMillis() - jCurrentTimeMillis, "mJpegCallbackFinishTime = ", "ms"), new Object[0]);
    }
}
