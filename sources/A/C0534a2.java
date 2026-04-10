package A;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import P5.AbstractC0984a;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1088p;
import V3.InterfaceC1089p0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1098u0;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0534a2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f244a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A.accept(java.lang.Object):void, A.j3.onMenuItemClick(android.view.MenuItem):void, A3.F.run():void, A3.Q0.Gc(java.lang.String):void, A3.Q0.Q1(java.lang.String):void, A3.Q0.m(int, int):void, A3.Q0.n4(com.android.camera.data.data.d):void, A3.Q0.ni(boolean):void, A3.Q0.qe(java.lang.String):void, A3.Q0.sc(boolean):void, A3.i0.accept(java.lang.Object):void, H.d.b(int, int, java.lang.String):java.lang.String, J.i.i():boolean, L0.X.i():void, L0.k.apply(java.lang.Object):java.lang.Object, M5.g.L2(boolean, boolean, android.view.KeyEvent, java.lang.String, float, boolean):void, com.android.camera.Camera.Lj():void, com.android.camera.features.mode.cinemaster.CinemasterModule.updateAutoHibernationState():void, com.android.camera.features.mode.pro.rec.ProRecModule.updateAutoHibernationState():void, com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.onDataChanged():void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.a.onComplete():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.canMultiCaptureByRunningCondition():boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.q0(A.W3, boolean, int, boolean):void, com.android.camera.module.BaseModule.keepAutoHibernation():void, com.android.camera.module.LongExposureModule.stopShootingConfig():void, com.android.camera.module.VideoBase.checkSceneToExitHibernation():void, com.android.camera.module.VideoBase.updateThermalLevel(int):void, com.android.camera.module.VideoModule.exitAutoHibernationRelated():void, com.android.camera2.compat.theme.custom.cv.FragmentPortraitStyleCV.setFilter(java.lang.String, int, boolean):void, com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess.onSnapClick():void, s4.i.Qb():void] */
    public /* synthetic */ C0534a2(int i10) {
        this.f244a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f244a) {
            case 0:
                ((InterfaceC1070g) obj).ee();
                break;
            case 1:
                ((V3.e1) obj).updateConfigItem(237);
                break;
            case 2:
                ((y2.g) obj).jh();
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 4:
                ((V3.e1) obj).updateConfigItem(201);
                break;
            case 5:
                com.android.camera.data.data.h.q1(((Integer) obj).intValue(), false);
                break;
            case 6:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                f0.f0 f0Var = (f0.f0) Z.a.i().v(f0.f0.class);
                AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.F0(Integer.valueOf(f0Var.f21839h));
                }
                Log.d("ConfigChangeImpl", "applySoftlightColorTemp value : " + f0Var.f21839h, new Object[0]);
                j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(211);
                break;
            case 8:
                ((V3.B) obj).B1(264, com.android.camera.data.data.c.VALUE_OFF);
                break;
            case 9:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(10);
                break;
            case 10:
                ((V3.B) obj).B1(210, "4x3");
                break;
            case 11:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 12:
                ((V3.B) obj).i7(218);
                break;
            case 13:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                break;
            case 14:
                ((S3.b) obj).Qa(true);
                break;
            case 15:
                ((V3.L) obj).Ch(true);
                break;
            case 16:
                ((InterfaceC1058a) obj).k6(0);
                break;
            case 17:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.eg("LOCATIONGET");
                interfaceC1058a.eg("LOCATIONLOST");
                break;
            case 18:
                ((InterfaceC1058a) obj).i9(false);
                break;
            case 19:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                if (interfaceC0915g.c() == EnumC0933z.f4626c) {
                    interfaceC0915g.d(M0.h.b, false);
                } else if (interfaceC0915g.getSelectedIndex() != M0.h.f5077a) {
                    interfaceC0915g.d(M0.h.f5078c, false);
                }
                break;
            case 20:
                ((u3.h) obj).e();
                break;
            case 21:
                ((InterfaceC1098u0) obj).C4(-4);
                break;
            case 22:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 23:
                ((InterfaceC1065d0) obj).U3(7, 251, 3);
                break;
            case 24:
                ((InterfaceC1098u0) obj).b6();
                break;
            case 25:
                ((InterfaceC1065d0) obj).U3(7, 0, 4);
                break;
            case 26:
                Rc.a aVar = (Rc.a) obj;
                aVar.h0(0L, "", false);
                aVar.m7(false);
                break;
            case 27:
                ((kb.b) obj).c2(true);
                break;
            case 28:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1089p0) obj).uc(null, false);
                break;
            default:
                int i11 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).updateSnapCondition(2);
                break;
        }
    }
}
