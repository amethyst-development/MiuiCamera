package com.android.camera.features.mode.capture;

import A.C0589l2;
import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1084n;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.c1;
import V3.e1;
import V3.j1;
import android.view.Window;
import bb.InterfaceC1367a;
import com.android.camera.R;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.android.camera.module.TimeFreezeModule;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13047a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.G():void, com.android.camera.features.mode.doc.DocModule.prepareNormalCapture(android.hardware.camera2.CaptureResult, P5.a1$a):void, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment.Zh(int):void, com.android.camera.fragment.beauty.h.onItemClick(android.widget.AdapterView, android.view.View, int, long):void, com.android.camera.fragment.manually.FragmentManually.Fh():void, com.android.camera.fragment.manually.FragmentManually.Yf(com.android.camera.fragment.manually.FragmentManually, int, int, boolean, com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter, com.android.camera.data.data.c, V3.d0):void, com.android.camera.fragment.modeselector.FragmentZoomView.y7():void, com.android.camera.fragment.top.FragmentTopAlert.updateProVideoRecordingSimpleView(boolean):void, com.android.camera.fragment.top.FragmentTopConfig.Cf(r2.g, android.widget.ImageView, int, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.xi(android.view.View):void, com.android.camera.module.AmbilightModule.startAmbilightShooting():void, com.android.camera.module.BaseModule.onKeyDown(int, android.view.KeyEvent):boolean, com.android.camera.module.SuperMoonModule.onPictureTakenFinished(boolean, long, int):void, com.android.camera.module.TimeFreezeModule.onReviewDoneClicked():void, com.android.camera.module.VideoModule.onStartRecorderSucceed():void, com.android.camera.module.VideoModule.pausePreview():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.onRemoteRecordingStateChanged(java.lang.String, boolean):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.startFriendProcess():void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.expandMenuIndicator():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getCineMasterItemBuilder$114(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.showSetupWizard():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.updateReselectButton():void, com.xiaomi.microfilm.milive.mode.MiLiveModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.microfilm.vlogpro.mode.VlogProModule.onShutterButtonClick(int):boolean, com.xiaomi.milive.ui.FragmentLiveTemplate.onBackEvent(int):boolean, com.xiaomi.mimoji.common.module.MimojiModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.gif.FragmentGifEdit.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, hd.f.h4(com.xiaomi.mimoji.common.bean.AvatarItem):boolean] */
    public /* synthetic */ i(int i10) {
        this.f13047a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13047a) {
            case 0:
                ((j1) obj).refreshTopMenu();
                break;
            case 1:
                ((j1) obj).refreshTopMenu();
                break;
            case 2:
                ((j1) obj).refreshTopMenu();
                break;
            case 3:
                ((InterfaceC1092r0) obj).d5(4, false);
                break;
            case 4:
                ((e1) obj).updateConfigItem(208);
                break;
            case 5:
                ((InterfaceC1065d0) obj).H2(7, 1, 20);
                break;
            case 6:
                ((c1) obj).alertAiEnhancedVideoHint(0, R.string.gbu);
                break;
            case 7:
                ((V3.B) obj).i7(225);
                break;
            case 8:
                ((e1) obj).clearAllTipsState();
                break;
            case 9:
                ((InterfaceC1087o0) obj).k0(true);
                break;
            case 10:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.eqg);
                break;
            case 11:
                TimeFreezeModule.lambda$onReviewDoneClicked$4((e1) obj);
                break;
            case 12:
                ((AbstractC0984a) obj).j0();
                break;
            case 13:
                ((InterfaceC1087o0) obj).b();
                break;
            case 14:
                ((J) obj).keepScreenOn();
                break;
            case 15:
                ((e1) obj).expandMenuIndicator();
                break;
            case 16:
                ((V3.B) obj).i7(145);
                break;
            case 17:
                ((J0.a) obj).c(R.string.gl0);
                break;
            case 18:
                DualVideoRecordModule.lambda$updateReselectButton$3((e1) obj);
                break;
            case 19:
                ((Window) obj).addFlags(128);
                break;
            case 20:
                ((j1) obj).dismiss(4, 3);
                break;
            case 21:
                ((Window) obj).addFlags(128);
                break;
            case 22:
                ((InterfaceC1084n) obj).getClass();
                break;
            case 23:
                o3.o oVarD = C0589l2.d(8, 179, 3);
                oVarD.d(2, 179, 1);
                oVarD.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 24:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.M8(6, 16)) {
                    interfaceC1065d0.H2(6, 65529, 20);
                }
                if (interfaceC1065d0.M8(2, 16)) {
                    interfaceC1065d0.H2(2, 242, 20);
                }
                break;
            case 25:
                ((c1) obj).alertSlideSwitchLayout(false, 514);
                break;
            case 26:
                if (!((InterfaceC1065d0) obj).Wb(7, 254)) {
                    InterfaceC1065d0.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.m(6));
                }
                break;
            case 27:
                ((InterfaceC1086o) obj).W5();
                break;
            case 28:
                ((InterfaceC1367a) obj).P2(false);
                break;
            default:
                P4.c.a(((BaseModule) obj).getModuleIndex(), "attr_video_smooth_zoom", true);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Fc.b.d1(int, boolean, android.view.View):void] */
    public /* synthetic */ i(com.android.camera.data.data.d dVar) {
        this.f13047a = 22;
    }
}
