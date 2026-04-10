package A;

import P5.C0998h;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;
import s3.InterfaceC3313i;

/* JADX INFO: renamed from: A.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0622s1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f379a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.D1.run():void, A.G.accept(java.lang.Object):void, A3.F.run():void, A3.Q0.H4():void, A3.Q0.O0():void, A3.Q0.Q5(int):void, A3.Q0.a1():void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.d1():void, A3.Q0.m(int, int):void, L0.Z.b():void, M5.g.c0(float, int):boolean, com.android.camera.Camera.onUserInteraction():void, com.android.camera.features.mode.capture.CaptureModule.lambda$setFrameAvailable$2():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.h7(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.clone.FragmentTimeFreezeProcess.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.videoprompter.FragmentVideoPrompter.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.notifyAfterFrameAvailable(int):void, com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen.lambda$onResume$0(android.view.View):void, com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView.a(com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView, A3.m2):void, com.xiaomi.milive.music.FragmentLiveMasterMusicCut.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void] */
    public /* synthetic */ C0622s1(int i10) {
        this.f379a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f379a) {
            case 0:
                ((InterfaceC3313i) obj).onUserInteraction();
                break;
            case 1:
                ((V3.e1) obj).updateConfigItem(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
                break;
            case 2:
                C0998h.r1(((com.android.camera.module.J) obj).getCameraManager().getCapabilities());
                break;
            case 3:
                ((V3.e1) obj).reverseExpandTopBar(true);
                break;
            case 4:
                ((com.android.camera.module.J) obj).getUserEventMgr().onBackPressed();
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 6:
                ((X3.c) obj).resetManually();
                break;
            case 7:
                ((InterfaceC1065d0) obj).U3(8, 16777210, 2);
                break;
            case 8:
                ((V3.e1) obj).updateConfigItem(170);
                break;
            case 9:
                ((InterfaceC1065d0) obj).H2(7, 2, 20);
                break;
            case 10:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 11:
                ((V3.j1) obj).H0(5);
                break;
            case 12:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                break;
            case 13:
                ((V3.e1) obj).hideTopBar(true, new int[0]);
                break;
            case 14:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(R.string.gam), -1L);
                break;
            case 15:
                ((V3.c1) obj).alertRecommendTipHint(8, (String) null, 0L);
                break;
            case 16:
                ((V3.e1) obj).updateConfigItem(211);
                break;
            case 17:
                ((com.android.camera.ui.e0) obj).requestRender();
                break;
            case 18:
                ((V3.B) obj).i7(523);
                break;
            case 19:
                a4.d dVar = (a4.d) obj;
                dVar.Ge(false);
                dVar.R6();
                break;
            case 20:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                if (interfaceC1065d0.M8(6, 16)) {
                    interfaceC1065d0.H2(6, 65529, 20);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 21:
                int i10 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(151);
                break;
            case 22:
                int i11 = FragmentBottomAction.f13776r0;
                ((InterfaceC1065d0) obj).H2(-1, -1, 24);
                break;
            case 23:
                ((V3.B) obj).v1(2, true);
                break;
            case 24:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.M8(6, 16)) {
                    interfaceC1065d02.H2(6, 65529, 20);
                }
                if (interfaceC1065d02.M8(2, 16)) {
                    interfaceC1065d02.H2(2, 242, 20);
                }
                break;
            case 25:
                ((InterfaceC1065d0) obj).U3(8, 16777210, 2);
                break;
            case 26:
                ((V3.U) obj).tryStopFriendProcess();
                break;
            case 27:
                ((InterfaceC1064d) obj).f7(true);
                break;
            case 28:
                ((V3.c1) obj).alertSlideSwitchLayout(false, 514);
                break;
            default:
                ((V3.B) obj).B1(210, "4x3");
                break;
        }
    }
}
