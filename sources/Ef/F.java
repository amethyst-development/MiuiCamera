package Ef;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import V1.C1051b;
import V1.C1053d;
import V1.InterfaceC1052c;
import ag.C1196c;
import cc.InterfaceC1436a;
import com.android.camera.log.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class F implements InterfaceC1052c, InterfaceC1436a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2255a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Gd.d.a(id.d):void, com.android.camera.ActivityBase.Pi(android.os.Bundle):void, yf.j.c(boolean):void] */
    public /* synthetic */ F(Object obj) {
        this.f2255a = obj;
    }

    @Override // cc.InterfaceC1436a
    public void a() {
        Log.d("LinearMotorStrategy", "performModeSwitch: ", new Object[0]);
        ((Ti.a) this.f2255a).c(miuix.view.g.f26610k);
    }

    @Override // cc.InterfaceC1436a
    public void b() {
        Log.d("LinearMotorStrategy", "performBokehAdjust: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26611l, 0);
    }

    @Override // cc.InterfaceC1436a
    public void c() {
        Log.d("LinearMotorStrategy", "performEditModeList: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26611l, 0);
    }

    @Override // cc.InterfaceC1436a
    public void d() {
        Log.d("LinearMotorStrategy", "performSelectZoomLightMM: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26610k, 0);
    }

    @Override // cc.InterfaceC1436a
    public void e() {
        Log.d("LinearMotorStrategy", "performTopEditorLongClickEnter: ", new Object[0]);
        ((Ti.a) this.f2255a).c(miuix.view.g.f26610k);
    }

    @Override // V1.InterfaceC1052c
    public C1051b f() {
        return ((C1053d) this.f2255a).t(1);
    }

    @Override // V1.InterfaceC1052c
    public C1051b g(int i10) {
        return ((C1053d) this.f2255a).g(i10);
    }

    @Override // cc.InterfaceC1436a
    public void h() {
        ((Ti.a) this.f2255a).d(miuix.view.g.f26610k, 0);
    }

    @Override // cc.InterfaceC1436a
    public void i() {
        ((Ti.a) this.f2255a).c(miuix.view.g.f26606g);
    }

    @Override // cc.InterfaceC1436a
    public void j() {
        Log.d("LinearMotorStrategy", "performEVChange: ignore...", new Object[0]);
    }

    @Override // cc.InterfaceC1436a
    public void k() {
        Log.d("LinearMotorStrategy", "performSelectZoomNormal: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26610k, 0);
    }

    @Override // cc.InterfaceC1436a
    public void l() {
        Log.d("LinearMotorStrategy", "performSwitchFilter: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26611l, 0);
    }

    @Override // cc.InterfaceC1436a
    public void m() {
        Log.d("LinearMotorStrategy", "performBurstCapture: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26618s, 0);
    }

    @Override // cc.InterfaceC1436a
    public void n() {
        Log.d("LinearMotorStrategy", "performSelectZoomNormalMM: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26610k, 2);
    }

    @Override // V1.InterfaceC1052c
    public C1051b o(c1.j extraFeature) {
        kotlin.jvm.internal.l.f(extraFeature, "extraFeature");
        return ((C1053d) this.f2255a).o(extraFeature);
    }

    @Override // cc.InterfaceC1436a
    public void p() {
        Log.d("LinearMotorStrategy", "performSwitchCamera: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26618s, 0);
    }

    @Override // V1.InterfaceC1052c
    public C1051b q(int i10) {
        return ((C1053d) this.f2255a).q(i10);
    }

    @Override // cc.InterfaceC1436a
    public void r() {
        Log.d("LinearMotorStrategy", "performSnapClick: SNAP_CLICK_STRENGTH > 0.3", new Object[0]);
        ((Ti.a) this.f2255a).b(0.30000001192092896d, miuix.view.g.f26618s);
    }

    @Override // cc.InterfaceC1436a
    public void s() {
        Log.d("LinearMotorStrategy", "performPopZoomPanel: ", new Object[0]);
        ((Ti.a) this.f2255a).c(miuix.view.g.f26612m);
    }

    @Override // V1.InterfaceC1052c
    public C1051b t(int i10) {
        return ((C1053d) this.f2255a).t(i10);
    }

    @Override // V1.InterfaceC1052c
    public C1051b u() {
        return ((C1053d) this.f2255a).q(1);
    }

    @Override // cc.InterfaceC1436a
    public void v() {
        Log.d("LinearMotorStrategy", "performImagePrint: ", new Object[0]);
        ((Ti.a) this.f2255a).d(miuix.view.g.f26618s, 0);
    }

    @Override // cc.InterfaceC1436a
    public void w() {
        ((Ti.a) this.f2255a).d(miuix.view.g.f26610k, 2);
    }

    public InterfaceC0752e x(Rf.g gVar) {
        C1196c c1196cC = gVar.c();
        Hf.r rVarQ = gVar.q();
        if (rVarQ != null) {
            InterfaceC0752e interfaceC0752eX = x(rVarQ);
            kg.i iVarB = interfaceC0752eX != null ? interfaceC0752eX.B() : null;
            InterfaceC0755h interfaceC0755hE = iVarB != null ? iVarB.e(gVar.getName(), Jf.b.f4085h) : null;
            if (interfaceC0755hE instanceof InterfaceC0752e) {
                return (InterfaceC0752e) interfaceC0755hE;
            }
            return null;
        }
        C1196c c1196cE = c1196cC.e();
        kotlin.jvm.internal.l.e(c1196cE, "fqName.parent()");
        Of.m mVar = (Of.m) Xe.u.W(((Nf.f) this.f2255a).b(c1196cE));
        if (mVar == null) {
            return null;
        }
        Of.n nVar = mVar.f6332k.d;
        nVar.getClass();
        return nVar.w(gVar.getName(), gVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public F() {
        this.f2255a = new HashMap();
    }

    public F(C1053d bottomItemFactory) {
        kotlin.jvm.internal.l.f(bottomItemFactory, "bottomItemFactory");
        this.f2255a = bottomItemFactory;
    }
}
