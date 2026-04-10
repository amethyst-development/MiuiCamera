package V1;

import A.RunnableC0532a0;
import V3.E0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.K;
import V3.N0;
import V3.W0;
import V3.c1;
import V3.e1;
import android.animation.Animator;
import android.app.Activity;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.Camera2Module;
import com.android.camera.ui.FlashHaloView;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.function.Consumer;
import lb.InterfaceC2898a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8946a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.capture.A.b():void, com.android.camera.features.mode.street.StreetModule.volumeDoubleClickAndCapture():void, com.android.camera.fragment.BaseFragment.showHideTopBar(boolean):void, com.android.camera.fragment.FragmentBeauty.zh(int):boolean, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.onFunctionClick(android.widget.AdapterView<?>, android.view.View, int, long):void, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.onViewCreatedAndVisibleToUser(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.kd():void, com.android.camera.fragment.dual.FragmentZoomToggle.si():boolean, com.android.camera.fragment.manually.FragmentManually.removeExtra():void, com.android.camera.fragment.top.FragmentTopAlert.clearSoftLightSwitch():void, com.android.camera.fragment.top.FragmentTopConfig.onTimerClick(android.view.View):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.AmbilightModule.onShutterButtonClick(int):boolean, com.android.camera.module.BaseModule.startFaceDetection():void, com.android.camera.module.Camera2Module.setRemoteCapture(boolean):void, com.android.camera.module.Camera2Module.startNormalCapture(int):boolean, com.android.camera.module.CloneModule.onShutterButtonClick(int, boolean):void, com.android.camera.module.FakerModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.SuperMoonModule.onShutterButtonClick(int):boolean, com.android.camera.module.VideoModule.lambda$onNewUriArrived$51():void, com.android.camera.module.WideSelfieModule.onSingleTapUp(int, int, boolean):void, com.android.camera.module.video.SlowMotionModule.updateSuperSlowMotionMotionUi():void, com.android.camera.panorama.MorphoSensorFusion.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.P0.accept(java.lang.Object):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.onBackEvent(int):boolean, com.xiaomi.microfilm.milive.mode.MiLiveModule.initReview(java.util.List<d0.k>, java.lang.String):void, com.xiaomi.microfilm.milive.mode.MiLiveModule.onShutterButtonClick(int):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.doReverse():void, com.xiaomi.milive.mode.MiLiveMasterModule.onShutterButtonClick(int):boolean, com.xiaomi.mimoji.common.module.MimojiModule.onShutterButtonClick(int):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.enterAsdScene(int):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onShutterButtonClick(int):boolean, s4.f.run():void, s4.i.onComplete():void] */
    public /* synthetic */ x(int i10) {
        this.f8946a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.street.StreetModule.Fi(V3.W0):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.BaseFragment.Cb(V3.K):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.FakerModule.m9(android.view.Window):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.SlowMotionModule.pj(V3.d):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.B(V3.c1):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8946a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                int i10 = FragmentBottomAction.f13776r0;
                if (!InterfaceC1065d0.mh(242, interfaceC1065d0.u0(2))) {
                    interfaceC1065d0.U3(2, 242, 1);
                }
                break;
            case 1:
                ((a4.c) obj).X(4);
                break;
            case 2:
                ((S3.j) obj).z7(4);
                break;
            case 3:
                ((N0) obj).removeExtra();
                break;
            case 4:
                ((V3.B) obj).Ah(false);
                break;
            case 5:
                ((InterfaceC1064d) obj).kg(false);
                break;
            case 6:
                Bg.l.v(CameraSchedulers.sMainThreadScheduler, new RunnableC0532a0((Activity) obj, 15), 300L);
                break;
            case 7:
                ((InterfaceC1065d0) obj).U3(7, 212, 3);
                break;
            case 8:
                ((W0) obj).Ng(true);
                break;
            case 9:
                BaseFragment.lambda$showHideTopBar$3((K) obj);
                break;
            case 10:
                ((S3.j) obj).C0(2);
                break;
            case 11:
                ((InterfaceC1092r0) obj).d5(4, true);
                break;
            case 12:
                ((com.android.camera.data.data.w) obj).f12827g = false;
                break;
            case 13:
                FragmentTopAlert.lambda$clearSoftLightSwitch$30((S3.j) obj);
                break;
            case 14:
                ((V3.B) obj).Ta(SessionDescription.SUPPORTED_SDP_VERSION);
                break;
            case 15:
                ((e1) obj).updateConfigItem(165);
                break;
            case 16:
                ((FragmentActivity) obj).onUserInteraction();
                break;
            case 17:
                ((InterfaceC1087o0) obj).e8(1);
                break;
            case 18:
                ((InterfaceC2898a) obj).Mg();
                break;
            case 19:
                Camera2Module.lambda$startNormalCapture$6((FragmentActivity) obj);
                break;
            case 20:
                ((Window) obj).addFlags(128);
                break;
            case 21:
                ((V3.B) obj).c1(null, false);
                break;
            case 22:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 23:
                ((InterfaceC1064d) obj).nb();
                break;
            case 24:
                ((E0) obj).td("panorama");
                break;
            case 25:
                Animator animator = (Animator) obj;
                int i11 = FlashHaloView.f16208q0;
                if (animator != null && animator.isRunning()) {
                    animator.cancel();
                    animator.removeAllListeners();
                    break;
                }
                break;
            case 26:
                ((c1) obj).alertFlashFrontAdjustSwitchLayout(false, false);
                break;
            case 27:
                ((Rc.f) obj).b0(false);
                break;
            case 28:
                ((c1) obj).alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            default:
                ((a4.d) obj).ea();
                break;
        }
    }
}
