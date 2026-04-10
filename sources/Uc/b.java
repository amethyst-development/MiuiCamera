package Uc;

import P5.AbstractC0984a;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.K;
import V3.X0;
import V3.c1;
import V3.e1;
import Yc.g;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8788a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [V1.j.onClick(android.view.View):void, com.android.camera.features.mode.cinematic.CinematicModule.startVideoRecording():void, com.android.camera.features.mode.pro.rec.ProRecModule.stopVideoRecording(boolean):boolean, com.android.camera.fragment.FragmentMasterFilter.onFilterItemChange(int, boolean):void, com.android.camera.fragment.diraudio.FragmentAudioGain.onExclusionCallback(boolean):void, com.android.camera.fragment.fastmotion.FragmentFastMotionPro.resetManuallyUnselected():void, com.android.camera.fragment.top.FragmentTopAlert.showCloseConfirm():void, com.android.camera.fragment.top.FragmentTopConfig.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.Camera2Module.onSingleTapUp(int, int, boolean):void, com.android.camera.module.DollyZoomModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.FriendModule.startNormalCapture(int):boolean, com.android.camera.module.LongExposureModule.saveLongExposureConfig():void, com.android.camera.module.SuperMoonModule.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.android.camera.module.VideoBase.onBackPressed():boolean, com.android.camera.module.VideoModule.onStartRecorderSucceed():void, com.android.camera.module.VideoModule.resumePreview():void, com.android.camera.module.VideoModule.resumeRecording():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideClient():void, com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView.reset():void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.setConfigMenuResetWhenRestartmode():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onActive():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onPreviewSessionSuccess(android.hardware.camera2.CameraCaptureSession):void, com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList.Eg(com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList):void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.onClick(android.view.View):void] */
    public /* synthetic */ b(int i10) {
        this.f8788a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8788a) {
            case 0:
                ((c1) obj).alertFaceDetect(false, -1);
                break;
            case 1:
                ((B) obj).i7(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6);
                break;
            case 2:
                ((g) obj).Xf(true);
                break;
            case 3:
                ((c1) obj).setMishotTopRightVisibility(false);
                break;
            case 4:
                ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) obj;
                manuallyConfigAdapter.d = -1;
                manuallyConfigAdapter.notifyDataSetChanged();
                break;
            case 5:
                ((B) obj).l6(true, true);
                break;
            case 6:
                ((e1) obj).updateConfigItem(170);
                break;
            case 7:
                ((InterfaceC1087o0) obj).S9(true, false);
                break;
            case 8:
                ((InterfaceC1064d) obj).c4(false);
                break;
            case 9:
                ((InterfaceC1087o0) obj).S9(false, false);
                break;
            case 10:
                ((e1) obj).updateConfigItem(208);
                break;
            case 11:
                ((BaseModule) obj).lockScreenOrientation(true);
                break;
            case 12:
                ((BaseModule) obj).enableCameraControls(false);
                break;
            case 13:
                ((c1) obj).clearVideoUltraClear();
                break;
            case 14:
                ((e1) obj).updateConfigItem(193);
                break;
            case 15:
                ((InterfaceC1064d) obj).n5();
                break;
            case 16:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 17:
                ((Window) obj).addFlags(128);
                break;
            case 18:
                ((InterfaceC1064d) obj).dc(false);
                break;
            case 19:
                ((InterfaceC1064d) obj).ne(3);
                break;
            case 20:
                ((AbstractC0984a) obj).b0(true);
                break;
            case 21:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 22:
                ((AbstractC0984a) obj).q0();
                break;
            case 23:
                ((c1) obj).updateProVideoRecordingSimpleView(true);
                break;
            case 24:
                ((X0) obj).mb();
                break;
            case 25:
                ((CinemasterClient) obj).dismiss(3, 6);
                break;
            case 26:
                ((StrikethroughDrawable) obj).reset();
                break;
            case 27:
                ((e1) obj).setConfigMenuResetWhenRestartmode();
                break;
            case 28:
                ((K) obj).showManualParameterResetDialog();
                break;
            default:
                ((J0.a) obj).getClass();
                break;
        }
    }
}
