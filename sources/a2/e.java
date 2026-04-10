package a2;

import L0.X;
import V3.B;
import V3.I0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1100v0;
import V3.P0;
import V3.W0;
import V3.a1;
import V3.c1;
import V3.e1;
import V3.j1;
import android.view.Window;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10669a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [N2.b.onClick(android.view.View):void, c1.g.onClick(android.view.View):void, com.android.camera.features.mode.capture.CaptureModule.onSATMasterIdChanged(int):void, com.android.camera.fragment.FragmentBottomIntentDone.onClick(android.view.View):void, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.Mi(boolean, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.onSnapClick():void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void, com.android.camera.fragment.dual.FragmentZoomToggle.xi(int, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.goToLiveMasterMusic():void, com.android.camera.fragment.top.FragmentTopConfig.recheckFlashFrontAdjust(java.lang.String):void, com.android.camera.fragment.top.FragmentTopMenu.onBackEvent(int):boolean, com.android.camera.module.BaseModule.keepScreenOn():void, com.android.camera.module.Camera2Module.doKeyShutterSnap(int, android.view.KeyEvent):void, com.android.camera.module.Camera2Module.hidePostCaptureAlert():void, com.android.camera.module.SuperMoonModule.tryRemoveCountDownMessage():void, com.android.camera.module.VideoModule.onSingleTapUp(int, int, boolean):void, com.android.camera.module.video.SlowMotionModule.showHighTemperatureTips():void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.lambda$showBackProcessDialog$11():void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.onAcceptCountDownTimeChange(java.lang.String):void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.onAcceptStopTimer():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.showClient():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.stopMonitorConnect():void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onRemoteCallStopTimer():void, com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen.removeFragment():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.animTopBlackCover():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioTrackItemBuilder$91(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.stopVideoRecording(boolean):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.exitAsdScene(int):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.handleMessage(int, android.os.Message):boolean] */
    public /* synthetic */ e(int i10) {
        this.f10669a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen.a(V3.d0):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10669a) {
            case 0:
                ((W0) obj).Ng(true);
                break;
            case 1:
                ((InterfaceC1100v0) obj).Re();
                break;
            case 2:
                ((B) obj).Ah(false);
                break;
            case 3:
                ((lb.b) obj).Ff();
                break;
            case 4:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 5:
                ((a1) obj).Qb();
                break;
            case 6:
                ((InterfaceC1092r0) obj).j0();
                break;
            case 7:
                ((B) obj).h3();
                break;
            case 8:
                ((I0) obj).playVideo();
                break;
            case 9:
                ((InterfaceC1092r0) obj).h2(2);
                break;
            case 10:
                FragmentTopAlert.lambda$goToLiveMasterMusic$7((j1) obj);
                break;
            case 11:
                ((c1) obj).alertFlashFrontAdjustSwitchLayout(false, false);
                break;
            case 12:
                ((B) obj).Fd(new boolean[0]);
                break;
            case 13:
                ((Window) obj).addFlags(128);
                break;
            case 14:
                Camera2Module.lambda$hidePostCaptureAlert$53((P0) obj);
                break;
            case 15:
                ((c1) obj).reInitAlert(false);
                break;
            case 16:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 17:
                ((c1) obj).alert960FpsDirectOverheatHint(0);
                break;
            case 18:
                FragmentFriendDisplay.lambda$onAcceptCountDownTimeChange$13((e1) obj);
                break;
            case 19:
                FragmentCinemasterProcess.lambda$showClient$5((J) obj);
                break;
            case 20:
                ((J) obj).updateAutoHibernation();
                break;
            case 21:
                FriendWizardScreen.lambda$removeFragment$0((InterfaceC1065d0) obj);
                break;
            case 22:
                ((c1) obj).alertFlashFrontAdjustLayoutClear();
                break;
            case 23:
                ((e1) obj).animTopBlackCover();
                break;
            case 24:
                ((B) obj).i7(2848);
                break;
            case 25:
                DualVideoModuleBase.lambda$stopVideoRecording$40((X) obj);
                break;
            case 26:
                ((InterfaceC1065d0) obj).U3(7, 195, 2);
                break;
            case 27:
                ((c1) obj).alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            case 28:
                ((Window) obj).clearFlags(128);
                break;
            default:
                o3.o oVar = new o3.o();
                oVar.c(-1, -1, 24);
                oVar.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
        }
    }
}
