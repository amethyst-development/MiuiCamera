package A3;

import P5.C0998h;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1084n;
import V3.InterfaceC1092r0;
import V3.InterfaceC1094s0;
import a4.InterfaceC1160a;
import android.R;
import android.view.Window;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.AmbilightModule;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: renamed from: A3.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0727t implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f813a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.r1.accept(java.lang.Object):void, A.z.accept(java.lang.Object):void, A3.F.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.Bg(java.lang.String):void, A3.Q0.C9(int):void, A3.Q0.a6():void, A3.Q0.b4():void, A3.Q0.d1():void, A3.Q0.g2(int):void, A3.Q0.k2(com.xiaomi.microfilm.vlog.vv.VVItem, boolean, boolean):void, A3.Q0.m(int, int):void, A3.Q0.m2(com.xiaomi.microfilm.vlogpro.vp.VPItem, boolean, boolean):void, A3.Q0.qe(java.lang.String):void, A3.Q0.y7():boolean, M5.g.L2(boolean, boolean, android.view.KeyEvent, java.lang.String, float, boolean):void, M5.g.a1():boolean, M5.g.c0(float, int):boolean, P.c.m(int, boolean):void, X1.f.onClick(android.view.View):void, com.android.camera.ambilight.AmbilightEngine.<clinit>():void, com.android.camera.fragment.beauty.BaseBeautyMakeupFragment.Zh(int):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.T6(A.a0):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.onPause():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.manually.FragmentManually.recheckClickCondition(com.android.camera.data.data.c):boolean, com.android.camera.fragment.top.FragmentTopAlert.goToLiveMasterMusic():void, com.android.camera.module.video.SlowMotionModule.superSlowMotionDisableRecord():boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.recheckClickCondition(com.android.camera.data.data.c):boolean, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onRemoteCallTimerChanged(java.lang.String):void, com.xiaomi.microfilm.ui.FragmentMicroFilm.ah(com.xiaomi.microfilm.vlogpro.vp.VPItem):void, com.xiaomi.milive.ui.FragmentKaleidoscope.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.xiaomi.milive.ui.FragmentLiveMasterReview.onClick(android.view.View):void, com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList.ui(Yc.b):void, com.xiaomi.mimoji.common.module.MimojiModule.hideTopExtraMenu():void] */
    public /* synthetic */ C0727t(int i10) {
        this.f813a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f813a) {
            case 0:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 1:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 2:
                ((V3.s1) obj).y();
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 4:
                ((V3.r) obj).t7();
                break;
            case 5:
                ((V3.x1) obj).xc();
                break;
            case 6:
                ((InterfaceC1065d0) obj).U3(8, 1048565, 2);
                break;
            case 7:
                ((V3.B) obj).Rg(P0.d.f6479w);
                break;
            case 8:
                ((V3.e1) obj).refreshExtraMenu();
                break;
            case 9:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                break;
            case 10:
                ((V3.e1) obj).updateConfigItem(150);
                break;
            case 11:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (C0998h.k2(j10.getCameraManager().getCapabilities())) {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(94);
                }
                break;
            case 12:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 200)) {
                    V3.B.impl().ifPresent(new A.P0(14));
                } else {
                    interfaceC1065d0.U3(7, 200, 3);
                }
                break;
            case 13:
                ((V3.B) obj).f8(2);
                break;
            case 14:
                ((V3.e1) obj).hideTopBar(true, new int[0]);
                break;
            case 15:
                ((V3.E0) obj).td(AmbilightModule.ALGO_XML_FOLDER_NAME);
                break;
            case 16:
                ((InterfaceC1064d) obj).W9(7);
                break;
            case 17:
                ((V3.e1) obj).hideExtraMenu();
                break;
            case 18:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 195)) {
                    interfaceC1065d02.U3(7, 195, 3);
                }
                break;
            case 19:
                ((Rc.f) obj).b0(false);
                break;
            case 20:
                ((InterfaceC1065d0) obj).U3(22, SplitElfFile.SectionHeader.SHN_ABS, 1);
                break;
            case 21:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1160a) obj).Hh(false);
                break;
            case 22:
                int i11 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).bd(160, true);
                break;
            case 23:
                FragmentFriendHost.lambda$onRemoteCallTimerChanged$9((V3.e1) obj);
                break;
            case 24:
                ((InterfaceC1065d0) obj).U3(8, 1048563, 2);
                break;
            case 25:
                ((Window) obj).setBackgroundDrawableResource(R.color.transparent);
                break;
            case 26:
                ((InterfaceC1065d0) obj).U3(8, 16777212, 2);
                break;
            case 27:
                InterfaceC1084n interfaceC1084n = (InterfaceC1084n) obj;
                if (!C3290b.P()) {
                    interfaceC1084n.He();
                } else {
                    interfaceC1084n.yc();
                }
                break;
            case 28:
                ((InterfaceC1092r0) obj).d5(4, true);
                break;
            default:
                ((Rc.f) obj).qg();
                break;
        }
    }
}
