package A3;

import A.C0534a2;
import A.C0558f1;
import A.C0561g;
import A.C0563g1;
import A.C0587l0;
import A.C0591m;
import A.C0617r1;
import A.C0622s1;
import A.C0644w3;
import A.C0655z;
import B.b;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1068f;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1095t;
import V9.a;
import Xb.C1116f;
import a4.InterfaceC1160a;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.SparseArray;
import b0.C1297f0;
import b0.C1299g0;
import b0.C1311m0;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.xiaomi.camera.basic.Global;
import java.lang.ref.WeakReference;
import java.util.Optional;
import q5.InterfaceC3182c;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class v2 implements V3.O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Camera> f832a;
    public InterfaceC3182c b;

    public static boolean n() {
        return ((Boolean) InterfaceC1065d0.impl().map(new C0561g(3)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static void s(com.android.camera.module.J j10, boolean z4) {
        boolean z7 = z4 || j10.isRecording();
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        c1311m0.f21877o = z7;
        if (c1311m0.f21860f0) {
            c1311m0.f11301s0 = !c1311m0.D();
            W3.a.impl().ifPresent(new A.G(7));
        }
        b0.D0 d02 = (b0.D0) Z.a.a().v(b0.D0.class);
        d02.f11199o = z7;
        if (d02.f11193i) {
            d02.f11188a = !d02.l();
            g.a.f8386a.d(W3.b.class).ifPresent(new A.C(11));
        }
    }

    public final void B(int i10, V3.c1 c1Var) {
        boolean z4 = com.android.camera.data.data.j.f0(m()) && !C0998h.i1();
        boolean zV0 = com.android.camera.data.data.h.v0();
        boolean zT0 = com.android.camera.data.data.h.t0();
        boolean zU0 = com.android.camera.data.data.h.u0();
        boolean zB1 = com.android.camera.data.data.h.b1();
        boolean zH = com.android.camera.data.data.j.H();
        C0996g c0996gP = F3.f.T().P();
        if (c1Var != null) {
            if (C0998h.D3(c0996gP) && zV0) {
                c1Var.alertVideoUltraClear(i10, R.string.gvd);
            } else if (C0998h.F3(c0996gP) && zT0) {
                c1Var.alertVideoUltraClear(i10, R.string.gve);
            } else if (C0998h.G3(c0996gP) && zU0) {
                c1Var.alertVideoUltraClear(i10, R.string.gvf);
            } else if (C3593b.C0436b.f29857a.e.h5() && zB1 && !C3290b.Y()) {
                c1Var.alertVideoUltraClear(i10, R.string.gwe);
            } else if (C0998h.s3(c0996gP) && zH) {
                c1Var.alertVideoUltraClear(i10, R.string.guv);
            } else if (z4) {
                c1Var.alertVideoUltraClear(i10, R.string.gwf);
            }
            if (m() == 208 || m() == 212) {
                c1Var.alertAiDetectTipHint(8, R.string.fl3, -1L);
            } else if (m() == 207) {
                c1Var.alertAiDetectTipHint(8, R.string.fky, -1L);
            }
        }
    }

    @Override // V3.O0
    public final void B2(int i10) {
        V3.L0 l0A;
        Log.d("RecordingState", C0644w3.i("onPostSaving: ", i10), new Object[0]);
        onShot(X.h.f9974f);
        V3.c1 c1VarA = V3.c1.a();
        V3.e1 e1VarA = V3.e1.a();
        if (m() != 208) {
            if (e1VarA != null) {
                e1VarA.showTopBar(true, new int[0]);
            }
            V3.A0 a0A = V3.A0.a();
            if (a0A != null) {
                a0A.s0(true);
            }
        } else if (e1VarA != null) {
            e1VarA.setConfigMenuResetWhenRestartmode();
        }
        V3.B bA = V3.B.a();
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        if (interfaceC1064dA == null) {
            Log.d("RecordingState", "actionProcessing null, may be something wrong", new Object[0]);
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(5);
        }
        int iM = m();
        if (iM == 166) {
            interfaceC1064dA.c();
            interfaceC1064dA.dc(false);
            ((V3.H0) g.a.f8386a.c(V3.H0.class)).m0();
            return;
        }
        if (iM == 176) {
            interfaceC1064dA.c();
            interfaceC1064dA.dc(false);
            V3.w1.a().m0();
            return;
        }
        if (iM != 184) {
            int i11 = R.string.gox;
            if (iM == 187 || iM == 191) {
                interfaceC1064dA.ne(i10);
                if (c1VarA != null) {
                    c1VarA.clearZoomAlertStatus();
                    c1VarA.alertAiDetectTipHint(8, R.string.gox, -1L);
                    return;
                }
                return;
            }
            if (iM == 172) {
                if (c1VarA != null) {
                    c1VarA.setRecordingTimeState(2);
                }
                if (bA != null) {
                    bA.k8(false);
                }
                if (com.android.camera.data.data.j.C(m()) && Z.a.i().g("pref_camera_back_change_state", false)) {
                    return;
                }
                interfaceC1064dA.ne(i10);
                return;
            }
            if (iM != 173) {
                if (c1VarA != null) {
                    c1VarA.setRecordingTimeState(2);
                }
                interfaceC1064dA.ne(i10);
                return;
            }
            if (c1VarA != null) {
                c1VarA.setRecordingTimeState(2, true);
            }
            if (bA != null) {
                bA.k8(false);
            }
            interfaceC1064dA.ne(i10);
            if (!n()) {
                a4.d.impl().ifPresent(new A.G(27));
            }
            if (c1VarA != null) {
                c1VarA.clearZoomAlertStatus();
                if (C3594c.f29859c) {
                    i11 = R.string.g2o;
                }
                c1VarA.alertAiDetectTipHint(8, i11, -1L);
            }
        }
    }

    @Override // V3.O0
    public final void Gh() {
        onShot(X.h.f9980l);
    }

    @Override // V3.O0
    public final void Y(InterfaceC3182c interfaceC3182c) {
        this.b = interfaceC3182c;
    }

    @Override // V3.O0
    @JacocoForceIgnore
    public final void Ye() {
        Log.d("RecordingState", "onFailed", new Object[0]);
        onShot(X.h.f9976h);
        onFinish();
        a4.d.impl().ifPresent(new A.A(17));
        String str = B.b.e;
        b.C0005b.f1035a.a(7, -1, m(), System.currentTimeMillis());
        InterfaceC1064d.a().ye();
    }

    @Override // V3.O0
    public final void ga() {
        onShot(X.h.f9978j);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x039e  */
    @Override // V3.O0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void le(com.android.camera.module.J j10) {
        X3.e eVarA;
        AudioManager audioManager;
        Optional<V3.W0> optionalImpl;
        int i10;
        InterfaceC1095t interfaceC1095t;
        V3.L0 l0A;
        InterfaceC3182c interfaceC3182c;
        Log.d("RecordingState", "onPrepare: ", new Object[0]);
        onShot(X.h.f9972a);
        if (Z.a.f().O()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Y6() && (interfaceC3182c = this.b) != null && !((V9SuspendShutterButton) interfaceC3182c).f17055n && interfaceC3182c.getSuspendShutterVisibility() == 0) {
                this.b.setSuspendShutterVisibility(2);
            }
        }
        boolean z7 = j10 != null && (j10 instanceof Camera2Module) && ((Camera2Module) j10).mMultiCap.f29058c;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.f4() && (l0A = V3.L0.a()) != null && !z7) {
            l0A.Qd(0);
        }
        if (j10 == null) {
            Log.e("RecordingState", "module is null", new Object[0]);
            return;
        }
        V3.A0.impl().ifPresent(new C0684g(15));
        boolean z11 = Z.a.i().f21957x;
        int moduleIndex = j10.getModuleIndex();
        if (moduleIndex == 179) {
            Y3.g.a().d();
        } else if (moduleIndex == 212) {
            V3.O oA = V3.O.a();
            if (oA != null) {
                oA.d();
            }
        } else if (moduleIndex == 217) {
            V3.S sA = V3.S.a();
            if (sA != null) {
                sA.d();
            }
        } else if (moduleIndex != 219) {
            InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
            if (((s4.e) Z.a.g().v(s4.e.class)).b() || z11) {
                interfaceC1072hA.H1();
            } else {
                interfaceC1072hA.Ua();
            }
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.d();
            }
            AudioManager audioManager2 = (AudioManager) Global.getApplication().getSystemService("audio");
            boolean z12 = audioManager2 != null && audioManager2.getMode() == 2;
            boolean zV = com.android.camera.data.data.j.V();
            if (!C3290b.Z() && j10.getModuleIndex() != 164 && !z12 && (!zV || !com.android.camera.data.data.h.T0(moduleIndex))) {
                a4.d.impl().ifPresent(new A.F(29));
            }
            V3.x1.impl().ifPresent(new A.r(16));
        } else {
            V3.s1.a().d();
        }
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.hideExtraMenu();
            C1299g0 c1299g0 = ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f;
            c3593b.e.getClass();
            e1VarA.hideTopBar(false, new int[0]);
        }
        V3.c1 c1VarA = V3.c1.a();
        int iM = m();
        if (iM == 160) {
            Log.e("RecordingState", "onPrepare mode not ready", new Object[0]);
        } else if (iM == 171) {
            eVarA = X3.e.a();
            if (eVarA != null && n()) {
                eVarA.A6();
            }
            V3.L.impl().ifPresent(new C0534a2(15));
            if (!z7 && c1VarA != null && !z11) {
                c1VarA.setRecordingTimeState(1);
            }
            if (Z.a.g().f20609l && z11) {
                V3.U.impl().ifPresent(new A.F(17));
            }
            audioManager = (AudioManager) Global.getApplication().getSystemService("audio");
            if (audioManager != null || audioManager.getMode() != 2) {
                a4.d.impl().ifPresent(new A.F(29));
            }
            if (c3593b.G0() && com.android.camera.data.data.o.S()) {
                a.c.f9013j.a();
            }
            optionalImpl = V3.W0.impl();
            if (optionalImpl.isPresent()) {
                optionalImpl.get().Ng(false);
            }
            V3.x1.impl().ifPresent(new A.G(17));
            y2.g.impl().ifPresent(new A.H(15));
        } else if (iM != 173) {
            if (iM == 187) {
                InterfaceC1068f interfaceC1068f = (InterfaceC1068f) g.a.f8386a.c(InterfaceC1068f.class);
                if (interfaceC1068f != null) {
                    interfaceC1068f.onRecordingPrepare();
                }
            } else if (iM == 203) {
                i10 = 1;
                if (c1VarA != null) {
                    c1VarA.alertSlideSwitchLayout(false, 514);
                }
                if (c1VarA != null) {
                    c1VarA.setRecordingTimeState(i10);
                }
            } else if (iM != 212) {
                if (iM != 217) {
                    if (iM != 219) {
                        if (iM != 225) {
                            if (iM == 227) {
                                V3.L.impl().ifPresent(new A.G0(12));
                                X3.e eVarA2 = X3.e.a();
                                if (eVarA2 != null && n()) {
                                    eVarA2.A6();
                                }
                                if (!com.android.camera.data.data.j.D(m()) && c1VarA != null && !z11) {
                                    c1VarA.setRecordingTimeState(1);
                                }
                            } else if (iM != 163) {
                                if (iM == 164) {
                                    interfaceC1095t = (InterfaceC1095t) g.a.f8386a.c(InterfaceC1095t.class);
                                    if (interfaceC1095t != null) {
                                        InterfaceC1065d0.impl().ifPresent(new A.A(18));
                                        interfaceC1095t.onRecordingPrepare();
                                    }
                                    if (c1VarA != null) {
                                        c1VarA.setRecordingTimeState(1);
                                    }
                                    a4.d.impl().ifPresent(new C0680f(12));
                                    s(j10, true);
                                    if (((f0.n0) Z.a.i().v(f0.n0.class)).isSwitchOn(180)) {
                                        V3.c1.impl().ifPresent(new C0558f1(19));
                                    }
                                } else if (iM == 166) {
                                    ((V3.H0) g.a.f8386a.c(V3.H0.class)).f5();
                                } else if (iM != 167) {
                                    if (iM != 175) {
                                        if (iM == 176) {
                                            InterfaceC1087o0.impl().ifPresent(new C0617r1(13));
                                            V3.w1 w1VarA = V3.w1.a();
                                            if (w1VarA != null) {
                                                w1VarA.xb();
                                            }
                                        } else if (iM != 179) {
                                            if (iM == 180) {
                                                V3.L.impl().ifPresent(new C0742y(13));
                                                interfaceC1095t = (InterfaceC1095t) g.a.f8386a.c(InterfaceC1095t.class);
                                                if (interfaceC1095t != null) {
                                                }
                                                if (c1VarA != null) {
                                                }
                                                a4.d.impl().ifPresent(new C0680f(12));
                                                s(j10, true);
                                                if (((f0.n0) Z.a.i().v(f0.n0.class)).isSwitchOn(180)) {
                                                }
                                            } else if (iM != 183) {
                                                if (iM != 184) {
                                                    if (iM == 190) {
                                                        Rc.f.impl().ifPresent(new C0563g1(19));
                                                        if (c1VarA != null) {
                                                            c1VarA.setRecordingTimeState(1);
                                                        }
                                                    } else if (iM != 191) {
                                                        if (!com.android.camera.data.data.j.D(m()) && c1VarA != null && !z11) {
                                                            c1VarA.setRecordingTimeState(1);
                                                        }
                                                    }
                                                }
                                                i10 = 1;
                                                if (c1VarA != null) {
                                                }
                                                if (c1VarA != null) {
                                                }
                                            }
                                        }
                                    } else if (z11) {
                                        X3.e.impl().ifPresent(new C0668c(16));
                                        a4.d.impl().ifPresent(new A.F(29));
                                        W3.a.impl().ifPresent(new A.G(7));
                                    }
                                } else if (z11) {
                                    X3.e.impl().ifPresent(new C0739x(this, 1));
                                    W3.a.impl().ifPresent(new A.G(7));
                                }
                            }
                        } else if (c1VarA != null) {
                            c1VarA.alertParameterResetTip(true, 8, R.string.gl9);
                        }
                        eVarA = X3.e.a();
                        if (eVarA != null) {
                            eVarA.A6();
                        }
                        V3.L.impl().ifPresent(new C0534a2(15));
                        if (!z7) {
                            c1VarA.setRecordingTimeState(1);
                        }
                        if (Z.a.g().f20609l) {
                            V3.U.impl().ifPresent(new A.F(17));
                        }
                        audioManager = (AudioManager) Global.getApplication().getSystemService("audio");
                        if (audioManager != null) {
                            a4.d.impl().ifPresent(new A.F(29));
                            if (c3593b.G0()) {
                                a.c.f9013j.a();
                            }
                            optionalImpl = V3.W0.impl();
                            if (optionalImpl.isPresent()) {
                            }
                            V3.x1.impl().ifPresent(new A.G(17));
                            y2.g.impl().ifPresent(new A.H(15));
                        }
                    }
                }
                i10 = 1;
                if (c1VarA != null) {
                }
            } else if (c1VarA != null) {
                c1VarA.setRecordingTimeState(1);
            }
        } else if (c1VarA != null) {
            c1VarA.setRecordingTimeState(1, true);
        }
        g.a.f8386a.d(V3.K.class).ifPresent(new C0587l0(14));
    }

    public final int m() {
        Camera camera = this.f832a.get();
        if (camera == null) {
            return 160;
        }
        return camera.Zh();
    }

    @Override // V3.O0
    public final void onFinish() {
        boolean z4;
        boolean z7;
        boolean z10;
        boolean z11;
        V3.L0 l0A;
        InterfaceC3182c interfaceC3182c;
        Log.d("RecordingState", "onFinish", new Object[0]);
        onShot(X.h.e);
        Z.a.i().f21958y = false;
        S3.b.impl().ifPresent(new C0534a2(14));
        S3.j.impl().ifPresent(new C0591m(this, 2));
        if (Z.a.f().O()) {
            boolean z12 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Y6() && (interfaceC3182c = this.b) != null && !((V9SuspendShutterButton) interfaceC3182c).f17055n && interfaceC3182c.getSuspendShutterVisibility() == 2 && com.android.camera.data.data.o.i0(m()) && this.b.getIsBack() == 2) {
                this.b.setSuspendShutterVisibility(0);
            }
        }
        boolean z13 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(4);
        }
        int iM = m();
        V3.c1 c1VarA = V3.c1.a();
        V3.e1 e1VarA = V3.e1.a();
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        V3.B bA = V3.B.a();
        V3.X xA = V3.X.a();
        V3.A0.impl().ifPresent(new I0(iM, 1));
        S3.g gVar = g.a.f8386a;
        V3.Z0 z02 = (V3.Z0) gVar.c(V3.Z0.class);
        B(0, c1VarA);
        boolean z14 = Z.a.i().f21957x;
        WeakReference<Camera> weakReference = this.f832a;
        if (iM != 164) {
            if (iM != 169) {
                if (iM == 183) {
                    a4.d.impl().ifPresent(new A.F(29));
                    if (interfaceC1064dA != null) {
                        interfaceC1064dA.c();
                    }
                    if (c1VarA != null) {
                        c1VarA.setRecordingTimeState(2);
                        z7 = true;
                        c1VarA.alertMusicClose(true);
                    } else {
                        z7 = true;
                    }
                    if (e1VarA != null) {
                        e1VarA.showTopBar(z7, new int[0]);
                        e1VarA.enableTopBarItem(z7, 197, 245, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 198, 181, 217, 187);
                        return;
                    }
                    return;
                }
                if (iM == 212) {
                    V3.O oA = V3.O.a();
                    if (oA != null) {
                        oA.c();
                    }
                    if (c1VarA != null) {
                        c1VarA.setRecordingTimeState(2);
                        c1VarA.clearZoomAlertStatus();
                        return;
                    }
                    return;
                }
                if (iM == 217) {
                    V3.S sA = V3.S.a();
                    if (sA != null) {
                        sA.c();
                    }
                    if (e1VarA != null) {
                        e1VarA.showTopBar(true, new int[0]);
                    }
                    if (c1VarA != null) {
                        c1VarA.setRecordingTimeState(2);
                        c1VarA.clearZoomAlertStatus();
                        return;
                    }
                    return;
                }
                if (iM == 219) {
                    if (e1VarA != null) {
                        e1VarA.showTopBar(true, new int[0]);
                    }
                    V3.s1 s1VarA = V3.s1.a();
                    if (s1VarA != null) {
                        s1VarA.c();
                        return;
                    }
                    return;
                }
                if (iM == 179) {
                    if (e1VarA != null) {
                        e1VarA.showTopBar(true, new int[0]);
                    }
                    Y3.g gVarA = Y3.g.a();
                    if (gVarA != null) {
                        gVarA.f();
                        gVarA.c();
                        return;
                    }
                    return;
                }
                if (iM != 180) {
                    if (iM != 187) {
                        if (iM != 188) {
                            if (iM == 190) {
                                Rc.f.impl().ifPresent(new C0668c(15));
                                a4.d.impl().ifPresent(new A.F(29));
                                if (interfaceC1064dA != null) {
                                    interfaceC1064dA.c();
                                }
                                if (c1VarA != null && e1VarA != null) {
                                    e1VarA.showTopBar(true, new int[0]);
                                    c1VarA.setRecordingTimeState(2);
                                    e1VarA.enableTopBarItem(true, 197, 245, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 198, 181, 217, 187);
                                    e1VarA.updateConfigItem(217);
                                }
                                Rc.f.impl().ifPresent(new C0742y(12));
                                return;
                            }
                            if (iM != 191) {
                                if (iM == 204) {
                                    if (interfaceC1064dA != null) {
                                        interfaceC1064dA.c();
                                    }
                                    if (c1VarA != null) {
                                        c1VarA.setRecordingTimeState(2);
                                    }
                                    if (e1VarA != null) {
                                        e1VarA.showTopBar(true, new int[0]);
                                        e1VarA.enableTopBarItem(true, 197, 217);
                                        return;
                                    }
                                    return;
                                }
                                if (iM != 205) {
                                    if (iM == 207) {
                                        if (interfaceC1064dA != null) {
                                            interfaceC1064dA.c();
                                        }
                                        if (e1VarA != null) {
                                            e1VarA.setConfigMenuResetWhenRestartmode();
                                        }
                                        if (c1VarA != null) {
                                            c1VarA.setRecordingTimeState(2);
                                            return;
                                        }
                                        return;
                                    }
                                    if (iM != 208) {
                                        switch (iM) {
                                            case 225:
                                                if (c1VarA != null && bA != null) {
                                                    bA.ed();
                                                }
                                                V3.W0.impl().ifPresent(new A.F(16));
                                                V3.x1.impl().ifPresent(new A.r(22));
                                                break;
                                            case 226:
                                                if (interfaceC1064dA != null) {
                                                    interfaceC1064dA.c();
                                                }
                                                if (e1VarA != null) {
                                                    z11 = true;
                                                    e1VarA.showTopBar(true, new int[0]);
                                                    e1VarA.hideExtraMenu();
                                                } else {
                                                    z11 = true;
                                                }
                                                if (c1VarA != null) {
                                                    c1VarA.setRecordingTimeState(2);
                                                    c1VarA.setShow(z11);
                                                }
                                                if (z02 != null) {
                                                    z02.E0(z11);
                                                }
                                                S3.d.impl().ifPresent(new A.F(18));
                                                return;
                                            case 227:
                                                if (interfaceC1064dA != null) {
                                                    interfaceC1064dA.c();
                                                }
                                                if (e1VarA != null) {
                                                    e1VarA.showTopBar(true, new int[0]);
                                                    e1VarA.hideExtraMenu();
                                                }
                                                if (c1VarA != null) {
                                                    c1VarA.setRecordingTimeState(2);
                                                }
                                                com.android.camera.data.data.v.y();
                                                com.android.camera.data.data.v.B();
                                                return;
                                        }
                                        if (interfaceC1064dA != null) {
                                            interfaceC1064dA.c();
                                        }
                                        if (e1VarA != null) {
                                            e1VarA.showTopBar(true, new int[0]);
                                            c3593b.S0();
                                            e1VarA.hideExtraMenu();
                                        }
                                        if (c1VarA != null) {
                                            c1VarA.setRecordingTimeState(2);
                                        }
                                        if (bA != null) {
                                            bA.S1();
                                            bA.p8();
                                            bA.X8();
                                            bA.K7();
                                            bA.Ad();
                                            bA.w8();
                                            bA.k8(false);
                                        }
                                        Camera camera = weakReference.get();
                                        if (xA == null || camera == null || !(C1116f.t(camera.Zb().f10117a) || (Z.a.f().K() && com.android.camera.data.data.h.j1()))) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                            xA.Ea(false);
                                        }
                                        if (c3593b.G0() && com.android.camera.data.data.o.S()) {
                                            a.c.f9013j.b(z10);
                                        }
                                        if (Z.a.g().f20609l) {
                                            V3.U.impl().ifPresent(new A.G(16));
                                        }
                                        y2.g.impl().ifPresent(new A.H(14));
                                        return;
                                    }
                                }
                            }
                        }
                        if (z14) {
                            if (e1VarA != null) {
                                e1VarA.showTopBar(true, new int[0]);
                                e1VarA.hideExtraMenu();
                            }
                            if (c1VarA != null) {
                                c1VarA.setRecordingTimeState(2);
                            }
                            if (interfaceC1064dA != null) {
                                interfaceC1064dA.c();
                            }
                            InterfaceC1058a.impl().ifPresent(new C0534a2(16));
                            InterfaceC1065d0.impl().ifPresent(new A.E(14));
                            return;
                        }
                        return;
                    }
                    if (e1VarA != null) {
                        e1VarA.showTopBar(true, new int[0]);
                        e1VarA.hideExtraMenu();
                    }
                    if (c1VarA != null) {
                        c1VarA.setRecordingTimeState(2);
                    }
                    InterfaceC1068f interfaceC1068f = (InterfaceC1068f) gVar.c(InterfaceC1068f.class);
                    if (interfaceC1064dA != null) {
                        interfaceC1064dA.c();
                    }
                    if (interfaceC1068f != null) {
                        interfaceC1068f.onRecordingStop();
                    }
                    InterfaceC1087o0.impl().ifPresent(new A.C(13));
                    return;
                }
            }
            InterfaceC1065d0.impl().ifPresent(new C0684g(16));
            if (interfaceC1064dA != null) {
                if (m() == 208) {
                    interfaceC1064dA.Rf();
                }
                interfaceC1064dA.c();
            }
            if (e1VarA != null) {
                if (e1VarA.isExtraMenuShowing()) {
                    e1VarA.hideExtraMenu();
                }
                z4 = false;
                e1VarA.showTopBar(true, new int[0]);
            } else {
                z4 = false;
            }
            if (c1VarA != null) {
                c1VarA.setRecordingTimeState(2);
            }
            V3.B bA2 = V3.B.a();
            if (bA2 != null) {
                bA2.qc();
                bA.k8(z4);
            }
            if (bA != null) {
                bA.S1();
                bA.Ah(true);
                return;
            }
            return;
        }
        if (interfaceC1064dA != null) {
            interfaceC1064dA.c();
        }
        if (e1VarA != null) {
            e1VarA.showTopBar(true, new int[0]);
        }
        if (c1VarA != null) {
            c1VarA.setRecordingTimeState(2);
        }
        if (m() == 180 && com.android.camera.data.data.v.K() && c1VarA != null) {
            c1VarA.handleProVideoRecordingSimple(false);
        }
        V3.B bA3 = V3.B.a();
        if (bA3 != null) {
            bA3.Ah(true);
            bA3.qc();
            bA.K7();
        }
        a4.d.impl().ifPresent(new A.E(13));
        Optional map = Optional.ofNullable(weakReference.get()).map(new C0737w0(2));
        if (map.isPresent()) {
            s((com.android.camera.module.J) map.get(), false);
        }
        if (((f0.n0) Z.a.i().v(f0.n0.class)).isSwitchOn(180)) {
            V3.c1.impl().ifPresent(new C0622s1(14));
        }
    }

    @Override // V3.O0
    public final void onPause() {
        V3.L0 l0A;
        Log.d("RecordingState", "onPause", new Object[0]);
        onShot(X.h.f9973c);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(3);
        }
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        V3.c1 c1VarA = V3.c1.a();
        V3.e1 e1VarA = V3.e1.a();
        B(0, c1VarA);
        int iM = m();
        if (iM == 179) {
            if (e1VarA != null) {
                e1VarA.showTopBar(true, new int[0]);
            }
            Y3.g.a().f();
            return;
        }
        if (iM == 183) {
            interfaceC1064dA.f();
            c1VarA.setRecordingTimeState(3);
            a4.b.impl().ifPresent(new C0587l0(13));
            if (e1VarA != null) {
                e1VarA.disableTopBarItem(true, 197, 245, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 198, 181, 217, 187);
                e1VarA.showTopBar(true, 217, 187);
                return;
            }
            return;
        }
        if (iM == 190) {
            Rc.f.impl().ifPresent(new A.G0(11));
            interfaceC1064dA.f();
            a4.b.impl().ifPresent(new C0587l0(13));
            if (e1VarA != null) {
                e1VarA.disableTopBarItem(true, 197, 245, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 198, 181, 187);
                e1VarA.showTopBar(true, new int[0]);
            }
            if (c1VarA != null) {
                c1VarA.setRecordingTimeState(3);
                if (TextUtils.isEmpty(com.android.camera.data.data.s.a()[1])) {
                    return;
                }
                c1VarA.alertTopMasterMusicHint(0, true);
                return;
            }
            return;
        }
        if (iM == 204) {
            interfaceC1064dA.f();
            if (c1VarA != null) {
                c1VarA.setRecordingTimeState(3);
            }
            if (e1VarA != null) {
                e1VarA.disableTopBarItem(true, 197, 217);
                return;
            }
            return;
        }
        if (iM == 212) {
            c1VarA.setRecordingTimeState(3);
            V3.O oA = V3.O.a();
            if (oA != null) {
                oA.f();
                return;
            }
            return;
        }
        if (iM == 217) {
            c1VarA.setRecordingTimeState(3);
            V3.S sA = V3.S.a();
            if (sA != null) {
                sA.f();
                return;
            }
            return;
        }
        if (iM == 219) {
            if (e1VarA != null) {
                e1VarA.showTopBar(true, new int[0]);
            }
            V3.s1.a().f();
        } else {
            interfaceC1064dA.f();
            if (c1VarA != null) {
                c1VarA.setRecordingTimeState(3);
            }
        }
    }

    @Override // V3.O0
    public final void onResume() {
        V3.L0 l0A;
        Log.d("RecordingState", "onResume", new Object[0]);
        onShot(X.h.d);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(2);
        }
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        V3.c1 c1VarA = V3.c1.a();
        B(8, c1VarA);
        int iM = m();
        if (iM == 179) {
            V3.e1.impl().ifPresent(new C0680f(11));
            Y3.g.a().h();
            return;
        }
        if (iM == 183) {
            interfaceC1064dA.h();
            c1VarA.setRecordingTimeState(4);
            V3.e1.impl().ifPresent(new C0622s1(13));
            InterfaceC1072h.impl().ifPresent(new V3.i1(7));
            return;
        }
        if (iM != 187) {
            if (iM == 204) {
                interfaceC1064dA.h();
                c1VarA.setRecordingTimeState(4);
                V3.e1.impl().ifPresent(new A.r(15));
                return;
            }
            if (iM == 217) {
                c1VarA.setRecordingTimeState(4);
                V3.S sA = V3.S.a();
                if (sA != null) {
                    sA.h();
                    return;
                }
                return;
            }
            if (iM == 219) {
                V3.e1.impl().ifPresent(new C0558f1(18));
                V3.s1.a().h();
                return;
            }
            if (iM == 190) {
                Rc.f.impl().ifPresent(new C0617r1(12));
                interfaceC1064dA.h();
                V3.e1.impl().ifPresent(new C0727t(14));
                c1VarA.setRecordingTimeState(4);
                c1VarA.alertTopMasterMusicHint(8, false);
                InterfaceC1072h.impl().ifPresent(new V3.i1(7));
                return;
            }
            if (iM != 191) {
                interfaceC1064dA.h();
                c1VarA.setRecordingTimeState(4);
                return;
            }
        }
        if (interfaceC1064dA != null) {
            interfaceC1064dA.Rf();
        }
    }

    public final void onShot(X.h hVar) {
        Camera camera = this.f832a.get();
        if (camera != null) {
            SparseArray<InterfaceC1480a> sparseArray = camera.Ej().f5056a;
            if (sparseArray.size() > 0) {
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i10);
                    if (interfaceC1480aValueAt.canProvide()) {
                        interfaceC1480aValueAt.onShot(hVar);
                    }
                }
            }
        }
    }

    @Override // V3.O0
    public final void onStart() {
        V3.L0 l0A;
        Log.d("RecordingState", "onStart", new Object[0]);
        onShot(X.h.b);
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(1);
        }
        V3.c1 c1VarA = V3.c1.a();
        B(8, c1VarA);
        V3.c1 c1VarA2 = V3.c1.a();
        if (c1VarA2 != null) {
            c1VarA2.alertSwitchTip("esp_display", 8, C3594c.d() ? R.string.fiy : R.string.g6z);
        }
        boolean z7 = Z.a.i().f21957x;
        switch (m()) {
            case 169:
            case 208:
                interfaceC1064dA.b();
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(7);
                }
                break;
            case 172:
                interfaceC1064dA.b();
                b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
                if (c1VarA != null) {
                    c1VarA.alertVideoUltraClear(8, y10.getComponentValue(172).equals(y10.getDefaultValue(172)) ? null : b0.Y.i(y10.getComponentValue(172)));
                    c1VarA.alertESPFeatureTip(false);
                }
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(7);
                }
                break;
            case 176:
                interfaceC1064dA.b();
                V3.w1 w1VarA = V3.w1.a();
                if (w1VarA != null) {
                    w1VarA.od(R.string.gxb);
                }
                break;
            case 179:
                Y3.g.a().b();
                break;
            case 183:
                interfaceC1064dA.b();
                c1VarA.alertMusicClose(false);
                break;
            case 185:
                V3.A a10 = V3.A.a();
                if (a10 != null) {
                    a10.b();
                }
                break;
            case 187:
            case 191:
                if (!z7) {
                    InterfaceC1066e.impl().ifPresent(new C0655z(interfaceC1064dA, 4));
                    if (interfaceC1087o0A != null) {
                        interfaceC1087o0A.Ze(7);
                        interfaceC1087o0A.X2(true);
                    }
                    break;
                }
                break;
            case 190:
                Rc.f.impl().ifPresent(new C0563g1(18));
                interfaceC1064dA.b();
                c1VarA.alertTopMasterMusicHint(8, false);
                break;
            case 212:
                V3.O.a().b();
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(7);
                }
                break;
            case 217:
                V3.S.a().b();
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(7);
                }
                break;
            case 219:
                V3.s1 s1VarA = V3.s1.a();
                if (s1VarA != null) {
                    s1VarA.b();
                }
                break;
            default:
                if (!z7) {
                    interfaceC1064dA.b();
                    break;
                }
                break;
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.O0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.O0.class, this);
    }

    @Override // V3.O0
    public final void vg() {
        onShot(X.h.f9979k);
    }

    @Override // V3.O0
    public final void we() {
        V3.Z0 z02 = (V3.Z0) g.a.f8386a.c(V3.Z0.class);
        if (z02 != null) {
            z02.E0(true);
        }
    }

    @Override // V3.O0
    public final void xg() {
        V3.L0 l0A;
        Log.d("RecordingState", "onPostSavingFinish", new Object[0]);
        onShot(X.h.f9975g);
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(6);
        }
        int iM = m();
        if (iM == 166) {
            V3.H0 h02 = (V3.H0) g.a.f8386a.c(V3.H0.class);
            if (h02 != null) {
                Log.d("RecordingState", "onPostExecute setDisplayPreviewBitmap null", new Object[0]);
                h02.Ec(null);
                h02.G7(false);
                return;
            }
            return;
        }
        if (iM != 172) {
            if (iM != 176) {
                if (interfaceC1064dA != null) {
                    interfaceC1064dA.c();
                    return;
                }
                return;
            } else {
                V3.w1 w1VarA = V3.w1.a();
                if (w1VarA != null) {
                    w1VarA.Bh(null, null, null);
                    return;
                }
                return;
            }
        }
        if (interfaceC1064dA != null) {
            interfaceC1064dA.c();
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.p8();
        }
        V3.S0 s02 = (V3.S0) g.a.f8386a.c(V3.S0.class);
        if (s02 == null || !com.android.camera.data.data.j.M(m())) {
            return;
        }
        s02.s8();
    }

    @Override // V3.O0
    public final void y1() {
        V3.L0 l0A;
        Log.d("RecordingState", "onPostPreview", new Object[0]);
        onShot(X.h.f9977i);
        InterfaceC1072h.a().Ua();
        V3.c1 c1VarA = V3.c1.a();
        V3.e1.impl().ifPresent(new B(c1VarA, 2));
        c1VarA.setRecordingTimeState(2);
        InterfaceC1160a.impl().ifPresent(new A.C(12));
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
            l0A.Qd(4);
        }
        InterfaceC1064d.a().kd();
        Rc.f.impl().ifPresent(new C0668c(15));
    }
}
