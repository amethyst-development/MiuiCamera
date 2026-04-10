package A;

import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import V3.InterfaceC1107z;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.BaseModule;
import com.android.camera.module.FunModule;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import f6.AbstractC2337b;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0587l0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f332a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.G.accept(java.lang.Object):void, A.j3.onMenuItemClick(android.view.MenuItem):void, A.x2.run():void, A3.C2.run():void, A3.d1.run():void, A3.q.accept(java.lang.Object):void, H.d.a(android.location.Location):void, M5.g.c0(float, int):boolean, P.c.l1():boolean, Y1.d.accept(java.lang.Object):void, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing.onClick(android.view.View):void, com.android.camera.features.mode.street.ui.FragmentStreet.Jf(java.lang.String, boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.Fi(boolean, boolean):void, com.android.camera.fragment.manually.FragmentManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.videoprompter.FragmentVideoPrompter.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onFriendModeConnectSuccess(java.lang.String):void, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent.Zc(boolean):void, com.xiaomi.milive.ui.FragmentLiveTemplate.onBackEvent(int):boolean] */
    public /* synthetic */ C0587l0(int i10) {
        this.f332a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AbstractC2337b abstractC2337b;
        switch (this.f332a) {
            case 0:
                ((V3.c1) obj).hideRecommendDescTip("recommend_ultra_wide_desc");
                return;
            case 1:
                ((InterfaceC1107z) obj).hide();
                return;
            case 2:
                ((V3.j1) obj).ze(0.5f);
                return;
            case 3:
                e0.q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                if ("104".equals(((b0.D) obj).getComponentValue(iB))) {
                    com.android.camera.data.data.j.q0(iB, SessionDescription.SUPPORTED_SDP_VERSION);
                    return;
                }
                return;
            case 4:
                ((S3.j) obj).z7(2);
                return;
            case 5:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof FunModule) {
                    ((FunModule) j10).enableCameraControls(false);
                    return;
                }
                return;
            case 6:
                ((V3.e1) obj).updateConfigItem(193);
                return;
            case 7:
                com.android.camera.module.J j11 = (com.android.camera.module.J) obj;
                if (j11 instanceof MiLiveMasterModule) {
                    ((MiLiveMasterModule) j11).enableCameraControls(false);
                    return;
                }
                return;
            case 8:
                ((V3.e1) obj).updateConfigItem(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
                return;
            case 9:
                ((V3.e1) obj).updateConfigItem(165, 218);
                return;
            case 10:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 195)) {
                    interfaceC1065d0.U3(7, 195, 3);
                    return;
                }
                return;
            case 11:
                ((V3.c1) obj).alertFlash(0, "107", false);
                return;
            case 12:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                return;
            case 13:
                ((a4.b) obj).t4();
                return;
            case 14:
                ((V3.K) obj).hideConfigItem(148);
                return;
            case 15:
                ((V3.e1) obj).reverseExpandTopBar(true);
                return;
            case 16:
                ((Me.t) obj).d();
                return;
            case 17:
                ((InterfaceC1058a) obj).eg("LOCATIONLOST");
                return;
            case 18:
                ((InterfaceC1058a) obj).i9(false);
                return;
            case 19:
                ((V3.e1) obj).startLiveShotAnimation();
                return;
            case 20:
                L0.C c6 = (L0.C) obj;
                synchronized (c6) {
                    abstractC2337b = c6.f4498a;
                }
                abstractC2337b.g();
                return;
            case 21:
                ((V3.x1) obj).Eb(false);
                return;
            case 22:
                ((InterfaceC1086o) obj).cd(3);
                return;
            case 23:
                ((InterfaceC1065d0) obj).U3(7, 251, 3);
                return;
            case 24:
                V3.B b = (V3.B) obj;
                b.qc();
                b.a6();
                b.Ah(false);
                return;
            case 25:
                ((V3.j1) obj).refreshTopMenu();
                return;
            case 26:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("save", "recording_page");
                return;
            case 27:
                a4.d dVar = (a4.d) obj;
                if (Z3.a.j()) {
                    dVar.Vc();
                    return;
                } else {
                    dVar.R6();
                    return;
                }
            case 28:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                int i10 = FragmentBottomAction.f13776r0;
                o3.o oVar = new o3.o();
                if (!com.android.camera.data.data.j.V() && interfaceC1065d02.Wb(7, 246)) {
                    oVar.d(7, PsExtractor.VIDEO_STREAM_MASK, 3);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d02.Bd(oVar);
                return;
            default:
                ((V3.B) obj).B1(210, "4x3");
                return;
        }
    }
}
