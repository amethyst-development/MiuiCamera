package com.android.camera.fragment;

import A.C0589l2;
import V3.G0;
import V3.H0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.L0;
import V3.W0;
import V3.X;
import V3.c1;
import V3.e1;
import android.os.Handler;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.litegallery.GalleryOnItemTouchListener;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.pano.PanoramaModuleBase;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import yb.C3718f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14549a;

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.ProVideoModule.kj(V3.B):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14549a) {
            case 0:
                ((BaseModule) obj).getCameraManager().I0().cancelFocus(true);
                break;
            case 1:
                ((G0) obj).bb(false, new IntSupplier[0]);
                break;
            case 2:
                FragmentTopAlert.lambda$alertVideoUltraClear$51((S3.j) obj);
                break;
            case 3:
                FragmentTopAlert.lambda$clear$29((S3.j) obj);
                break;
            case 4:
                ((c1) obj).alertSubtitleHint(8, R.string.ghd);
                break;
            case 5:
                ((V3.B) obj).B1(184, com.xiaomi.onetrack.util.a.f20365i);
                break;
            case 6:
                ((X) obj).Ef();
                break;
            case 7:
                Camera2Module.lambda$hidePostCaptureAlert$52((InterfaceC1087o0) obj);
                break;
            case 8:
                TimeFreezeModule.lambda$onShutterButtonClick$0((e1) obj);
                break;
            case 9:
                ((L0) obj).animateCapture();
                break;
            case 10:
                PanoramaModule.lambda$stopShooting$5((H0) obj);
                break;
            case 11:
                PanoramaModuleBase.lambda$unRegisterSensorListener$3((com.android.camera.module.K) obj);
                break;
            case 12:
                ((V3.B) obj).w2();
                break;
            case 13:
                FragmentCinemasterProcess.lambda$showClient$4((e1) obj);
                break;
            case 14:
                ((BaseModule) obj).lockScreenOrientation(false);
                break;
            case 15:
                ((V3.B) obj).i7(530);
                break;
            case 16:
                ((J0.a) obj).b.clear();
                break;
            case 17:
                LiveModuleSubVV.lambda$showAuthError$2((FragmentActivity) obj);
                break;
            case 18:
                ((Window) obj).addFlags(128);
                break;
            case 19:
                ((c1) obj).alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            case 20:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                int iY5 = interfaceC1065d0.y5(8);
                int iY52 = interfaceC1065d0.y5(1);
                int iY53 = interfaceC1065d0.y5(2);
                int iY54 = interfaceC1065d0.y5(12);
                oVar.c(1, iY52 + iY5, 24);
                oVar.c(2, iY53 + iY5, 24);
                oVar.c(12, iY5 + iY54, 24);
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 21:
                ((d3.m) obj).bh();
                break;
            case 22:
                o3.o oVarD = C0589l2.d(22, 0, 3);
                oVarD.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 23:
                ((V3.D) obj).getClass();
                break;
            case 24:
                String str = GalleryOnItemTouchListener.e;
                ((Handler) obj).removeCallbacksAndMessages(null);
                break;
            case 25:
                ((V3.B) obj).w2();
                break;
            case 26:
                ((W0) obj).Ng(false);
                break;
            case 27:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 28:
                ((c1) obj).alertSuperNightSeTip(0);
                break;
            default:
                ((C3718f) obj).f30381a.clear();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.Yj(boolean):void, com.android.camera.fragment.top.FragmentTopAlert.alertVideoUltraClear(int, java.lang.String, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.clear(boolean, boolean):void, com.android.camera.fragment.top.FragmentTopConfig.Cf(r2.g, android.widget.ImageView, int, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.BaseModule.onCoverViewShown():void, com.android.camera.module.Camera2Module.hidePostCaptureAlert():void, com.android.camera.module.Camera2Module.showPostCaptureAlert():void, com.android.camera.module.TimeFreezeModule.onShutterButtonClick(com.xiaomi.fenshen.FenShenCam$Mode):void, com.android.camera.module.VideoBase.showAlert():void, com.android.camera.module.VideoModule.captureAnim(boolean):void, com.android.camera.module.pano.PanoramaModule.stopShooting(boolean, boolean):void, com.android.camera.module.pano.PanoramaModuleBase.unRegisterSensorListener():void, com.android.camera.module.video.ProVideoModule.setProVideoLogLut(int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideGuide():boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.showClient():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onCloseFocusClick(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onInactive():void, com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV.lambda$showAuthError$3():void, com.xiaomi.microfilm.vlogpro.mode.VlogProModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.exitAsdScene(int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.initView(android.view.View):void, v3.s.run():void, vb.k.e():void] */
    public /* synthetic */ s(int i10, byte b) {
        this.f14549a = i10;
    }
}
