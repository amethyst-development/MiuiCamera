package A;

import L0.InterfaceC0915g;
import P5.AbstractC0984a;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1073h0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import b0.C1287a0;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.cloudfilter.entity.ModeCategory;
import java.util.function.Consumer;
import s3.InterfaceC3313i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.r2.run():void, A3.Q0.Cb():void, A3.Q0.D0(java.lang.String):void, A3.Q0.Ld(boolean):void, A3.Q0.P4(java.lang.String, boolean):void, A3.Q0.X1(java.lang.String):void, A3.Q0.c9():void, A3.Q0.h7(int, java.lang.String, boolean):void, A3.Q0.m(int, int):void, A3.Q0.pf():void, A3.q1.accept(java.lang.Object):void, F3.r.cancelFocus(boolean):void, H.d.a(android.location.Location):void, M5.g.L2(boolean, boolean, android.view.KeyEvent, java.lang.String, float, boolean):void, Ma.b.g():void, com.android.camera.ActivityBase.W3(boolean):void, com.android.camera.Camera.Yj(boolean):void, com.android.camera.Camera.yj(com.android.camera.Camera, java.lang.Throwable):void, com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview.show():void, com.android.camera.features.mode.portrait.PortraitModule.prepareNormalCapture(android.hardware.camera2.CaptureResult, P5.a1$a):void, com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.onBackEvent(int):boolean, com.android.camera.fragment.bottom.FragmentBottomPopupTips.wc(com.android.camera.fragment.bottom.FragmentBottomPopupTips, p2.c, android.view.View):void, com.android.camera.fragment.manually.FragmentManually.Fh():void, com.android.camera.fragment.manually.FragmentManually.refreshFragment(java.lang.String, int):void, com.android.camera.module.pano.PanoramaModule.startShooting():void, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.11.onDismiss():void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.onClick(android.view.View):void, com.xiaomi.milive.music.FragmentLiveMasterMusicCut.dismiss(int, int):boolean, s4.i.Qb():void] */
    public /* synthetic */ G(int i10) {
        this.f38a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.portrait.PortraitModule.Gi(V3.d):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f38a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((V3.e1) obj).updateConfigItem(265);
                break;
            case 1:
                ((com.android.camera.ui.e0) obj).f();
                break;
            case 2:
                ((AbstractC0984a) obj).e0();
                break;
            case 3:
                ((InterfaceC3313i) obj).enableCameraControls(false);
                break;
            case 4:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(120);
                break;
            case 5:
                ((V3.n1) obj).t0(true);
                break;
            case 6:
                ((V3.e1) obj).setTipsState("cvtype", true);
                break;
            case 7:
                ((W3.a) obj).R5();
                break;
            case 8:
                ((InterfaceC1065d0) obj).U3(7, 208, 2);
                break;
            case 9:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int moduleIndex = j10.getModuleIndex();
                com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1287a0.class);
                if (cVar.getItems() != null && cVar.getItems().size() != 0) {
                    V3.c1.impl().ifPresent(new C0587l0(11));
                    AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
                    if (abstractC0984aR != null) {
                        abstractC0984aR.F0(Integer.valueOf(Integer.parseInt(cVar.getComponentValue(moduleIndex))));
                    }
                    Log.d("ConfigChangeImpl", "applySoftlight value : " + cVar.getComponentValue(moduleIndex), new Object[0]);
                    j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                    break;
                }
                break;
            case 10:
                if (((V3.j1) obj).isShowing()) {
                    InterfaceC1065d0.impl().ifPresent(new C0622s1(9));
                }
                break;
            case 11:
                ((V3.B) obj).fc("g", 246);
                break;
            case 12:
                ((V3.B) obj).B1(264, com.android.camera.data.data.c.VALUE_OFF);
                break;
            case 13:
                ((InterfaceC1087o0) obj).f3();
                break;
            case 14:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 15:
                ((V3.e1) obj).updateConfigItem(237);
                break;
            case 16:
                ((V3.U) obj).showOrHideFriendHostSign(true);
                break;
            case 17:
                ((V3.x1) obj).V8();
                break;
            case 18:
                ((InterfaceC1073h0) obj).onFocusPositionChange(0, 4);
                break;
            case 19:
                ((BaseModule) obj).onCoverViewShown();
                break;
            case 20:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.Hd(true, R.string.f00, -1L, 5500L, "LOCATIONLOST");
                interfaceC1058a.Hd(true, R.string.f03, 5300L, 500L, "LOCATIONGET");
                break;
            case 21:
                ((InterfaceC1064d) obj).h9(true);
                break;
            case 22:
                ((Me.t) obj).d();
                break;
            case 23:
                InterfaceC1058a interfaceC1058a2 = (InterfaceC1058a) obj;
                interfaceC1058a2.Hd(true, R.string.f00, -1L, 5500L, "LOCATIONLOST");
                interfaceC1058a2.Hd(true, R.string.f03, -1L, 800L, "LOCATIONGET");
                break;
            case 24:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                if (interfaceC0915g.getSelectedIndex() == M0.h.f5078c) {
                    interfaceC0915g.l(interfaceC0915g.q());
                    interfaceC0915g.d(M0.h.f5077a, true);
                }
                break;
            case 25:
                ((V3.c1) obj).alertRecommendTipHint(0, t9.c.camera_handle_disable_zoom_tip, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 26:
                ((V3.r1) obj).show();
                break;
            case 27:
                ((a4.d) obj).R6();
                break;
            case 28:
                ((ModeCategory) obj).getFilterList().forEach(new H(25));
                break;
            default:
                ((d3.m) obj).onBackEvent(6);
                break;
        }
    }
}
