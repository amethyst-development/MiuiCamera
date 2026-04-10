package V3;

import A3.C0713o;
import P5.AbstractC0984a;
import android.util.SparseIntArray;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.features.mode.equipstreet.EquipStreetModule;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8960a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.U3.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.Hf(int):void, F2.b.onClick(android.view.View):void, V3.j1.A9():void, com.android.camera.features.mode.equipstreet.EquipStreetModule.onKeyDown(int, android.view.KeyEvent):boolean, com.android.camera.features.mode.street.StreetModule.checkShutterCondition():boolean, com.android.camera.fragment.FragmentBeauty.initView(android.view.View):void, com.android.camera.fragment.FragmentBeauty.onDestroyView():void, com.android.camera.fragment.clone.FragmentCloneProcess.ud(com.android.camera.fragment.clone.FragmentCloneProcess, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.removeViewToTipLayout(android.view.View, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.G(int, java.lang.String, java.lang.String):void, com.android.camera.fragment.top.FragmentTopMenu.onDetach():void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.AmbilightModule.performKeyClicked(int, java.lang.String, android.view.KeyEvent, boolean):void, com.android.camera.module.BaseModule.checkDisplayOrientation():void, com.android.camera.module.BaseModule.checkShutterCondition():boolean, com.android.camera.module.BaseModule.restoreBottom():void, com.android.camera.module.Camera2Module.handleMessage(int, android.os.Message):boolean, com.android.camera.module.Camera2Module.lambda$onCaptureCompleted$24():void, com.android.camera.module.CloneModule.onInactive():void, com.android.camera.module.LongExposureModule.onActionPause():void, com.android.camera.module.SuperMoonModule.checkShutterCondition():boolean, com.android.camera.module.VideoModule.lambda$notifyFirstFrameArrived$65():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.setClickEnable(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hidePopupBottom():void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onFriendModeConnectSuccess(java.lang.String):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getEquipTopItemBuilder$43(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getHandGestureItemBuilder$65(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter.setData(java.util.List<r2.g>, boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.enableMainSource():void, com.xiaomi.milive.mode.MiLiveMasterModule.onKeyDown(int, android.view.KeyEvent):boolean, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.unRegister(S3.f):void, com.xiaomi.mimoji.common.module.MimojiModule.onReviewDoneClicked():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onShutterButtonClick(int):boolean] */
    public /* synthetic */ i1(int i10) {
        this.f8960a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.equipstreet.EquipStreetModule.Pi(V3.d0):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8960a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(13, 255)) {
                    interfaceC1065d0.U3(13, 255, 3);
                    return;
                }
                return;
            case 1:
                ((c1) obj).alertFaceDetect(false, -1);
                return;
            case 2:
                ((P0) obj).F5();
                return;
            case 3:
                ((Window) obj).setGravity(48);
                return;
            case 4:
                ((e1) obj).updateConfigItem(170);
                return;
            case 5:
                ((e1) obj).updateConfigItem(193);
                return;
            case 6:
                EquipStreetModule.lambda$onKeyDown$3((InterfaceC1065d0) obj);
                return;
            case 7:
                ((InterfaceC1072h) obj).Ua();
                return;
            case 8:
                ((S3.b) obj).X3();
                return;
            case 9:
                ((FilterData) obj).setDownloadState(17);
                return;
            case 10:
                FragmentTopAlert.lambda$removeViewToTipLayout$13((S3.j) obj);
                return;
            case 11:
                ((e1) obj).updateConfigItem(214);
                return;
            case 12:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.M8(1, 16)) {
                    interfaceC1065d02.H2(1, 1, 20);
                    return;
                }
                return;
            case 13:
                ((c1) obj).hideAlert();
                return;
            case 14:
                ((InterfaceC1087o0) obj).j2();
                return;
            case 15:
                ((InterfaceC1064d) obj).h9(false);
                return;
            case 16:
                Camera2Module.lambda$onCaptureCompleted$23((O0) obj);
                return;
            case 17:
                ((A) obj).U1();
                return;
            case 18:
                ((AbstractC0984a) obj).i();
                return;
            case 19:
                VideoModule.lambda$notifyFirstFrameArrived$64((e1) obj);
                return;
            case 20:
                FragmentCineManually.lambda$setClickEnable$16((InterfaceC1065d0) obj);
                return;
            case 21:
                ((InterfaceC1097u) obj).hideGuide();
                return;
            case 22:
                FragmentCinemasterProcess.lambda$hidePopupBottom$13((InterfaceC1065d0) obj);
                return;
            case 23:
                ((B) obj).bd(160, true);
                return;
            case 24:
                TopBarUtils.lambda$getHandGestureItemBuilder$64((e1) obj);
                return;
            case 25:
                SparseIntArray sparseIntArray = ((f0.m0) obj).f21902a;
                if (sparseIntArray == null || sparseIntArray.size() <= 0) {
                    return;
                }
                sparseIntArray.clear();
                return;
            case 26:
                L0.X x2 = (L0.X) obj;
                synchronized (x2.f4537k) {
                    x2.f4536j.forEach(new C0713o(x2, 4));
                    break;
                }
                return;
            case 27:
                ((Rc.j) obj).p0();
                return;
            case 28:
                ((e1) obj).updateConfigItem(217);
                return;
            default:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.eqg);
                return;
        }
    }
}
