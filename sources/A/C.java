package A;

import L0.C0929v;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import a4.InterfaceC1160a;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.O1.run():void, A.h0.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.C9(int):void, A3.Q0.J5():void, A3.Q0.U0(int):void, A3.Q0.a1():void, A3.Q0.b4():void, A3.Q0.n4(com.android.camera.data.data.d):void, A3.Q0.qb():void, A3.Q0.qe(java.lang.String):void, Hc.c.B():void, J.h.i():boolean, L0.X.m():void, M5.g.X(int):void, com.android.camera.features.mode.portrait.PortraitModule.lambda$onPictureTakenFinished$5():void, com.android.camera.features.mode.pro.photo.ProModule.lambda$onPictureTakenFinished$8():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.B7(android.view.View):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.L6(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ui():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.resumeVideoRecording2(V3.O0):void, com.xiaomi.microfilm.dualcam.mode.d.accept(java.lang.Object):void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.g(android.net.Uri, java.lang.String):void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.onClick(android.view.View):void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.vi(boolean, boolean):void] */
    public /* synthetic */ C(int i10) {
        this.f12a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 6;
        switch (this.f12a) {
            case 0:
                ((com.android.camera.module.J) obj).onProcessorJpegFinish();
                break;
            case 1:
                ((V3.e1) obj).reverseExpandTopBar(true);
                break;
            case 2:
                ((V3.c1) obj).alertSubtitleHint(0, R.string.ghd);
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(170);
                break;
            case 4:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(144);
                break;
            case 5:
                ((InterfaceC1065d0) obj).U3(7, 193, 2);
                break;
            case 6:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(R.string.f7n, 120), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(255);
                break;
            case 8:
                ((V3.s1) obj).o();
                break;
            case 9:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(141);
                break;
            case 10:
                ((InterfaceC1072h) obj).s1();
                break;
            case 11:
                ((W3.b) obj).P0();
                break;
            case 12:
                ((InterfaceC1160a) obj).Hh(false);
                break;
            case 13:
                ((InterfaceC1087o0) obj).X2(false);
                break;
            case 14:
                ((W3.a) obj).c3();
                break;
            case 15:
                ((H0.a) obj).b();
                break;
            case 16:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 17:
                ((InterfaceC1058a) obj).i9(false);
                break;
            case 18:
                ((V3.c1) obj).alertUltraRawLongExpCaptureTip(8);
                break;
            case 19:
                Log.d("CameraItemManager", "userdata: " + ((M0.i) obj).toString(), new Object[0]);
                break;
            case 20:
                C0929v c0929v = (C0929v) obj;
                c0929v.getClass();
                Log.d("CameraItemManager", "updateTextureId: ", new Object[0]);
                c0929v.f4617a.stream().filter(new He.b(1)).forEach(new T0(c0929v, i10));
                break;
            case 21:
                ((W3.a) obj).l1();
                break;
            case 22:
                V3.r1 r1Var = (V3.r1) obj;
                r1Var.show();
                r1Var.o5(true, true);
                break;
            case 23:
                ((V3.j1) obj).H0(6);
                break;
            case 24:
                ((V3.c1) obj).alertAiDetectTipHint(0, R.string.gop, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 25:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 26:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("done", "preview_page");
                break;
            case 27:
                int i11 = FragmentBottomAction.f13776r0;
                ((V3.e1) obj).removeExtraMenu(4);
                break;
            case 28:
                ((InterfaceC1088p) obj).onReviewCancelClicked();
                break;
            default:
                ((InterfaceC1086o) obj).hidePopUpTip();
                break;
        }
    }
}
