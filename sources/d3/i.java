package d3;

import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1097u;
import V3.c1;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR;
import com.xiaomi.camera.rx.CameraSchedulers;
import h1.InterfaceC2673a;
import java.util.LinkedList;
import java.util.function.Consumer;
import o3.o;
import o3.x;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20653a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.cinemaster.CinemasterModule.lambda$new$9():void, com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.hideCaptureReview():void, com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone.Ac(com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone, V3.p):void, com.android.camera.features.mode.pro.rec.ProRecModule.a.run():void, com.android.camera.fragment.lighting.FragmentLightView.onAttach(android.content.Context):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onViewCreated(android.view.View, android.os.Bundle):void, com.android.camera.fragment.modeselector.FragmentModeSelector.Ga():void, com.android.camera.guide.FragmentNewBieGuide.mf():void, com.android.camera.litegallery.GalleryContainerManager.g():void, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR.Db():void, v3.e.onShutterButtonClick(int):boolean, v3.w.g(android.hardware.camera2.CaptureResult, P5.a1$a, boolean):void, v3.w.i():void] */
    public /* synthetic */ i(int i10) {
        this.f20653a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f20653a) {
            case 0:
                ((BaseModule) obj).onDrawBlackFrameChanged(false);
                break;
            case 1:
                ((InterfaceC1097u) obj).onWiFiLost();
                break;
            case 2:
                ((InterfaceC2673a) obj).ob(true);
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o oVar = new o();
                oVar.c(1, interfaceC1065d0.y5(1) + interfaceC1065d0.y5(22), 24);
                oVar.f27103c = new x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 4:
                ((BaseModule) obj).getCameraManager().I0().cancelFocus(true);
                break;
            case 5:
                ((S3.j) obj).z7(4);
                break;
            case 6:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                if (!InterfaceC1065d0.mh(242, interfaceC1065d02.u0(2))) {
                    interfaceC1065d02.U3(2, 242, 1);
                }
                break;
            case 7:
                ((GalleryContainerManager.a) obj).n3();
                break;
            case 8:
                c1 c1Var = (c1) obj;
                if (c1Var.isShow()) {
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new i1.f(c1Var, 6));
                }
                break;
            case 9:
                float f10 = FragmentOCR.f18371h;
                ((InterfaceC1086o) obj).ib(35, false, false, new Object[0]);
                break;
            case 10:
                ((c1) obj).hideRecommendDescTip("speech_shutter_desc");
                break;
            case 11:
                ((InterfaceC1064d) obj).h9(false);
                break;
            default:
                ((InterfaceC1064d) obj).h9(true);
                break;
        }
    }
}
