package A;

import A3.C0740x0;
import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1097u;
import V3.InterfaceC1101w;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0558f1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f298a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.N1.onMenuItemClick(android.view.MenuItem):void, A3.F.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.L4():void, A3.Q0.Lf(boolean):void, A3.Q0.Q0(java.lang.String):void, A3.Q0.Q5(int):void, A3.Q0.Qf(b0.E0, java.lang.String, java.lang.String):void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.m(int, int):void, A3.Q0.qd(java.lang.String):void, A3.i0.accept(java.lang.Object):void, P.d.P0():void, com.android.camera.Camera.Ri():void, com.android.camera.fragment.FragmentBeauty.onExclusionCallback(boolean):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onExclusionCallback(boolean):void, com.android.camera.fragment.top.FragmentTopMenu.onExclusionCallback(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.lambda$initListener$3(android.view.View):void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.wc(com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess, com.android.camera.data.observeable.RxData$c):void, com.xiaomi.milive.ui.FragmentLiveMasterProcess.m8():boolean, com.xiaomi.milive.ui.FragmentLiveMasterProcess.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void] */
    public /* synthetic */ C0558f1(int i10) {
        this.f298a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f298a) {
            case 0:
                ((V3.U0) obj).onDestroy();
                break;
            case 1:
                ((InterfaceC1097u) obj).showPopupBottom();
                break;
            case 2:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(10);
                break;
            case 3:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                String string = resources.getString(R.string.gt0, resources.getString(R.string.fda));
                String string2 = resources.getString(R.string.gsz, resources.getString(R.string.fda));
                if (!com.android.camera.data.data.h.H0()) {
                    string = string2;
                }
                c1Var.alertTopBarOperationTip("portrait_repair", 0, string);
                break;
            case 4:
                ((V3.j1) obj).I0(206);
                break;
            case 5:
                ((InterfaceC1101w) obj).Ka();
                break;
            case 6:
                ((V3.H) obj).Xg();
                break;
            case 7:
                ((V3.H0) obj).Oc();
                break;
            case 8:
                ((V3.c1) obj).updateHistogramUI();
                break;
            case 9:
                ((InterfaceC1087o0) obj).Ze(7);
                break;
            case 10:
                ((V3.e1) obj).updateConfigItem(211);
                break;
            case 11:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                f0.f0 f0Var = (f0.f0) Z.a.i().v(f0.f0.class);
                if (f0Var.g()) {
                    g.a.f8386a.d(X3.f.class).ifPresent(new C0740x0(f0Var, 0));
                }
                int i10 = !f0Var.i() ? f0Var.f21838g : -1;
                AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.E0(Integer.valueOf(i10));
                }
                Log.d("ConfigChangeImpl", C0644w3.i("applySoftlightBrightness value : ", i10), new Object[0]);
                j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                break;
            case 12:
                ((V3.e1) obj).updateConfigItem(165);
                break;
            case 13:
                ((V3.j1) obj).refreshTopMenu();
                break;
            case 14:
                ((V3.e1) obj).updateConfigItem(170);
                break;
            case 15:
                ((InterfaceC1072h) obj).s1();
                break;
            case 16:
                ((InterfaceC1072h) obj).s1();
                break;
            case 17:
                ((V3.B) obj).f8(2);
                break;
            case 18:
                ((V3.e1) obj).hideTopBar(true, new int[0]);
                break;
            case 19:
                ((V3.c1) obj).alertRecommendTipHint(8, Global.getContext().getString(R.string.gam), -1L);
                break;
            case 20:
                ((V3.c1) obj).alertQVGASubtitleHint(8, R.string.f1j);
                break;
            case 21:
                ((V3.M0) obj).b5();
                break;
            case 22:
                V3.B b = (V3.B) obj;
                b.D7();
                b.Kh();
                b.bf();
                b.bi();
                b.a6();
                b.Ah(true);
                b.qc();
                b.J0();
                b.x9();
                b.s4(false);
                b.vh();
                b.P6();
                b.gi();
                b.Mb();
                b.nh();
                b.jg();
                b.di();
                b.C7();
                b.f2();
                b.Kf();
                b.dg();
                b.D5(false);
                b.zd();
                b.p8();
                b.Fd(new boolean[0]);
                b.l8();
                b.U9();
                b.w8();
                b.N7();
                b.Da();
                b.id();
                b.R3();
                break;
            case 23:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.enableTopBarItem(true, 193);
                e1Var.enableTopBarItem(true, 217);
                break;
            case 24:
                ((InterfaceC1065d0) obj).U3(7, 251, 2);
                break;
            case 25:
                ((V3.H) obj).fi();
                break;
            case 26:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 254)) {
                    interfaceC1065d0.U3(7, 254, 3);
                }
                break;
            case 27:
                ((Rc.a) obj).m7(false);
                break;
            case 28:
                ((InterfaceC1086o) obj).q9();
                break;
            default:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("save", "preview_page");
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [F3.h.accept(java.lang.Object):void, com.android.camera.Camera.Pi(android.os.Bundle):void] */
    public /* synthetic */ C0558f1(int i10, int i11) {
        this.f298a = i11;
    }
}
