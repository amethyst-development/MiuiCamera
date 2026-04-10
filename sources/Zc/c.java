package Zc;

import L0.X;
import P5.AbstractC0984a;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1084n;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1097u;
import V3.c1;
import V3.e1;
import android.view.ViewGroup;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10557a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.c9():void, Zc.d.g0(int):void, com.android.camera.features.mode.doc.DocModule.lambda$handleSaveFinishIfNeed$22():void, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment.Zh(int):void, com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.onItemHolderClick(com.android.camera.fragment.beauty.MakeupSingleCheckAdapter$SingleCheckViewHolder):void, com.android.camera.fragment.manually.FragmentManually.Fh():void, com.android.camera.fragment.top.FragmentTopAlert.clearVideoUltraClear():void, com.android.camera.fragment.top.FragmentTopAlert.removeViewToToastLayout(android.view.View, boolean):void, com.android.camera.module.Camera2Module.multiCapture():boolean, com.android.camera.module.LongExposureModule.exitAutoHibernation():void, com.android.camera.module.VideoBase.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.android.camera.module.VideoModule.onStartRecorderSucceed():void, com.android.camera.module.VideoModule.resetFocusState():void, com.android.camera.module.VideoModule.useBackToStopRecording():boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.recheckClickCondition(com.android.camera.data.data.c):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.lambda$initListener$2(android.view.View):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.lambda$showExitDialog$25(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.showClient():void, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment.lambda$processCloudFilter$8(int, java.lang.String, com.android.camera.data.data.d):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioTrackItemBuilder$91(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getParameterDescriptionTip$138(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.switchRenderRemoteItem():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$onInactive$52():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.switchRenderRemoteItem():void, com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV.handleMessage(int, android.os.Message):boolean, com.xiaomi.microfilm.vlogpro.mode.VlogProModule.onSingleTapUp(int, int, boolean):void, com.xiaomi.milive.mode.MiLiveMasterModule.lambda$prepareWorkSpaceRecording$0(V3.O0):void, com.xiaomi.mimoji.common.module.MimojiModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.showPreview():void] */
    public /* synthetic */ c(int i10) {
        this.f10557a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10557a) {
            case 0:
                ((InterfaceC1065d0) obj).U3(22, 4088, 3);
                break;
            case 1:
                ((e1) obj).updateConfigItem(226);
                break;
            case 2:
                ((B) obj).i7(229);
                break;
            case 3:
                InterfaceC1084n interfaceC1084n = (InterfaceC1084n) obj;
                if (C3290b.P()) {
                    interfaceC1084n.yc();
                }
                break;
            case 4:
                ((InterfaceC1092r0) obj).Wg(o.x(), "AI_BEAUTY");
                break;
            case 5:
                MakeupSingleCheckAdapter.lambda$onItemHolderClick$0((e1) obj);
                break;
            case 6:
                FragmentTopAlert.lambda$clearVideoUltraClear$53((S3.j) obj);
                break;
            case 7:
                FragmentTopAlert.lambda$removeViewToToastLayout$16((S3.j) obj);
                break;
            case 8:
                ((InterfaceC1064d) obj).kg(false);
                break;
            case 9:
                ((c1) obj).alertAiDetectTipHint(0, R.string.gox, -1L);
                break;
            case 10:
                ((AbstractC0984a) obj).b0(true);
                break;
            case 11:
                ((InterfaceC1087o0) obj).Ze(2);
                break;
            case 12:
                ((S3.j) obj).G9();
                break;
            case 13:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 14:
                ((e1) obj).hideExtraMenu();
                break;
            case 15:
                ((InterfaceC1097u) obj).handleExitRequest(false);
                break;
            case 16:
                FragmentCinemasterProcess.lambda$showClient$6((InterfaceC1065d0) obj);
                break;
            case 17:
                ((B) obj).Lf(false);
                break;
            case 18:
                ((FilterData) obj).setDownloadState(17);
                break;
            case 19:
                ((c1) obj).alertTopBarOperationTip("ai_audio", 0, R.string.gqj);
                break;
            case 20:
                ((B) obj).i7(164);
                break;
            case 21:
                ((X) obj).l();
                break;
            case 22:
                ((ViewGroup) obj).removeAllViews();
                break;
            case 23:
                ((Window) obj).addFlags(128);
                break;
            case 24:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 25:
                ((Window) obj).clearFlags(128);
                break;
            case 26:
                ((InterfaceC1065d0) obj).U3(22, 65524, 1);
                break;
            case 27:
                ((InterfaceC1066e) obj).updateTips(0);
                break;
            case 28:
                ((a4.d) obj).Vc();
                break;
            default:
                ((InterfaceC1064d) obj).h9(false);
                break;
        }
    }
}
