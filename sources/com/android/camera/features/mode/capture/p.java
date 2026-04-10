package com.android.camera.features.mode.capture;

import A.C0589l2;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1095t;
import V3.Z0;
import V3.c1;
import V3.e1;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.guide.Banner;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.VideoModule;
import com.android.camera.module.pano.PanoramaModuleBase;
import com.android.camera.ui.FocusView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import h1.InterfaceC2673a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13055a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.showCaptureReview():void, com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror.Gd(com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror):void, com.android.camera.fragment.FragmentBottomIntentDone.onBackEvent(int):boolean, com.android.camera.fragment.beauty.b.onItemClick(android.widget.AdapterView, android.view.View, int, long):void, com.android.camera.fragment.manually.FragmentManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.module.Camera2Module.onInactive():void, com.android.camera.module.Camera2Module.onPictureTakenFinished(boolean, long, int):void, com.android.camera.module.CloneModule.onReviewDoneClicked():void, com.android.camera.module.FunModule.onSingleTapUp(int, int, boolean):void, com.android.camera.module.VideoModule.lambda$notifyFirstFrameArrived$61():void, com.android.camera.module.VideoModule.pauseRecording(boolean, java.util.function.IntFunction):void, com.android.camera.module.pano.PanoramaModuleBase.registerProtocol():void, com.android.camera.ui.FocusView.b():void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.configGradientSwitch(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra.1.handleMessage(android.os.Message):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.showPopupBottom():void, com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.onResume():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.refreshExtraMenu():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioZoomItemBuilder$86(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig.hideExtraTopConfig(boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.stopVideoRecording(boolean):boolean, com.xiaomi.microfilm.milive.mode.MiLiveModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.resetToIdle():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.enterAsdScene(int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.Zc():void] */
    public /* synthetic */ p(int i10) {
        this.f13055a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13055a) {
            case 0:
                ((V3.B) obj).i7(183);
                break;
            case 1:
                ((InterfaceC1064d) obj).c4(false);
                break;
            case 2:
                ((BaseModule) obj).getCameraManager().j(0);
                break;
            case 3:
                ((e1) obj).updateConfigItem(208);
                break;
            case 4:
                ((Handler) obj).removeMessages(50);
                break;
            case 5:
                ((InterfaceC1064d) obj).Jc(false);
                break;
            case 6:
                ((V3.B) obj).Gb("PHOTO", false);
                break;
            case 7:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 8:
                VideoModule.lambda$notifyFirstFrameArrived$60((e1) obj);
                break;
            case 9:
                ((S3.j) obj).lb();
                break;
            case 10:
                PanoramaModuleBase.lambda$registerProtocol$0((K) obj);
                break;
            case 11:
                int i10 = FocusView.f16219M0;
                ((InterfaceC1073h0) obj).resetFocusDistance();
                break;
            case 12:
                ((V3.B) obj).S6(2);
                break;
            case 13:
                ((V3.B) obj).Ah(false);
                break;
            case 14:
                ((InterfaceC1095t) obj).resetManuallyUnselected();
                break;
            case 15:
                FragmentCinemasterProcess.lambda$showPopupBottom$12((InterfaceC1065d0) obj);
                break;
            case 16:
                ((StreamTextureView) obj).onResume();
                break;
            case 17:
                ((c1) obj).reConfigTipOfMusicHint(false);
                break;
            case 18:
                ((e1) obj).refreshExtraMenu();
                break;
            case 19:
                ((c1) obj).alertTopBarOperationTip("ai_audio", 0, R.string.gqh);
                break;
            case 20:
                ((View) obj).setVisibility(8);
                break;
            case 21:
                ((Z0) obj).E0(false);
                break;
            case 22:
                ((Window) obj).clearFlags(128);
                break;
            case 23:
                ((Rc.j) obj).hide();
                break;
            case 24:
                ((c1) obj).alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            case 25:
                int i11 = Banner.f15393l;
                ((d3.n) obj).onBackEvent(6);
                break;
            case 26:
                o3.o oVarD = C0589l2.d(22, 0, 3);
                oVarD.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 27:
                ((InterfaceC2673a) obj).ob(false);
                break;
            case 28:
                ((V3.B) obj).i7(235);
                break;
            default:
                ((V3.B) obj).Ah(false);
                break;
        }
    }
}
