package com.android.camera.fragment.top;

import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.N0;
import V3.c1;
import V3.e1;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.f0;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.xiaomi.camera.basic.Global;
import de.InterfaceC2240a;
import java.util.function.Consumer;
import z3.InterfaceC3738a;

/* JADX INFO: renamed from: com.android.camera.fragment.top.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1527n implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14937a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [F1.z.accept(java.lang.Object):void, K2.a.onClick(android.view.View):void, com.android.camera.features.mode.doc.DocModule.onTransitionDone():void, com.android.camera.features.mode.idcard.IdCardModule.lambda$handleSaveFinishIfNeed$6():void, com.android.camera.fragment.manually.FragmentManually.setClickEnable(boolean):void, com.android.camera.fragment.top.FragmentTopConfig.onClick(android.view.View):void, com.android.camera.fragment.top.FragmentTopMenu.onAttach(android.content.Context):void, com.android.camera.fragment.top.FragmentTopMenu.xi(android.view.View):void, com.android.camera.fragment.top.n.accept(java.lang.Object):void, com.android.camera.module.Camera2Module.multiCapture():boolean, com.android.camera.module.CloneModule.unRegisterModulePersistProtocol():void, com.android.camera.module.DollyZoomModule.unRegisterModulePersistProtocol():void, com.android.camera.module.FilmDreamModule.onBackPressed():boolean, com.android.camera.module.SuperMoonModule.onShutterButtonClick(int):boolean, com.android.camera.module.VideoBase.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void, com.android.camera.module.VideoModule.onStartRecordButtonClick(int):void, com.android.camera.module.VideoModule.resumeRecording():void, com.android.camera.module.VideoModule.trySaveVidoeFile(boolean):void, com.android.camera.ui.w0.d.a():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioTrackItemBuilder$91(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$tryAnimBlackCover$61():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.resetFocusState(double):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.startPreviewSession():void, com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.common.module.MimojiModule.onReviewCancelClicked():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.common.module.MimojiVideoModule.onBackPressed():boolean, f0.A.accept(java.lang.Object):void, miuix.appcompat.internal.app.widget.a.run():void] */
    public /* synthetic */ C1527n(int i10) {
        this.f14937a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14937a) {
            case 0:
                ((V3.B) obj).i7(170);
                break;
            case 1:
                ((c1) obj).reInitAlert(true);
                break;
            case 2:
                ((InterfaceC1065d0) obj).H2(1, 1, 21);
                break;
            case 3:
                ((InterfaceC3738a) obj).a();
                break;
            case 4:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 5:
                ((c1) obj).hideRecommendDescTip("speech_shutter_desc");
                break;
            case 6:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 7:
                ((S3.j) obj).Ja();
                break;
            case 8:
                ((V3.B) obj).c1(null, false);
                break;
            case 9:
                ((X3.e) obj).A6();
                break;
            case 10:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                P4.c.a(j10.getModuleIndex(), "gesture", j10.isRecording());
                break;
            case 11:
                ((c1) obj).alertFlashFrontAdjustSwitchLayout(false, false);
                break;
            case 12:
                TopBarUtils.lambda$getAiAudioTrackItemBuilder$89((e1) obj);
                break;
            case 13:
                ((InterfaceC1087o0) obj).w9(false);
                break;
            case 14:
                ((L0.X) obj).f4536j.forEach(new A.E(21));
                break;
            case 15:
                ((InterfaceC1065d0) obj).U3(7, 4093, 2);
                break;
            case 16:
                ((Window) obj).clearFlags(128);
                break;
            case 17:
                ((Yc.f) obj).Bb(0);
                break;
            case 18:
                ((c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 19:
                ((Window) obj).addFlags(128);
                break;
            case 20:
                ((BaseModule) obj).enableCameraControls(false);
                break;
            case 21:
                ((InterfaceC1087o0) obj).wd();
                break;
            case 22:
                ((InterfaceC2240a) obj).q2();
                break;
            case 23:
                ((N0) obj).setClickEnable(true);
                break;
            case 24:
                if (((InterfaceC1065d0) obj).Wb(7, 254)) {
                    N0.impl().ifPresent(new C1527n(23));
                }
                break;
            case 25:
                DocModule.lambda$onTransitionDone$13((com.android.camera.module.K) obj);
                break;
            case 26:
                ((e1) obj).updateConfigItem(193);
                break;
            case 27:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 28:
                f0 f0VarA = f0.a((FragmentActivity) obj);
                f0VarA.getClass();
                f0VarA.b(0, 17, Global.getApplication().getString(R.string.gsq), 5000L);
                break;
            default:
                ((c1) obj).alertSuperNightSeTip(8);
                break;
        }
    }
}
