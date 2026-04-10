package A;

import L0.InterfaceC0915g;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1068f;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.CameraPreferenceActivity;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import na.C3028d;
import s3.InterfaceC3313i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.S3.run():void, A.e1.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.D0(java.lang.String):void, A3.Q0.P4(java.lang.String, boolean):void, A3.Q0.Rg(int):void, A3.Q0.X8():void, A3.Q0.m(int, int):void, A3.Q0.nf(java.lang.String):void, A3.Q0.pf():void, A3.Q0.qa(java.lang.String, boolean):void, A3.Q0.t5():void, J.j.i():boolean, L0.X.prepareGL():void, L0.k.apply(java.lang.Object):java.lang.Object, M5.g.L2(boolean, boolean, android.view.KeyEvent, java.lang.String, float, boolean):void, Ma.b.g():void, N5.I.X(int):void, com.android.camera.ActivityBase.W3(boolean):void, com.android.camera.Camera.d.a():void, com.android.camera.features.mode.pro.photo.ProModule.prepareNormalCapture(android.hardware.camera2.CaptureResult, P5.a1$a):void, com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.onBackEvent(int):boolean, com.android.camera.fragment.subtitle.FragmentSubtitle.z5():void, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.refreshFragment(java.lang.String, int):void, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.showDetailLayout():void, com.android.camera2.compat.theme.custom.mm.top.v.accept(java.lang.Object):void, com.xiaomi.microfilm.dualcam.mode.d.accept(java.lang.Object):void, com.xiaomi.milive.mode.MiLiveMasterModule.lambda$prepareWorkSpaceRecording$0(V3.O0):void, com.xiaomi.milive.music.FragmentLiveMasterMusicCut.show():void] */
    public /* synthetic */ F(int i10) {
        this.f27a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f27a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((V3.B) obj).bd(160, false);
                break;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.L0) obj).L5(1);
                break;
            case 2:
                ((InterfaceC3313i) obj).enableCameraControls(true);
                break;
            case 3:
                int i11 = CameraPreferenceActivity.f12144i;
                ((V3.Z) obj).Og(null);
                break;
            case 4:
                V3.c1 c1Var = (V3.c1) obj;
                c1Var.alertSubtitleHint(0, C3028d.pref_video_subtitle);
                c1Var.updateTopAlertLayout();
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(178, 2848, 531);
                break;
            case 6:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 7:
                ((V3.c1) obj).alertAiEnhancedVideoHint(0, R.string.gbu);
                break;
            case 8:
                ((InterfaceC1068f) obj).z6();
                break;
            case 9:
                ((V3.e1) obj).updateConfigItem(255);
                break;
            case 10:
                ((V3.L) obj).Ch(true);
                break;
            case 11:
                ((InterfaceC1092r0) obj).h2(2);
                break;
            case 12:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof DualVideoRecordModule) {
                    ((DualVideoRecordModule) j10).reselectCamera();
                }
                break;
            case 13:
                ((V3.c1) obj).updateAudioMapUI();
                break;
            case 14:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(41);
                break;
            case 15:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 254)) {
                    interfaceC1065d0.U3(7, 254, 3);
                }
                break;
            case 16:
                ((V3.W0) obj).Ng(true);
                break;
            case 17:
                ((V3.U) obj).showOrHideFriendHostSign(false);
                break;
            case 18:
                ((S3.d) obj).onTimerFinish();
                break;
            case 19:
                ((InterfaceC1086o) obj).ib(36, false, false, new Object[0]);
                break;
            case 20:
                ((Me.t) obj).d();
                break;
            case 21:
                ((InterfaceC1058a) obj).i9(false);
                break;
            case 22:
                ((V3.O0) obj).vg();
                break;
            case 23:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                if (interfaceC0915g.getSelectedIndex() != M0.h.f5077a) {
                    interfaceC0915g.p(true, false);
                } else {
                    interfaceC0915g.p(false, false);
                }
                break;
            case 24:
                ((InterfaceC0915g) obj).d(M0.h.b, true);
                break;
            case 25:
                Log.d("CameraItemManager", "printRenderList: " + ((InterfaceC0915g) obj).toString(), new Object[0]);
                break;
            case 26:
                L0.Y y10 = (L0.Y) obj;
                if (y10.a() == M0.g.SUB_SOURCE) {
                    y10.j();
                }
                break;
            case 27:
                ((V3.c1) obj).alertRecommendTipHint(0, t9.c.camera_handle_disable_zoom_tip, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 28:
                ((W3.a) obj).l1();
                break;
            default:
                ((a4.d) obj).sd();
                break;
        }
    }
}
