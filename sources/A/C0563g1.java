package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1078k;
import V3.InterfaceC1082m;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1108z0;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.xiaomi.camera.basic.Global;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0563g1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f305a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.F.run():void, A3.G0.run():void, A3.Q0.Ah(boolean):void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.Lf(boolean):void, A3.Q0.Pa():void, A3.Q0.Q5(int):void, A3.Q0.Qf(b0.E0, java.lang.String, java.lang.String):void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.h3():void, A3.Q0.m(int, int):void, com.android.camera.Camera.onKeyDown(int, android.view.KeyEvent):boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.onExclusionCallback(boolean):void, com.android.camera.fragment.fastmotion.FragmentFastMotionExtra.onExclusionCallback(boolean):void, com.android.camera.fragment.manually.FragmentManuallyExtra.onExclusionCallback(boolean):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onRemoteCallCapture(java.lang.String):void, com.xiaomi.milive.music.FragmentLiveBaseMusic.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.xiaomi.milive.music.FragmentLiveMasterMusicCut.dismiss(int, int):boolean, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.onClick(android.view.View):void] */
    public /* synthetic */ C0563g1(int i10) {
        this.f305a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f305a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((InterfaceC1108z0) obj).rg(false);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof ProRecModule) {
                    ((ProRecModule) j10).startCinemaster();
                }
                break;
            case 2:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                interfaceC1087o0.j4(false);
                interfaceC1087o0.De(false);
                break;
            case 3:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(102);
                break;
            case 4:
                ((V3.e1) obj).updateConfigItem(215);
                break;
            case 5:
                ((InterfaceC1082m) obj).m1();
                break;
            case 6:
                ((V3.X0) obj).oa();
                break;
            case 7:
                ((V3.j1) obj).H0(4);
                break;
            case 8:
                ((V3.j1) obj).refreshTopMenu();
                break;
            case 9:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(R.string.f7p), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 10:
                V3.D0 d02 = (V3.D0) obj;
                if (d02.isExpanded() || d02.H3()) {
                    d02.Sf(true);
                }
                break;
            case 11:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 4091)) {
                    interfaceC1065d0.U3(7, 4091, 2);
                }
                break;
            case 12:
                ((V3.e1) obj).updateConfigItem(148);
                break;
            case 13:
                ((V3.e1) obj).updateConfigItem(528, 531, 178, 2848, 182);
                break;
            case 14:
                ((InterfaceC1078k) obj).Bf();
                break;
            case 15:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d02.Wb(7, 196)) {
                    V3.B.impl().ifPresent(new H(12));
                } else {
                    interfaceC1065d02.U3(7, 196, 3);
                }
                break;
            case 16:
                ((V3.B) obj).bd(162, false);
                break;
            case 17:
                ((V3.G0) obj).yf(false);
                break;
            case 18:
                ((Rc.f) obj).b();
                break;
            case 19:
                ((Rc.f) obj).d();
                break;
            case 20:
                ((V3.c1) obj).alertQVGASubtitleHint(0, R.string.f1j);
                break;
            case 21:
                ((InterfaceC1065d0) obj).U3(7, 4091, 2);
                break;
            case 22:
                ((V3.j1) obj).H0(6);
                break;
            case 23:
                ((V3.C) obj).L3();
                break;
            case 24:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 25:
                ((Rc.i) obj).show();
                break;
            case 26:
                ((V3.A0) obj).Oh(8, false);
                break;
            case 27:
                int i10 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(512);
                break;
            case 28:
                ((InterfaceC1088p) obj).onShutterButtonClick(180);
                break;
            default:
                ((Yc.g) obj).Xf(false);
                break;
        }
    }
}
