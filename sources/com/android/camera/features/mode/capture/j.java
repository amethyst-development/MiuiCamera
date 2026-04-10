package com.android.camera.features.mode.capture;

import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1077j0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.L;
import V3.L0;
import V3.X0;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.j1;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.fragment.Q;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.CloneModule;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13048a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.cinemaster.CinemasterModule.lambda$new$9():void, com.android.camera.fragment.AbstractFragment.baseUpdateView(android.view.View, android.os.Bundle):void, com.android.camera.fragment.FragmentTimerCapture.A3(boolean, boolean, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.closeLiveMasterMusic():void, com.android.camera.fragment.top.FragmentTopConfig.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.top.FragmentTopConfig.onBackEvent(int):boolean, com.android.camera.fragment.top.FragmentTopMenu.onShot(X.h):void, com.android.camera.module.AmbilightModule.keepScreenOn():void, com.android.camera.module.Camera2Module.handleMessage(int, android.os.Message):boolean, com.android.camera.module.Camera2Module.showPostCaptureAlert():void, com.android.camera.module.Camera2Module.updatePreviewSurface():void, com.android.camera.module.CloneModule.lambda$onCloneMessage$1():void, com.android.camera.module.FriendModule.startNormalCapture(int):boolean, com.android.camera.module.SuperMoonModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.VideoModule.doStopUI():void, com.android.camera.module.WideSelfieModule.keepScreenOn():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideClient():void, com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView.init():void, com.android.camera2.compat.theme.custom.mm.top.TimerBurstView.init():void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.updateVideoFlash():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getLiveShotItemBuilder$56(boolean, android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.closeCamera():void, com.xiaomi.microfilm.vlog.vv.FragmentVVProcess.onSnapClick():void, com.xiaomi.milive.mode.MiLiveMasterModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onReviewDoneClicked():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.Zc():void, d2.e.d1(int, boolean, android.view.View):void] */
    public /* synthetic */ j(int i10) {
        this.f13048a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13048a) {
            case 0:
                ((V3.B) obj).l6(true, true);
                break;
            case 1:
                ((BaseModule) obj).stopCameraSound();
                break;
            case 2:
                Q.a aVar = (Q.a) obj;
                if (aVar.f13494a == Q.a.EnumC0209a.b) {
                    Log.d("LayoutParamsSwitcher", "switcherDoneListener cancel.", new Object[0]);
                    aVar.a(Q.a.EnumC0209a.f13496c);
                    break;
                }
                break;
            case 3:
                ((S3.j) obj).C0(4);
                break;
            case 4:
                FragmentTopAlert.lambda$closeLiveMasterMusic$43((InterfaceC1077j0) obj);
                break;
            case 5:
                ((c1) obj).alertAiDetectTipHint(8, R.string.gop, -1L);
                break;
            case 6:
                ((c1) obj).alertUpdateValue(0, 0, null);
                break;
            case 7:
                ((f1) obj).onExtraMenuVisibilityChange(false);
                break;
            case 8:
                ((a4.d) obj).Sc(true);
                break;
            case 9:
                ((Window) obj).addFlags(128);
                break;
            case 10:
                ((Window) obj).clearFlags(128);
                break;
            case 11:
                ((InterfaceC1087o0) obj).L8();
                break;
            case 12:
                Camera2Module.lambda$showPostCaptureAlert$32((InterfaceC1087o0) obj);
                break;
            case 13:
                CloneModule.lambda$onCloneMessage$0((V3.A) obj);
                break;
            case 14:
                ((S3.d) obj).startCaptureAnimation();
                break;
            case 15:
                ((Window) obj).addFlags(128);
                break;
            case 16:
                ((Window) obj).addFlags(128);
                break;
            case 17:
                ((X0) obj).z5();
                break;
            case 18:
                ((L0) obj).L5(1);
                break;
            case 19:
                ((StrikethroughDrawable) obj).init();
                break;
            case 20:
                ((e1) obj).updateVideoFlash();
                break;
            case 21:
                TopBarUtils.lambda$getLiveShotItemBuilder$55((c1) obj);
                break;
            case 22:
                ((AbstractC0984a) obj).b = null;
                break;
            case 23:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 24:
                ((AbstractC0984a) obj).b0(true);
                break;
            case 25:
                ((Window) obj).clearFlags(128);
                break;
            case 26:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.eqg);
                break;
            case 27:
                ((L) obj).T9();
                break;
            case 28:
                CinemasterModule.lambda$new$8((j1) obj);
                break;
            default:
                ((Yc.f) obj).Y0(((Tc.v) Z.a.d().a(Tc.v.class)).b(1));
                break;
        }
    }
}
