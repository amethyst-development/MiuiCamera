package c1;

import A.C0594m2;
import A.C0644w3;
import A.O;
import A.S;
import P5.C0996g;
import P5.C0998h;
import P5.G;
import P5.H;
import P5.Z0;
import V1.A;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import b0.C1297f0;
import b0.C1329w;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.module.video.C;
import com.android.camera.module.video.D;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.K;
import e6.r;
import java.util.Arrays;
import s0.C3294f;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: c1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1412a extends AbstractC1415d {
    public final /* synthetic */ int b;

    public static void L(InterfaceC3314j interfaceC3314j, boolean z4) {
        int i10 = interfaceC3314j.N().f6521a.v2;
        if (z4) {
            i10 = i10 > 0 ? 1 : 0;
        }
        interfaceC3314j.N().b.a(C2217j.f21170a, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public static int z(e eVar) {
        if ((eVar.e && C0998h.b2(eVar.d)) || !((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_camera_dual_sat_enable_key")).booleanValue()) {
            return 0;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.J1() ? 0 : 32769;
    }

    public int A(p pVar) {
        boolean zA = pVar.a();
        String str = this.f11614a;
        int i10 = 32777;
        int i11 = 32772;
        if (zA) {
            if (pVar.e) {
                i10 = pVar.f11628f ? 32793 : 32772;
                if (pVar.f11633k) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                }
            } else if (!C0998h.X2(pVar.d) && !C0998h.c3(pVar.d)) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.H();
                i10 = 0;
            }
            if ((!com.android.camera.data.data.h.v0() && !com.android.camera.data.data.h.t0() && !com.android.camera.data.data.h.u0() && !com.android.camera.data.data.h.b1()) || !pVar.e || !pVar.f11630h) {
                i = i10;
            }
        } else {
            boolean z10 = true;
            if (pVar.f11631i) {
                i = !C3594c.f29863i ? 1 : 0;
            } else {
                boolean z11 = pVar.e;
                if (!v.P(pVar.f11626a) && v.n(pVar.f11626a).equals("off")) {
                    z10 = false;
                }
                if (pVar.f11628f) {
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.C();
                    if (z11) {
                        if (pVar.f11633k) {
                            c3593b.e.getClass();
                        }
                        i10 = 32793;
                    }
                } else if (v.r(pVar.f11626a)) {
                    i10 = 32809;
                } else if (z10) {
                    i10 = v.n(pVar.f11626a).equals("pro") ? 32783 : 32781;
                } else if (!z11) {
                    i10 = 61456;
                } else if (pVar.f11633k && C3593b.C0436b.f29857a.e.r5()) {
                    Log.d(str, "isCaptureIntent", new Object[0]);
                    i10 = 0;
                } else {
                    Log.i(str, "pure eis", new Object[0]);
                    i10 = 32772;
                }
                if (z10 || D.i(pVar.f11627c) != 60) {
                    i11 = i10;
                } else if (pVar.f11629g && z11) {
                    Log.i(str, "HSR60", new Object[0]);
                } else {
                    i11 = 32828;
                }
                if ((com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || com.android.camera.data.data.h.b1()) && !z11) {
                    i11 = 32804;
                }
                i = ((com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || com.android.camera.data.data.h.b1()) && z11 && pVar.f11630h) ? 32804 : i11;
                if (pVar.f11632j && z11) {
                    i = 32797;
                }
                if (com.android.camera.data.data.j.H() && C0998h.s3(pVar.d)) {
                    i = 32819;
                }
            }
        }
        Log.d(str, A.b(i, new StringBuilder("getOperatingMode: ")), new Object[0]);
        return i;
    }

    @JacocoIgnore(ignore = false, key = "supportAlgoUp", type = 0)
    public int B(e eVar) {
        if (!eVar.a() || !C0998h.u3(eVar.d)) {
            return w(eVar);
        }
        LogK.i(this.f11614a, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_QCFA");
        return 36865;
    }

    public boolean C(C0996g c0996g) {
        return false;
    }

    public boolean D(InterfaceC3314j interfaceC3314j) {
        return this instanceof M1.b;
    }

    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    @JacocoIgnore(ignore = false, key = "isSupport3MicEnable", type = 2)
    public void E(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Integer>> j10 = C2217j.f21148B;
            if (capabilities.m0(j10.b())) {
                ?? r02 = (com.android.camera.data.data.j.B(getModuleId()) || v.q(getModuleId()) || com.android.camera.data.data.h.c0(getModuleId()) || com.android.camera.data.data.o.B(getModuleId())) ? 1 : 0;
                Log.d(this.f11614a, O.b("update3MicSessionParams: CONTROL_3MIC_ENABLE: ", r02), new Object[0]);
                interfaceC3314j.N().b.a(j10, Integer.valueOf((int) r02));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public void F(InterfaceC3314j interfaceC3314j) {
        if (C0998h.s3(interfaceC3314j.getCapabilities())) {
            boolean zH = com.android.camera.data.data.j.H();
            Log.v(this.f11614a, O.b("updateCCLock: ", zH));
            interfaceC3314j.N().b.a(C2217j.f21166U, Boolean.valueOf(zH));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCameraPreviewCompressionModes", type = 2)
    public void G(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities == null || !capabilities.B0(C2215h.f21115u0.b())) {
            return;
        }
        int i10 = interfaceC3314j.N().f6521a.f6561C3;
        Log.d(this.f11614a, C0644w3.i("updateCameraPreviewCompressionMode cameraPreviewCompression: ", i10), new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21191y, Integer.valueOf(i10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r1.m0(d6.C2217j.b.b()) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r1.B0(r5.b()) == false) goto L37;
     */
    @JacocoIgnore(ignore = false, key = "isSupportDynamicFpsEnable", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(InterfaceC3314j interfaceC3314j) {
        Z0 z02 = interfaceC3314j.N().b;
        C0996g capabilities = interfaceC3314j.getCapabilities();
        boolean z4 = C3594c.f29863i;
        String str = this.f11614a;
        if (!z4) {
            if (capabilities != null) {
            }
            Log.d(str, "[DynamicFpsConfig] not support dynamicfps config", new Object[0]);
        }
        if (capabilities != null) {
            J<CaptureRequest.Key<Boolean>> j10 = C2217j.f21147A;
            if (!capabilities.m0(j10.b())) {
            }
            if (!com.android.camera.data.data.o.o0(getModuleId(), interfaceC3314j.r().f6950a)) {
                Log.d(str, "[DynamicFpsConfig] video dynamicfps off", new Object[0]);
                return;
            }
            int iM = com.android.camera.data.data.j.m();
            if (iM == 60) {
                if (!C0998h.s0(capabilities)) {
                    Log.d(str, "[DynamicFpsConfig]not support dynamicfps 60fps", new Object[0]);
                    return;
                }
                if (z4) {
                    z02.a(C2217j.f21147A, Boolean.TRUE);
                    Log.d(str, "[DynamicFpsConfig] DYNAMIC_FPS_ENABLE: 1", new Object[0]);
                    return;
                }
                float[] fArrN = C0998h.n(60, capabilities);
                if (fArrN == null) {
                    fArrN = new float[]{2.0f, 33.0f, 60.0f, 0.0f, 0.0f};
                }
                z02.a(C2217j.b, fArrN);
                Log.d(str, O.d(new StringBuilder("[DynamicFpsConfig] DYNAMIC_FPS_CONFIG: "), fArrN), new Object[0]);
                return;
            }
            if (iM == 0) {
                if (!C0998h.q0(capabilities)) {
                    Log.d(str, "[DynamicFpsConfig]not support dynamicfps 30fps", new Object[0]);
                    return;
                }
                if (z4) {
                    z02.a(C2217j.f21147A, Boolean.TRUE);
                    Log.d(str, "[DynamicFpsConfig] DYNAMIC_FPS_ENABLE: 1", new Object[0]);
                    return;
                }
                float[] fArrN2 = C0998h.n(30, capabilities);
                if (fArrN2 == null) {
                    fArrN2 = new float[]{2.0f, 24.0f, 30.0f, 0.0f, 0.0f};
                }
                z02.a(C2217j.b, fArrN2);
                Log.d(str, O.d(new StringBuilder("[DynamicFpsConfig] DYNAMIC_FPS_CONFIG: "), fArrN2), new Object[0]);
                return;
            }
            return;
        }
        Log.d(str, "[DynamicFpsConfig] not support dynamicfps config", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportIDCG", type = 2)
    public void I(InterfaceC3314j interfaceC3314j) {
        if (C0998h.Y1(getModuleId(), interfaceC3314j.getCapabilities())) {
            String str = this.f11614a;
            Log.d(str, "[IDCG] MTK capture IDCG applyHdrMode: true", new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21181o, C2217j.f21180n);
            float f10 = interfaceC3314j.N().f6521a.f6763x3;
            Log.d(str, S.e(f10, "[IDCG] MTK capture IDCG config zoom ratio: "), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21156J, Float.valueOf(f10));
        }
    }

    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public void J(InterfaceC3314j interfaceC3314j) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.B1()) {
            Log.d(this.f11614a, "turns tuning buffer on", new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21185s, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void K(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (36866 == capabilities.C()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.u()) {
                if (36866 != capabilities.C() || capabilities.F() == null || capabilities.F().isEmpty()) {
                    return;
                }
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.W2()) {
                    return;
                }
            }
        }
        Log.d(this.f11614a, "updateMTKFeatureModeParam: 0", new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21182p, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    @JacocoIgnore(ignore = false, key = "isSupportIDCG", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void M(InterfaceC3314j interfaceC3314j) {
        boolean z4;
        if (C0998h.Y1(getModuleId(), interfaceC3314j.getCapabilities())) {
            C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
            String strL = c1297f0.e.f11288a.l(getModuleId());
            String strK = c1297f0.f11284f.f11287a.k(getModuleId());
            int i10 = TextUtils.isEmpty(strK) ? 30 : Integer.parseInt(strK);
            C0996g capabilities = interfaceC3314j.getCapabilities();
            int i11 = Integer.parseInt(strL);
            if (capabilities == null) {
                z4 = false;
            } else {
                if (capabilities.f7086D6 == null) {
                    J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f20927J3;
                    if (capabilities.B0(j10.b())) {
                        Integer[] numArr = (Integer[]) K.g(capabilities.d, j10, 57005);
                        if (numArr == null) {
                            numArr = new Integer[0];
                        }
                        capabilities.f7086D6 = numArr;
                    } else {
                        LogC.v("CameraCapabilities", "SUPPORT_IDCG_QUALITY NOT DEFINED!", new Object[0]);
                        capabilities.f7086D6 = new Integer[0];
                    }
                }
                Integer[] numArr2 = capabilities.f7086D6;
                if (numArr2.length > 0 && numArr2.length % 2 == 0) {
                    for (int i12 = 0; i12 < numArr2.length; i12 += 2) {
                        int i13 = i12 + 1;
                        LogC.v("CameraCapabilities", "SUPPORT_IDCG_QUALITY, quality: %d,fps: %d", numArr2[i12], numArr2[i13]);
                        if (i11 == numArr2[i12].intValue() && i10 == numArr2[i13].intValue()) {
                            z4 = true;
                            break;
                        }
                    }
                } else {
                    LogC.v("CameraCapabilities", "SUPPORT_IDCG_QUALITY get value null!", new Object[0]);
                }
                z4 = false;
            }
        }
        Log.d(this.f11614a, O.b("MTK video IDCG applyHdrMode:", z4), new Object[0]);
        if (z4) {
            interfaceC3314j.N().b.a(C2217j.f21181o, C2217j.f21180n);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public void N(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Boolean>> j10 = C2217j.f21167V;
            if (capabilities.m0(j10.b())) {
                boolean zX = com.android.camera.data.data.o.X(getModuleId());
                Log.v(this.f11614a, O.b("updateVideoLogParam: ", zX));
                interfaceC3314j.N().b.a(j10, Boolean.valueOf(zX));
            }
        }
    }

    @Override // c1.AbstractC1415d, c1.m
    public int b(o oVar) {
        switch (this.b) {
            case 0:
                e eVar = (e) oVar;
                return eVar.f11615f ? B(eVar) : y(eVar);
            default:
                return A((p) oVar);
        }
    }

    @Override // c1.AbstractC1415d, c1.m
    public void g(InterfaceC3314j interfaceC3314j) {
        int[] iArr;
        switch (this.b) {
            case 1:
                if (!D(interfaceC3314j)) {
                    super.g(interfaceC3314j);
                    return;
                }
                o(interfaceC3314j);
                AbstractC1415d.p(interfaceC3314j);
                F(interfaceC3314j);
                if (!C3594c.f29863i) {
                    s(interfaceC3314j);
                    return;
                }
                String str = this.f11614a;
                Log.d(str, "updateSessionParamsForMTK: turns PQ feature on", new Object[0]);
                interfaceC3314j.N().b.a(C2217j.f21189w, C2217j.f21188v);
                if (interfaceC3314j.X()) {
                    C0996g capabilities = interfaceC3314j.getCapabilities();
                    int[] iArr2 = null;
                    r[] rVarArrO = capabilities == null ? null : capabilities.O();
                    if (rVarArrO == null || rVarArrO.length <= 0) {
                        Log.d(str, "update smvr param V2, capabilities not support.", new Object[0]);
                    } else {
                        int length = rVarArrO.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                r rVar = rVarArrO[i10];
                                int i11 = rVar.f21642a;
                                Size size = C.d;
                                if (i11 == size.getWidth()) {
                                    if (rVar.b == size.getHeight()) {
                                        iArr2 = new int[]{rVar.f21643c, rVar.d, rVar.e};
                                    }
                                }
                                i10++;
                            }
                        }
                        if (iArr2 != null) {
                            interfaceC3314j.N().b.a(C2217j.f21174h, iArr2);
                        } else {
                            Log.w(str, "update smvr param V2, smvrV2 config: " + Arrays.toString(rVarArrO), new Object[0]);
                        }
                    }
                } else {
                    Range<Integer> range = interfaceC3314j.N().f6521a.f6574F1;
                    int iIntValue = ((Integer) range.getUpper()).intValue();
                    if (iIntValue == 120) {
                        iArr = C2217j.f21175i;
                    } else if (iIntValue == 240) {
                        iArr = C2217j.f21176j;
                    } else {
                        if (iIntValue != 480) {
                            throw new UnsupportedOperationException("Unsupported Slow Motion Recording: " + range);
                        }
                        iArr = C2217j.f21177k;
                    }
                    interfaceC3314j.N().b.a(C2217j.f21178l, iArr);
                    Log.d(str, "startHighSpeedRecordSession: turns smvr mode to " + iIntValue, new Object[0]);
                }
                G(interfaceC3314j);
                return;
            default:
                super.g(interfaceC3314j);
                return;
        }
    }

    @Override // c1.AbstractC1415d
    public void q(InterfaceC3314j interfaceC3314j) {
        switch (this.b) {
            case 0:
                super.q(interfaceC3314j);
                boolean z4 = C3593b.f29847h;
                boolean zC3 = C3593b.C0436b.f29857a.e.c3();
                String str = this.f11614a;
                if (zC3 && !interfaceC3314j.r().R() && !((C1329w) Z.a.a().v(C1329w.class)).isEmpty()) {
                    int i10 = interfaceC3314j.N().f6521a.f6759w3;
                    Log.d(str, C0644w3.i("updateCvType: ", i10), new Object[0]);
                    interfaceC3314j.N().b.a(C2217j.L, Byte.valueOf((byte) i10));
                }
                if (!Z.a.f().O()) {
                    Log.d(str, "getAiShutterSupport not normal intent", new Object[0]);
                } else if (C0998h.q1(interfaceC3314j.getCapabilities())) {
                    interfaceC3314j.N().b.a(C2217j.f21158M, Byte.valueOf(interfaceC3314j.N().f6521a.f6665c2));
                }
                if (C0998h.F1(interfaceC3314j.getCapabilities()) && interfaceC3314j.getCapabilities().C() == 36869) {
                    interfaceC3314j.N().f6521a.f6682g3 = true;
                    interfaceC3314j.N().b.a(C2217j.f21184r, 1);
                }
                J(interfaceC3314j);
                break;
            default:
                super.q(interfaceC3314j);
                AbstractC1415d.v(interfaceC3314j);
                break;
        }
    }

    @Override // c1.AbstractC1415d
    public void r(InterfaceC3314j interfaceC3314j) {
        String str = this.f11614a;
        switch (this.b) {
            case 0:
                super.r(interfaceC3314j);
                if ((interfaceC3314j.r().C() == 0 || (interfaceC3314j.r().C() & 32) != 0) && interfaceC3314j.N().f6521a.f6649Z) {
                    Log.d(str, "turns capture.zsl.mode on", new Object[0]);
                    interfaceC3314j.N().b.a(C2217j.f21183q, (byte) 1);
                }
                K(interfaceC3314j);
                break;
            default:
                super.r(interfaceC3314j);
                L(interfaceC3314j, true);
                G(interfaceC3314j);
                int actualCameraId = interfaceC3314j.getActualCameraId();
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.M1() && actualCameraId == F3.f.T().d()) {
                    interfaceC3314j.N().b.a(C2217j.f21182p, 0);
                }
                if (com.android.camera.data.data.j.m() == 60) {
                    interfaceC3314j.N().b.a(C2217j.f21173g, 1);
                    Log.d(str, "updateSessionParamsForMTK: turns hfps mode on", new Object[0]);
                }
                break;
        }
    }

    @Override // c1.AbstractC1415d
    public void s(InterfaceC3314j interfaceC3314j) {
        int i10 = 1;
        boolean z4 = false;
        switch (this.b) {
            case 0:
                super.s(interfaceC3314j);
                C0996g capabilities = interfaceC3314j.getCapabilities();
                if (capabilities != null) {
                    J<CaptureRequest.Key<Integer>> j10 = C2217j.e;
                    if (capabilities.m0(j10.b())) {
                        interfaceC3314j.N().b.a(j10, Integer.valueOf(C(interfaceC3314j.getCapabilities()) ? 1 : 0));
                    }
                }
                if (C0998h.T3(interfaceC3314j.getCapabilities())) {
                    G gN = interfaceC3314j.N();
                    int iX = x();
                    H h10 = gN.f6521a;
                    if (h10.f6595K2 != iX) {
                        h10.f6595K2 = iX;
                        z4 = true;
                    }
                    C0594m2.k(iX, "setExtendSceneMode: ", "CameraConfigManager");
                    if (z4) {
                        gN.c().ifPresent(new P5.D(gN, i10));
                    }
                    Z0 z02 = interfaceC3314j.N().b;
                    Integer numValueOf = Integer.valueOf(x());
                    synchronized (z02) {
                        if (z02.f6948a != null) {
                            z02.b.put("android.control.extendedSceneMode", numValueOf);
                        }
                        break;
                    }
                }
                if (36866 == interfaceC3314j.getCapabilities().C()) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.u()) {
                        C0996g capabilities2 = interfaceC3314j.getCapabilities();
                        if (capabilities2.f7374r3 == null) {
                            J<CameraCharacteristics.Key<Float>> j11 = C2215h.e2;
                            if (capabilities2.B0(j11.b())) {
                                Float f10 = (Float) K.g(capabilities2.d, j11, 47806);
                                capabilities2.f7374r3 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
                            } else {
                                capabilities2.f7374r3 = Float.valueOf(0.0f);
                            }
                        }
                        if (Math.abs(capabilities2.f7374r3.floatValue() - 100.0f) < 0.001f) {
                            interfaceC3314j.N().b.a(C2217j.d, 1);
                        }
                    }
                }
                C0996g capabilities3 = interfaceC3314j.getCapabilities();
                if (capabilities3 != null) {
                    J<CaptureRequest.Key<int[]>> j12 = C2217j.f21157K;
                    if (capabilities3.m0(j12.b())) {
                        interfaceC3314j.N().b.a(j12, new int[]{C3294f.f28100f, C3294f.f28101g});
                        return;
                    }
                    return;
                }
                return;
            default:
                super.s(interfaceC3314j);
                L(interfaceC3314j, false);
                return;
        }
    }

    @JacocoIgnore(ignore = false, key = "supportAlgoUp", type = 0)
    public int w(e eVar) {
        F3.f fVarT = F3.f.T();
        boolean zN = fVarT.f2680a.n(eVar.f11627c);
        String str = this.f11614a;
        if (zN) {
            LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_SAT");
            return 36866;
        }
        LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_NORMAL");
        return 36869;
    }

    public int x() {
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public int y(e eVar) {
        if (eVar.a()) {
            return 32773;
        }
        return z(eVar);
    }
}
