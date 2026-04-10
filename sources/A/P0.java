package A;

import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.InterfaceC1094s0;
import V3.InterfaceC1108z0;
import a4.InterfaceC1160a;
import android.os.SystemClock;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f120a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.C0.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.D0(java.lang.String):void, A3.Q0.Gc(java.lang.String):void, A3.Q0.Xe():void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.h7(int, java.lang.String, boolean):void, A3.Q0.m(int, int):void, A3.Q0.q3():void, A3.Q0.qe(java.lang.String):void, A3.t.accept(java.lang.Object):void, C3.g0.t(com.android.camera.features.mode.portrait.PortraitModule, boolean):void, C3.q0.b():void, F0.g.e(int, java.lang.String):void, G2.c.onClick(android.view.View):void, H1.g.onClick(android.view.View):void, J.g.e(H.m, float, int, boolean):void, com.android.camera.features.mode.capture.CaptureModule.a.onShutterButtonLongClickCancel(boolean):void, com.android.camera.features.mode.street.StreetModule.a.onShutterButtonLongClickCancel(boolean):void, com.android.camera.features.mode.street.ui.FragmentEquipStreet.onClick(android.view.View):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.recordTouchDownTime():void, com.android.camera.fragment.dialog.DetailWorkSpaceDialogFragment.Ma():void, com.android.camera.fragment.diraudio.FragmentAudioGain.onExclusionCallback(boolean):void, com.android.camera.module.BaseModule.parseKeyCameraTriggerMode(android.view.KeyEvent):int, com.android.camera.module.VideoModule.onStartRecorderFail():void, com.android.camera.module.VideoModule.resumeRecording():void, com.android.camera.module.pano.PanoramaModuleBase.onShutterButtonClick(int):boolean, com.android.camera.ui.lut.FragmentLut.onExclusionCallback(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.showClient():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.lambda$startVideoRecording$6():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.startVideoRecording():void, com.xiaomi.milive.ui.FragmentLiveMasterProcess.m8():boolean, com.xiaomi.milive.ui.FragmentLiveMasterProcess.qg():void] */
    public /* synthetic */ P0(int i10) {
        this.f120a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f120a) {
            case 0:
                ((V3.L0) obj).cancel();
                break;
            case 1:
                ((V3.n1) obj).a4(com.android.camera.data.data.j.v(), true);
                break;
            case 2:
                ((V3.c1) obj).alertSlideSwitchLayout(true, 228);
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(208);
                break;
            case 4:
                ((InterfaceC1065d0) obj).U3(7, -2, 3);
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(209);
                break;
            case 6:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(R.string.f7o), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 7:
                ((DualVideoModuleBase) ((com.android.camera.module.J) obj)).switchRemoteCamera();
                break;
            case 8:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(128);
                break;
            case 9:
                ((V3.e1) obj).updateConfigItem(149);
                break;
            case 10:
                ((InterfaceC1160a) obj).Z3();
                break;
            case 11:
                ((V3.e1) obj).updateConfigItem(188);
                break;
            case 12:
                ((InterfaceC1108z0) obj).ub(162, Global.getContext().getString(R.string.fys));
                break;
            case 13:
                ((V3.j1) obj).H0(5);
                break;
            case 14:
                ((V3.B) obj).i7(528);
                break;
            case 15:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, 0);
                break;
            case 16:
                ((V3.c1) obj).alertQVGASubtitleHint(8, R.string.f1j);
                break;
            case 17:
                ((InterfaceC1086o) obj).sh();
                break;
            case 18:
                ((V3.B) obj).y8();
                break;
            case 19:
                ((InterfaceC1065d0) obj).U3(7, 251, 3);
                break;
            case 20:
                H0.a aVar = (H0.a) obj;
                aVar.getClass();
                Log.d("MiRecorder", "start:  ", new Object[0]);
                if (!aVar.f3243i && !aVar.f3244j) {
                    aVar.b.start();
                    aVar.f3243i = true;
                    aVar.f3244j = false;
                    aVar.f3245k = 0L;
                    aVar.f3246l = SystemClock.uptimeMillis();
                    break;
                }
                break;
            case 21:
                ((InterfaceC1065d0) obj).U3(7, 4095, 2);
                break;
            case 22:
                ((InterfaceC1058a) obj).i9(false);
                break;
            case 23:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 208)) {
                    interfaceC1065d0.U3(7, 208, 2);
                } else {
                    interfaceC1065d0.U3(7, 208, 3);
                }
                break;
            case 24:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 25:
                ((V3.c1) obj).alertTopMasterMusicHint(0, false);
                break;
            case 26:
                ((InterfaceC1088p) obj).onTouchDownEvent();
                break;
            case 27:
                ((InterfaceC1065d0) obj).H2(9, 1, 21);
                break;
            case 28:
                ((V3.B) obj).qc();
                break;
            default:
                ((V3.O0) obj).Ye();
                break;
        }
    }
}
