package A3;

import A.C0534a2;
import A.C0535a3;
import A.C0558f1;
import A.C0587l0;
import A.C0591m;
import A.C0622s1;
import A.N2;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1098u0;
import android.app.Application;
import b0.C1295e0;
import b0.C1297f0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1302i;
import b0.C1311m0;
import b0.C1329w;
import b0.C1336z0;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.base.StartControl;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.C2292E;
import f0.C2308j;
import g0.C2618a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: A3.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0699j2 implements InterfaceC1098u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<ActivityBase> f705a;
    public com.android.camera.module.J b;

    public static void m(int i10, String str, String str2) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new H4.f(str, str2, i10));
        iVar.d();
    }

    @Override // V3.InterfaceC1098u0
    public final void C4(int i10) {
        this.b.updateSATZooming(i10);
    }

    @Override // V3.InterfaceC1098u0
    public final void D(float f10) {
        if (this.b.getModuleState().w()) {
            Log.d("ManuallyValueChangeImpl", A.S.e(f10, "onZoomValueChanged: targetRatio="), new Object[0]);
            a4.c.impl().ifPresent(new C0687g2(f10, 0));
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void I1(final float f10, final int i10) {
        if (this.b.getModuleState().w()) {
            LogU.i("ManuallyValueChangeImpl", "onDualZoomValueChanged: newValueRatio=" + f10);
            a4.c.impl().ifPresent(new Consumer() { // from class: A3.e2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((a4.c) obj).c0(f10, i10);
                }
            });
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void I7() {
        com.android.camera.module.J j10 = this.b;
        if (j10.getModuleState().w() && j10.getModuleIndex() == 167) {
            j10.getUserEventMgr().updatePreferenceInWorkThread(26, 27, 28);
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void Jd(b0.E0 e02, String str, String str2, int i10) {
        StringBuilder sbG = A.P.g("onFocusValueChanged: oldValue=", str, ", newValue=", str2, ", getManualFocusName=");
        sbG.append(com.android.camera.data.data.h.x(Global.getApplication(), Integer.parseInt(str2)));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        if (1 == i10 || 3 == i10 || 8 == i10) {
            m(i10, "focus_position", str2);
        }
        K2(e02, str, str2);
    }

    @Override // V3.InterfaceC1098u0
    public final void Jh(boolean z4) {
        if (this.b.getModuleState().w()) {
            V1.A.i("setIsApertureSpeedUp: isApertureSpeedUp=", "ManuallyValueChangeImpl", z4);
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void K2(final b0.E0 e02, String str, final String str2) {
        int iQ = C0535a3.q(Integer.valueOf(str).intValue());
        int iQ2 = C0535a3.q(Integer.valueOf(str2).intValue());
        LogU.i("ManuallyValueChangeImpl", "updateFocusState: oldValue=" + iQ + ", newValue=" + iQ2);
        com.android.camera.module.J j10 = this.b;
        if (iQ != iQ2) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Z4()) {
                if (com.android.camera.data.data.o.W(j10.getModuleIndex())) {
                    V3.B.impl().ifPresent(new C0558f1(17));
                }
                InterfaceC1087o0.impl().ifPresent(new Consumer() { // from class: A3.f2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                        if (str2.equals(e02.getDefaultValue(this.f687a.b.getModuleIndex()))) {
                            interfaceC1087o0.T0(1);
                        } else {
                            interfaceC1087o0.T0(0);
                        }
                    }
                });
            }
        }
        if (j10.getUserEventMgr().isIgnoreTouchEvent()) {
            j10.getUserEventMgr().enableCameraControls(true);
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(14);
    }

    @Override // V3.InterfaceC1098u0
    public final void Oa(b0.A0 a02, String str, String str2, int i10) {
        V3.e1 e1VarA;
        StringBuilder sbG = A.P.g("onETValueChanged: oldValue=", str, ", newValue=", str2, ", name=");
        Application application = Global.getApplication();
        com.android.camera.module.J j10 = this.b;
        sbG.append(application.getString(a02.getValueDisplayString(j10.getModuleIndex())));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        if (1 == i10 || 3 == i10 || 8 == i10) {
            m(i10, "exposureTime", str2);
        }
        if (j10.getModuleIndex() == 167) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (((c3593b.e.D1() && (SessionDescription.SUPPORTED_SDP_VERSION.equals(str) || SessionDescription.SUPPORTED_SDP_VERSION.equals(str2))) || (!c3593b.e.D1() && ((Long.parseLong(str) <= 166700000 && Long.parseLong(str2) > 166700000) || (Long.parseLong(str) > 166700000 && Long.parseLong(str2) <= 166700000)))) && (e1VarA = V3.e1.a()) != null) {
                e1VarA.updateConfigItem(193);
            }
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(16, 20, 30, 34, 10, 22);
        V3.B.impl().ifPresent(new C0736w(this, 1));
    }

    @Override // V3.InterfaceC1098u0
    public final void Pe(int i10, String str, String str2) {
        LogU.i("ManuallyValueChangeImpl", " onApertureValueChanged:  newValue=" + str2 + ", oldValue=" + str);
        if (this.b.getModuleState().w()) {
            final float f10 = Float.parseFloat(str2);
            ((C2308j) Z.a.i().v(C2308j.class)).getClass();
            String strR = C2308j.r(f10);
            if (1 == i10 || 3 == i10 || 8 == i10) {
                m(i10, "variable_aperture", strR);
            }
            W3.a.impl().ifPresent(new Consumer() { // from class: A3.i2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((W3.a) obj).b9(f10);
                }
            });
            V3.W0.impl().ifPresent(new A.r(14));
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void Sa(boolean z4) {
        if (this.b.getModuleState().w()) {
            LogU.i("ManuallyValueChangeImpl", "setIsZoomSpeedDown: isZoomSpeedDown=" + z4);
            ((f0.q0) Z.a.i().v(f0.q0.class)).f21921m = z4;
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void T5(C1299g0 c1299g0, String str, String str2) {
        StringBuilder sbG = A.P.g("onVideoFpsChanged: oldValue=", str, ", newValue=", str2, ", name=");
        sbG.append(c1299g0.getValueDisplayStringNotFromResource(this.b.getModuleIndex()));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        V3.B.impl().ifPresent(new C0716p(str2, 2));
    }

    @Override // V3.InterfaceC1098u0
    public final void Tb(C1311m0 c1311m0, String str, String str2, int i10) {
        StringBuilder sbG = A.P.g("onApertureValueChanged: oldValue=", str, ", newValue=", str2, ", name=");
        sbG.append(c1311m0.b(this.b.getModuleIndex()));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        Pe(i10, str, str2);
    }

    @Override // V3.InterfaceC1098u0
    public final void Z7(boolean z4) {
        if (this.b.getModuleState().w()) {
            LogU.i("ManuallyValueChangeImpl", "setIsZoomSpeedUp: isZoomSpeedUp=" + z4);
            ((f0.q0) Z.a.i().v(f0.q0.class)).f21920l = z4;
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void b6() {
        com.android.camera.module.J j10 = this.b;
        if (j10.getModuleState().w()) {
            ((C2618a) Z.a.j().v(C2618a.class)).a(j10.getModuleIndex());
            j10.getUserEventMgr().updatePreferenceInWorkThread(125, 122, 123, 124, 126);
            InterfaceC1094s0.impl().ifPresent(new A.H(13));
            V3.B.impl().ifPresent(new C0668c(14));
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void c6(C1301h0 c1301h0, String str, String str2) {
        StringBuilder sbG = A.P.g("onVideoQualityChanged: oldValue=", str, ", newValue=", str2, ", name=");
        sbG.append(c1301h0.getValueDisplayStringNotFromResource(this.b.getModuleIndex()));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        V3.B.impl().ifPresent(new C0673d0(str2, 1));
    }

    @Override // V3.InterfaceC1098u0
    public final void d9(List<com.android.camera.data.data.c> list) {
        com.android.camera.module.J j10;
        if (list == null || list.isEmpty()) {
            return;
        }
        V3.B bA = V3.B.a();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int size = list.size();
            j10 = this.b;
            if (i10 >= size) {
                break;
            }
            com.android.camera.data.data.c cVar = list.get(i10);
            if (cVar instanceof b0.U0) {
                arrayList.add(6);
            } else if (cVar instanceof b0.F0) {
                bA.Q0("mm");
                arrayList.add(15);
                arrayList.add(10);
                bA.g2(j10.getModuleIndex());
            } else if (cVar instanceof b0.A0) {
                bA.Q0("mm");
                arrayList.add(16);
                arrayList.add(30);
                arrayList.add(34);
                arrayList.add(20);
                arrayList.add(10);
                arrayList.add(22);
                bA.g2(j10.getModuleIndex());
            } else if (cVar instanceof b0.E0) {
                arrayList.add(14);
                if (com.android.camera.data.data.o.W(j10.getModuleIndex())) {
                    V3.B.impl().ifPresent(new C0727t(13));
                }
                InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.T0(j10.getFocusMode());
                }
            } else if (cVar instanceof b0.B0) {
                V3.I iA = V3.I.a();
                if (iA != null) {
                    iA.resetEvValue(true);
                }
            } else if (cVar instanceof C2308j) {
                W3.a.impl().ifPresent(new C0742y(11));
            }
            i10++;
        }
        ((C2618a) Z.a.j().v(C2618a.class)).a(j10.getModuleIndex());
        InterfaceC1094s0.impl().ifPresent(new C0622s1(12));
        int[] iArr = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread((int[]) iArr.clone());
    }

    @Override // V3.InterfaceC1098u0
    @JacocoForceIgnore
    public final void da(boolean z4) {
        com.android.camera.module.J j10 = this.b;
        if (j10.getModuleState().w()) {
            int i10 = com.android.camera.module.L.f15593a;
            if (i10 == -1) {
                Log.e("ComponentUtil", "FIXME: sCurrentModuleIndex is -1!", new Throwable());
            }
            if (!com.android.camera.data.data.m.n(i10) && j10.getCameraManager().r().f6950a == F3.f.T().F()) {
                j10.getModuleState().d(z4);
            }
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void e7(int i10, String str, boolean z4) {
        LogU.i("ManuallyValueChangeImpl", "onWBValueChanged: newValue=" + str + ", isCustomValue=" + z4);
        if (1 == i10 || 3 == i10 || 8 == i10) {
            m(i10, "awb", str);
        }
        this.b.getUserEventMgr().updatePreferenceInWorkThread(6);
    }

    @Override // V3.InterfaceC1098u0
    public final void fd(String str) {
        LogU.i("ManuallyValueChangeImpl", "onBokehFNumberValueChanged: newFNumber=" + str);
        if (com.android.camera.data.data.v.E()) {
            ((C2292E) Z.a.i().v(C2292E.class)).m(171, null);
            G4.a.f("intelligent_bokeh", "off", "click", "none");
        }
        com.android.camera.data.data.v.y0(str);
        com.android.camera.module.J j10 = this.b;
        int moduleIndex = j10.getModuleIndex();
        if ((moduleIndex == 180 && com.android.camera.data.data.v.A()) || moduleIndex == 227) {
            V3.B.impl().ifPresent(new C0707m(str, 3));
        } else {
            j10.getUserEventMgr().updatePreferenceInWorkThread(48, 149);
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void fe(b0.D0 d02, String str, String str2) {
        StringBuilder sbG = A.P.g("onExposureModeValueChanged: oldValue=", str, ", newValue=", str2, ", name=");
        com.android.camera.module.J j10 = this.b;
        sbG.append(d02.getValueDisplayStringNotFromResource(j10.getModuleIndex()));
        LogU.i("ManuallyValueChangeImpl", sbG.toString());
        if (j10.getModuleState().w()) {
            final byte b = Byte.parseByte(str2);
            m(1, "variable_aperture", d02.h(b));
            g.a.f8386a.d(W3.b.class).ifPresent(new Consumer() { // from class: A3.h2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((W3.b) obj).la(b);
                }
            });
            InterfaceC1096t0.impl().ifPresent(new C0591m(this, 1));
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void ge(int i10, String str) {
        if (1 == i10) {
            m(i10, "exposureValue", str);
        }
        V3.I iA = V3.I.a();
        int i11 = (int) (Float.parseFloat(str) / C0998h.q(F3.f.T().P()));
        LogU.i("ManuallyValueChangeImpl", "onEVValueChanged: newValue=" + str + ", evValue=" + i11);
        if (iA != null) {
            iA.onEvChanged(i11, 3);
        }
    }

    @Override // V3.InterfaceC1098u0
    public final int getModuleIndex() {
        return this.b.getModuleIndex();
    }

    @Override // V3.InterfaceC1098u0
    public final void k5(int i10, String str, String str2) {
        V3.e1 e1VarA;
        LogU.i("ManuallyValueChangeImpl", "onISOValueChanged: oldValue=" + str + ", newValue=" + str2);
        if (1 == i10 || 3 == i10 || 8 == i10) {
            m(i10, "iso", str2);
        }
        com.android.camera.module.J j10 = this.b;
        if (j10.getModuleIndex() == 167) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.D1() && ((SessionDescription.SUPPORTED_SDP_VERSION.equals(str) || SessionDescription.SUPPORTED_SDP_VERSION.equals(str2)) && (e1VarA = V3.e1.a()) != null)) {
                e1VarA.updateConfigItem(193);
            }
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(15, 10);
        V3.B.impl().ifPresent(new C0693i0(this, 2));
    }

    @Override // V3.InterfaceC1098u0
    public final void q1(boolean z4) {
        if (this.b.getModuleState().w()) {
            V1.A.i("setIsApertureSpeedDown: setIsApertureSpeedDown=", "ManuallyValueChangeImpl", z4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a0  */
    @Override // V3.InterfaceC1098u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q6(C1336z0 c1336z0, int i10, boolean z4) {
        boolean z7;
        boolean z10;
        if (z4) {
            com.android.camera.data.data.v.a(i10);
        }
        String componentValue = c1336z0.getComponentValue(i10);
        LogU.i("ManuallyValueChangeImpl", "onDualLensSwitch: currValue=" + componentValue);
        String strM = (i10 == 167 || i10 == 180 || i10 == 164) ? componentValue : c1336z0.m(componentValue);
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        if (c1311m0.f21860f0) {
            c1311m0.f11301s0 = !c1311m0.D();
            InterfaceC1094s0.impl().ifPresent(new A.P0(15));
            if (!"wide".equals(componentValue)) {
                W3.a.impl().ifPresent(new A.G(7));
            }
        }
        b0.D0 d02 = (b0.D0) Z.a.a().v(b0.D0.class);
        if (d02.f11193i) {
            d02.f11188a = !d02.l();
            InterfaceC1094s0.impl().ifPresent(new A.A(16));
            if (!"wide".equals(componentValue)) {
                g.a.f8386a.d(W3.b.class).ifPresent(new A.C(11));
            }
        }
        if (!"wide".equalsIgnoreCase(strM)) {
            ((C1302i) Z.a.a().v(C1302i.class)).toSwitch(i10, false);
            if (com.android.camera.data.data.v.A()) {
                com.android.camera.data.data.v.n0(Integer.parseInt("-1"));
            }
        }
        C0996g c0996gO = F3.f.T().O("tele".equals(strM) ? F3.f.T().j() : "ultra".equals(strM) ? F3.f.T().A() : "macro".equals(strM) ? F3.f.T().h() : "Standalone".equals(strM) ? F3.f.T().s() : F3.f.T().x());
        if (!C0998h.i3(c0996gO)) {
            com.android.camera.data.data.o.z0(i10, false);
        }
        c1336z0.setComponentValue(i10, strM);
        ((C1295e0) Z.a.a().v(C1295e0.class)).setComponentValue(i10, "ultra".equalsIgnoreCase(strM) ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        if (C3593b.C0436b.f29857a.e.d4()) {
            boolean zIsSwitchOn = ((b0.V) Z.a.a().v(b0.V.class)).isSwitchOn(i10);
            if ("wide".equalsIgnoreCase(strM)) {
                if (P5.O.h()) {
                    if (zIsSwitchOn && com.android.camera.data.data.j.X() && !((Boolean) P5.O.f6816k.d()).booleanValue()) {
                        z7 = false;
                        z10 = true;
                    }
                }
                z10 = false;
                z7 = true;
            } else if ("Standalone".equalsIgnoreCase(strM)) {
                if (P5.O.f()) {
                    if (!zIsSwitchOn || !com.android.camera.data.data.j.X() || ((Boolean) P5.O.f6818m.d()).booleanValue()) {
                    }
                }
                z10 = false;
                z7 = true;
            } else if ("ultra".equalsIgnoreCase(strM)) {
                if (P5.O.g()) {
                    if (!zIsSwitchOn || !com.android.camera.data.data.j.X() || ((Boolean) P5.O.f6815j.d()).booleanValue()) {
                    }
                }
                z10 = false;
                z7 = true;
            } else {
                if ("tele".equalsIgnoreCase(strM)) {
                    if (P5.O.e()) {
                        if (!zIsSwitchOn || !com.android.camera.data.data.j.X() || ((Boolean) P5.O.f6817l.d()).booleanValue()) {
                        }
                    }
                    z10 = false;
                    z7 = true;
                } else {
                    Log.d("ManuallyValueChangeImpl", N2.g("FIXME: Lens type = ", strM), new Object[0]);
                }
                z7 = false;
                z10 = false;
            }
        } else if ("wide".equalsIgnoreCase(strM) || ("tele".equalsIgnoreCase(strM) && P5.O.e())) {
            z7 = false;
            z10 = false;
        } else {
            z10 = false;
            z7 = true;
        }
        if (z7) {
            com.android.camera.data.data.j.B0();
            C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
            if (!c1329w.isEmpty() && c1329w.j(i10)) {
                c1329w.k(i10, false);
            }
        }
        if (z10) {
            ((b0.V) Z.a.a().v(b0.V.class)).m(i10, true);
        }
        f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
        if ("macro".equalsIgnoreCase(strM)) {
            t10.setComponentValue(i10, com.android.camera.data.data.c.VALUE_ON);
        } else {
            t10.h(i10);
        }
        G4.a.d(this.b.getModuleIndex() == 167 ? "M_manual_" : "M_proVideo_", "lens", strM);
        if (com.android.camera.data.data.j.f0(i10) && !C0998h.t0(c0996gO)) {
            com.android.camera.data.data.j.y0(i10);
        }
        if (i10 == 180 || i10 == 164) {
            V3.e1.impl().ifPresent(new C0684g(14));
        } else {
            C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
            c1297f0.setComponentValue(i10, c1297f0.getDefaultValue(i10));
        }
        InterfaceC1094s0.impl().ifPresent(new C0534a2(13));
        ActivityBase activityBase = this.f705a.get();
        if (activityBase != null) {
            ((Camera) activityBase).ac(StartControl.create(i10).setResetType(8).setViewConfigType(2).setNeedBlurAnimation(true));
        }
    }

    @Override // V3.InterfaceC1098u0
    public final void r0() {
        com.android.camera.module.J j10 = this.b;
        if (j10.getModuleState().w()) {
            ((C2618a) Z.a.j().v(C2618a.class)).a(j10.getModuleIndex());
            j10.getUserEventMgr().updatePreferenceInWorkThread(105, 106, 107, 108, 121);
            InterfaceC1094s0.impl().ifPresent(new C0587l0(12));
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1098u0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1098u0.class, this);
    }
}
