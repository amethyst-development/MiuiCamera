package V1;

import L0.X;
import V3.H0;
import V3.InterfaceC1064d;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1108z0;
import V3.L0;
import V3.c1;
import V3.e1;
import V3.j1;
import a4.InterfaceC1160a;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.SuperMoonModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import h1.InterfaceC2673a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8937a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.a1():void, com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.hideTopAlertAndFace():void, com.android.camera.features.mode.pro.rec.ProRecModule.stopVideoRecording(boolean):boolean, com.android.camera.fragment.FragmentBeauty.onExclusionCallback(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.kg(boolean):boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.onClick(android.view.View):void, com.android.camera.fragment.mode.FragmentMoreModeBase.Ac(com.android.camera.fragment.mode.FragmentMoreModeBase):void, com.android.camera.fragment.mode.more.FragmentMoreModeTab.Td():void, com.android.camera.fragment.modeselector.FragmentModeSelector.J9():void, com.android.camera.fragment.top.FragmentTopAlert.alertParameterDescriptionTip(int, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.alertUpdateValue(int, int, java.lang.String):void, com.android.camera.fragment.top.FragmentTopConfig.sf(com.android.camera.data.data.c, java.lang.String, java.lang.String):void, com.android.camera.fragment.top.FragmentTopMenu.Cf(int, boolean):void, com.android.camera.module.AmbilightModule.tryRemoveCountDownMessage():void, com.android.camera.module.Camera2Module.onPictureTakenFinished(boolean, long, int):void, com.android.camera.module.SuperMoonModule.onPreviewSessionSuccess(android.hardware.camera2.CameraCaptureSession):void, com.android.camera.module.VideoModule.lambda$notifyFirstFrameArrived$63():void, com.android.camera.module.pano.PanoramaModuleBase.onRenderRequested():void, com.android.camera.module.video.SlowMotionModule.consumeMotionResult(java.lang.Long):void, com.android.camera.module.video.SlowMotionModule.slowMotionSuperClickEvent():boolean, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.forceExitFriendMode(boolean):void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.1.handleMessage(android.os.Message):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.lambda$showExitDialog$25(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.startConnectManager(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.stopMonitorConnect():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.1.onAdvertingResult(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.1.onServiceError(int, java.lang.String):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.1.onServiceUnbind():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioZoomItemBuilder$86(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getCloseObjectFocusItemBuilder$97(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.reStartCurrentModule():void, com.xiaomi.microfilm.milive.mode.MiLiveModule.onSingleTapUp(int, int, boolean):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onRenderRequested():void] */
    public /* synthetic */ p(int i10) {
        this.f8937a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8937a) {
            case 0:
                ((InterfaceC1108z0) obj).Ih();
                break;
            case 1:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).updateSnapCondition(0);
                break;
            case 2:
                ((L0) obj).G2();
                break;
            case 3:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 4:
                ((j1) obj).refreshTopMenu();
                break;
            case 5:
                ((V3.B) obj).Xe();
                break;
            case 6:
                ((a4.d) obj).Sc(false);
                break;
            case 7:
                FragmentTopAlert.lambda$alertUpdateValue$25((InterfaceC1160a) obj);
                break;
            case 8:
                FragmentTopAlert.lambda$alertParameterDescriptionTip$50((S3.j) obj);
                break;
            case 9:
                ((V3.B) obj).Q0("e");
                break;
            case 10:
                ((InterfaceC2673a) obj).T3(true);
                break;
            case 11:
                W3.a aVar = (W3.a) obj;
                aVar.Ud();
                aVar.l1();
                break;
            case 12:
                ((c1) obj).reInitAlert(false);
                break;
            case 13:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.eqg);
                break;
            case 14:
                SuperMoonModule.lambda$onPreviewSessionSuccess$9((FragmentActivity) obj);
                break;
            case 15:
                ((e1) obj).updateVideoFlash();
                break;
            case 16:
                ((H0) obj).z();
                break;
            case 17:
                ((InterfaceC1064d) obj).j7();
                break;
            case 18:
                ((g5.d) obj).Z5();
                break;
            case 19:
                ((V3.B) obj).a6();
                break;
            case 20:
                FragmentCineManuallyExtra.lambda$onManuallyDataChanged$6((V3.B) obj);
                break;
            case 21:
                ((InterfaceC1087o0) obj).U4();
                break;
            case 22:
                ((c1) obj).clearVideoUltraClear();
                break;
            case 23:
                TopBarUtils.lambda$getAiAudioZoomItemBuilder$84((e1) obj);
                break;
            case 24:
                TopBarUtils.lambda$getCloseObjectFocusItemBuilder$94((e1) obj);
                break;
            case 25:
                ((X) obj).m();
                break;
            case 26:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 27:
                ((Yc.d) obj).requestRender();
                break;
            case 28:
                ((e1) obj).updateConfigItem(181);
                break;
            default:
                ((InterfaceC1087o0) obj).P9(-2);
                break;
        }
    }
}
