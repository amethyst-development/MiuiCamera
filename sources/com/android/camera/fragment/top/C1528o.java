package com.android.camera.fragment.top;

import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1096t0;
import V3.N0;
import V3.X0;
import V3.a1;
import V3.c1;
import V3.e1;
import android.view.Window;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1528o implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14938a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.d1.run():void, com.android.camera.fragment.manually.FragmentManuallyExtra.onExclusionCallback(boolean):void, com.android.camera.fragment.modeselector.FragmentZoomView.L4():void, com.android.camera.fragment.top.FragmentTopConfig.Cf(r2.g, android.widget.ImageView, int, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.Camera2Module.onUserInteraction():void, com.android.camera.module.DollyZoomModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.VideoModule.onStartRecorderSucceed():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.onRemoteRecordingStateChanged(java.lang.String, boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.stopMonitorConnect():void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.stopFriendProcess():void, com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarLayout.notifyThemeChanged():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.setFlashMode(java.lang.String):void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.onCameraPickerClicked(android.view.View):boolean, com.xiaomi.microfilm.milive.mode.MiLiveModule.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.xiaomi.milive.mode.MiLiveMasterModule.onBackPressed():boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.onKeyDown(int, android.view.KeyEvent):boolean, f0.A.accept(java.lang.Object):void, hd.f.h4(com.xiaomi.mimoji.common.bean.AvatarItem):boolean] */
    public /* synthetic */ C1528o(int i10) {
        this.f14938a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14938a) {
            case 0:
                ((c1) obj).alertAiEnhancedVideoHint(8, R.string.gbu);
                break;
            case 1:
                ((e1) obj).updateConfigItem(194);
                break;
            case 2:
                ((V3.B) obj).Q0("e");
                break;
            case 3:
                ((InterfaceC1087o0) obj).onUserInteraction();
                break;
            case 4:
                ((Window) obj).clearFlags(128);
                break;
            case 5:
                ((X0) obj).F0();
                break;
            case 6:
                ((com.android.camera.module.J) obj).keepScreenOnAwhile();
                break;
            case 7:
                ((IExtraTopBarLayout) obj).notifyThemeChanged();
                break;
            case 8:
                DualVideoModuleBase.lambda$setFlashMode$2((L0.X) obj);
                break;
            case 9:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.erg);
                break;
            case 10:
                ((AbstractC0984a) obj).b0(true);
                break;
            case 11:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 12:
                ((Yc.d) obj).Ag();
                break;
            case 13:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                int iY5 = interfaceC1065d0.y5(8);
                int iY52 = interfaceC1065d0.y5(1);
                int iY53 = interfaceC1065d0.y5(2);
                oVar.c(1, iY52 > iY5 ? iY52 - iY5 : iY52, 24);
                oVar.c(2, iY52 + iY53, 24);
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 14:
                c1 c1Var = (c1) obj;
                c1Var.alertSlideSwitchLayout(false, 514);
                c1Var.alertFaceDetect(false, -1);
                break;
            case 15:
                ((N0) obj).setClickEnable(true);
                break;
            case 16:
                ((InterfaceC1096t0) obj).resetManuallyUnselected();
                break;
            case 17:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(6, 202)) {
                    interfaceC1065d02.H2(6, 202, 21);
                }
                break;
            case 18:
                ((InterfaceC1065d0) obj).U3(8, -4, 3);
                break;
            default:
                ((a1) obj).onComplete();
                break;
        }
    }
}
