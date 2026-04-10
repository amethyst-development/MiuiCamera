package Qc;

import V3.B;
import V3.D0;
import V3.F0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1091q0;
import V3.InterfaceC1105y;
import V3.L;
import V3.O0;
import V3.e1;
import android.view.Window;
import com.android.camera.features.mode.equipstreet.EquipStreetModule;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8056a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L1.b.onClick(android.view.View):void, Qc.e.a(int, android.view.View):void, Ya.d.onClick(android.view.View):void, com.android.camera.features.mode.cinematic.CinematicModule.stopVideoRecording(boolean):boolean, com.android.camera.features.mode.equipstreet.EquipStreetModule.notifyUICreated(o3.p):void, com.android.camera.features.mode.street.a.onClick(android.view.View):void, com.android.camera.fragment.beauty.F.d():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.b():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.c():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ui():void, com.android.camera.fragment.clone.FragmentCloneProcess.ud(com.android.camera.fragment.clone.FragmentCloneProcess, boolean):void, com.android.camera.fragment.top.FragmentTopConfig.onBackEvent(int):boolean, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.module.BaseModule.onKeyUp(int, android.view.KeyEvent):boolean, com.android.camera.module.Camera2Module.handleMessage(int, android.os.Message):boolean, com.android.camera.module.Camera2Module.performKeyClicked(int, java.lang.String, android.view.KeyEvent, boolean):void, com.android.camera.module.DollyZoomModule.startVideoRecording():void, com.android.camera.module.FriendModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.LongExposureModule.stopRecordingUIConfig():void, com.android.camera.module.WideSelfieModule.handleMessage(int, android.os.Message):boolean, com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.configCenterMarkSwitch(boolean):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideClient():void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.stopFriendProcess():void] */
    public /* synthetic */ c(int i10) {
        this.f8056a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8056a) {
            case 0:
                ((Rc.a) obj).h0(0L, "", false);
                break;
            case 1:
                ((Rc.a) obj).m7(true);
                break;
            case 2:
                D0 d02 = (D0) obj;
                int i10 = FragmentBottomAction.f13776r0;
                if (d02.isExpanded()) {
                    d02.Sf(false);
                }
                break;
            case 3:
                int i11 = FragmentBottomAction.f13776r0;
                ((InterfaceC1091q0) obj).onShot(X.h.e);
                break;
            case 4:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                int i12 = FragmentBottomAction.f13776r0;
                o3.o oVar = new o3.o();
                if (!com.android.camera.data.data.j.V() && !interfaceC1065d0.Wb(7, 246) && !C3290b.Z()) {
                    oVar.d(7, 246, 2);
                }
                if (interfaceC1065d0.M8(7, 16)) {
                    oVar.c(7, 1, 20);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 5:
                ((B) obj).v1(2, false);
                break;
            case 6:
                ((InterfaceC1105y) obj).onExitClicked();
                break;
            case 7:
                ((Window) obj).setLayout(-1, -1);
                break;
            case 8:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 177)) {
                    interfaceC1065d02.U3(7, 177, 3);
                }
                break;
            case 9:
                ((InterfaceC1065d0) obj).h5(16777203);
                break;
            case 10:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 11:
                ((L) obj).Nb();
                break;
            case 12:
                InterfaceC1065d0 interfaceC1065d03 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d03.Wb(7, 254)) {
                    interfaceC1065d03.U3(7, 254, 2);
                }
                break;
            case 13:
                ((InterfaceC1087o0) obj).S9(false, false);
                break;
            case 14:
                EquipStreetModule.lambda$notifyUICreated$0((InterfaceC1065d0) obj);
                break;
            case 15:
                ((F0) obj).N2(247);
                break;
            case 16:
                ((e1) obj).updateConfigItem(208);
                break;
            case 17:
                ((S3.j) obj).T1();
                break;
            case 18:
                break;
            case 19:
                ((e1) obj).updateConfigItem(194);
                break;
            case 20:
                ((InterfaceC1087o0) obj).k0(false);
                break;
            case 21:
                ((Window) obj).addFlags(128);
                break;
            case 22:
                ((D0) obj).Sf(false);
                break;
            case 23:
                ((O0) obj).ga();
                break;
            case 24:
                DollyZoomModule.lambda$startVideoRecording$9((e1) obj);
                break;
            case 25:
                ((Window) obj).addFlags(128);
                break;
            case 26:
                LongExposureModule.lambda$stopRecordingUIConfig$2((O0) obj);
                break;
            case 27:
                ((Window) obj).clearFlags(128);
                break;
            case 28:
                ((B) obj).g5(2);
                break;
            default:
                FragmentCinemasterProcess.lambda$hideClient$10((InterfaceC1065d0) obj);
                break;
        }
    }
}
