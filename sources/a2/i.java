package a2;

import V3.B;
import V3.E0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.W0;
import V3.a1;
import V3.c1;
import V3.e1;
import V3.j1;
import android.view.Window;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.WideSelfieModule;
import com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import h1.InterfaceC2673a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10674a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K1.b.onClick(android.view.View):void, Nf.j.onSurfaceDestroy():void, W1.l.onClick(android.view.View):void, com.android.camera.features.mode.equipstreet.EquipStreetModule.lambda$onKeyDown$3(V3.d0):void, com.android.camera.fragment.FragmentBeauty.zh(int):boolean, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.onViewCreatedAndVisibleToUser(boolean):void, com.android.camera.fragment.top.FragmentTopConfig.sf(com.android.camera.data.data.c, java.lang.String, java.lang.String):void, com.android.camera.fragment.top.FragmentTopMenu.onDetach():void, com.android.camera.fragment.top.FragmentTopMenu.yi():void, com.android.camera.module.Camera2Module.onShineChanged(int):void, com.android.camera.module.Camera2Module.setRemoteCapture(boolean):void, com.android.camera.module.FriendModule.onNewUriArrived(android.net.Uri, boolean, java.lang.String, boolean):void, com.android.camera.module.LongExposureModule.startTimeRecording():void, com.android.camera.module.SuperMoonModule.onSingleTapUp(int, int, boolean):void, com.android.camera.module.VideoModule.showPostProcessIfNeed():void, com.android.camera.module.WideSelfieModule.startSaveTask(byte[], int, int, int):void, com.android.camera.panorama.MorphoPanoramaGP3.<clinit>():void, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.callHostPictureReceived(byte[], java.lang.String, int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hidePopupBottom():void, com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment.onFilterItemChange(int, boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.onBackEvent(int):boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$tryAnimBlackCover$61():void, com.xiaomi.microfilm.vlog.vv.FragmentVVPreview.Ac(int, android.view.View):void, com.xiaomi.microfilm.vlogpro.mode.VlogProModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.doReverse():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.lambda$onInactive$8():void] */
    public /* synthetic */ i(int i10) {
        this.f10674a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment.si(V3.e1):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10674a) {
            case 0:
                InterfaceC1098u0 interfaceC1098u0 = (InterfaceC1098u0) obj;
                interfaceC1098u0.Sa(true);
                interfaceC1098u0.Z7(false);
                break;
            case 1:
                ((InterfaceC1065d0) obj).U3(7, 16777202, 1);
                break;
            case 2:
                ((j1) obj).refreshTopMenu();
                break;
            case 3:
                ((j1) obj).H0(10);
                break;
            case 4:
                ((W0) obj).Ng(true);
                break;
            case 5:
                ((com.android.camera.data.data.w) obj).f12827g = true;
                break;
            case 6:
                ((InterfaceC2673a) obj).T3(false);
                break;
            case 7:
                ((B) obj).Fd(new boolean[0]);
                break;
            case 8:
                ((e1) obj).collapseMenuIndicator();
                break;
            case 9:
                ((InterfaceC1087o0) obj).E3();
                break;
            case 10:
                ((a1) obj).pd(-1);
                break;
            case 11:
                ((S3.d) obj).onHostPictureSaveFinished();
                break;
            case 12:
                LongExposureModule.lambda$startTimeRecording$5((c1) obj);
                break;
            case 13:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 14:
                ((O0) obj).xg();
                break;
            case 15:
                WideSelfieModule.lambda$startSaveTask$4((e1) obj);
                break;
            case 16:
                ((E0) obj).td("panorama");
                break;
            case 17:
                ((InterfaceC1064d) obj).dc(true);
                break;
            case 18:
                ((B) obj).Lf(false);
                break;
            case 19:
                BaseVideoFilterFragment.lambda$onFilterItemChange$0((e1) obj);
                break;
            case 20:
                ((c1) obj).alertFlashFrontAdjustLayoutClear();
                break;
            case 21:
                ((e1) obj).animTopBlackCover();
                break;
            case 22:
                ((InterfaceC1065d0) obj).h5(65531);
                break;
            case 23:
                ((Window) obj).clearFlags(128);
                break;
            case 24:
                ((Rc.f) obj).doReverse();
                break;
            case 25:
                ((c1) obj).hideSwitchTip();
                break;
            case 26:
                ((B) obj).R8();
                break;
            case 27:
                ((InterfaceC1086o) obj).i4();
                break;
            case 28:
                ((InterfaceC1065d0) obj).U3(22, SplitElfFile.SectionHeader.SHN_COMMON, 1);
                break;
            default:
                o3.o oVar = new o3.o();
                oVar.c(-1, -1, 24);
                oVar.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
        }
    }
}
