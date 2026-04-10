package Vc;

import A.C0589l2;
import A.G0;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1073h0;
import V3.InterfaceC1078k;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1105y;
import V3.O0;
import V3.W0;
import V3.X;
import V3.c1;
import V3.e1;
import V3.j1;
import android.app.Dialog;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.fragment.manually.adapter.ManuallyAdapter;
import com.android.camera.module.K;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.pano.PanoramaModuleBase;
import com.android.camera.ui.FocusView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import java.util.Optional;
import java.util.function.Consumer;
import o3.o;
import o3.x;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9039a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.p2.run():void, A3.F.run():void, A3.Q0.L4():void, A3.Q0.b4():void, Ya.d.onClick(android.view.View):void, com.android.camera.fragment.FragmentMainContent.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.FragmentPanorama.notifyLayoutChange():void, com.android.camera.fragment.FragmentPanorama.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.clone.FragmentCloneProcess.N(boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void, com.android.camera.fragment.manually.FragmentManually.onShot(X.h):void, com.android.camera.fragment.top.FragmentTopConfig.onclickCclock(android.view.View):void, com.android.camera.fragment.top.FragmentTopMenu.show():void, com.android.camera.module.Camera2Module.doShutterLongPressAction(int, android.view.KeyEvent, boolean):boolean, com.android.camera.module.CloneModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.SuperMoonModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.VideoModule.doStopUI():void, com.android.camera.module.VideoModule.pauseRecording(boolean, java.util.function.IntFunction):void, com.android.camera.module.pano.PanoramaModule.onSaveCompleted():void, com.android.camera.module.pano.PanoramaModuleBase.unRegisterProtocol():void, com.android.camera.module.video.FilmTimeBackflowModule.onBackPressed():boolean, com.android.camera.module.video.SlowMotionModule.useBackToStopRecording():boolean, com.android.camera.module.video.VideoCastModule.onStopTimer():void, com.android.camera.ui.FocusView.z():void, com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil.setWidgetCameraFilter(java.lang.String, android.content.Intent):void, com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil.setWidgetCameraMasterFilter(java.lang.String, android.content.Intent):void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.onAcceptShutter(java.lang.String):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.removeExtra():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.resetManuallyUnselected():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.lambda$initListener$2(int, boolean, boolean, boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.onPause():void, com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace.onViewCreatedAndVisibleToUser(boolean):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onclickCclock(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getCloseObjectFocusItemBuilder$97(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.stopVideoRecording(boolean):boolean, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.Td():void, gd.h.run():void] */
    public /* synthetic */ a(int i10) {
        this.f9039a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f9039a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 65520)) {
                    o oVarD = C0589l2.d(7, 65520, 3);
                    oVarD.c(-1, -1, 24);
                    oVarD.f27103c = new x();
                    interfaceC1065d0.Bd(oVarD);
                }
                break;
            case 1:
                ((InterfaceC1105y) obj).onStopClicked();
                break;
            case 2:
                Dialog dialog = (Dialog) obj;
                dialog.setCanceledOnTouchOutside(false);
                Optional.ofNullable(dialog.getWindow()).ifPresent(new G0(25));
                break;
            case 3:
                ((B) obj).i7(163);
                break;
            case 4:
                ((W0) obj).Ng(false);
                break;
            case 5:
                ((InterfaceC1078k) obj).Od(false);
                break;
            case 6:
                ((e1) obj).updateConfigItem(194);
                break;
            case 7:
                ((j1) obj).refreshTopMenu();
                break;
            case 8:
                ((InterfaceC1064d) obj).c4(true);
                break;
            case 9:
                X x2 = (X) obj;
                Y.a.f10219f.getClass();
                if (Y.a.g()) {
                    x2.U2();
                }
                break;
            case 10:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 11:
                ((B) obj).b4();
                break;
            case 12:
                ((kb.b) obj).c2(false);
                break;
            case 13:
                ((e1) obj).updateConfigItem(234);
                break;
            case 14:
                ((c1) obj).alertTopBarOperationTip("handle_camera_function", 0, R.string.f6s);
                break;
            case 15:
                ((Window) obj).clearFlags(128);
                break;
            case 16:
                ((Window) obj).clearFlags(128);
                break;
            case 17:
                ((InterfaceC1087o0) obj).c();
                break;
            case 18:
                ((O0) obj).onPause();
                break;
            case 19:
                PanoramaModule.lambda$onSaveCompleted$8((e1) obj);
                break;
            case 20:
                PanoramaModuleBase.lambda$unRegisterProtocol$1((K) obj);
                break;
            case 21:
                ((B) obj).c1(null, false);
                break;
            case 22:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 23:
                int i10 = FocusView.f16219M0;
                ((InterfaceC1073h0) obj).onFocusPositionChange(0, 2);
                break;
            case 24:
                ((InterfaceC1088p) obj).onShutterButtonFocus(true, 2);
                break;
            case 25:
                FragmentCineManually.lambda$resetManuallyUnselected$22((ManuallyAdapter) obj);
                break;
            case 26:
                FragmentCineManually.lambda$removeExtra$2((InterfaceC1065d0) obj);
                break;
            case 27:
                ((StreamTextureView) obj).onPause();
                break;
            case 28:
                FragmentManualWorkspace.lambda$onViewCreatedAndVisibleToUser$6((InterfaceC1065d0) obj);
                break;
            default:
                ((B) obj).i7(530);
                break;
        }
    }
}
