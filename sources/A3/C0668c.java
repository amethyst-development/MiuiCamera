package A3;

import L0.InterfaceC0915g;
import P5.C0998h;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1086o;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import fb.InterfaceC2586a;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Consumer;
import s3.InterfaceC3314j;
import v3.C3458b;
import v3.C3479w;

/* JADX INFO: renamed from: A3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0668c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f648a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.j3.onMenuItemClick(android.view.MenuItem):void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.K9():void, A3.Q0.bd(int, boolean):void, A3.Q0.cc():void, A3.Q0.h7(int, java.lang.String, boolean):void, A3.Q0.i1():void, A3.Q0.m(int, int):void, A3.Q0.qe(java.lang.String):void, A3.Q0.v4():void, A3.Q0.x0(int):void, A3.Q0.x9():void, H.d.a(android.location.Location):void, J.k.i():boolean, O5.k.a.onDrawFrame(javax.microedition.khronos.opengles.GL10):void, com.android.camera.features.mode.capture.CaptureModule.prepareNormalCapture(android.hardware.camera2.CaptureResult, P5.a1$a):void, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing.onClick(android.view.View):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.onFriendModeConnectSuccess(java.lang.String):void] */
    public /* synthetic */ C0668c(int i10) {
        this.f648a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10;
        int i11 = 0;
        switch (this.f648a) {
            case 0:
                ((V3.e1) obj).updateConfigItem(264);
                break;
            case 1:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(61);
                break;
            case 2:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof Camera2Module) {
                    C3458b aiSceneManager = ((Camera2Module) j10).getAiSceneManager();
                    if (aiSceneManager.f28944c && !aiSceneManager.d && (i10 = aiSceneManager.b) != 0) {
                        if (i10 == 10 || i10 == 35) {
                            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new B2(aiSceneManager, 27));
                        }
                        break;
                    }
                }
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR)) {
                    interfaceC1065d0.U3(7, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 3);
                }
                break;
            case 4:
                ((V3.L) obj).Ch(false);
                break;
            case 5:
                ((InterfaceC1065d0) obj).U3(7, 208, 3);
                break;
            case 6:
                com.android.camera.module.J j11 = (com.android.camera.module.J) obj;
                if (j11 instanceof Camera2Module) {
                    LogU.i("ConfigChangeImpl", "onNightTipClicked");
                    InterfaceC2586a interfaceC2586a = ((Camera2Module) j11).getNightManager().f29072a.get();
                    if (interfaceC2586a != null) {
                        InterfaceC3314j cameraManager = interfaceC2586a.getCameraManager();
                        if (C3479w.j(interfaceC2586a.getModuleIndex()) && C0998h.b1(cameraManager.getCapabilities())) {
                            boolean zF0 = com.android.camera.data.data.o.f0();
                            boolean z4 = !zF0;
                            V3.c1.impl().ifPresent(new M0(z4, 4));
                            e0.q qVarF = Z.a.f();
                            qVarF.f();
                            qVarF.m("pref_super_night_force_disabled", z4);
                            qVarF.b();
                            interfaceC2586a.updatePreferenceInWorkThread(94);
                            Ib.i iVar = new Ib.i();
                            iVar.f3746a = "key_common_tips";
                            Ib.g gVar = new Ib.g();
                            gVar.f3742a = new LinkedHashMap();
                            gVar.b = new LinkedHashMap();
                            gVar.e = new LinkedHashMap();
                            iVar.b = gVar;
                            iVar.a(new Lb.a("attr_auto_night", Boolean.valueOf(zF0)));
                            iVar.d();
                            break;
                        }
                    }
                }
                break;
            case 7:
                com.android.camera.module.J j12 = (com.android.camera.module.J) obj;
                if (j12 instanceof Camera2Module) {
                    boolean zJ = j12.getModuleState().J();
                    StringBuilder sb2 = new StringBuilder("configNearRangeMode: isNearRangeEnable = ");
                    boolean z7 = true ^ zJ;
                    sb2.append(z7);
                    LogU.i("ConfigChangeImpl", sb2.toString());
                    V3.c1.impl().ifPresent(new C0731u0(zJ, 0));
                    Z.a.f().m("pref_camera_near_range_key", z7);
                    j12.getCameraManager().r().s0(zJ);
                    j12.getUserEventMgr().updatePreferenceInWorkThread(77);
                    Ib.i iVar2 = new Ib.i();
                    iVar2.f3746a = "key_common_tips";
                    Ib.g gVar2 = new Ib.g();
                    gVar2.f3742a = new LinkedHashMap();
                    gVar2.b = new LinkedHashMap();
                    gVar2.e = new LinkedHashMap();
                    iVar2.b = gVar2;
                    iVar2.a(new Lb.a("attr_near_range_mode", Boolean.valueOf(z7)));
                    iVar2.d();
                }
                break;
            case 8:
                ((V3.e1) obj).updateConfigItem(209);
                break;
            case 9:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread(138);
                break;
            case 10:
                ((InterfaceC1065d0) obj).U3(7, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 2);
                break;
            case 11:
                P5.G gN = ((com.android.camera.module.J) obj).getCameraManager().N();
                gN.getClass();
                gN.f6521a.f6653a = q3.b.j().f27599a.c();
                gN.c().ifPresent(new P5.A(gN, i11));
                break;
            case 12:
                com.android.camera.module.J j13 = (com.android.camera.module.J) obj;
                if (j13.getModuleState().isCreated() && j13.isRecording()) {
                    j13.getUserEventMgr().onActionStop();
                    break;
                }
                break;
            case 13:
                ((V3.B) obj).i7(258);
                break;
            case 14:
                V3.B b = (V3.B) obj;
                b.a6();
                b.Ah(false);
                break;
            case 15:
                ((Rc.f) obj).c();
                break;
            case 16:
                ((X3.e) obj).A6();
                break;
            case 17:
                ((InterfaceC1086o) obj).z9();
                break;
            case 18:
                ((V3.e1) obj).updateConfigItem(521);
                break;
            case 19:
                ((InterfaceC1058a) obj).Hd(false, R.string.f03, 0L, 0L, null);
                break;
            case 20:
                ((InterfaceC1058a) obj).i9(true);
                break;
            case 21:
                ((InterfaceC1064d) obj).h9(true);
                break;
            case 22:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                if (interfaceC0915g.getSelectedIndex() != M0.h.f5077a) {
                    interfaceC0915g.d(M0.h.b, true);
                }
                break;
            case 23:
                ((V3.W0) obj).Ng(true);
                break;
            case 24:
                O5.k kVar = (O5.k) obj;
                Optional.ofNullable((com.android.camera.module.K) kVar.f6014r.get()).ifPresent(new C0736w(kVar, 6));
                break;
            case 25:
                ((Rc.f) obj).m8();
                break;
            case 26:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("quit", "recording_page");
                break;
            case 27:
                final boolean tripodAsdEnable = ((InterfaceC1066e) obj).getTripodAsdEnable();
                final boolean zG = Z.a.f().g("pref_camera_tripod_key", true);
                InterfaceC1086o.impl().ifPresent(new Consumer() { // from class: T1.c
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        ((InterfaceC1086o) obj2).ib(40, tripodAsdEnable, zG, new Object[0]);
                    }
                });
                break;
            case 28:
                V3.D0 d02 = (V3.D0) obj;
                int i12 = FragmentBottomAction.f13776r0;
                if (d02.isExpanded()) {
                    d02.Sf(false);
                }
                break;
            default:
                ((V3.B) obj).U0(3);
                break;
        }
    }
}
