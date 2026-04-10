package c1;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import V1.A;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.os.Process;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.C2217j;
import d6.J;
import d6.s;
import java.util.Objects;
import s0.C3290b;
import s0.C3299k;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: c1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1415d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11614a = m();

    public static void p(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Boolean>> j10 = C2217j.f21159N;
            if (capabilities.m0(j10.b()) || capabilities.B0(j10.b())) {
                interfaceC3314j.N().b.a(j10, Boolean.valueOf(interfaceC3314j.N().f6521a.f6757w1));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFeatureEnable", type = 2)
    public static void u(InterfaceC3314j interfaceC3314j) {
        if (C0998h.U2(interfaceC3314j.getCapabilities())) {
            interfaceC3314j.N().b.a(C2217j.f21162Q, Boolean.valueOf(interfaceC3314j.N().f6521a.f6610O2));
        }
    }

    public static void v(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Integer>> j10 = C2217j.f21165T;
            if (capabilities.m0(j10.b())) {
                interfaceC3314j.N().b.a(j10, Integer.valueOf(interfaceC3314j.N().f6521a.f6625S1));
            }
        }
    }

    @Override // c1.m
    @JacocoForceIgnore
    public int b(o oVar) {
        return 0;
    }

    @Override // c1.m
    public void g(InterfaceC3314j interfaceC3314j) {
        q(interfaceC3314j);
        if (C3594c.f29863i) {
            r(interfaceC3314j);
        } else {
            s(interfaceC3314j);
        }
    }

    public String m() {
        return "BaseModuleDevice";
    }

    public void n(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities == null || !capabilities.B0(C2215h.f20934L2.b()) || C0998h.s(interfaceC3314j.getCapabilities())) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h4()) {
            interfaceC3314j.N().b.a(C2217j.f21172f, Boolean.TRUE);
        }
    }

    public void o(InterfaceC3314j interfaceC3314j) {
        int moduleId = interfaceC3314j.N().f6521a.f6556B3;
        if (moduleId == 0) {
            moduleId = getModuleId();
        }
        interfaceC3314j.N().b.a(C2217j.f21168W, Integer.valueOf(moduleId));
    }

    public void q(InterfaceC3314j interfaceC3314j) {
        o(interfaceC3314j);
        p(interfaceC3314j);
        int iMyPid = Process.myPid();
        Log.d(this.f11614a, C0644w3.i("updateProcessIdParam: pid: ", iMyPid), new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21160O, Integer.valueOf(iMyPid));
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Boolean>> j10 = C2217j.f21161P;
            if (capabilities.m0(j10.b())) {
                interfaceC3314j.N().b.a(j10, Boolean.valueOf(Z.a.f().M()));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public void r(InterfaceC3314j interfaceC3314j) {
        String str = this.f11614a;
        Log.d(str, "updateSessionParamsForMTK: turns PQ feature on", new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21189w, C2217j.f21188v);
        Log.d(str, "turns SAT crop region feature on", new Object[0]);
        float f10 = interfaceC3314j.N().f6521a.f6658b0;
        Rect rectD = C0998h.d(interfaceC3314j.getCapabilities());
        float f11 = Wb.g.f9889a;
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("toMTKCropRegion: zoomRatio must be greater than 0.0f");
        }
        Objects.requireNonNull(rectD, "toMTKCropRegion: activeArraySize must be non null");
        int iWidth = rectD.width() / 2;
        int iHeight = rectD.height() / 2;
        float f12 = 2.0f * f10;
        int iWidth2 = (int) (rectD.width() / f12);
        int iHeight2 = (int) (rectD.height() / f12);
        int[] iArr = {iWidth - iWidth2, iHeight - iHeight2, iWidth2 * 2, iHeight2 * 2};
        StringBuilder sb2 = new StringBuilder("toMTKCropRegion: zoom ratio = ");
        sb2.append(f10);
        sb2.append(", mtk crop region = ");
        Log.d("ZoomUtil", A.g(sb2, iArr), new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21190x, iArr);
        Log.d(str, "turns quick preview on", new Object[0]);
        interfaceC3314j.N().b.a(C2217j.f21187u, C2217j.f21186t);
    }

    @JacocoIgnore(ignore = false, key = "!isMTKPlatform", type = 1)
    public void s(InterfaceC3314j interfaceC3314j) {
        boolean zU1 = C0998h.u1(interfaceC3314j.getCapabilities());
        String str = this.f11614a;
        if (zU1) {
            float f10 = interfaceC3314j.N().f6521a.f6663c0;
            if (Float.compare(f10, -1.0f) != 0) {
                byte b = interfaceC3314j.N().f6521a.f6667d0;
                interfaceC3314j.N().b.a(s.f21455y3, Float.valueOf(f10));
                interfaceC3314j.N().b.a(s.f21287R3, Byte.valueOf(b));
                interfaceC3314j.N().b.a(s.f21282Q3, Float.valueOf(f10));
                Log.d(str, "applySessionAperture init aperture: " + f10 + ", aperture mode: " + ((int) b) + ", target aperture: " + f10, new Object[0]);
            }
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        int i10 = ((C3593b.G() && C3299k.b()) || C3290b.Z()) ? 1 : 0;
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Integer>> j10 = C2217j.f21163R;
            if (capabilities.m0(j10.b())) {
                Log.d(str, C0644w3.i("updatePreviewMirrorParam: ", i10), new Object[0]);
                interfaceC3314j.N().b.a(j10, Integer.valueOf(i10));
            }
        }
        if (C3593b.G()) {
            int iA = Q1.e.c().a();
            C0996g capabilities2 = interfaceC3314j.getCapabilities();
            if (capabilities2 != null) {
                J<CaptureRequest.Key<Integer>> j11 = C2217j.f21164S;
                if (capabilities2.B0(j11.b())) {
                    Log.d(str, C0644w3.i("updateFoldStateParam: ", iA), new Object[0]);
                    interfaceC3314j.N().b.a(j11, Integer.valueOf(iA));
                }
            }
        }
    }

    public final void t(InterfaceC3314j interfaceC3314j) {
        boolean z4 = interfaceC3314j.N().f6521a.f6570E2;
        if (C0998h.U3(interfaceC3314j.getCapabilities())) {
            interfaceC3314j.N().b.a(s.f21272O3, Boolean.valueOf(z4));
        }
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities != null) {
            J<CaptureRequest.Key<Byte>> j10 = C2217j.f21192z;
            if (capabilities.m0(j10.b())) {
                boolean z7 = !z4;
                Log.d(this.f11614a, C0644w3.i("updateTeleFallbackParam: tele fallback enable = ", z7 ? 1 : 0), new Object[0]);
                interfaceC3314j.N().b.a(j10, Byte.valueOf(z7 ? (byte) 1 : (byte) 0));
            }
        }
    }
}
