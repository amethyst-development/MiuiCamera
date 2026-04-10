package com.android.camera.features.mode.capture;

import L0.X;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1077j0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1099v;
import V3.Z0;
import V3.c1;
import V3.e1;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentWorkapsceBottomList;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import java.util.function.Consumer;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13044a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [O1.w.onClick(android.view.View):void, androidx.appcompat.widget.a.subscribe(io.reactivex.CompletableEmitter):void, com.android.camera.features.mode.doc.DocModule.updateEnablePreviewThumbnail(boolean):void, com.android.camera.fragment.top.FragmentTopAlert.closeLiveMusic():void, com.android.camera.fragment.top.FragmentTopConfig.Cf(r2.g, android.widget.ImageView, int, boolean):void, com.android.camera.fragment.top.FragmentTopConfig.onBackEvent(int):boolean, com.android.camera.fragment.top.FragmentTopMenu.show():void, com.android.camera.module.BaseModule.stopFaceDetection(boolean):void, com.android.camera.module.Camera2Module.lambda$onCaptureCompleted$25():void, com.android.camera.module.CloneModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.FilmDreamModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.VideoModule.reCheckFastMotionConfig():void, com.android.camera.module.pano.PanoramaModule.onSaveCompleted():void, com.android.camera.module.pano.PanoramaModuleBase.handleMessage(int, android.os.Message):boolean, com.android.camera2.compat.theme.custom.mm.manually.FragmentWorkapsceBottomList.reCheckManualParameterReset():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.top.TopAlertImp.alertFlashFrontAdjustSwitchLayout(boolean, boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.startLiveShotAnimation():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getCloseObjectFocusItemBuilder$97(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.switchToRecordWindow(int):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.enterAsdScene(int):void, miuix.appcompat.internal.app.widget.a.run():void] */
    public /* synthetic */ f(int i10) {
        this.f13044a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.FragmentWorkapsceBottomList.yh(V3.B):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13044a) {
            case 0:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 1:
                ((V3.B) obj).Hf(1);
                break;
            case 2:
                ((InterfaceC1099v) obj).bg();
                break;
            case 3:
                FragmentTopAlert.lambda$closeLiveMusic$45((InterfaceC1077j0) obj);
                break;
            case 4:
                ((c1) obj).alertFlashFrontAdjustSwitchLayout(false, false);
                break;
            case 5:
                ((c1) obj).alertSubtitleHint(0, R.string.ghd);
                break;
            case 6:
                ((c1) obj).checkLutTopAlert(8);
                break;
            case 7:
                ((InterfaceC1087o0) obj).e8(2);
                break;
            case 8:
                ((InterfaceC1064d) obj).c();
                break;
            case 9:
                ((Window) obj).addFlags(128);
                break;
            case 10:
                ((Window) obj).clearFlags(128);
                break;
            case 11:
                VideoModule.lambda$reCheckFastMotionConfig$37((V3.B) obj);
                break;
            case 12:
                ((Z0) obj).Va();
                break;
            case 13:
                ((Window) obj).clearFlags(128);
                break;
            case 14:
                FragmentWorkapsceBottomList.lambda$reCheckManualParameterReset$0((V3.B) obj);
                break;
            case 15:
                ((c1) obj).alertUpdateValue(0, 0, null);
                break;
            case 16:
                ((X3.f) obj).dismiss(2, 6);
                break;
            case 17:
                ((e1) obj).startLiveShotAnimation();
                break;
            case 18:
                ((c1) obj).alertTopBarOperationTip("close_focus", 0, R.string.fav);
                break;
            case 19:
                ((X) obj).c(true);
                break;
            case 20:
                ((InterfaceC1065d0) obj).U3(7, 195, 2);
                break;
            case 21:
                ((c1) obj).alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            case 22:
                ((BaseModule) obj).updatePreferenceInWorkThread(10);
                break;
            case 23:
                ((InterfaceC1065d0) obj).U3(22, SplitElfFile.SectionHeader.SHN_COMMON, 1);
                break;
            case 24:
                ((K) obj).Eg(false);
                break;
            case 25:
                ((c1) obj).alertUpdateValue(0, 0, null);
                break;
            case 26:
                ((InterfaceC1088p) obj).onShutterButtonClick(120);
                break;
            case 27:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                interfaceC1065d0.U3(C3594c.d() ? 8 : 22, 268435448, 1);
                break;
            case 28:
                ((InterfaceC1087o0) obj).j4(false);
                Log.d("MultiCaptureManager", "reShow trace focus view stopMultiSnap", new Object[0]);
                break;
            default:
                ((y2.f) obj).q8();
                break;
        }
    }
}
