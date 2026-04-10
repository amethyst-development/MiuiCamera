package b0;

import A.C0586l;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.C2299a;
import f0.C2300b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import mb.C2973a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class U extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11227a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11228c;

    public U(W0 w02) {
        super(w02);
        this.f11227a = new HashMap();
    }

    public static void g(ArrayList arrayList) {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "3x2";
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.Z("3x2");
        dVar.e = jVar.Z("3x2");
        dVar.f12794f = jVar.Z("3x2");
        dVar.f12795g = jVar.Z("3x2");
        dVar.f12799k = O9.f.config_name_ratio;
        dVar.f12801m = O9.f.accessibility_picturesize_2_3_button;
        arrayList.add(dVar);
    }

    public static void h(ArrayList arrayList) {
        String str;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        boolean z7 = C3294f.f28109o;
        String[] strArr = C1288b.f11254a;
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            if (i10 >= 17) {
                str = null;
                break;
            }
            String str2 = strArr[i10];
            boolean zC0 = C3290b.c0(C2973a.b(str2));
            if (zC0) {
                str = str2;
                z10 = zC0;
                break;
            } else {
                i10++;
                z10 = zC0;
            }
        }
        boolean z11 = (!z7) & z10;
        C3593b.C0436b.f29857a.getClass();
        boolean z12 = C3593b.G() && !C3294f.s();
        if (z11) {
            if (z12) {
                if ("9x8".equals(str)) {
                    com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                    dVar.f12793c = -1;
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12794f = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12799k = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    c4.j jVar = c4.i.f11670a;
                    dVar.f12793c = jVar.Z(str);
                    dVar.e = jVar.Z(str);
                    dVar.f12794f = jVar.Z(str);
                    dVar.f12795g = O9.c.ic_config_8_9_top_mm;
                    dVar.f12799k = O9.f.config_name_ratio;
                    dVar.f12801m = O9.f.accessibility_picturesize_8_9_button;
                    arrayList.add(dVar);
                    return;
                }
                if ("21.35x9".equals(str)) {
                    com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                    dVar2.f12793c = -1;
                    dVar2.d = -1;
                    dVar2.e = -1;
                    dVar2.f12794f = -1;
                    dVar2.f12797i = -1;
                    dVar2.f12798j = -1;
                    dVar2.f12799k = -1;
                    dVar2.f12814z = 0;
                    dVar2.f12804p = str;
                    c4.j jVar2 = c4.i.f11670a;
                    dVar2.f12793c = jVar2.Z(str);
                    dVar2.e = jVar2.Z(str);
                    dVar2.f12794f = jVar2.Z(str);
                    dVar2.f12795g = jVar2.Z(str);
                    dVar2.f12799k = O9.f.config_name_ratio;
                    dVar2.f12801m = O9.f.accessibility_picturesize_fullscreen_button;
                    arrayList.add(dVar2);
                    return;
                }
            }
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12799k = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = str;
            c4.j jVar3 = c4.i.f11670a;
            dVar3.f12793c = jVar3.Z(str);
            dVar3.e = jVar3.Z(str);
            dVar3.f12794f = jVar3.Z(str);
            dVar3.f12795g = jVar3.Z(str);
            dVar3.f12799k = O9.f.config_name_ratio;
            dVar3.f12801m = O9.f.accessibility_picturesize_fullscreen_button;
            arrayList.add(dVar3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0071 A[RETURN] */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i(@NonNull String str) {
        str.getClass();
        switch (str) {
            case "21.35x9":
                return C3290b.Z() ? "7x6" : str;
            case "7x6":
                if (!C3290b.Z()) {
                    return "21.35x9";
                }
                break;
            case "9x8":
                if (C3290b.c0(2.3333333f)) {
                    return "21x9";
                }
                break;
            case "20x9":
                if (!C3290b.c0(2.2222223f)) {
                    return "4x3";
                }
                break;
            case "21x9":
                if (C3290b.c()) {
                    return "9x8";
                }
                break;
            default:
                return str;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean autoFillDefaultValueIfNotFound() {
        return false;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        m(tVar2.f12821a, tVar2.b, tVar2.f12822c);
    }

    @Override // com.android.camera.data.data.q
    public final boolean f() {
        return !com.android.camera.data.data.v.M(getCurrentMode()) || TextUtils.isEmpty(((C2299a) Z.a.i().v(C2299a.class)).h(getCurrentMode()));
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        String strI = (this.f11228c || this.b == null || (i10 == 163 && k())) ? i(super.getComponentValue(i10)) : this.b;
        if (com.android.camera.data.data.j.X()) {
            return "4x3";
        }
        if (i10 == 171 && com.android.camera.data.data.v.D() && !com.android.camera.data.data.m.f() && !com.android.camera.data.data.m.g()) {
            return "4x3";
        }
        if (!this.f11228c && com.android.camera.data.data.v.x(i10)) {
            return "16x9";
        }
        String strH = ((C2299a) Z.a.i().v(C2299a.class)).h(i10);
        if (com.android.camera.data.data.v.M(i10) && !TextUtils.isEmpty(strH)) {
            return strH;
        }
        for (com.android.camera.data.data.d dVar : getItems()) {
            if (dVar != null && TextUtils.equals(strI, dVar.f12804p)) {
                return strI;
            }
        }
        return getDefaultValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        String strG;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (Z.a.f().K()) {
            c3593b.getClass();
            strG = "4x3";
        } else {
            c3593b.e.getClass();
            strG = P9.B.g(-1898253120, "\uf4f4\uf4b8\uf4f3");
        }
        String str = (String) this.f11227a.get(Integer.valueOf(i10));
        if (str != null) {
            strG = str;
        }
        return i(strG);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_picturesize_title_simple_mode;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            e0.q qVarF = Z.a.f();
            m(qVarF.B(qVarF.f21573r), Z.a.f().z(), F3.f.T().P());
        }
        return this.mItems;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getKey(int i10) {
        String strI;
        if (i10 == 163 || i10 == 167) {
            strI = "pref_camera_picturesize_key";
        } else {
            if (i10 == 169) {
                StringBuilder sb2 = new StringBuilder("pref_camera_picturesize_key_");
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.h1();
                sb2.append(i10);
                return sb2.toString();
            }
            if (i10 != 186) {
                if (i10 != 225 && i10 != 229) {
                    switch (i10) {
                        case 171:
                        case 173:
                            break;
                        case 172:
                            StringBuilder sb3 = new StringBuilder("pref_camera_picturesize_key_");
                            boolean z7 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.b1(Z.a.f().z());
                            sb3.append(i10);
                            return sb3.toString();
                        default:
                            strI = C0644w3.i("pref_camera_picturesize_key_", i10);
                            break;
                    }
                } else {
                    strI = "pref_camera_picturesize_key_225";
                }
            }
        }
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(strI) : strI;
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems != null) {
            return this.mItems.size();
        }
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigRatio";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    public final String j(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    public final boolean k() {
        if ((!this.f11228c && com.android.camera.data.data.v.x(163)) || C3294f.t()) {
            return false;
        }
        if (com.android.camera.data.data.v.M(163)) {
            return TextUtils.equals(((C2299a) Z.a.i().v(C2299a.class)).h(163), "1x1");
        }
        String str = this.b;
        if (str != null && !TextUtils.equals(str, "1x1")) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.h2()) {
                return false;
            }
        }
        String componentValue = super.getComponentValue(163);
        return componentValue != null && componentValue.equals("1x1");
    }

    public final boolean l() {
        String componentValue;
        return C3290b.Z() && (componentValue = super.getComponentValue(162)) != null && componentValue.equals("7x6");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0654 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x052f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(int i10, int i11, C0996g c0996g) {
        HashMap map = this.f11227a;
        if (map != null) {
            map.clear();
        }
        if (C3290b.Y()) {
            this.b = null;
            ArrayList arrayList = new ArrayList();
            if (i10 != 163) {
                if (i10 == 171) {
                }
                this.mItems = Collections.unmodifiableList(arrayList);
                return;
            }
            if (com.android.camera.data.data.j.X()) {
                this.b = "4x3";
            }
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "1x1";
            c4.j jVar = c4.i.f11670a;
            dVar.f12793c = jVar.Z("1x1");
            dVar.e = jVar.Z("1x1");
            dVar.f12794f = jVar.Z("1x1");
            dVar.f12795g = jVar.Z("1x1");
            dVar.f12799k = O9.f.config_name_ratio;
            dVar.f12801m = O9.f.accessibility_picturesize_1_1_button;
            arrayList.add(dVar);
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = "4x3";
            c4.j jVar2 = c4.i.f11670a;
            dVar2.f12793c = jVar2.Z("4x3");
            dVar2.e = jVar2.Z("4x3");
            dVar2.f12794f = jVar2.Z("4x3");
            dVar2.f12795g = jVar2.Z("4x3");
            int i12 = O9.f.config_name_ratio;
            dVar2.f12799k = i12;
            dVar2.f12801m = O9.f.accessibility_picturesize_3_4_button;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar2);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12799k = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = "16x9";
            dVarB.f12793c = jVar2.Z("16x9");
            dVarB.e = jVar2.Z("16x9");
            dVarB.f12794f = jVar2.Z("16x9");
            dVarB.f12795g = jVar2.Z("16x9");
            dVarB.f12799k = i12;
            dVarB.f12801m = O9.f.accessibility_picturesize_9_16_button;
            arrayList.add(dVarB);
            h(arrayList);
            this.mItems = Collections.unmodifiableList(arrayList);
            return;
        }
        if (C3290b.Z()) {
            this.b = null;
            ArrayList arrayList2 = new ArrayList();
            if (i10 != 162) {
                if (i10 != 163) {
                    if (i10 != 171) {
                        if (i10 == 172) {
                            boolean z4 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.b1(i11);
                            return;
                        }
                        if (i10 == 224) {
                            this.b = "7x6";
                            h(arrayList2);
                        } else if (i10 == 228) {
                            this.b = "4x3";
                            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                            dVar3.f12793c = -1;
                            dVar3.d = -1;
                            dVar3.e = -1;
                            dVar3.f12794f = -1;
                            dVar3.f12797i = -1;
                            dVar3.f12798j = -1;
                            dVar3.f12799k = -1;
                            dVar3.f12814z = 0;
                            dVar3.f12804p = "4x3";
                            c4.j jVar3 = c4.i.f11670a;
                            dVar3.f12793c = jVar3.Z("4x3");
                            dVar3.e = jVar3.Z("4x3");
                            dVar3.f12794f = jVar3.Z("4x3");
                            dVar3.f12795g = jVar3.Z("4x3");
                            dVar3.f12799k = O9.f.config_name_ratio;
                            dVar3.f12801m = O9.f.accessibility_picturesize_3_4_button;
                            arrayList2.add(dVar3);
                        }
                    }
                } else if (com.android.camera.data.data.j.X()) {
                    this.b = "4x3";
                }
                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                dVar4.f12793c = -1;
                dVar4.d = -1;
                dVar4.e = -1;
                dVar4.f12794f = -1;
                dVar4.f12797i = -1;
                dVar4.f12798j = -1;
                dVar4.f12799k = -1;
                dVar4.f12814z = 0;
                dVar4.f12804p = "4x3";
                c4.j jVar4 = c4.i.f11670a;
                dVar4.f12793c = jVar4.Z("4x3");
                dVar4.e = jVar4.Z("4x3");
                dVar4.f12794f = jVar4.Z("4x3");
                dVar4.f12795g = jVar4.Z("4x3");
                int i13 = O9.f.config_name_ratio;
                dVar4.f12799k = i13;
                dVar4.f12801m = O9.f.accessibility_picturesize_3_4_button;
                com.android.camera.data.data.d dVarB2 = A.P.b(arrayList2, dVar4);
                dVarB2.f12793c = -1;
                dVarB2.d = -1;
                dVarB2.e = -1;
                dVarB2.f12794f = -1;
                dVarB2.f12797i = -1;
                dVarB2.f12798j = -1;
                dVarB2.f12799k = -1;
                dVarB2.f12814z = 0;
                dVarB2.f12804p = "16x9";
                dVarB2.f12793c = jVar4.Z("16x9");
                dVarB2.e = jVar4.Z("16x9");
                dVarB2.f12794f = jVar4.Z("16x9");
                dVarB2.f12795g = jVar4.Z("16x9");
                dVarB2.f12799k = i13;
                dVarB2.f12801m = O9.f.accessibility_picturesize_9_16_button;
                arrayList2.add(dVarB2);
                h(arrayList2);
            } else {
                com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                dVar5.f12793c = -1;
                dVar5.d = -1;
                dVar5.e = -1;
                dVar5.f12794f = -1;
                dVar5.f12797i = -1;
                dVar5.f12798j = -1;
                dVar5.f12799k = -1;
                dVar5.f12814z = 0;
                dVar5.f12804p = "16x9";
                c4.j jVar5 = c4.i.f11670a;
                dVar5.f12793c = jVar5.Z("16x9");
                dVar5.e = jVar5.Z("16x9");
                dVar5.f12794f = jVar5.Z("16x9");
                dVar5.f12795g = jVar5.Z("16x9");
                dVar5.f12799k = O9.f.config_name_ratio;
                dVar5.f12801m = O9.f.accessibility_picturesize_9_16_button;
                arrayList2.add(dVar5);
                h(arrayList2);
            }
            this.f11227a.put(Integer.valueOf(i10), "7x6");
            this.mItems = Collections.unmodifiableList(arrayList2);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        this.b = null;
        if (i10 == 163) {
            if (!com.android.camera.data.data.j.X() || ((C2300b) Z.a.i().v(C2300b.class)).g()) {
                this.b = "4x3";
            }
            if (i10 == 163 && k() && !C0998h.v3(c0996g)) {
                this.b = "4x3";
            }
            if (Z.a.f().N()) {
                this.b = "4x3";
            }
            if (i10 == 163) {
                com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                dVar6.f12793c = -1;
                dVar6.d = -1;
                dVar6.e = -1;
                dVar6.f12794f = -1;
                dVar6.f12797i = -1;
                dVar6.f12798j = -1;
                dVar6.f12799k = -1;
                dVar6.f12814z = 0;
                dVar6.f12804p = "1x1";
                c4.j jVar6 = c4.i.f11670a;
                dVar6.f12793c = jVar6.Z("1x1");
                dVar6.e = jVar6.Z("1x1");
                dVar6.f12794f = jVar6.Z("1x1");
                dVar6.f12795g = jVar6.Z("1x1");
                dVar6.f12799k = O9.f.config_name_ratio;
                dVar6.f12801m = O9.f.accessibility_picturesize_1_1_button;
                arrayList3.add(dVar6);
            }
            com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
            dVar7.f12793c = -1;
            dVar7.d = -1;
            dVar7.e = -1;
            dVar7.f12794f = -1;
            dVar7.f12797i = -1;
            dVar7.f12798j = -1;
            dVar7.f12799k = -1;
            dVar7.f12814z = 0;
            dVar7.f12804p = "4x3";
            c4.j jVar7 = c4.i.f11670a;
            dVar7.f12793c = jVar7.Z("4x3");
            dVar7.e = jVar7.Z("4x3");
            dVar7.f12794f = jVar7.Z("4x3");
            dVar7.f12795g = jVar7.Z("4x3");
            int i14 = O9.f.config_name_ratio;
            dVar7.f12799k = i14;
            dVar7.f12801m = O9.f.accessibility_picturesize_3_4_button;
            arrayList3.add(dVar7);
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.J()) {
                g(arrayList3);
            }
            com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
            dVar8.f12793c = -1;
            dVar8.d = -1;
            dVar8.e = -1;
            dVar8.f12794f = -1;
            dVar8.f12797i = -1;
            dVar8.f12798j = -1;
            dVar8.f12799k = -1;
            dVar8.f12814z = 0;
            dVar8.f12804p = "16x9";
            dVar8.f12793c = jVar7.Z("16x9");
            dVar8.e = jVar7.Z("16x9");
            dVar8.f12794f = jVar7.Z("16x9");
            dVar8.f12795g = jVar7.Z("16x9");
            dVar8.f12799k = i14;
            dVar8.f12801m = O9.f.accessibility_picturesize_9_16_button;
            arrayList3.add(dVar8);
            h(arrayList3);
        } else if (i10 == 171) {
            if (C0998h.y2(c0996g) && !C3290b.Z()) {
                com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
                dVar9.f12793c = -1;
                dVar9.d = -1;
                dVar9.e = -1;
                dVar9.f12794f = -1;
                dVar9.f12797i = -1;
                dVar9.f12798j = -1;
                dVar9.f12799k = -1;
                dVar9.f12814z = 0;
                dVar9.f12804p = "1x1";
                c4.j jVar8 = c4.i.f11670a;
                dVar9.f12793c = jVar8.Z("1x1");
                dVar9.e = jVar8.Z("1x1");
                dVar9.f12794f = jVar8.Z("1x1");
                dVar9.f12795g = jVar8.Z("1x1");
                dVar9.f12799k = O9.f.config_name_ratio;
                dVar9.f12801m = O9.f.accessibility_picturesize_1_1_button;
                arrayList3.add(dVar9);
            }
            com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
            dVar10.f12793c = -1;
            dVar10.d = -1;
            dVar10.e = -1;
            dVar10.f12794f = -1;
            dVar10.f12797i = -1;
            dVar10.f12798j = -1;
            dVar10.f12799k = -1;
            dVar10.f12814z = 0;
            dVar10.f12804p = "4x3";
            c4.j jVar9 = c4.i.f11670a;
            dVar10.f12793c = jVar9.Z("4x3");
            dVar10.e = jVar9.Z("4x3");
            dVar10.f12794f = jVar9.Z("4x3");
            dVar10.f12795g = jVar9.Z("4x3");
            int i15 = O9.f.config_name_ratio;
            dVar10.f12799k = i15;
            dVar10.f12801m = O9.f.accessibility_picturesize_3_4_button;
            arrayList3.add(dVar10);
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.J()) {
                g(arrayList3);
            }
            com.android.camera.data.data.d dVar11 = new com.android.camera.data.data.d();
            dVar11.f12793c = -1;
            dVar11.d = -1;
            dVar11.e = -1;
            dVar11.f12794f = -1;
            dVar11.f12797i = -1;
            dVar11.f12798j = -1;
            dVar11.f12799k = -1;
            dVar11.f12814z = 0;
            dVar11.f12804p = "16x9";
            dVar11.f12793c = jVar9.Z("16x9");
            dVar11.e = jVar9.Z("16x9");
            dVar11.f12794f = jVar9.Z("16x9");
            dVar11.f12795g = jVar9.Z("16x9");
            dVar11.f12799k = i15;
            dVar11.f12801m = O9.f.accessibility_picturesize_9_16_button;
            arrayList3.add(dVar11);
            h(arrayList3);
            if (com.android.camera.data.data.v.D() && !com.android.camera.data.data.m.f() && !com.android.camera.data.data.m.g()) {
                this.b = "4x3";
            }
        } else if (i10 != 173) {
            if (i10 == 182) {
                this.b = "4x3";
                com.android.camera.data.data.d dVar12 = new com.android.camera.data.data.d();
                dVar12.f12793c = -1;
                dVar12.d = -1;
                dVar12.e = -1;
                dVar12.f12794f = -1;
                dVar12.f12797i = -1;
                dVar12.f12798j = -1;
                dVar12.f12799k = -1;
                dVar12.f12814z = 0;
                dVar12.f12804p = "4x3";
                c4.j jVar10 = c4.i.f11670a;
                dVar12.f12793c = jVar10.Z("4x3");
                dVar12.e = jVar10.Z("4x3");
                dVar12.f12794f = jVar10.Z("4x3");
                dVar12.f12795g = jVar10.Z("4x3");
                dVar12.f12799k = O9.f.config_name_ratio;
                dVar12.f12801m = O9.f.accessibility_picturesize_3_4_button;
                arrayList3.add(dVar12);
            } else if (i10 == 203) {
                com.android.camera.data.data.d dVar13 = new com.android.camera.data.data.d();
                dVar13.f12793c = -1;
                dVar13.d = -1;
                dVar13.e = -1;
                dVar13.f12794f = -1;
                dVar13.f12797i = -1;
                dVar13.f12798j = -1;
                dVar13.f12799k = -1;
                dVar13.f12814z = 0;
                dVar13.f12804p = "4x3";
                c4.j jVar11 = c4.i.f11670a;
                dVar13.f12793c = jVar11.Z("4x3");
                dVar13.e = jVar11.Z("4x3");
                dVar13.f12794f = jVar11.Z("4x3");
                dVar13.f12795g = jVar11.Z("4x3");
                int i16 = O9.f.config_name_ratio;
                dVar13.f12799k = i16;
                dVar13.f12801m = O9.f.accessibility_picturesize_3_4_button;
                arrayList3.add(dVar13);
                if (!((Boolean) T3.a.impl().map(new C0586l(9)).orElse(Boolean.FALSE)).booleanValue()) {
                    com.android.camera.data.data.d dVar14 = new com.android.camera.data.data.d();
                    dVar14.f12793c = -1;
                    dVar14.d = -1;
                    dVar14.e = -1;
                    dVar14.f12794f = -1;
                    dVar14.f12797i = -1;
                    dVar14.f12798j = -1;
                    dVar14.f12799k = -1;
                    dVar14.f12814z = 0;
                    dVar14.f12804p = "16x9";
                    dVar14.f12793c = jVar11.Z("16x9");
                    dVar14.e = jVar11.Z("16x9");
                    dVar14.f12794f = jVar11.Z("16x9");
                    dVar14.f12795g = jVar11.Z("16x9");
                    dVar14.f12799k = i16;
                    dVar14.f12801m = O9.f.accessibility_picturesize_9_16_button;
                    arrayList3.add(dVar14);
                    h(arrayList3);
                }
            } else if (i10 != 205) {
                if (i10 == 213 || i10 == 216) {
                    this.b = "4x3";
                    if (!com.android.camera.data.data.j.X()) {
                        this.b = "4x3";
                        if (i10 == 163) {
                            this.b = "4x3";
                        }
                        if (Z.a.f().N()) {
                        }
                        if (i10 == 163) {
                        }
                        com.android.camera.data.data.d dVar72 = new com.android.camera.data.data.d();
                        dVar72.f12793c = -1;
                        dVar72.d = -1;
                        dVar72.e = -1;
                        dVar72.f12794f = -1;
                        dVar72.f12797i = -1;
                        dVar72.f12798j = -1;
                        dVar72.f12799k = -1;
                        dVar72.f12814z = 0;
                        dVar72.f12804p = "4x3";
                        c4.j jVar72 = c4.i.f11670a;
                        dVar72.f12793c = jVar72.Z("4x3");
                        dVar72.e = jVar72.Z("4x3");
                        dVar72.f12794f = jVar72.Z("4x3");
                        dVar72.f12795g = jVar72.Z("4x3");
                        int i142 = O9.f.config_name_ratio;
                        dVar72.f12799k = i142;
                        dVar72.f12801m = O9.f.accessibility_picturesize_3_4_button;
                        arrayList3.add(dVar72);
                        boolean z72 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.getClass();
                        if (C3593b.J()) {
                        }
                        com.android.camera.data.data.d dVar82 = new com.android.camera.data.data.d();
                        dVar82.f12793c = -1;
                        dVar82.d = -1;
                        dVar82.e = -1;
                        dVar82.f12794f = -1;
                        dVar82.f12797i = -1;
                        dVar82.f12798j = -1;
                        dVar82.f12799k = -1;
                        dVar82.f12814z = 0;
                        dVar82.f12804p = "16x9";
                        dVar82.f12793c = jVar72.Z("16x9");
                        dVar82.e = jVar72.Z("16x9");
                        dVar82.f12794f = jVar72.Z("16x9");
                        dVar82.f12795g = jVar72.Z("16x9");
                        dVar82.f12799k = i142;
                        dVar82.f12801m = O9.f.accessibility_picturesize_9_16_button;
                        arrayList3.add(dVar82);
                        h(arrayList3);
                    }
                } else if (i10 == 166) {
                    this.b = "16x9";
                    com.android.camera.data.data.d dVar15 = new com.android.camera.data.data.d();
                    dVar15.f12793c = -1;
                    dVar15.d = -1;
                    dVar15.e = -1;
                    dVar15.f12794f = -1;
                    dVar15.f12797i = -1;
                    dVar15.f12798j = -1;
                    dVar15.f12799k = -1;
                    dVar15.f12814z = 0;
                    dVar15.f12804p = "16x9";
                    c4.j jVar12 = c4.i.f11670a;
                    dVar15.f12793c = jVar12.Z("16x9");
                    dVar15.e = jVar12.Z("16x9");
                    dVar15.f12794f = jVar12.Z("16x9");
                    dVar15.f12795g = jVar12.Z("16x9");
                    dVar15.f12799k = O9.f.config_name_ratio;
                    dVar15.f12801m = O9.f.accessibility_picturesize_9_16_button;
                    arrayList3.add(dVar15);
                } else if (i10 == 167) {
                    if (com.android.camera.data.data.j.X()) {
                        this.b = "4x3";
                    }
                    if (C0998h.v3(c0996g)) {
                        com.android.camera.data.data.d dVar16 = new com.android.camera.data.data.d();
                        dVar16.f12793c = -1;
                        dVar16.d = -1;
                        dVar16.e = -1;
                        dVar16.f12794f = -1;
                        dVar16.f12797i = -1;
                        dVar16.f12798j = -1;
                        dVar16.f12799k = -1;
                        dVar16.f12814z = 0;
                        dVar16.f12804p = "1x1";
                        c4.j jVar13 = c4.i.f11670a;
                        dVar16.f12793c = jVar13.Z("1x1");
                        dVar16.e = jVar13.Z("1x1");
                        dVar16.f12794f = jVar13.Z("1x1");
                        dVar16.f12795g = jVar13.Z("1x1");
                        dVar16.f12799k = O9.f.config_name_ratio;
                        dVar16.f12801m = O9.f.accessibility_picturesize_1_1_button;
                        arrayList3.add(dVar16);
                    }
                    com.android.camera.data.data.d dVar17 = new com.android.camera.data.data.d();
                    dVar17.f12793c = -1;
                    dVar17.d = -1;
                    dVar17.e = -1;
                    dVar17.f12794f = -1;
                    dVar17.f12797i = -1;
                    dVar17.f12798j = -1;
                    dVar17.f12799k = -1;
                    dVar17.f12814z = 0;
                    dVar17.f12804p = "4x3";
                    c4.j jVar14 = c4.i.f11670a;
                    dVar17.f12793c = jVar14.Z("4x3");
                    dVar17.e = jVar14.Z("4x3");
                    dVar17.f12794f = jVar14.Z("4x3");
                    dVar17.f12795g = jVar14.Z("4x3");
                    int i17 = O9.f.config_name_ratio;
                    dVar17.f12799k = i17;
                    dVar17.f12801m = O9.f.accessibility_picturesize_3_4_button;
                    arrayList3.add(dVar17);
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.J()) {
                        g(arrayList3);
                    }
                    com.android.camera.data.data.d dVar18 = new com.android.camera.data.data.d();
                    dVar18.f12793c = -1;
                    dVar18.d = -1;
                    dVar18.e = -1;
                    dVar18.f12794f = -1;
                    dVar18.f12797i = -1;
                    dVar18.f12798j = -1;
                    dVar18.f12799k = -1;
                    dVar18.f12814z = 0;
                    dVar18.f12804p = "16x9";
                    dVar18.f12793c = jVar14.Z("16x9");
                    dVar18.e = jVar14.Z("16x9");
                    dVar18.f12794f = jVar14.Z("16x9");
                    dVar18.f12795g = jVar14.Z("16x9");
                    dVar18.f12799k = i17;
                    dVar18.f12801m = O9.f.accessibility_picturesize_9_16_button;
                    arrayList3.add(dVar18);
                    h(arrayList3);
                } else if (i10 != 175) {
                    if (i10 != 176) {
                        if (i10 != 224) {
                            if (i10 == 225) {
                                if (c0996g == null || (c0996g.R() & 2) == 0) {
                                    this.b = "4x3";
                                    com.android.camera.data.data.d dVar19 = new com.android.camera.data.data.d();
                                    dVar19.f12793c = -1;
                                    dVar19.d = -1;
                                    dVar19.e = -1;
                                    dVar19.f12794f = -1;
                                    dVar19.f12797i = -1;
                                    dVar19.f12798j = -1;
                                    dVar19.f12799k = -1;
                                    dVar19.f12814z = 0;
                                    dVar19.f12804p = "4x3";
                                    c4.j jVar15 = c4.i.f11670a;
                                    dVar19.f12793c = jVar15.Z("4x3");
                                    dVar19.e = jVar15.Z("4x3");
                                    dVar19.f12794f = jVar15.Z("4x3");
                                    dVar19.f12795g = jVar15.Z("4x3");
                                    dVar19.f12799k = O9.f.config_name_ratio;
                                    dVar19.f12801m = O9.f.accessibility_picturesize_3_4_button;
                                    arrayList3.add(dVar19);
                                } else {
                                    com.android.camera.data.data.d dVar20 = new com.android.camera.data.data.d();
                                    dVar20.f12793c = -1;
                                    dVar20.d = -1;
                                    dVar20.e = -1;
                                    dVar20.f12794f = -1;
                                    dVar20.f12797i = -1;
                                    dVar20.f12798j = -1;
                                    dVar20.f12799k = -1;
                                    dVar20.f12814z = 0;
                                    dVar20.f12804p = "1x1";
                                    c4.j jVar16 = c4.i.f11670a;
                                    dVar20.f12793c = jVar16.Z("1x1");
                                    dVar20.e = jVar16.Z("1x1");
                                    dVar20.f12794f = jVar16.Z("1x1");
                                    dVar20.f12795g = jVar16.Z("1x1");
                                    int i18 = O9.f.config_name_ratio;
                                    dVar20.f12799k = i18;
                                    dVar20.f12801m = O9.f.accessibility_picturesize_1_1_button;
                                    com.android.camera.data.data.d dVarB3 = A.P.b(arrayList3, dVar20);
                                    dVarB3.f12793c = -1;
                                    dVarB3.d = -1;
                                    dVarB3.e = -1;
                                    dVarB3.f12794f = -1;
                                    dVarB3.f12797i = -1;
                                    dVarB3.f12798j = -1;
                                    dVarB3.f12799k = -1;
                                    dVarB3.f12814z = 0;
                                    dVarB3.f12804p = "4x3";
                                    dVarB3.f12793c = jVar16.Z("4x3");
                                    dVarB3.e = jVar16.Z("4x3");
                                    dVarB3.f12794f = jVar16.Z("4x3");
                                    dVarB3.f12795g = jVar16.Z("4x3");
                                    dVarB3.f12799k = i18;
                                    dVarB3.f12801m = O9.f.accessibility_picturesize_3_4_button;
                                    arrayList3.add(dVarB3);
                                    g(arrayList3);
                                    if ((c0996g.R() & 64) == 0) {
                                        com.android.camera.data.data.d dVar21 = new com.android.camera.data.data.d();
                                        dVar21.f12793c = -1;
                                        dVar21.d = -1;
                                        dVar21.e = -1;
                                        dVar21.f12794f = -1;
                                        dVar21.f12797i = -1;
                                        dVar21.f12798j = -1;
                                        dVar21.f12799k = -1;
                                        dVar21.f12814z = 0;
                                        dVar21.f12804p = "16x9";
                                        dVar21.f12793c = jVar16.Z("16x9");
                                        dVar21.e = jVar16.Z("16x9");
                                        dVar21.f12794f = jVar16.Z("16x9");
                                        dVar21.f12795g = jVar16.Z("16x9");
                                        dVar21.f12799k = i18;
                                        dVar21.f12801m = O9.f.accessibility_picturesize_9_16_button;
                                        arrayList3.add(dVar21);
                                        h(arrayList3);
                                    }
                                    this.f11227a.put(225, "3x2");
                                    this.f11227a.put(229, "3x2");
                                }
                            } else if (i10 != 228) {
                                if (i10 != 229) {
                                    switch (i10) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.mParentDataItem.l(getKey(i10), "4x3").equals("2.39x1")) {
            if ((i10 != 171 || !com.android.camera.data.data.v.D() || com.android.camera.data.data.m.f() || com.android.camera.data.data.m.g()) && !com.android.camera.data.data.j.X()) {
                this.b = "16x9";
            } else {
                this.b = "4x3";
            }
        }
        this.f11228c = false;
        if (Z.a.f().O()) {
            if (i10 != 169 && i10 != 180 && i10 != 214 && i10 != 227) {
                switch (i10) {
                    case 162:
                    case 164:
                        break;
                    default:
                        switch (i10) {
                            case 172:
                                boolean z12 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.b1(Z.a.f().z());
                                break;
                        }
                    case 163:
                        this.f11228c = true;
                        com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
                        dVar22.f12793c = -1;
                        dVar22.d = -1;
                        dVar22.e = -1;
                        dVar22.f12794f = -1;
                        dVar22.f12797i = -1;
                        dVar22.f12798j = -1;
                        dVar22.f12799k = -1;
                        dVar22.f12814z = 0;
                        dVar22.f12804p = "2.39x1";
                        c4.j jVar17 = c4.i.f11670a;
                        dVar22.f12793c = jVar17.Z("2.39x1");
                        dVar22.e = jVar17.Z("2.39x1");
                        dVar22.f12794f = jVar17.Z("2.39x1");
                        dVar22.f12795g = jVar17.Z("2.39x1");
                        dVar22.f12799k = O9.f.config_name_ratio;
                        dVar22.f12801m = O9.f.accessibility_picturesize_cinematic_button;
                        arrayList3.add(dVar22);
                        break;
                }
            } else {
                HashMap map2 = this.f11227a;
                map2.put(Integer.valueOf(i10), "16x9");
                this.f11228c = true;
                com.android.camera.data.data.d dVar23 = new com.android.camera.data.data.d();
                dVar23.f12793c = -1;
                dVar23.d = -1;
                dVar23.e = -1;
                dVar23.f12794f = -1;
                dVar23.f12797i = -1;
                dVar23.f12798j = -1;
                dVar23.f12799k = -1;
                dVar23.f12814z = 0;
                dVar23.f12804p = "2.39x1_new";
                c4.j jVar18 = c4.i.f11670a;
                dVar23.f12793c = jVar18.Z("2.39x1_new");
                dVar23.e = jVar18.Z("2.39x1_new");
                dVar23.f12794f = jVar18.Z("2.39x1_new");
                dVar23.f12795g = jVar18.Z("2.39x1_new");
                int i19 = O9.f.config_name_ratio;
                dVar23.f12799k = i19;
                dVar23.f12801m = O9.f.accessibility_picturesize_real_cinematic_button;
                if (i10 == 227) {
                    arrayList3.add(dVar23);
                    if (C0998h.c2(c0996g)) {
                        map2.put(Integer.valueOf(i10), "2.39x1_new");
                    } else {
                        com.android.camera.data.data.d dVar24 = new com.android.camera.data.data.d();
                        dVar24.f12793c = -1;
                        dVar24.d = -1;
                        dVar24.e = -1;
                        dVar24.f12794f = -1;
                        dVar24.f12797i = -1;
                        dVar24.f12798j = -1;
                        dVar24.f12799k = -1;
                        dVar24.f12814z = 0;
                        dVar24.f12804p = "16x9";
                        dVar24.f12793c = jVar18.Z("16x9");
                        dVar24.e = jVar18.Z("16x9");
                        dVar24.f12794f = jVar18.Z("16x9");
                        dVar24.f12795g = jVar18.Z("16x9");
                        dVar24.f12799k = i19;
                        dVar24.f12801m = O9.f.accessibility_picturesize_9_16_button;
                        arrayList3.add(dVar24);
                        if (C0998h.x3(c0996g)) {
                            com.android.camera.data.data.d dVar25 = new com.android.camera.data.data.d();
                            dVar25.f12793c = -1;
                            dVar25.d = -1;
                            dVar25.e = -1;
                            dVar25.f12794f = -1;
                            dVar25.f12797i = -1;
                            dVar25.f12798j = -1;
                            dVar25.f12799k = -1;
                            dVar25.f12814z = 0;
                            dVar25.f12804p = "2.39x1";
                            dVar25.f12793c = jVar18.Z("2.39x1");
                            dVar25.e = jVar18.Z("2.39x1");
                            dVar25.f12794f = jVar18.Z("2.39x1");
                            dVar25.f12795g = jVar18.Z("2.39x1");
                            dVar25.f12799k = i19;
                            dVar25.f12801m = O9.f.accessibility_picturesize_cinematic_button;
                            arrayList3.add(dVar25);
                        }
                    }
                }
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList3);
    }

    public final boolean n() {
        return this.mItems != null && this.mItems.size() > 1;
    }
}
