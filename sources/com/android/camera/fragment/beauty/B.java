package com.android.camera.fragment.beauty;

import A.C0636v0;
import A.S;
import Eg.V;
import a6.C1164c;
import android.text.TextUtils;
import b0.C1284B;
import b0.W0;
import com.android.camera.fragment.beauty.w;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.X;
import f0.d0;
import g0.C2619b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import v4.C3483a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends x {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f13531p = {"7", "8", "9"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f13533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f13534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0.P f13535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0.I f13536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f0.L f13537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f0.M f13538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f13539m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C f13540n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f13541o;

    public B(String str, Pe.a aVar, d0 d0Var, boolean z4) {
        super(str, aVar, d0Var);
        this.f13532f = "sub_makeup";
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        this.f13541o = iB;
        this.f13533g = new HashMap();
        com.android.camera.data.data.j.e();
        this.f13535i = (b0.P) Z.a.a().v(b0.P.class);
        this.f13536j = (b0.I) Z.a.a().v(b0.I.class);
        List<Integer> list = C1284B.e;
        f0.L l8 = (f0.L) Z.a.a().v(C1284B.class);
        this.f13537k = l8;
        this.f13538l = (f0.M) Z.a.i().v(f0.M.class);
        this.f13539m = ((X) Z.a.i().v(X.class)).f12815a;
        l8.k(f0.L.i(21), 21, iB);
        if (iB != 171) {
            this.f13540n = new A();
        } else {
            this.f13540n = new C();
        }
        this.f13540n.f13632a = Z.a.f().f21573r;
        if (z4) {
            q();
        }
    }

    public static void s(String str, String str2) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_port");
        S.l(iVar, "attr_value", str2, "attr_trigger_mode", "click");
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final int b() {
        D d = (D) this.f13533g.get(this.f13751a);
        w.a aVarN = n(d, d.getValueFromParametersMatchStart(this.f13536j.getKey(this.f13541o)));
        String str = this.f13532f;
        str.getClass();
        if (str.equals("sub_filter")) {
            return aVarN.b;
        }
        if (str.equals("sub_makeup")) {
            return aVarN.f13750a;
        }
        return 0;
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void c() {
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void d(S5.a aVar, boolean z4, boolean z7) {
        this.f13532f = aVar.d;
        b0.P p10 = this.f13535i;
        int i10 = this.f13541o;
        String componentValue = z4 ? aVar.f8389c : p10.getComponentValue(i10);
        D d = (D) this.f13533g.get(componentValue);
        ArrayList arrayListO = o(d);
        if (!arrayListO.contains(aVar.d)) {
            this.f13532f = (String) arrayListO.get(0);
        }
        if (z7) {
            String str = this.f13532f;
            str.getClass();
            if (str.equals("sub_filter")) {
                C3483a.c(i10, "attr_portrait_star_item_filter", null);
            } else if (str.equals("sub_makeup")) {
                C3483a.c(i10, "attr_portrait_star_item_makeup", null);
            }
        }
        if (componentValue.equals(this.f13751a)) {
            return;
        }
        this.f13751a = componentValue;
        if (TextUtils.equals(d.getValueFromParametersMatchStart(p10.getKey(i10)), SessionDescription.SUPPORTED_SDP_VERSION)) {
            d = this.f13534h;
        }
        if (z4) {
            C3483a.c(i10, "attr_portrait_star_item", componentValue);
        }
        r(d);
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void f() {
        D d = (D) this.f13533g.get(this.f13751a);
        b0.I i10 = this.f13536j;
        int i11 = this.f13541o;
        w.a aVarN = n(d, d.getValueFromParametersMatchStart(i10.getKey(i11)));
        String str = this.f13532f;
        str.getClass();
        if (str.equals("sub_filter")) {
            s("attr_portrait_star_item_filter_adjust", V.l(aVarN.b));
            d.saveValuesToFileWithNewValue(i11, this.f13538l.getKey(i11), String.valueOf(aVarN.b));
        } else if (str.equals("sub_makeup")) {
            s("attr_portrait_star_item_makeup_adjust", V.l(aVarN.f13750a));
            d.saveValuesToFileWithNewValue(i11, "sub_makeup", String.valueOf(aVarN.f13750a));
        }
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void i(int i10) {
        D d = (D) this.f13533g.get(this.f13751a);
        b0.I i11 = this.f13536j;
        int i12 = this.f13541o;
        String valueFromParametersMatchStart = d.getValueFromParametersMatchStart(i11.getKey(i12));
        w.a aVarN = n(d, valueFromParametersMatchStart);
        String str = X.b.f9960r[Integer.valueOf(valueFromParametersMatchStart).intValue()];
        String str2 = this.f13532f;
        str2.getClass();
        int i13 = !str2.equals("sub_filter") ? !str2.equals("sub_makeup") ? 0 : aVarN.f13750a : aVarN.b;
        String str3 = this.f13532f;
        str3.getClass();
        f0.M m4 = this.f13538l;
        if (str3.equals("sub_filter")) {
            aVarN.b = i10;
            d.saveValuesToData(i12, m4.getKey(i12), String.valueOf(i10));
        } else if (str3.equals("sub_makeup")) {
            aVarN.f13750a = i10;
            d.saveValuesToData(i12, "sub_makeup", String.valueOf(i10));
        }
        if (i13 != i10) {
            com.android.camera.data.data.j.m0(i12, str);
            if (TextUtils.equals(this.f13532f, "sub_makeup")) {
                com.android.camera.data.data.h.l1(i12, i10, this.f13532f, str);
                F.b(false);
                return;
            }
            m4.setComponentValue(i12, String.valueOf(i10));
            C2619b c2619bJ = Z.a.j();
            c2619bJ.f();
            c2619bJ.q(m4.getKey(i12) + "_" + Z.a.i().f21939I, String.valueOf(i10));
            c2619bJ.b();
            F.c(false);
        }
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final int j() {
        D d = (D) this.f13533g.get(this.f13751a);
        String str = this.f13532f;
        b0.P p10 = this.f13535i;
        int i10 = this.f13541o;
        String valueFromParametersMatchStart = d.getValueFromParametersMatchStart(p10.getKey(i10));
        if (str == "sub_makeup") {
            return C.a(valueFromParametersMatchStart);
        }
        if (str != "sub_filter") {
            return com.android.camera.data.data.h.q(X.b.f9960r[Integer.valueOf(d.getValueFromParametersMatchStart(this.f13536j.getKey(i10))).intValue()], this.d);
        }
        valueFromParametersMatchStart.getClass();
        switch (valueFromParametersMatchStart) {
            case "12":
            case "13":
            case "15":
            case "16":
                return 60;
            default:
                return 80;
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final List<String> k() {
        return o((D) this.f13533g.get(this.f13751a));
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void l() {
        p();
    }

    public final w.a n(D d, String str) {
        int iIntValue;
        if (TextUtils.isEmpty(X.b.f9960r[TextUtils.isEmpty(str) ? 0 : Integer.valueOf(str).intValue()])) {
            iIntValue = 0;
        } else {
            String valueFromParametersMatchStart = d.getValueFromParametersMatchStart("sub_makeup");
            int iIntValue2 = valueFromParametersMatchStart != null ? Integer.valueOf(valueFromParametersMatchStart).intValue() : 0;
            String valueFromParametersMatchStart2 = d.getValueFromParametersMatchStart(this.f13538l.getKey(this.f13541o));
            iIntValue = valueFromParametersMatchStart2 != null ? Integer.valueOf(valueFromParametersMatchStart2).intValue() : 0;
            i = iIntValue2;
        }
        w.a aVar = new w.a();
        aVar.f13750a = i;
        aVar.b = iIntValue;
        return aVar;
    }

    public final ArrayList o(D d) {
        w.a aVarN = n(d, d.getValueFromParametersMatchStart(this.f13536j.getKey(this.f13541o)));
        ArrayList arrayList = new ArrayList(2);
        if (aVarN.f13750a >= 0) {
            arrayList.add("sub_makeup");
        }
        if (aVarN.b >= 0) {
            arrayList.add("sub_filter");
        }
        return arrayList;
    }

    public final void p() {
        b0.P p10 = this.f13535i;
        int i10 = this.f13541o;
        boolean zEquals = TextUtils.equals(p10.getComponentValue(i10), SessionDescription.SUPPORTED_SDP_VERSION);
        C c6 = this.f13540n;
        String folderName = c6.getFolderName();
        String workspaceDir = c6.getWorkspaceDir();
        int i11 = this.f13541o;
        D d = (D) BaseWorkspaceItem.createOrLoadDefault(folderName, D.class, workspaceDir, "Default", !zEquals, i11, false, c6.getDefaultSpecifiedParameters(i11), true);
        this.f13534h = d;
        ArrayList arrayList = this.f13539m;
        if (!zEquals) {
            D d10 = (D) this.f13533g.get(this.f13751a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = ((com.android.camera.data.data.w) it.next()).f12825c;
                int iU = com.android.camera.data.data.h.u(str);
                String valueFromParametersMatchStart = d10.getValueFromParametersMatchStart(str);
                if (iU != (valueFromParametersMatchStart == null ? 0 : Integer.valueOf(valueFromParametersMatchStart).intValue())) {
                    this.f13534h.saveValuesToFileWithNewValue(i10, str, String.valueOf(iU));
                }
            }
            return;
        }
        d.saveValuesToFileWithNewValue(i10, p10.getKey(i10), SessionDescription.SUPPORTED_SDP_VERSION);
        b0.I i12 = (b0.I) Z.a.a().v(b0.I.class);
        String strO = com.android.camera.data.data.j.o(i10);
        int i13 = Z.a.a().i(C0636v0.h(i10, strO, "sub_makeup"), com.android.camera.data.data.h.q(strO, this.d));
        this.f13534h.saveValuesToFileWithNewValue(i10, i12.getKey(i10), String.valueOf(C0636v0.c(strO, X.b.f9960r)));
        this.f13534h.saveValuesToFileWithNewValue(i10, "sub_makeup", String.valueOf(i13));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = ((com.android.camera.data.data.w) it2.next()).f12825c;
            this.f13534h.saveValuesToFileWithNewValue(i10, str2, String.valueOf(com.android.camera.data.data.h.u(str2)));
        }
        D d11 = this.f13534h;
        f0.L l8 = this.f13537k;
        d11.saveValuesToFileWithNewValue(i10, l8.getKey(i10), l8.getComponentValue(i10));
        D d12 = this.f13534h;
        f0.M m4 = this.f13538l;
        d12.saveValuesToFileWithNewValue(i10, m4.getKey(i10), m4.getComponentValue(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:0: B:19:0x0080->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        boolean z4;
        int i10 = this.f13541o;
        boolean z7 = true;
        if (!TextUtils.isEmpty("pref_camera_portrait_star_official_loaded_key_" + i10)) {
            e0.q qVarF = Z.a.f();
            StringBuilder sb2 = new StringBuilder("pref_camera_portrait_star_official_loaded_key_");
            sb2.append(i10);
            z4 = qVarF.i(sb2.toString(), -1) == -1;
        }
        C c6 = this.f13540n;
        if (!z4) {
            if (new File(c6.getWorkspaceDir()).exists()) {
            }
            c6.restoreWorkspace(i10);
            if (z7) {
                c6.loadAllOfficialItem(Global.getApplication(), i10);
            }
            this.f13751a = this.f13535i.getComponentValue(i10);
            for (W w5 : c6.getList()) {
                this.f13533g.put(w5.mDisplayName, w5);
            }
            p();
        }
        e0.q qVarF2 = Z.a.f();
        qVarF2.f();
        c6.getClass();
        qVarF2.o(5, "pref_camera_portrait_star_official_loaded_key_" + i10);
        qVarF2.b();
        z7 = z4;
        c6.restoreWorkspace(i10);
        if (z7) {
        }
        this.f13751a = this.f13535i.getComponentValue(i10);
        while (r0.hasNext()) {
        }
        p();
    }

    public final void r(D d) {
        String str;
        C c6 = this.f13540n;
        D activeItem = c6.getActiveItem();
        if (activeItem != null) {
            c6.indexOfItem(activeItem);
            activeItem.setActiveAndSaveStatus(false);
        }
        d.setActiveAndSaveStatus(true);
        C2619b c2619bJ = Z.a.j();
        c2619bJ.f();
        b0.P p10 = this.f13535i;
        int i10 = this.f13541o;
        String componentValue = p10.getComponentValue(i10);
        if (d.mIsOfficial) {
            Global.getApplication();
            str = d.mDisplayName;
        } else {
            str = d.mItemId.equals("Default") ? "Default" : "custom";
        }
        c2619bJ.q("pref_camera_portrait_star_workspace_used_key_" + i10, str);
        if (!str.equals("Default") && com.android.camera.data.data.j.A()) {
            com.android.camera.data.data.j.l0(false);
            com.android.camera.data.data.j.k0(-1);
            F.d();
        }
        p10.setComponentValue(i10, d.getValueFromParametersMatchStart(p10.getKey(i10)));
        String valueFromParametersMatchStart = d.getValueFromParametersMatchStart(this.f13536j.getKey(i10));
        w.a aVarN = n(d, valueFromParametersMatchStart);
        String str2 = X.b.f9960r[Integer.valueOf(valueFromParametersMatchStart).intValue()];
        int i11 = aVarN.f13750a;
        if (i11 < 0) {
            i11 = 0;
        }
        com.android.camera.data.data.j.m0(i10, str2);
        com.android.camera.data.data.h.l1(i10, i11, "sub_makeup", str2);
        if (componentValue.equals(str)) {
            Log.d("PortraitStarBusiness", "same item bypass beauty", new Object[0]);
        } else {
            ArrayList arrayList = this.f13539m;
            W0 w0A = Z.a.a();
            w0A.f();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = ((com.android.camera.data.data.w) it.next()).f12825c;
                String valueFromParametersMatchStart2 = d.getValueFromParametersMatchStart(str3);
                if (valueFromParametersMatchStart2 == null) {
                    valueFromParametersMatchStart2 = SessionDescription.SUPPORTED_SDP_VERSION;
                }
                w0A.o(Integer.valueOf(valueFromParametersMatchStart2).intValue(), com.android.camera.data.data.h.v1(str3));
            }
            w0A.b();
            F.b(false);
        }
        f0.L l8 = this.f13537k;
        String valueFromParametersMatchStart3 = d.getValueFromParametersMatchStart(l8.getKey(i10));
        if (valueFromParametersMatchStart3 != null) {
            l8.setComponentValue(i10, valueFromParametersMatchStart3);
            c2619bJ.q(l8.getKey(i10) + "_" + Z.a.i().f21939I, valueFromParametersMatchStart3);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.x1()) {
                C1164c.a(Integer.parseInt(valueFromParametersMatchStart3));
            }
        }
        f0.M m4 = this.f13538l;
        String valueFromParametersMatchStart4 = d.getValueFromParametersMatchStart(m4.getKey(i10));
        if (valueFromParametersMatchStart4 != null) {
            m4.setComponentValue(i10, valueFromParametersMatchStart4);
            c2619bJ.q(m4.getKey(i10) + "_" + Z.a.i().f21939I, valueFromParametersMatchStart4);
        }
        F.c(false);
        c2619bJ.b();
    }
}
