package a2;

import A.C0589l2;
import L0.X;
import V3.B;
import V3.D;
import V3.G0;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.U;
import V3.b1;
import V3.c1;
import V3.e1;
import android.view.Window;
import bb.InterfaceC1367a;
import com.android.camera.R;
import com.android.camera.guide.Banner;
import com.android.camera.module.BaseModule;
import f0.C2288A;
import java.util.function.Consumer;
import java.util.function.IntSupplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10668a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.p2.run():void, A3.d1.run():void, N2.a.onClick(android.view.View):void, com.android.camera.Camera.Lj():void, com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.previewCallback(l4.v$a, android.graphics.Bitmap):void, com.android.camera.features.mode.doc.DocModule.lambda$showDocumentPreview$5():void, com.android.camera.fragment.BasePanelFragment.onShot(X.h):void, com.android.camera.fragment.FragmentBottomIntentDone.onClick(android.view.View):void, com.android.camera.fragment.beauty.TemplateMakeupsFragment.showSlideMaskView(boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.modeselector.FragmentZoomView.onHiddenChanged(boolean):void, com.android.camera.fragment.top.FragmentTopAlert.lambda$showCloseConfirm$41(android.content.DialogInterface):void, com.android.camera.fragment.top.FragmentTopConfig.onBackEvent(int):boolean, com.android.camera.fragment.top.FragmentTopMenu.Cf(int, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.show():void, com.android.camera.module.BaseModule.onDeviceKeepMoving(double):boolean, com.android.camera.module.DollyZoomModule.onReviewDoneClicked():void, com.android.camera.module.FilmDreamModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.pano.PanoramaModuleBase.handleMessage(int, android.os.Message):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.onResume():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.top.TopAlertImp.alertFlashFrontAdjustSwitchLayout(boolean, boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.forceShowMenuIndicator():void, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.switchToRecordWindow(int):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.onReviewCancelClicked():void, hd.f.Z():void] */
    public /* synthetic */ d(int i10) {
        this.f10668a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10668a) {
            case 0:
                ((InterfaceC1058a) obj).o2(0);
                break;
            case 1:
                o3.o oVarD = C0589l2.d(7, 177, 1);
                oVarD.e = true;
                oVarD.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 2:
                ((B) obj).l6(true, true);
                break;
            case 3:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 4:
                ((c1) obj).clearZoomAlertStatus();
                break;
            case 5:
                ((a4.d) obj).Sc(true);
                break;
            case 6:
                ((BaseModule) obj).getCameraManager().j(0);
                break;
            case 7:
                ((G0) obj).bb(false, new IntSupplier[0]);
                break;
            case 8:
                ((BaseModule) obj).enableCameraControls(true);
                break;
            case 9:
                ((c1) obj).reInitAlert(true);
                break;
            case 10:
                ((S3.j) obj).z7(1);
                break;
            case 11:
                ((B) obj).Fd(new boolean[0]);
                break;
            case 12:
                ((InterfaceC1087o0) obj).w9(false);
                break;
            case 13:
                ((B) obj).c1(null, false);
                break;
            case 14:
                ((Window) obj).addFlags(128);
                break;
            case 15:
                ((Window) obj).addFlags(128);
                break;
            case 16:
                ((c1) obj).alertAiDetectTipHint(8, (String) null, 0L);
                break;
            case 17:
                ((c1) obj).alertAiDetectTipHint(8, R.string.gop, -1L);
                break;
            case 18:
                ((B) obj).i7(526);
                break;
            case 19:
                ((e1) obj).forceShowMenuIndicator();
                break;
            case 20:
                ((X) obj).m();
                break;
            case 21:
                ((Yc.f) obj).Bb(0);
                break;
            case 22:
                int i10 = Banner.f15393l;
                ((d3.m) obj).onBackEvent(6);
                break;
            case 23:
                if (!((e1) obj).isExtraMenuShowing()) {
                    c1.impl().ifPresent(new C2288A(1));
                }
                break;
            case 24:
                ((InterfaceC1064d) obj).announceForAccessibility(R.string.eqg);
                break;
            case 25:
                ((D) obj).getClass();
                break;
            case 26:
                ((InterfaceC1075i0) obj).y2();
                break;
            case 27:
                ((InterfaceC1367a) obj).P2(true);
                break;
            case 28:
                ((U) obj).onRemoteServerClose();
                break;
            default:
                ((b1) obj).A3(true, true, true);
                break;
        }
    }
}
