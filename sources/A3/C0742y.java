package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1082m;
import V3.InterfaceC1086o;
import V3.InterfaceC1104x0;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0742y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f841a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.J0():void, A3.Q0.a1():void, A3.Q0.a6():void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.d1():void, A3.Q0.m(int, int):void, A3.Q0.qe(java.lang.String):void, A3.i0.accept(java.lang.Object):void, F0.g.f():boolean, H2.g.f():void, L0.X.j():void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.Uf():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.onPause():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.clone.FragmentCloneProcess.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onFriendReady(java.lang.String):void, com.xiaomi.microfilm.ui.FragmentMicroFilm.ah(com.xiaomi.microfilm.vlogpro.vp.VPItem):void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void] */
    public /* synthetic */ C0742y(int i10) {
        this.f841a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = null;
        switch (this.f841a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
                if (v2 != null) {
                    String str2 = v2.f11238g;
                    v2.f11238g = null;
                    str = str2;
                }
                if (str != null) {
                    c1Var.alertRecommendDescTip("raw", 0, str);
                }
                break;
            case 1:
                ((V3.c1) obj).hideSwitchTip();
                break;
            case 2:
                ((V3.e1) obj).updateConfigItem(150);
                break;
            case 3:
                ((com.android.camera.module.J) obj).getUserEventMgr().onBackPressed();
                break;
            case 4:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                f0.f0 f0Var = (f0.f0) Z.a.i().v(f0.f0.class);
                AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.G0(Integer.valueOf(f0Var.f21837f));
                }
                Log.d("ConfigChangeImpl", "applySoftlightLightMode value : " + f0Var.f21837f, new Object[0]);
                j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                break;
            case 5:
                ((InterfaceC1065d0) obj).U3(8, 16777212, 2);
                break;
            case 6:
                ((InterfaceC1082m) obj).u8();
                break;
            case 7:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 193)) {
                    interfaceC1065d0.U3(7, 193, 3);
                }
                break;
            case 8:
                ((V3.I) obj).resetEvValue(false);
                break;
            case 9:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 10:
                ((V3.e1) obj).onCvClick(null);
                break;
            case 11:
                ((W3.a) obj).te();
                break;
            case 12:
                ((Rc.f) obj).b0(false);
                break;
            case 13:
                ((V3.L) obj).Ch(true);
                break;
            case 14:
                ((V3.L0) obj).hide();
                break;
            case 15:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.Hd(false, R.string.gkj, 0L, 0L, null);
                interfaceC1058a.X0();
                break;
            case 16:
                ((L0.Y) obj).release();
                break;
            case 17:
                ((InterfaceC1064d) obj).W9(0);
                break;
            case 18:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 19:
                ((Yc.a) obj).s5(true);
                break;
            case 20:
                ((U1.g) obj).updateLayout();
                break;
            case 21:
                ((U1.c) obj).updateLayout();
                break;
            case 22:
                ((InterfaceC1104x0) obj).Ba();
                break;
            case 23:
                int i10 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(166);
                break;
            case 24:
                ((V3.B) obj).v1(2, true);
                break;
            case 25:
                ((V3.c1) obj).alertSlideSwitchLayout(false, 514);
                break;
            case 26:
                ((InterfaceC1065d0) obj).U3(8, 1048565, 2);
                break;
            case 27:
                ((InterfaceC1065d0) obj).U3(8, 16777213, 3);
                break;
            case 28:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(5, 3537)) {
                    interfaceC1065d02.U3(5, 3537, 3);
                }
                break;
            default:
                ((InterfaceC1065d0) obj).U3(8, 16777211, 2);
                break;
        }
    }
}
