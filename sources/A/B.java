package A;

import P5.AbstractC0984a;
import V1.EnumC1050a;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import android.app.Activity;
import com.android.camera.Camera;
import com.android.camera.LaunchCameraBroadcastReceiver;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.xiaomi.camera.basic.Global;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.N1.onMenuItemClick(android.view.MenuItem):void, A3.F.run():void, F0.g.onFoldStateChange(int, int, boolean):void, M5.g.c0(float, int):boolean, W1.l.onClick(android.view.View):void, com.android.camera.ActivityBase.onRenderRequested():void, com.android.camera.features.mode.portrait.PortraitModule.lambda$prepareNormalCapture$2():void, com.android.camera.features.mode.pro.photo.ProModule.onActionPause():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.Ei(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ui():void, com.android.camera.fragment.subtitle.FragmentSubtitle.onDestroy():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.wc(com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess, com.android.camera.data.observeable.RxData$c):void] */
    public /* synthetic */ B(int i10) {
        this.f7a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f7a) {
            case 0:
                ((com.android.camera.module.J) obj).onRenderRequested();
                break;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.n1) obj).a4(com.android.camera.data.data.j.v(), false);
                break;
            case 2:
                Activity activity = (Activity) obj;
                int i10 = LaunchCameraBroadcastReceiver.f12147a;
                activity.setShowWhenLocked(true);
                activity.setTurnScreenOn(true);
                break;
            case 3:
                ((V3.c1) obj).setAlertAnim(true);
                break;
            case 4:
                ((V3.L) obj).Ch(true);
                break;
            case 5:
                ((V3.j1) obj).R9();
                break;
            case 6:
                ((V3.c1) obj).alertSmartCompositionTip(8, R.string.gm5);
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(150);
                break;
            case 8:
                ((V3.U) obj).startFriendProcess();
                break;
            case 9:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getApplication().getString(R.string.gam), -1L);
                break;
            case 10:
                ((V3.c1) obj).updateHistogramUI();
                break;
            case 11:
                ((kb.b) obj).ia();
                break;
            case 12:
                ((V3.c1) obj).alertParameterResetTip(false, 8, R.string.gl9);
                break;
            case 13:
                ((V3.e1) obj).reverseExpandTopBar(true);
                break;
            case 14:
                ((V3.B) obj).B1(264, com.android.camera.data.data.c.VALUE_OFF);
                break;
            case 15:
                ((V3.e1) obj).updateConfigItem(255);
                break;
            case 16:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (!C3594c.f29863i) {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(11, 10, 37, 149);
                } else {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(11, 10, 37, 82, 149);
                }
                break;
            case 17:
                ((W3.a) obj).l1();
                break;
            case 18:
                ((V3.B) obj).v5();
                break;
            case 19:
                ((InterfaceC1064d) obj).h9(true);
                break;
            case 20:
                ((InterfaceC1058a) obj).eg("LOCATIONLOST");
                break;
            case 21:
                ((InterfaceC1058a) obj).i9(true);
                break;
            case 22:
                ((AbstractC0984a) obj).i();
                break;
            case 23:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 24:
                ((InterfaceC1064d) obj).K0(EnumC1050a.b);
                break;
            case 25:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.disableTopBarItem(true, 193);
                e1Var.disableTopBarItem(true, 217);
                break;
            case 26:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 254)) {
                    interfaceC1065d0.U3(7, 254, 2);
                } else {
                    interfaceC1065d0.U3(7, 254, 3);
                }
                break;
            case 27:
                ((Rc.a) obj).t();
                break;
            case 28:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                int i11 = FragmentBottomAction.f13776r0;
                o3.o oVar = new o3.o();
                if (!com.android.camera.data.data.j.V() && interfaceC1065d02.Wb(7, 246)) {
                    oVar.d(7, 246, 3);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d02.Bd(oVar);
                break;
            default:
                int i12 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).onThumbnailClicked(null);
                break;
        }
    }
}
