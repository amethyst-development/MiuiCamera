package P1;

import A.O;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureRequest;
import c1.AbstractC1412a;
import c1.AbstractC1415d;
import c1.o;
import c1.p;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import d6.C2217j;
import d6.J;
import org.apache.poi.hslf.record.RecordTypes;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC1412a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B1.b f6497c;

    public e() {
        super(1);
        this.f6497c = new B1.b(1);
    }

    @Override // c1.AbstractC1412a
    public final boolean D(InterfaceC3314j interfaceC3314j) {
        return interfaceC3314j.X();
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final int b(o oVar) {
        if (v.T()) {
            this.f6497c.getClass();
            return 32817;
        }
        p pVar = (p) oVar;
        if (!pVar.e) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.i5() && j.c0(oVar.f11626a)) {
                return RecordTypes.EscherDgContainer;
            }
        }
        return A(pVar);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        if (v.T()) {
            this.f6497c.g(interfaceC3314j);
            return;
        }
        super.g(interfaceC3314j);
        AbstractC1415d.u(interfaceC3314j);
        t(interfaceC3314j);
        H(interfaceC3314j);
        E(interfaceC3314j);
        F(interfaceC3314j);
        boolean zE2 = C0998h.e2(interfaceC3314j.getCapabilities());
        String str = this.f11614a;
        if (zE2) {
            boolean zF = v.F(162);
            Log.v(str, "updateLofic: " + zF);
            interfaceC3314j.N().b.a(C2217j.f21169X, Integer.valueOf(zF ? 1 : 0));
        }
        if (C0998h.I3(interfaceC3314j.getCapabilities())) {
            Log.d(str, "updateVideoSuperEisSessionParam = " + v.P(162), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21155I, Boolean.valueOf(v.P(162)));
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        return 162;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "VideoModuleDevice";
    }

    @Override // c1.AbstractC1415d
    public final void o(InterfaceC3314j interfaceC3314j) {
        if (v.T()) {
            this.f6497c.o(interfaceC3314j);
        } else {
            super.o(interfaceC3314j);
        }
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        super.r(interfaceC3314j);
        if (C0998h.g3(interfaceC3314j.getCapabilities())) {
            boolean z4 = interfaceC3314j.N().f6521a.f6660b2;
            Log.d(this.f11614a, O.b("MTK turns video.hdr.mode ", z4), new Object[0]);
            if (z4) {
                interfaceC3314j.N().b.a(C2217j.f21181o, C2217j.f21180n);
            }
        }
        M(interfaceC3314j);
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void s(InterfaceC3314j interfaceC3314j) {
        super.s(interfaceC3314j);
        if (C0998h.g3(interfaceC3314j.getCapabilities())) {
            boolean z4 = interfaceC3314j.N().f6521a.f6660b2;
            Log.d(this.f11614a, O.b("QCOM turns video.hdr.mode ", z4), new Object[0]);
            if (z4) {
                C0996g capabilities = interfaceC3314j.getCapabilities();
                if (capabilities != null) {
                    J<CaptureRequest.Key<Integer>> j10 = C2217j.f21154H;
                    if (capabilities.m0(j10.b())) {
                        interfaceC3314j.N().b.a(j10, 1);
                        return;
                    }
                }
                C0996g capabilities2 = interfaceC3314j.getCapabilities();
                if (capabilities2 != null) {
                    J<CaptureRequest.Key<Integer>> j11 = C2217j.f21171c;
                    if (capabilities2.m0(j11.b())) {
                        interfaceC3314j.N().b.a(j11, 1);
                    }
                }
            }
        }
    }
}
