package A;

import L0.InterfaceC0915g;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1069f0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V9.a;
import android.R;
import android.view.Window;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.milive.ui.FragmentLiveSpeed;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.j3.onMenuItemClick(android.view.MenuItem):void, A3.C2.run():void, A3.Q0.E6(int):void, A3.Q0.L2():void, A3.Q0.R0(java.lang.String):void, A3.Q0.Z():void, A3.Q0.bd(int, boolean):void, A3.Q0.m(int, int):void, E2.k.a():void, F3.r.c.handleMessage(android.os.Message):void, H.d.a(android.location.Location):void, L0.X.b(f6.g, android.util.Size):boolean, L0.k.apply(java.lang.Object):java.lang.Object, Vc.a.accept(java.lang.Object):void, com.android.camera.Camera.Rj():void, com.android.camera.Camera.i.run():void, com.android.camera.features.mode.street.ui.FragmentStreet.onBackEvent(int):boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.dual.FragmentZoomToggle.si():boolean, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onFriendModeConnectSuccess(java.lang.String):void, com.xiaomi.milive.ui.FragmentLiveSpeed.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.s6():void] */
    public /* synthetic */ G0(int i10) {
        this.f39a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 1;
        switch (this.f39a) {
            case 0:
                ((InterfaceC1069f0) obj).show();
                break;
            case 1:
                ((com.android.camera.ui.e0) obj).f();
                break;
            case 2:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(252);
                break;
            case 4:
                ((V3.c1) obj).alertSlideSwitchLayout(false, 221);
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);
                break;
            case 6:
                ((V3.e1) obj).updateConfigItem(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(182);
                break;
            case 8:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(17);
                break;
            case 9:
                ((V3.e1) obj).updateConfigItem(237);
                break;
            case 10:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(8, 180)) {
                    o3.o oVarD = C0589l2.d(8, 180, 1);
                    oVarD.f27103c = new o3.x();
                    oVarD.d = new C0(i10);
                    interfaceC1065d0.Bd(oVarD);
                }
                break;
            case 11:
                ((Rc.f) obj).f();
                break;
            case 12:
                ((V3.L) obj).Ch(true);
                break;
            case 13:
                ((Me.t) obj).d();
                break;
            case 14:
                ((S3.j) obj).Tc();
                break;
            case 15:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                interfaceC1087o0.Rh();
                interfaceC1087o0.j4(false);
                interfaceC1087o0.X2(false);
                break;
            case 16:
                ((InterfaceC1058a) obj).eg("LOCATIONGET");
                break;
            case 17:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                M0.h selectedIndex = interfaceC0915g.getSelectedIndex();
                M0.h hVar = M0.h.b;
                if (selectedIndex == hVar) {
                    interfaceC0915g.l(interfaceC0915g.q());
                    interfaceC0915g.d(M0.h.f5077a, true);
                } else if (interfaceC0915g.getSelectedIndex() == M0.h.f5078c) {
                    interfaceC0915g.d(hVar, true);
                }
                break;
            case 18:
                ((L0.Y) obj).j();
                break;
            case 19:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 254)) {
                    interfaceC1065d02.U3(7, 254, 3);
                    V3.G0.impl().ifPresent(new C0617r1(21));
                }
                break;
            case 20:
                MiLiveMasterModule miLiveMasterModule = (MiLiveMasterModule) ((BaseModule) obj);
                miLiveMasterModule.stopVideoRecording(false, false);
                miLiveMasterModule.lockScreenOrientation(false);
                break;
            case 21:
                InterfaceC1065d0 interfaceC1065d03 = (InterfaceC1065d0) obj;
                CopyOnWriteArrayList copyOnWriteArrayList = FragmentLiveSpeed.f19310g;
                if (interfaceC1065d03.Wb(7, 4093)) {
                    interfaceC1065d03.U3(7, 4093, 3);
                }
                break;
            case 22:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                int i11 = FragmentBottomAction.f13776r0;
                interfaceC1086o.ib(33, false, false, new Object[0]);
                interfaceC1086o.ib(32, false, false, new Object[0]);
                interfaceC1086o.ib(34, false, false, new Object[0]);
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
                    a.c.f9011h.b(false);
                    a.c.f9012i.b(false);
                    break;
                }
                break;
            case 23:
                FragmentFriendHost.lambda$onFriendModeConnectSuccess$16((V3.e1) obj);
                break;
            case 24:
                ((Yc.g) obj).Xf(true);
                break;
            case 25:
                ((Window) obj).setBackgroundDrawableResource(R.color.transparent);
                break;
            case 26:
                ((S3.j) obj).C0(4);
                break;
            case 27:
                InterfaceC1065d0 interfaceC1065d04 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d04.Wb(7, 177)) {
                    o3.o oVarD2 = C0589l2.d(7, 177, 1);
                    oVarD2.e = true;
                    oVarD2.f27103c = new o3.x();
                    interfaceC1065d04.Bd(oVarD2);
                }
                break;
            default:
                ((InterfaceC1065d0) obj).U3(7, 184, 1);
                break;
        }
    }
}
