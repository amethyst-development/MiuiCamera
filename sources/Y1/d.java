package Y1;

import A.C0587l0;
import L0.F;
import L0.X;
import V3.B;
import V3.G0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.N0;
import V3.X0;
import V3.c1;
import V3.d1;
import V3.e1;
import V3.j1;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import d3.m;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10238a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [C1.b.onClick(android.view.View):void, Nc.g.onClick(android.view.View):void, com.android.camera.features.mode.cinematic.CinematicModule.onSingleTapUp(int, int, boolean):void, com.android.camera.features.mode.pro.rec.ProRecModule.a.run():void, com.android.camera.fragment.BasePanelFragment.showSlideMaskView(boolean):void, com.android.camera.fragment.diraudio.FragmentAudioGain.onExclusionCallback(boolean):void, com.android.camera.fragment.top.FragmentTopAlert.v.a():void, com.android.camera.fragment.top.FragmentTopConfig.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.LongExposureModule.performKeyClicked(int, java.lang.String, android.view.KeyEvent, boolean):void, com.android.camera.module.VideoModule.pauseRecording(boolean, java.util.function.IntFunction):void, com.android.camera.module.VideoModule.stopVideoRecording(boolean):boolean, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.lambda$showBackProcessDialog$11():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.lambda$setClickEnable$16(V3.d0):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideClient():void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.updateRaw(java.lang.String):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.forceShowConfigMenu():void, com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarLayout.updateLayout():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onBackPressed():boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.unRegisterModulePersistProtocol():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.hideHint():void, com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV.onSingleTapUp(int, int, boolean):void, com.xiaomi.milive.mode.MiLiveMasterModule.handleMessage(int, android.os.Message):boolean] */
    public /* synthetic */ d(int i10) {
        this.f10238a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10238a) {
            case 0:
                ((c1) obj).alertUpdateValue(0, 0, null);
                return;
            case 1:
                ((e1) obj).hideExtraMenu();
                return;
            case 2:
                ((B) obj).i7(168);
                return;
            case 3:
                ((InterfaceC1086o) obj).Bc();
                return;
            case 4:
                ((j1) obj).refreshTopMenu();
                return;
            case 5:
                ((InterfaceC1087o0) obj).w9(true);
                return;
            case 6:
                j1 j1Var = (j1) obj;
                if (j1Var.isShowing()) {
                    j1Var.dismiss(4, 6);
                    return;
                }
                return;
            case 7:
                BasePanelFragment.lambda$showSlideMaskView$11((G0) obj);
                return;
            case 8:
                ((BaseModule) obj).lockScreenOrientation(false);
                return;
            case 9:
                ((d1) obj).Y6();
                return;
            case 10:
                ((c1) obj).reConfigTipOfMusicHint(false);
                return;
            case 11:
                ((e1) obj).updateConfigItem(237);
                return;
            case 12:
                ((c1) obj).hideAlert();
                return;
            case 13:
                ((c1) obj).updateProVideoRecordingSimpleView(false);
                return;
            case 14:
                ((X0) obj).w4();
                return;
            case 15:
                ((InterfaceC1064d) obj).dc(true);
                return;
            case 16:
                ((N0) obj).setClickEnable(true);
                return;
            case 17:
                FragmentCinemasterProcess.lambda$hideClient$8((e1) obj);
                return;
            case 18:
                MainTopBar.lambda$updateRaw$52((e1) obj);
                return;
            case 19:
                ((m) obj).onBackEvent(6);
                return;
            case 20:
                ((e1) obj).forceShowConfigMenu();
                return;
            case 21:
                ((IExtraTopBarLayout) obj).updateLayout();
                return;
            case 22:
                X x2 = (X) obj;
                x2.getClass();
                Log.d("RenderManager", "release: ", new Object[0]);
                synchronized (x2.f4537k) {
                    x2.f4530a = null;
                    x2.i();
                    x2.j();
                    F f10 = x2.f4543q;
                    synchronized (f10) {
                        f10.d.forEach(new C0587l0(20));
                        f10.d.clear();
                        f10.e = false;
                    }
                }
                return;
            case 23:
                ((B) obj).m2(null, false, false);
                return;
            case 24:
                DualVideoRecordModule.lambda$hideHint$12((c1) obj);
                return;
            case 25:
                ((InterfaceC1087o0) obj).w9(true);
                return;
            case 26:
                ((InterfaceC1065d0) obj).U3(7, 4093, 2);
                return;
            case 27:
                ((FragmentActivity) obj).setVolumeControlStream(3);
                return;
            case 28:
                ((InterfaceC1065d0) obj).U3(22, SplitElfFile.SectionHeader.SHN_ABS, 2);
                return;
            default:
                ((c1) obj).alertSlideSwitchLayout(true, 514);
                return;
        }
    }
}
