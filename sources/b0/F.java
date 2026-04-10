package b0;

import A.C0586l;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class F extends com.android.camera.data.data.c implements com.android.camera.data.data.q, com.android.camera.data.data.k, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f11203a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11204c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11207h;

    public F(W0 w02) {
        super(w02);
        this.f11203a = new SparseBooleanArray();
        this.mItems = new ArrayList();
    }

    public static int[] h() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO), jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO), O9.c.ic_new_config_hdr_auto_label};
    }

    public static int[] i() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO), jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO)};
    }

    public static int[] j() {
        c4.j jVar = c4.i.f11670a;
        return new int[]{jVar.V("off"), jVar.V("off")};
    }

    @JacocoForceIgnore
    public static int k(String str) {
        if ("on".equals(str) || "normal".equals(str)) {
            return 1;
        }
        return TtmlNode.TEXT_EMPHASIS_AUTO.equals(str) ? 2 : 0;
    }

    public static boolean q() {
        return ((Boolean) T3.a.impl().map(new C0586l(7)).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0122  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        boolean zBooleanValue;
        boolean zG3;
        C3593b c3593b;
        boolean z4;
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        int i12 = tVar2.d;
        ArrayList arrayList = new ArrayList();
        this.b = false;
        this.e = false;
        this.f11204c = false;
        this.d = false;
        this.f11205f = false;
        this.f11206g = i11 == 1;
        if (C0998h.U1(c0996g)) {
            if (c0996g.f7185R == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20919I;
                if (c0996g.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                    Log.d("CameraCapabilities", A.W.e("isSupportHDHdr=", num), new Object[0]);
                    c0996g.f7185R = Boolean.valueOf(num != null && num.intValue() == 1);
                } else {
                    c0996g.f7185R = Boolean.FALSE;
                }
            }
            if (c0996g.f7185R.booleanValue()) {
                this.f11205f = true;
            }
            if (i10 != 167) {
                if (i10 == 169) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.h1();
                } else if (i10 != 175) {
                    if (i10 == 180) {
                        o(arrayList, i10, c0996g);
                    } else if (i10 == 205 || i10 == 228) {
                        if (!C0998h.b2(c0996g) || i12 == 0) {
                            o(arrayList, i10, c0996g);
                        }
                    } else if (i10 == 171) {
                        boolean z10 = C3593b.f29847h;
                        C3593b c3593b2 = C3593b.C0436b.f29857a;
                        if (!c3593b2.e.k6() || !Z.a.f().I()) {
                            if (c0996g.f7200T == null) {
                                c0996g.f7200T = Boolean.FALSE;
                                if (c0996g.o0()) {
                                    zBooleanValue = c0996g.o().f29878k > 0;
                                    c0996g.f7200T = Boolean.valueOf(zBooleanValue);
                                    if (zBooleanValue && Z.a.f().K()) {
                                        if (c3593b2.e.l6()) {
                                            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                                            dVar.f12793c = -1;
                                            dVar.d = -1;
                                            dVar.e = -1;
                                            dVar.f12794f = -1;
                                            dVar.f12797i = -1;
                                            dVar.f12798j = -1;
                                            dVar.f12799k = -1;
                                            dVar.f12814z = 0;
                                            dVar.f12804p = "off";
                                            dVar.f12793c = j()[0];
                                            c4.j jVar = c4.i.f11670a;
                                            dVar.e = jVar.V("off");
                                            dVar.f12794f = j()[0];
                                            dVar.f12795g = jVar.V("off");
                                            dVar.f12799k = O9.f.pref_camera_hdr_entry_off;
                                            arrayList.add(dVar);
                                        }
                                        if (C0998h.v1(c0996g)) {
                                            this.b = true;
                                            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                                            dVar2.f12793c = -1;
                                            dVar2.d = -1;
                                            dVar2.e = -1;
                                            dVar2.f12794f = -1;
                                            dVar2.f12797i = -1;
                                            dVar2.f12798j = -1;
                                            dVar2.f12799k = -1;
                                            dVar2.f12814z = 0;
                                            dVar2.f12804p = TtmlNode.TEXT_EMPHASIS_AUTO;
                                            dVar2.f12793c = h()[0];
                                            c4.j jVar2 = c4.i.f11670a;
                                            dVar2.e = jVar2.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                                            dVar2.f12794f = h()[0];
                                            h();
                                            dVar2.f12797i = h()[2];
                                            dVar2.f12798j = O9.c.ic_new_config_hdr_auto_label;
                                            dVar2.f12799k = O9.f.pref_camera_hdr_entry_auto;
                                            dVar2.f12795g = jVar2.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                                            arrayList.add(dVar2);
                                        }
                                        this.f11204c = true;
                                    }
                                } else {
                                    d6.J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f20967S0;
                                    if (c0996g.B0(j11.b())) {
                                        Integer num2 = (Integer) d6.K.g(c0996g.d, j11, d6.K.f20871a);
                                        if (num2 != null) {
                                            Log.d("CameraCapabilities", A.W.e("bokeh hdr result = ", num2), new Object[0]);
                                            c0996g.f7200T = Boolean.valueOf(num2.intValue() == 1);
                                        } else {
                                            Log.w("CameraCapabilities", "bokeh hdr result = NULL!!!", new Object[0]);
                                        }
                                    }
                                    zBooleanValue = c0996g.f7200T.booleanValue();
                                    if (zBooleanValue) {
                                        if (c3593b2.e.l6()) {
                                        }
                                        if (C0998h.v1(c0996g)) {
                                        }
                                        this.f11204c = true;
                                    }
                                }
                            } else {
                                zBooleanValue = c0996g.f7200T.booleanValue();
                                if (zBooleanValue) {
                                }
                            }
                        }
                    } else if (i10 != 172) {
                        switch (i10) {
                            case 162:
                                if (!C0998h.k3(c0996g)) {
                                    if (Z.a.f().O() && C0998h.f3(c0996g)) {
                                        this.f11207h = true;
                                    }
                                    zG3 = C0998h.g3(c0996g);
                                    if (!zG3 && i11 == 0) {
                                        boolean z11 = C3593b.f29847h;
                                        c3593b = C3593b.C0436b.f29857a;
                                        if (c3593b.M1() && F3.f.T().d() != -1) {
                                            if (c0996g.e == F3.f.T().h() || !c3593b.e.R6()) {
                                                z4 = c3593b.J1() && com.android.camera.data.data.h.A0(i10) && F3.f.T().f2680a.f2662a == F3.f.T().j() ? false : true;
                                                if (z4) {
                                                    zG3 = C0998h.g3(F3.f.T().O(F3.f.T().x()));
                                                }
                                            }
                                        }
                                    }
                                    if (zG3) {
                                        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                                        dVar3.f12793c = -1;
                                        dVar3.d = -1;
                                        dVar3.e = -1;
                                        dVar3.f12794f = -1;
                                        dVar3.f12797i = -1;
                                        dVar3.f12798j = -1;
                                        dVar3.f12799k = -1;
                                        dVar3.f12814z = 0;
                                        dVar3.f12804p = "off";
                                        dVar3.f12793c = j()[0];
                                        c4.j jVar3 = c4.i.f11670a;
                                        dVar3.e = jVar3.V("off");
                                        dVar3.f12794f = j()[0];
                                        dVar3.f12795g = jVar3.V("off");
                                        dVar3.f12799k = O9.f.pref_camera_hdr_entry_off;
                                        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar3);
                                        dVarB.f12793c = -1;
                                        dVarB.d = -1;
                                        dVarB.e = -1;
                                        dVarB.f12794f = -1;
                                        dVarB.f12797i = -1;
                                        dVarB.f12798j = -1;
                                        dVarB.f12799k = -1;
                                        dVarB.f12814z = 0;
                                        dVarB.f12804p = "normal";
                                        dVarB.f12793c = h()[0];
                                        dVarB.e = jVar3.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                                        dVarB.f12794f = h()[0];
                                        dVarB.f12795g = jVar3.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                                        dVarB.f12799k = O9.f.pref_camera_hdr_entry_auto;
                                        arrayList.add(dVarB);
                                    }
                                }
                                break;
                            case 164:
                                zG3 = C0998h.g3(c0996g);
                                if (!zG3) {
                                    boolean z112 = C3593b.f29847h;
                                    c3593b = C3593b.C0436b.f29857a;
                                    if (c3593b.M1()) {
                                        if (c0996g.e == F3.f.T().h()) {
                                            if (c3593b.J1()) {
                                                if (c3593b.J1() && com.android.camera.data.data.h.A0(i10) && F3.f.T().f2680a.f2662a == F3.f.T().j()) {
                                                }
                                                if (z4) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (zG3) {
                                }
                                break;
                        }
                    } else {
                        boolean z12 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.b1(i11);
                    }
                } else if (this.f11205f) {
                }
            } else if (((V) Z.a.a().v(V.class)).l(i10)) {
                this.b = true;
                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                dVar4.f12793c = -1;
                dVar4.d = -1;
                dVar4.e = -1;
                dVar4.f12794f = -1;
                dVar4.f12797i = -1;
                dVar4.f12798j = -1;
                dVar4.f12799k = -1;
                dVar4.f12814z = 0;
                dVar4.f12804p = TtmlNode.TEXT_EMPHASIS_AUTO;
                dVar4.f12793c = h()[0];
                c4.j jVar4 = c4.i.f11670a;
                dVar4.e = jVar4.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                dVar4.f12794f = h()[0];
                dVar4.f12795g = jVar4.V(TtmlNode.TEXT_EMPHASIS_AUTO);
                dVar4.f12799k = O9.f.pref_camera_hdr_entry_auto;
                arrayList.add(dVar4);
                this.d = true;
            }
            this.mItems = Collections.unmodifiableList(arrayList);
        }
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        this.f11203a.clear();
    }

    public final String g(int i10) {
        return getComponentValue(i10).equals("off") ? this.mItems.get(1).f12804p : "off";
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return (p(i10) || isEmpty()) ? "off" : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        if (p(i10) || isEmpty()) {
            return "off";
        }
        if (162 == i10 && this.f11207h) {
            return "normal";
        }
        if (this.f11206g) {
            if (162 == i10) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
            }
            if (163 == i10 || 205 == i10 || 228 == i10 || this.f11204c) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.M1()) {
                    return TtmlNode.TEXT_EMPHASIS_AUTO;
                }
            }
            return "off";
        }
        if (this.f11204c || this.d) {
            return TtmlNode.TEXT_EMPHASIS_AUTO;
        }
        boolean z10 = C3593b.f29847h;
        String strW = C3593b.C0436b.f29857a.e.W();
        if (!TextUtils.isEmpty(strW)) {
            strW.getClass();
            switch (strW) {
                case "auto":
                    if (!this.b) {
                        break;
                    }
                    break;
            }
            return "off";
        }
        return this.b ? TtmlNode.TEXT_EMPHASIS_AUTO : "off";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_hdr_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (!com.android.camera.data.data.h.o0()) {
            return l(i10);
        }
        return com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_hdr_key_" + i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getPersistValue(int i10) {
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigHdr";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getValueSelectedShadowDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        if ("off".equals(componentValue)) {
            return c4.i.f11670a.V("off");
        }
        if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
            return c4.i.f11670a.V(TtmlNode.TEXT_EMPHASIS_AUTO);
        }
        if ("normal".equals(componentValue) || "on".equals(componentValue)) {
            return O9.c.ic_new_config_hdr_normal_mm;
        }
        return -1;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !getComponentValue(i10).equals("off");
    }

    public final String l(int i10) {
        if (i10 == 160) {
            throw new RuntimeException("unspecified hdr");
        }
        if (i10 != 162) {
            if (i10 == 164) {
                return "pref_pro_video_hdr_key";
            }
            if (i10 == 169) {
                StringBuilder sb2 = new StringBuilder("pref_camera_hdr_key_");
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.h1();
                sb2.append(169);
                return sb2.toString();
            }
            if (i10 != 175) {
                if (i10 == 180) {
                    return "pref_pro_video_hdr_key";
                }
                if (i10 != 171) {
                    if (i10 != 172) {
                        return "pref_camera_hdr_key";
                    }
                    StringBuilder sb3 = new StringBuilder("pref_camera_hdr_key_");
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.b1(Z.a.f().z());
                    sb3.append(172);
                    return sb3.toString();
                }
            }
        }
        return C0644w3.i("pref_camera_hdr_key_", i10);
    }

    @JacocoForceIgnore
    public final int m(int i10) {
        String componentValue = getComponentValue(i10);
        if ("off".equals(componentValue)) {
            return j()[1];
        }
        if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
            return h()[1];
        }
        if ("normal".equals(componentValue) || "on".equals(componentValue)) {
            return i()[1];
        }
        return -1;
    }

    @JacocoForceIgnore
    public final int n(int i10) {
        String componentValue = getComponentValue(i10);
        if ("off".equals(componentValue)) {
            return O9.f.accessibility_hdr_off;
        }
        if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
            return O9.f.accessibility_hdr_auto;
        }
        if ("normal".equals(componentValue)) {
            boolean z4 = C3593b.f29847h;
            return (C3593b.C0436b.f29857a.e.p2() || !(i10 == 163 || i10 == 228 || i10 == 205 || i10 == 175)) ? O9.f.accessibility_hdr_auto : O9.f.accessibility_hdr_on;
        }
        if ("on".equals(componentValue)) {
            return O9.f.accessibility_hdr_on;
        }
        return -1;
    }

    public final void o(ArrayList arrayList, int i10, C0996g c0996g) {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "off";
        dVar.f12793c = j()[0];
        c4.j jVar = c4.i.f11670a;
        dVar.e = jVar.V("off");
        dVar.f12794f = j()[0];
        dVar.f12795g = jVar.V("off");
        dVar.f12799k = O9.f.pref_camera_hdr_entry_off;
        arrayList.add(dVar);
        if (C0998h.v1(c0996g)) {
            this.b = true;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = TtmlNode.TEXT_EMPHASIS_AUTO;
            dVar2.f12793c = h()[0];
            dVar2.e = jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO);
            dVar2.f12794f = h()[0];
            h();
            dVar2.f12797i = h()[2];
            dVar2.f12798j = O9.c.ic_new_config_hdr_auto_label;
            dVar2.f12799k = O9.f.pref_camera_hdr_entry_auto;
            dVar2.f12795g = jVar.V(TtmlNode.TEXT_EMPHASIS_AUTO);
            arrayList.add(dVar2);
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.p2() || (i10 != 163 && i10 != 228 && i10 != 205 && i10 != 175)) {
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12799k = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = "normal";
            dVar3.f12793c = i()[0];
            dVar3.e = O9.c.ic_new_config_hdr_normal;
            dVar3.f12794f = i()[0];
            dVar3.f12795g = jVar.V("normal");
            dVar3.f12799k = O9.f.pref_simple_hdr_entry_on;
            arrayList.add(dVar3);
        }
        if (c0996g.B0(d6.s.f21407p.b())) {
            this.e = true;
        }
    }

    public final boolean p(int i10) {
        com.android.camera.data.data.o.O(i10);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        return this.f11203a.get(i10, false);
    }

    public final boolean r(int i10, String str, String str2) {
        if (isEmpty()) {
            return false;
        }
        String componentValue = super.getComponentValue(i10);
        int i11 = Ch.j.i(-1, str);
        int i12 = Ch.j.i(-1, str2);
        if (!C0998h.Q1(F3.f.T().P()) && (!C0998h.h3(F3.f.T().P()) || i10 != 162)) {
            String defaultValue = "off";
            if ((i11 == 0 || 104 == i11) && ((3 == i12 || 103 == i12 || 105 == i12) && ("normal".equals(componentValue) || "on".equals(componentValue)))) {
                if (this.b) {
                    defaultValue = TtmlNode.TEXT_EMPHASIS_AUTO;
                }
            } else if ((i11 != 0 && 3 != i11 && 103 != i11 && 104 != i11 && 105 != i11) || (1 != i12 && 107 != i12 && 2 != i12 && 106 != i12 && 101 != i12)) {
                defaultValue = ((1 == i11 || 2 == i11 || 106 == i12 || 101 == i11) && (i12 == 0 || 3 == i12 || 103 == i12 || 104 == i12 || 105 == i12)) ? getDefaultValue(i10) : null;
            }
            boolean zEquals = TextUtils.equals(getKey(i10), "pref_camera_hdr_key") ? this.mParentDataItem.e(getKey(i10)) && componentValue.equals(defaultValue) : componentValue.equals(defaultValue);
            if (defaultValue != null && !zEquals && !p(i10)) {
                setComponentValue(i10, defaultValue);
                return !isEmpty();
            }
        }
        return false;
    }

    public final void s(T9.a aVar) {
        this.f11203a.clear();
        if (!"off".equals(super.getComponentValue(163))) {
            aVar.r(l(163));
            aVar.r(com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_hdr_key_163"));
        }
        if (!"off".equals(super.getComponentValue(162))) {
            aVar.r(l(162));
            aVar.r(com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_hdr_key_162"));
        }
        if ("off".equals(super.getComponentValue(171))) {
            return;
        }
        aVar.r(l(171));
        aVar.r(com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_hdr_key_171"));
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        t(i10, false);
        super.setComponentValue(i10, str);
    }

    public final void t(int i10, boolean z4) {
        com.android.camera.data.data.o.O(i10);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        this.f11203a.put(i10, z4);
    }

    public final boolean u() {
        return !isEmpty();
    }
}
