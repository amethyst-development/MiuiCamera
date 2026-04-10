package H1;

import A.W;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import c1.AbstractC1412a;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.engine.CameraOperationMode;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.K;
import d6.s;
import j6.C2797b;
import java.util.Arrays;
import s0.C3290b;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends AbstractC1412a {
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b5, code lost:
    
        if (r0.f7175P5.booleanValue() != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        if (r10.intValue() == 2) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // c1.AbstractC1412a
    @JacocoIgnore(ignore = false, key = "supportAlgoUp", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B(c1.e eVar) {
        boolean zA = eVar.a();
        String str = this.f11614a;
        if (!zA) {
            if (eVar.f11627c != F3.f.T().F() && eVar.f11627c != F3.f.T().w() && eVar.f11627c != F3.f.T().l() && !C3593b.C0436b.f29857a.e.j4()) {
                C0996g c0996g = eVar.d;
                if (c0996g != null) {
                    if (c0996g.f7175P5 == null) {
                        J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21009a4;
                        if (c0996g.B0(j10.b())) {
                            Integer num = (Integer) K.g(c0996g.d, j10, K.f20871a);
                            Log.d("CameraCapabilities", W.e("isSupportBackSingleBokeh:", num), new Object[0]);
                            if (num != null) {
                                boolean z4 = num.intValue() == 1;
                                c0996g.f7175P5 = Boolean.valueOf(z4);
                            }
                        } else {
                            c0996g.f7175P5 = Boolean.FALSE;
                            Log.w("CameraCapabilities", "isSupportBackSingleBokeh: tag not defined !!", new Object[0]);
                        }
                    }
                }
                if (!C3290b.Z()) {
                    C0996g c0996g2 = eVar.d;
                    if (c0996g2 != null) {
                        J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f21009a4;
                        if (c0996g2.B0(j11.b())) {
                            Integer num2 = (Integer) K.g(c0996g2.d, j11, K.f20871a);
                            Log.d("CameraCapabilities", W.e("isSupportBackSingleBokehUseSingleOpmode:", num2), new Object[0]);
                            if (num2 != null) {
                            }
                        } else {
                            Log.w("CameraCapabilities", "isSupportBackSingleBokehUseSingleOpmode: tag not defined !!", new Object[0]);
                        }
                    }
                    LogK.i(str, "getOperatingMode: SAT lost ! use SESSION_OPERATION_MODE_ALGO_UP_NORMAL");
                    return 36869;
                }
                LogK.i(str, "getOperatingMode: SimpleMode or isSupportBackSingleBokehUseSingleOpmode use SESSION_OPERATION_MODE_ALGO_UP_SINGLE_BOKEH");
                return 36867;
            }
            LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_DUAL_BOKEH");
        } else {
            if (eVar.f11627c != F3.f.T().J() && eVar.f11627c != F3.f.T().f()) {
                LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_SINGLE_BOKEH");
                return 36867;
            }
            LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_DUAL_BOKEH");
        }
        return CameraOperationMode.SESSION_OPERATION_MODE_ALGO_UP;
    }

    @Override // c1.AbstractC1412a
    public final void K(InterfaceC3314j interfaceC3314j) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3594c.f29863i && c3593b.e.L3()) {
            int iC = interfaceC3314j.getCapabilities().C();
            if (iC == 32770 || iC == 36864) {
                Log.d(this.f11614a, "updateMTKFeatureModeParam: 1", new Object[0]);
                interfaceC3314j.N().b.a(C2217j.f21182p, 1);
            }
        }
    }

    public final void O(InterfaceC3314j interfaceC3314j) {
        w9.c cVar;
        float f10;
        if (C0998h.w1(interfaceC3314j.getCapabilities())) {
            if (interfaceC3314j.N().f6521a != null) {
                cVar = interfaceC3314j.N().f6521a.f6571E3;
                f10 = interfaceC3314j.N().f6521a.f6658b0;
            } else {
                cVar = null;
                f10 = 1.0f;
            }
            if (cVar == null) {
                return;
            }
            byte[] bArrB = cVar.b(true);
            if (C2797b.f22972P) {
                Log.d(this.f11614a, " request bokehConfig.stream  = " + Arrays.toString(bArrB) + " zoomRatio  = " + f10, new Object[0]);
            }
            interfaceC3314j.N().b.a(C2217j.f21150D, bArrB);
        }
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities;
        super.g(interfaceC3314j);
        if (!C0998h.J1() || (capabilities = interfaceC3314j.getCapabilities()) == null) {
            return;
        }
        J<CaptureRequest.Key<Byte>> j10 = s.f21245J;
        if (capabilities.B0(j10.b())) {
            interfaceC3314j.N().b.a(j10, Byte.valueOf((byte) Integer.parseInt(v.e())));
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        return 171;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "PortraitModuleDevice";
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities;
        super.r(interfaceC3314j);
        if (interfaceC3314j.getCapabilities().C() == 36864 && (capabilities = interfaceC3314j.getCapabilities()) != null) {
            J<CaptureRequest.Key<Byte>> j10 = C2217j.f21151E;
            if (capabilities.m0(j10.b())) {
                interfaceC3314j.N().b.a(j10, Byte.valueOf((byte) interfaceC3314j.N().f6521a.f6618Q2));
            }
        }
        O(interfaceC3314j);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void s(InterfaceC3314j interfaceC3314j) {
        super.s(interfaceC3314j);
        O(interfaceC3314j);
        if (C0998h.B1(interfaceC3314j.getCapabilities())) {
            interfaceC3314j.N().b.a(s.f21221E, Integer.valueOf(interfaceC3314j.N().f6521a.f6735r2));
        }
        if (C0998h.v2(interfaceC3314j.getCapabilities())) {
            interfaceC3314j.N().b.a(s.f21226F, Integer.valueOf(interfaceC3314j.N().f6521a.f6740s2));
        }
    }

    @Override // c1.AbstractC1412a
    public final int x() {
        return 2;
    }

    @Override // c1.AbstractC1412a
    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final int y(c1.e eVar) {
        return (!eVar.a() || eVar.f11627c == F3.f.T().f()) ? 32770 : 32773;
    }
}
