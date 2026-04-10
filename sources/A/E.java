package A;

import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1082m;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import android.os.SystemClock;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import java.util.List;
import java.util.function.Consumer;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.T0.accept(java.lang.Object):void, A.p2.run():void, H.d.b(int, int, java.lang.String):java.lang.String, L1.b.onClick(android.view.View):void, P.c.R5():void, com.android.camera.ActivityBase.vb(k3.g, android.graphics.Rect, float, k3.o):void, com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.onDataChanged():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.canMultiCaptureByRunningCondition():boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.onClick(android.view.View):void, com.android.camera.fragment.subtitle.FragmentSubtitle.F0():void, com.android.camera.fragment.subtitle.FragmentSubtitle.mb():void, com.android.camera.fragment.subtitle.FragmentSubtitle.w4():void, com.android.camera.fragment.top.n.accept(java.lang.Object):void, com.android.camera.fragment.videoprompter.FragmentVideoPrompterAdjust.onBackEvent(int):boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.resumeVideoRecording2(V3.O0):void, com.xiaomi.milive.music.FragmentLiveBaseMusic.We(com.xiaomi.milive.data.MusicItem):void] */
    public /* synthetic */ E(int i10) {
        this.f23a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f23a) {
            case 0:
                V3.L0 l02 = (V3.L0) obj;
                int i10 = ActivityBase.f11951V0;
                if (!C3290b.P()) {
                    l02.L5(3);
                } else {
                    l02.cancel();
                }
                break;
            case 1:
                ((InterfaceC1064d) obj).showOrHideFirstUseBubble();
                break;
            case 2:
                ((V3.c1) obj).updateTopAlertLayout();
                break;
            case 3:
                ((InterfaceC1086o) obj).Bc();
                break;
            case 4:
                ((V3.B) obj).B1(149, com.android.camera.data.data.c.VALUE_OFF);
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(227);
                break;
            case 6:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.updateConfigItem(194);
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.Q0()) {
                    e1Var.updateConfigItem(218);
                } else {
                    e1Var.updateConfigItem(165);
                }
                break;
            case 7:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(13, 255)) {
                    o3.o oVarD = C0589l2.d(13, 255, 3);
                    oVarD.f27103c = new o3.x();
                    interfaceC1065d0.Bd(oVarD);
                }
                break;
            case 8:
                ((V3.j1) obj).dismiss(4, 6);
                break;
            case 9:
                ((V3.e1) obj).updateConfigItem(251);
                break;
            case 10:
                ((InterfaceC1082m) obj).m1();
                break;
            case 11:
                ((V3.j1) obj).H0(5);
                break;
            case 12:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 185)) {
                    interfaceC1065d02.U3(7, 185, 3);
                }
                break;
            case 13:
                ((a4.d) obj).kc(false);
                break;
            case 14:
                InterfaceC1065d0 interfaceC1065d03 = (InterfaceC1065d0) obj;
                if (interfaceC1065d03.M8(6, 16)) {
                    interfaceC1065d03.H2(6, 1, 20);
                }
                break;
            case 15:
                ((V3.e1) obj).updateConfigItem(149);
                break;
            case 16:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 17:
                ((S3.j) obj).wf(false);
                break;
            case 18:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.eg("LOCATIONGET");
                interfaceC1058a.eg("LOCATIONLOST");
                break;
            case 19:
                H0.a aVar = (H0.a) obj;
                aVar.getClass();
                Log.d("MiRecorder", "resume:  ", new Object[0]);
                if (aVar.f3243i) {
                    aVar.b.resume();
                    aVar.f3246l = SystemClock.uptimeMillis();
                    aVar.f3244j = false;
                }
                break;
            case 20:
                ((InterfaceC1058a) obj).i9(true);
                break;
            case 21:
                L0.Y y10 = (L0.Y) obj;
                if (y10.a() == M0.g.MAIN_SOURCE) {
                    y10.e();
                }
                break;
            case 22:
                ((V3.B) obj).i7(217);
                break;
            case 23:
                InterfaceC1082m interfaceC1082m = (InterfaceC1082m) obj;
                interfaceC1082m.u8();
                interfaceC1082m.m1();
                break;
            case 24:
                InterfaceC1065d0 interfaceC1065d04 = (InterfaceC1065d0) obj;
                if (interfaceC1065d04.Wb(7, 254)) {
                    interfaceC1065d04.U3(7, 254, 3);
                }
                break;
            case 25:
                ((V3.e1) obj).updateConfigItem(245);
                break;
            case 26:
                ((InterfaceC1066e) obj).cancelCapture();
                break;
            case 27:
                int i11 = FragmentBottomAction.f13776r0;
                ((d3.m) obj).onBackEvent(6);
                break;
            case 28:
                int i12 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).updateSnapCondition(2);
                break;
            default:
                InterfaceC1065d0 interfaceC1065d05 = (InterfaceC1065d0) obj;
                int i13 = FragmentBottomAction.f13776r0;
                o3.o oVar = new o3.o();
                List<Integer> listU0 = interfaceC1065d05.u0(7);
                if (!com.android.camera.data.data.j.V() && listU0.indexOf(246) > 0) {
                    oVar.d(7, 246, 3);
                }
                if (interfaceC1065d05.M8(2, 16)) {
                    oVar.c(2, 1, 20);
                }
                oVar.f27103c = new o3.x();
                interfaceC1065d05.Bd(oVar);
                break;
        }
    }
}
