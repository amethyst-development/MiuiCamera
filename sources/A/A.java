package A;

import A3.C0684g;
import A3.C0728t0;
import L0.InterfaceC0915g;
import V1.EnumC1050a;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import b0.C1309l0;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import f0.C2311m;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.Cg():void, A3.Q0.D0(java.lang.String):void, A3.Q0.Gc(java.lang.String):void, A3.Q0.Lf(boolean):void, A3.Q0.Qf(b0.E0, java.lang.String, java.lang.String):void, A3.Q0.R8():void, A3.Q0.U0(int):void, A3.Q0.U7():void, A3.Q0.b4():void, A3.Q0.be(int, boolean):void, A3.Q0.m(int, int):void, A3.Q0.n4(com.android.camera.data.data.d):void, A3.Q0.qe(java.lang.String):void, F0.g.a():void, H1.e.onClick(android.view.View):void, H2.g.a(android.location.Location):java.util.List<java.lang.String>, com.android.camera.ActivityBase.v4():void, com.android.camera.features.mode.pro.photo.ProModule.lambda$prepareNormalCapture$6():void, com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.onDataChanged():void, com.android.camera.fragment.videoprompter.FragmentVideoPrompter.onClick(android.view.View):void, com.android.camera.watermark.CustomWatermarkActivity.ri():void, com.android.camera2.compat.theme.custom.mm.top.v.accept(java.lang.Object):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean] */
    public /* synthetic */ A(int i10) {
        this.f1a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String strValueOf;
        switch (this.f1a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).getCameraManager().setFrameAvailable(false);
                break;
            case 1:
                V3.D0 d02 = (V3.D0) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                if (d02.isExpanded()) {
                    d02.Sf(true);
                }
                break;
            case 2:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                ((V3.U0) obj).Ia(false);
                break;
            case 3:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof ProRecModule) {
                    ((ProRecModule) j10).releaseCinemaster();
                }
                break;
            case 4:
                ((V3.j1) obj).a5(0.5f);
                break;
            case 5:
                ((y2.f) obj).Je();
                break;
            case 6:
                ((V3.n1) obj).a4(com.android.camera.data.data.j.v(), true);
                break;
            case 7:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                interfaceC1065d0.U3(7, 1048574, interfaceC1065d0.Wb(7, 1048574) ? 3 : 2);
                break;
            case 8:
                ((InterfaceC1086o) obj).W5();
                break;
            case 9:
                com.android.camera.module.J j11 = (com.android.camera.module.J) obj;
                boolean zV = com.android.camera.data.data.j.v();
                if (zV) {
                    strValueOf = "-1.0";
                } else {
                    Wb.g.g(Float.parseFloat(((C1309l0) Z.a.a().v(C1309l0.class)).getComponentValue(j11.getModuleIndex())), j11.getModuleIndex());
                    strValueOf = String.valueOf(-1.0f);
                }
                com.android.camera.data.data.j.z0(strValueOf);
                V3.n1.impl().ifPresent(new C0728t0(zV, 0));
                V3.e1.impl().ifPresent(new C0684g(10));
                j11.getUserEventMgr().updatePreferenceInWorkThread(127);
                G4.a.e("super_view", Boolean.valueOf(com.android.camera.data.data.j.v()), "click", "none");
                LogU.i("ConfigChangeImpl", "configViewFinder: " + com.android.camera.data.data.j.v());
                C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
                if (c2311m != null && c2311m.isSwitchOn(j11.getModuleIndex())) {
                    V3.B.impl().ifPresent(new C0534a2(8));
                    break;
                }
                break;
            case 10:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 11:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(R.string.f7n, 60), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 12:
                ((InterfaceC1065d0) obj).U3(7, 16777200, 2);
                break;
            case 13:
                ((V3.e1) obj).updateConfigItem(149);
                break;
            case 14:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 15:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 200)) {
                    interfaceC1065d02.U3(7, 200, 3);
                }
                break;
            case 16:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, 0);
                break;
            case 17:
                ((a4.d) obj).kc(false);
                break;
            case 18:
                InterfaceC1065d0 interfaceC1065d03 = (InterfaceC1065d0) obj;
                if (interfaceC1065d03.Wb(7, 254)) {
                    interfaceC1065d03.U3(7, 254, 3);
                }
                break;
            case 19:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 20:
                ((V3.u1) obj).M1();
                break;
            case 21:
                InterfaceC1065d0 interfaceC1065d04 = (InterfaceC1065d0) obj;
                o3.o oVarD = C0589l2.d(22, 238, 1);
                int i11 = 1;
                while (true) {
                    int[] iArr = FragmentVideoPrompter.f14991k0;
                    if (i11 >= iArr.length) {
                        oVarD.f27103c = new o3.x();
                        interfaceC1065d04.Bd(oVarD);
                    } else {
                        oVarD.c(iArr[i11], 1, 21);
                        i11++;
                    }
                    break;
                }
                break;
            case 22:
                ((V3.M0) obj).P7();
                break;
            case 23:
                ((V3.B) obj).i7(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
                break;
            case 24:
                ((InterfaceC1058a) obj).eg("LOCATIONGET");
                break;
            case 25:
                ((V3.c1) obj).alertUltraRawLongExpCaptureTip(0);
                break;
            case 26:
                ((InterfaceC1064d) obj).K0(EnumC1050a.f8920a);
                break;
            case 27:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                interfaceC0915g.l(interfaceC0915g.q());
                break;
            case 28:
                ((V3.j1) obj).H0(6);
                break;
            default:
                ((V3.e1) obj).updateConfigItem(190);
                break;
        }
    }
}
