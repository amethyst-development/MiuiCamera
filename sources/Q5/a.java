package Q5;

import A.C0570h3;
import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
import A.C0649x3;
import A.O;
import Eg.E0;
import P5.AbstractC0984a;
import P5.AbstractC1013o0;
import P5.C0996g;
import P5.C0998h;
import P5.H;
import P5.N;
import P5.W0;
import P5.Z;
import P5.a1;
import Xb.E;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.android.camera.b;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.PreProcessData;
import com.xiaomi.protocol.ICustomCaptureResult;
import d6.K;
import d6.s;
import e0.q;
import f0.C2292E;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r9.C3230a;
import v9.C3497a;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a1 f8000B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f8001C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f8002D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f8003E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Size f8004F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f8005G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f8006H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f8007I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f8008J;

    /* JADX INFO: renamed from: Q5.a$a, reason: collision with other inner class name */
    public static class C0090a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f8009a;
        public b b;

        public static ICustomCaptureResult a(TotalCaptureResult totalCaptureResult, a aVar) {
            CaptureResult captureResult;
            CaptureResult captureResult2;
            ICustomCaptureResult iCustomCaptureResultA = C3230a.a(totalCaptureResult, aVar.f7489x);
            Map<String, CaptureResult> physicalCameraResults = totalCaptureResult.getPhysicalCameraResults();
            if (physicalCameraResults != null) {
                int i10 = aVar.f8001C;
                if (i10 != -1 && (captureResult2 = physicalCameraResults.get(String.valueOf(i10))) != null) {
                    iCustomCaptureResultA.setMainPhysicalResult(C3230a.b(captureResult2));
                }
                int i11 = aVar.f8002D;
                if (i11 != -1 && (captureResult = physicalCameraResults.get(String.valueOf(i11))) != null) {
                    iCustomCaptureResultA.setSubPhysicalResult(C3230a.b(captureResult));
                }
            }
            return iCustomCaptureResultA;
        }

        public final P9.o b(long j10, AbstractC0984a.i iVar, CaptureRequest captureRequest) {
            boolean z4;
            int i10;
            a aVar = this.f8009a;
            Z z7 = aVar.b;
            int i11 = z7.f6950a;
            H h10 = z7.f6871F.f6521a;
            P9.o oVar = new P9.o(aVar.f7449l, j10, h10.f6650Z0, i11, h10.f6635V0);
            oVar.f7733B = aVar.f8000B.f6992g.f7018c;
            oVar.f7791s0 = E0.e();
            oVar.l(EffectController.q().c());
            oVar.m(EffectController.q().w());
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            boolean z10 = c2292e.f21757f;
            String str = aVar.f7441a;
            if (z10) {
                oVar.f7785p0 = c2292e.b;
                LogC.v(str, "onCaptureStarted setDefaultFNumbersList " + Arrays.toString(c2292e.b), new Object[0]);
            }
            C3497a c3497a = aVar.f7455r;
            if (c3497a != null) {
                oVar.f7771i0 = c3497a;
            }
            if (C0998h.t2(aVar.b.f6870E)) {
                oVar.f7753W = aVar.b();
            }
            a1 a1Var = aVar.f8000B;
            if (a1Var.f6991f == 1) {
                oVar.f7761c0 = v.t();
                boolean z11 = !aVar.f8000B.f6990c && aVar.f7450m && ((i10 = aVar.f7451n) == 1 || i10 == 2);
                Boolean bool = (Boolean) K.i(captureRequest, s.f21451y, K.f20871a);
                if (bool == null || !bool.booleanValue()) {
                    oVar.f7802y = false;
                } else {
                    oVar.f7802y = true;
                }
                oVar.f7762d0 = aVar.f8000B.f6992g.f7021h && Z.a.f().I();
                if (aVar.f8000B.f6992g.f7022i && C0998h.G2(aVar.b.f6870E)) {
                    oVar.f7773j0 = true;
                }
                z4 = z11;
            } else {
                boolean z12 = !a1Var.f6990c && aVar.f7450m && aVar.f7451n == 1;
                oVar.f7745O = a1Var.f6992g.f7028o;
                Z z13 = aVar.b;
                if (z13.f6871F.f6521a.f6712n == null) {
                    C0996g c0996g = z13.f6870E;
                    List<Size> listB0 = c0996g.b0(32, c0996g.b);
                    q qVarF = Z.a.f();
                    Log.w(str, C0644w3.j("onCaptureStarted, sensor raw size is null then get it again, size: ", C0649x3.f(qVarF.B(qVarF.f21573r), listB0)), new Object[0]);
                }
                z4 = z12;
            }
            Size size = aVar.f7486u;
            N n5 = new N();
            n5.b = size;
            n5.f6806c = 0;
            W0 w02 = new W0(aVar.f7443f, aVar.f7450m, z4, false, aVar.f7455r);
            w02.f6857f = aVar.f8000B.f6990c;
            n5.f6805a = w02;
            n5.f6806c = aVar.f7457t;
            P9.o oVarOnCaptureStart = iVar.onCaptureStart(oVar, n5);
            Log.v(str, "onCaptureStarted: parallelTaskData: " + oVarOnCaptureStart);
            oVarOnCaptureStart.f7758a0 = aVar.f7489x;
            oVarOnCaptureStart.L = aVar.f8000B.f6992g.f7019f;
            oVarOnCaptureStart.f7732A = aVar.f8008J;
            return oVarOnCaptureStart;
        }

        public final void c() {
            a aVar = this.f8009a;
            a1 a1Var = aVar.f8000B;
            if (a1Var.f6992g.f7018c > 1 && !a1Var.f6990c) {
                if (!Z.a.i().E() && (!aVar.f7450m || aVar.f7451n != 2)) {
                    Log.d(aVar.f7441a, "not delay sound when multi frame end", new Object[0]);
                    return;
                }
                AbstractC0984a.i iVar = aVar.f7444g;
                if (iVar != null) {
                    W0 w02 = new W0(aVar.f7443f, aVar.f7450m, aVar.f7451n == 2, false, aVar.f7455r);
                    w02.f6857f = aVar.f8000B.f6990c;
                    iVar.onCaptureShutter(w02);
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
            super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
            Log.e(this.f8009a.f7441a, "onCaptureBufferLost: fn: " + j10 + ",target = " + surface, new Object[0]);
            b bVar = this.b;
            if (bVar != null) {
                bVar.getClass();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            a aVar = this.f8009a;
            aVar.f8007I++;
            String str = aVar.f7441a;
            Log.i(str, "onCaptureCompleted: " + aVar.f8007I + "/" + aVar.f8000B.f6992g.f7018c, new Object[0]);
            aVar.f7454q = aVar.F();
            aVar.l(totalCaptureResult, aVar.f8000B.f6990c);
            int i10 = aVar.f8000B.f6991f;
            b bVar = this.b;
            if (i10 == 1) {
                aVar.b.z2(aVar, true);
                ICustomCaptureResult iCustomCaptureResultA = a(totalCaptureResult, aVar);
                try {
                    aVar.b.f6871F.f6521a.getClass();
                    iCustomCaptureResultA.getResults().set(s.f21310W2.a(), (Object) null);
                } catch (Exception unused) {
                    Log.w(str, "metadata set dxo_asd_scene fail!", new Object[0]);
                }
                if (bVar != null) {
                    bVar.a();
                }
                b.c.f12763a.a().l(iCustomCaptureResultA, true);
                return;
            }
            ICustomCaptureResult iCustomCaptureResultA2 = a(totalCaptureResult, aVar);
            boolean z4 = aVar.f8007I == 1;
            if (bVar != null) {
                bVar.a();
            }
            b.c.f12763a.a().l(iCustomCaptureResultA2, z4);
            if (aVar.f8000B.f6992g.f7018c == aVar.f8007I) {
                c();
                aVar.b.z2(aVar, true);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        @JacocoForceIgnore
        public final void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
            a aVar = this.f8009a;
            Log.e(aVar.f7441a, "onCaptureFailed: " + captureFailure.getReason() + ", frameNumber=" + captureFailure.getFrameNumber(), new Object[0]);
            if (aVar.f8000B.f6991f != 1) {
                c();
            }
            aVar.b.z2(aVar, false);
            if (aVar.f7491z != -1) {
                b.c.f12763a.a().m(captureFailure.getReason(), aVar.f7491z);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
            super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
            a aVar = this.f8009a;
            aVar.l(captureResult, aVar.f8000B.f6990c);
            b bVar = this.b;
            if (bVar != null) {
                bVar.getClass();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        @JacocoForceIgnore
        public final void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
            super.onCaptureSequenceAborted(cameraCaptureSession, i10);
            a aVar = this.f8009a;
            Log.e(aVar.f7441a, C0644w3.i("onCaptureSequenceAborted: sequenceId ", i10), new Object[0]);
            aVar.b.z2(aVar, false);
            aVar.v();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            super.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
            Log.i(this.f8009a.f7441a, "onCaptureSequenceCompleted: sequenceId " + i10 + " fn: " + j10, new Object[0]);
            b bVar = this.b;
            if (bVar != null) {
                bVar.getClass();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
            super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
            a aVar = this.f8009a;
            String str = aVar.f7441a;
            StringBuilder sbC = C0589l2.c(j10, "onCaptureStarted: ts: ", " fn: ");
            sbC.append(j11);
            Log.i(str, sbC.toString(), new Object[0]);
            a aVar2 = this.f8009a;
            AbstractC0984a.i iVar = aVar2.f7444g;
            aVar2.f8006H++;
            if (aVar2.f8000B.f6991f == 1) {
                aVar2.f7490y = false;
                aVar2.f7491z = j10;
                if (iVar != null) {
                    P9.o oVarB = b(j10, iVar, captureRequest);
                    aVar.G(oVarB);
                    b bVar = this.b;
                    if (bVar != null) {
                        bVar.b(oVarB);
                    }
                    b.c.f12763a.a().n(oVarB);
                }
            } else if (aVar2.f7490y) {
                aVar2.f7490y = false;
                aVar2.f7491z = j10;
                if (iVar != null) {
                    P9.o oVarB2 = b(j10, iVar, captureRequest);
                    aVar.G(oVarB2);
                    b bVar2 = this.b;
                    if (bVar2 != null) {
                        bVar2.b(oVarB2);
                    }
                    b.c.f12763a.a().n(oVarB2);
                }
            }
            if (iVar == null || aVar.f8006H != aVar.f8000B.f6992g.f7018c) {
                return;
            }
            iVar.onAllHalFrameReceived();
        }
    }

    public static class b {
        public void a() {
        }

        public void b(P9.o oVar) {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CaptureRequest.Builder f8010a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8011c;
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f8012a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8013c;
    }

    public a(Z z4, C3497a c3497a, a1 a1Var) {
        super(z4, c3497a);
        this.f8001C = -1;
        this.f8002D = -1;
        this.f8003E = -1;
        this.f8005G = 513;
        this.f8008J = 0;
        this.f8000B = a1Var;
        this.f8008J = a1Var.f6989a;
        this.d = a1Var.d;
    }

    public abstract boolean A();

    public final c B() throws IllegalStateException, CameraAccessException {
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        d dVarE = E();
        StringBuilder sb2 = new StringBuilder("generateRequestParam: target surface size: ");
        String str = this.f7441a;
        Log.i(str, C0594m2.i(dVarE.f8012a, sb2), new Object[0]);
        for (Surface surface : dVarE.f8012a) {
            Log.i(str, "add surface target: " + E.d(surface), new Object[0]);
            builderA.addTarget(surface);
        }
        c cVar = new c();
        cVar.f8010a = builderA;
        cVar.f8011c = dVarE.f8013c;
        cVar.b = dVarE.b;
        return cVar;
    }

    public final void C(c cVar) {
        String strB;
        Z z4 = this.b;
        this.f7449l = z4.f6871F.f6521a.a();
        C0996g c0996g = z4.f6870E;
        if (!C0998h.t2(c0996g) || (strB = b()) == null) {
            return;
        }
        P5.K.m0(cVar.f8010a, c0996g, strB);
    }

    public abstract b D();

    public abstract d E();

    public abstract boolean F();

    @CallSuper
    public void G(P9.o oVar) {
        Log.d(this.f7441a, "onParallelTaskDataCreated: ", new Object[0]);
    }

    public abstract void H(c cVar);

    public abstract void I();

    @Override // P5.AbstractC1001i0
    public final long c() {
        return this.f7491z;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ShotInstanceV2@" + Integer.toHexString(hashCode());
    }

    @Override // P5.AbstractC1001i0
    public final boolean h() {
        a1 a1Var = this.f8000B;
        return a1Var.f6991f == 1 ? !this.f7490y : this.f8006H == a1Var.f6992g.f7018c;
    }

    @Override // P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public final void i() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            W0 w02 = new W0(true, this.f7450m, false, false, this.f7455r);
            w02.f6857f = this.f8000B.f6990c;
            iVar.onCaptureShutter(w02);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    @Override // P5.AbstractC1001i0
    @CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        boolean zA;
        int iX;
        int i10;
        int i11;
        this.f7452o = this.b.f6871F.f6521a.f6683h;
        I();
        boolean z4 = this.b.f6871F.f6521a.f6560C2;
        String str = this.f7441a;
        if (z4) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.h7() || !this.f8000B.b) {
                zA = A();
                this.f7450m = zA;
                this.f7453p = zA;
                int i12 = this.f8008J;
                iX = C0998h.X(this.b.f6870E);
                Log.d("ShotInstanceV2", C0644w3.i("original soundTime is ", iX), new Object[0]);
                if (iX > 2) {
                    if (i12 == 1) {
                        i10 = iX >> 2;
                    } else if (i12 != 3) {
                        i11 = 3 & iX;
                        iX = i11;
                        Log.d("ShotInstanceV2", C0644w3.i("final soundTime is ", iX), new Object[0]);
                    } else {
                        i10 = iX >> 4;
                    }
                    i11 = 3 & i10;
                    iX = i11;
                    Log.d("ShotInstanceV2", C0644w3.i("final soundTime is ", iX), new Object[0]);
                }
                this.f7451n = iX;
                Log.i(this.f7441a, "prepare: algoType: " + this.f8008J + " anchorFrame: " + this.f7450m + " soundTime: " + this.f7451n, new Object[0]);
            }
            Log.i(str, "flash disable anchor", new Object[0]);
        } else {
            Log.d(str, "anchor frame not enabled", new Object[0]);
        }
        zA = false;
        this.f7450m = zA;
        this.f7453p = zA;
        int i122 = this.f8008J;
        iX = C0998h.X(this.b.f6870E);
        Log.d("ShotInstanceV2", C0644w3.i("original soundTime is ", iX), new Object[0]);
        if (iX > 2) {
        }
        this.f7451n = iX;
        Log.i(this.f7441a, "prepare: algoType: " + this.f8008J + " anchorFrame: " + this.f7450m + " soundTime: " + this.f7451n, new Object[0]);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Z z4 = this.b;
        a1 a1Var = this.f8000B;
        int i10 = a1Var.f6991f;
        String str = this.f7441a;
        if (i10 == 0) {
            Log.e(str, "!!!!! invalid capture type for capture", new Object[0]);
            return;
        }
        try {
            b bVarD = D();
            C0090a c0090a = new C0090a();
            c0090a.f8009a = this;
            c0090a.b = bVarD;
            c cVarB = B();
            y(cVarB);
            z4.D1(cVarB.f8010a, 3);
            H(cVarB);
            C(cVarB);
            int i11 = a1Var.f6991f;
            Handler handler = this.f7442c;
            int i12 = z4.f6950a;
            if (i11 != 1) {
                Log.i(str, "burst capture, frame: " + a1Var.f6992g.f7018c, new Object[0]);
                ArrayList arrayList = new ArrayList();
                for (int i13 = 0; i13 < a1Var.f6992g.f7018c; i13++) {
                    CaptureRequest.Builder builder = cVarB.f8010a;
                    x(builder, i13);
                    K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(this.f8000B.f6990c), false);
                    arrayList.add(cVarB.f8010a.build());
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    O0.a.a("capture burst for camera " + i12, (CaptureRequest) it.next());
                }
                z(cVarB);
                this.f7489x = z4.q().captureBurst(arrayList, c0090a, handler) + "_" + hashCode();
            } else {
                Log.i(str, "single capture", new Object[0]);
                CaptureRequest.Builder builder2 = cVarB.f8010a;
                x(builder2, 0);
                K.b(builder2, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(this.f8000B.f6990c), false);
                z(cVarB);
                CaptureRequest captureRequestBuild = cVarB.f8010a.build();
                O0.a.a("capture for camera " + i12, captureRequestBuild);
                this.f7489x = z4.q().capture(captureRequestBuild, c0090a, handler) + "_" + hashCode();
            }
            w(true);
        } catch (CameraAccessException e) {
            w(false);
            z4.c0(e.getReason());
        } catch (IllegalStateException unused) {
            w(false);
            z4.c0(256);
        }
    }

    @CallSuper
    public void w(boolean z4) {
        Log.d(this.f7441a, O.b("afterCapture: ", z4), new Object[0]);
        C0570h3.a(this.b.hashCode(), this.f8000B.f6992g.f7018c);
    }

    public abstract void x(CaptureRequest.Builder builder, int i10);

    public abstract void y(c cVar);

    public final void z(c cVar) {
        String str = this.f7441a;
        Log.d(str, "captureRequestReady: ", new Object[0]);
        int i10 = C0998h.i(this.b.f6870E);
        int i11 = this.f8001C;
        if (i11 != -1) {
            i10 = i11;
        }
        BufferFormat bufferFormat = this.f7485A;
        if (bufferFormat == null) {
            bufferFormat = new BufferFormat(this.f7486u.getWidth(), this.f7486u.getHeight(), 35);
        }
        PreProcessData preProcessDataR = r(cVar.f8010a.build(), bufferFormat, i10);
        if (preProcessDataR != null) {
            u(preProcessDataR);
        }
        LogK.i(str, "captureRequestReady request number:" + this.f8000B.f6992g.f7018c);
        L3.l.g().c("algo_prepare_capture");
        L3.l.g().m("algo_device_capture");
        L3.l.g().c("shot_prepare_capture");
        L3.l.g().m("shot_device_capture");
    }
}
