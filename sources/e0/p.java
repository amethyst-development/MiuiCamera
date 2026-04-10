package e0;

import A.C0586l;
import A.C0597n0;
import A.C0630u;
import A.Q;
import A.W;
import A3.C0669c0;
import L0.U;
import P9.B;
import V1.A;
import android.annotation.SuppressLint;
import android.util.Pair;
import com.android.camera.data.data.t;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import defpackage.C0491;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class p extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f21552j = C2797b.f22968K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f21553k = {167, 162, 163, 171, 186, 254, 175, 173, 225, 172, 169, 204, 227, 187, 191, 166, 184, 188, 183, 190, 161, 176, 209, 220, 211, 224, 210, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21554a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f21555c;
    public final CopyOnWriteArrayList d;
    public final CopyOnWriteArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f21556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f21558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21559i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21560a;
        public final int[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f21561c;
        public final com.android.camera.data.data.d d;

        public a(int i10, int[] iArr, boolean z4, com.android.camera.data.data.d dVar) {
            this.f21560a = i10;
            this.b = iArr;
            this.f21561c = z4;
            this.d = dVar;
        }
    }

    @SuppressLint({"UseSparseArrays"})
    public p(q qVar) {
        super(qVar);
        this.f21555c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f21556f = copyOnWriteArrayList;
        this.f21557g = false;
        if (f21552j) {
            copyOnWriteArrayList.add(228);
        }
        this.f21558h = q(qVar);
        qVar.getClass();
        int iE = q.E();
        if (iE != qVar.i("pref_open_more_mode_type", iE)) {
            h(qVar, qVar.i("pref_open_more_mode_type", q.E()));
        }
    }

    public static int j(int i10, ArrayList arrayList) {
        if (i10 >= 0 && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (Integer.parseInt(((com.android.camera.data.data.d) arrayList.get(i11)).f12804p) == i10) {
                    return i11;
                }
            }
        }
        return -1;
    }

    public static int[] o() {
        return new int[]{163, 162, 171, 224, 228};
    }

    public static int r(int i10) {
        if (i10 == 169) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h1();
            return 169;
        }
        if (i10 == 172) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.b1(Z.a.f().z());
            return 172;
        }
        if (i10 == 176) {
            return 166;
        }
        if (i10 == 185) {
            return 210;
        }
        if (i10 == 214) {
            return 173;
        }
        if (i10 != 219) {
            if (i10 == 226) {
                return 163;
            }
            if (i10 == 179) {
                return 209;
            }
            if (i10 == 180) {
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.getClass();
                if (C3594c.f29859c && c3593b.D1()) {
                    return i10;
                }
                return 167;
            }
            if (i10 == 182) {
                return 186;
            }
            if (i10 != 183) {
                if (i10 == 203) {
                    return 184;
                }
                if (i10 != 204) {
                    return i10;
                }
            }
        }
        boolean z11 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            return 220;
        }
        return i10;
    }

    public static int s(int i10) {
        if (i10 == 179) {
            return 209;
        }
        if (i10 == 180) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C3594c.f29859c && c3593b.D1()) {
                return i10;
            }
            return 167;
        }
        if (i10 == 182) {
            return 186;
        }
        if (i10 != 183) {
            if (i10 == 185) {
                return 210;
            }
            if (i10 != 189) {
                if (i10 != 204) {
                    if (i10 != 217) {
                        if (i10 != 219) {
                            if (i10 == 226) {
                                return 163;
                            }
                            if (i10 != 207 && i10 != 208 && i10 != 212 && i10 != 213) {
                                return i10;
                            }
                        }
                    }
                }
            }
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            return i10;
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            return 220;
        }
        return i10;
    }

    public static HashMap t(int i10, CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2) {
        HashMap map = new HashMap();
        for (a aVar : (List) T3.a.impl().map(new C0630u(26)).orElse(Collections.emptyList())) {
            if (((Boolean) Optional.of(aVar).map(new o(0)).map(new C0586l(23)).map(new C0669c0(i10, 2)).orElse(Boolean.FALSE)).booleanValue()) {
                boolean zW = w(aVar.f21560a);
                com.android.camera.data.data.d dVar = aVar.d;
                if (zW) {
                    copyOnWriteArrayList.add(dVar);
                } else {
                    boolean z4 = aVar.f21561c;
                    int i11 = aVar.f21560a;
                    if (!z4 || copyOnWriteArrayList2.contains(Integer.valueOf(i11))) {
                        map.put(Integer.valueOf(i11), dVar);
                    }
                }
            }
        }
        return map;
    }

    public static boolean w(int i10) {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.Q3() && (i10 == 204 || i10 == 183);
    }

    public final void A(int i10) {
        if (this.mItems == null || i10 != this.f21554a) {
            this.f21554a = i10;
            if (this.mItems != null) {
                this.mItems.clear();
            }
        }
    }

    public final void B(boolean z4, int[] iArr) {
        if (!Arrays.equals(this.f21558h, iArr)) {
            this.f21558h = iArr;
            this.f21557g = true;
            Log.d(this.TAG, A.g(new StringBuilder("setSortModes "), iArr), new Object[0]);
        }
        if (z4) {
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("pref_user_edit_modes", true);
            qVarF.b();
            y(null);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        x(false);
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        this.f21558h = null;
        this.f21557g = false;
        this.mItems = null;
    }

    public final int g(CopyOnWriteArrayList copyOnWriteArrayList, ArrayList arrayList, int i10) {
        int iJ = j(163, arrayList);
        List list = ((List) T3.a.impl().map(new C0597n0(24)).orElse(Collections.emptyList())).stream().map(new n(0)).toList();
        Iterator it = copyOnWriteArrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iJ2 = j(num.intValue(), arrayList);
            if (iJ2 > i10 && list.contains(num)) {
                int i12 = iJ + 2;
                if (i12 > i10) {
                    i12 = iJ + 1;
                }
                arrayList.add(i12, (com.android.camera.data.data.d) arrayList.remove(iJ2));
                i11++;
                Log.d(this.TAG, W.e("initItems: addDynamic item: ", num), new Object[0]);
            }
        }
        return i11;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = u();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return "pref_camera_mode_key_intent_" + this.f21554a;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentModuleList";
    }

    public final void h(q qVar, int i10) {
        int[] iArrQ = q(qVar);
        if (qVar.g("pref_user_edit_modes", false)) {
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i12 < iArrQ.length; i12++) {
            if (iArrQ[i12] == 254) {
                i11 = i12;
            }
        }
        if (i11 < 2) {
            Log.w(this.TAG, "filterByStyle find more index fail.", new Object[0]);
            return;
        }
        if (i10 == 1) {
            if (i11 >= iArrQ.length - 1) {
                return;
            }
            int i13 = i11 + 1;
            iArrQ[i11] = iArrQ[i13];
            iArrQ[i13] = 254;
        } else if (i10 == 0) {
            int i14 = i11 - 1;
            iArrQ[i11] = iArrQ[i14];
            iArrQ[i14] = 254;
        }
        this.f21558h = iArrQ;
        Log.d(this.TAG, A.g(new StringBuilder("filterByStyle "), iArrQ), new Object[0]);
    }

    public final void i(ArrayList arrayList, HashMap map) {
        int[] iArrP = p();
        if (!Z.a.f().g("pref_user_edit_modes", false)) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.H().length == 0 && !Z.a.f().f21563h) {
                int[] iArr = {167, 186, 162, 163, 171, 173, 254};
                int i10 = 0;
                int i11 = 0;
                int i12 = 253;
                for (int i13 = 7; i10 < i13; i13 = 7) {
                    int i14 = iArr[i10];
                    if (!map.containsKey(Integer.valueOf(i14))) {
                        i11++;
                        i12 = i14;
                    }
                    i10++;
                }
                if (i11 == 1) {
                    int[] iArr2 = {173, 186, 171, 167};
                    int i15 = iArr2[0];
                    if (i12 == i15) {
                        i15 = iArr2[1];
                    }
                    int i16 = 0;
                    int i17 = -1;
                    int i18 = -1;
                    for (int i19 : iArrP) {
                        if (i19 == i15) {
                            i17 = i16;
                        }
                        if (i19 == 254) {
                            i18 = i16;
                        }
                        i16++;
                    }
                    if (i17 >= 0 && i18 >= 0) {
                        while (i17 < i18) {
                            int i20 = i17 + 1;
                            iArrP[i17] = iArrP[i20];
                            i17 = i20;
                        }
                        iArrP[i18] = i15;
                    }
                }
                Z.a.f().f21563h = true;
            }
        }
        q qVarF = Z.a.f();
        qVarF.getClass();
        if (qVarF.i("pref_open_more_mode_type", q.E()) == 1 && !Z.a.f().g("pref_user_edit_modes", false)) {
            int i21 = -1;
            for (int i22 = 0; i22 < iArrP.length; i22++) {
                if (iArrP[i22] == 254) {
                    i21 = i22;
                }
            }
            if (i21 >= 0 && i21 < iArrP.length - 1) {
                int i23 = i21 - 1;
                while (i23 < iArrP.length - 2 && !map.containsKey(Integer.valueOf(iArrP[i23]))) {
                    int i24 = i23 + 1;
                    int i25 = i23 + 2;
                    iArrP[i24] = iArrP[i25];
                    iArrP[i25] = 254;
                    i23 = i24;
                }
            }
        }
        int[] iArr3 = new int[map.size()];
        int i26 = 0;
        for (int i27 : iArrP) {
            com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) map.get(Integer.valueOf(i27));
            if (dVar != null) {
                arrayList.add(dVar);
                map.remove(Integer.valueOf(i27));
                iArr3[i26] = i27;
                i26++;
            }
        }
        if (!map.isEmpty()) {
            for (Integer num : map.keySet()) {
                arrayList.add((com.android.camera.data.data.d) map.get(num));
                iArr3[i26] = num.intValue();
                i26++;
            }
        }
        if (Q1.e.c().d()) {
            HashSet hashSet = new HashSet();
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            for (int i28 : C3594c.c() ? o() : new int[]{163, 162, 171, 173, 254, 175, 172, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 190, 169}) {
                hashSet.add(Integer.valueOf(i28));
            }
            List list = (List) arrayList.stream().filter(new G1.g(hashSet, 3)).collect(Collectors.toList());
            arrayList.clear();
            arrayList.addAll(list.subList(0, list.size()));
            Log.v(this.TAG, "checkFlatSelfie " + arrayList);
            return;
        }
        if (C3290b.Y()) {
            HashSet hashSet2 = new HashSet();
            int[] iArr4 = {163, 162, 171};
            for (int i29 = 0; i29 < 3; i29++) {
                hashSet2.add(Integer.valueOf(iArr4[i29]));
            }
            List list2 = (List) arrayList.stream().filter(new O1.e(hashSet2, 2)).collect(Collectors.toList());
            arrayList.clear();
            arrayList.addAll(list2.subList(0, list2.size()));
            Log.v(this.TAG, "check4SecondScreenMode " + arrayList);
            return;
        }
        if (!C3290b.Z()) {
            B(false, iArr3);
            return;
        }
        HashSet hashSet3 = new HashSet();
        int[] iArrO = o();
        for (int i30 = 0; i30 < 5; i30++) {
            hashSet3.add(Integer.valueOf(iArrO[i30]));
        }
        List list3 = (List) arrayList.stream().filter(new U(hashSet3, 3)).collect(Collectors.toList());
        arrayList.clear();
        arrayList.addAll(list3.subList(0, list3.size()));
        Log.v(this.TAG, "check4SimpleMode " + arrayList);
    }

    public final String k(int i10, boolean z4) {
        String strValueOf;
        CopyOnWriteArrayList<com.android.camera.data.data.d> copyOnWriteArrayListN;
        if (w(i10)) {
            strValueOf = String.valueOf(i10);
            if (this.mItems == null) {
                this.mItems = u();
            }
            copyOnWriteArrayListN = this.e;
        } else {
            strValueOf = String.valueOf(r(i10));
            copyOnWriteArrayListN = z4 ? n() : l();
        }
        for (com.android.camera.data.data.d dVar : copyOnWriteArrayListN) {
            if (strValueOf.equals(dVar.f12804p)) {
                return dVar.f12799k != -1 ? Global.getApplication().getResources().getString(dVar.f12799k) : dVar.f12802n;
            }
        }
        return "";
    }

    @JacocoForceIgnore
    public final CopyOnWriteArrayList l() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            this.mItems = u();
        }
        return this.f21555c;
    }

    @JacocoIgnore(ignore = false, key = "hasFavoriteModes", type = 0)
    public final int[] m(q qVar) {
        int[] iArrH;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z7 = c3593b.e.H().length != 0;
        int[] iArr = f21553k;
        if (!z7) {
            return iArr;
        }
        boolean zG = qVar.g("camera_mode_list_new", false);
        C0491 c0491 = c3593b.e;
        if (!zG || (iArrH = c0491.n0()) == null) {
            iArrH = c0491.H();
        } else {
            Log.d(this.TAG, "getConfigCommonModes: new mode list", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        int length = iArrH.length;
        if (qVar.i("pref_open_more_mode_type", q.E()) == 0 && c0491.n2()) {
            length = iArrH.length - 1;
        }
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(Integer.valueOf(iArrH[i10]));
        }
        if (!arrayList.contains(254)) {
            arrayList.add(254);
        }
        for (int i11 : iArr) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList.add(Integer.valueOf(i11));
                    break;
                }
                if (((Integer) it.next()).intValue() == r(i11)) {
                    break;
                }
            }
        }
        int[] iArr2 = new int[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            iArr2[i12] = ((Integer) arrayList.get(i12)).intValue();
        }
        return iArr2;
    }

    @JacocoForceIgnore
    public final synchronized CopyOnWriteArrayList n() {
        try {
            if (this.mItems == null) {
                this.mItems = u();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.d;
    }

    public final int[] p() {
        return q(Z.a.f());
    }

    public final int[] q(q qVar) {
        int[] iArr = this.f21558h;
        if (iArr != null) {
            return iArr;
        }
        String strL = qVar.l("pref_camera_sort_modes_key", null);
        try {
            int[] iArrM = strL == null ? m(qVar) : Arrays.stream(strL.substring(1, strL.length() - 1).split(ab.b)).mapToInt(new l()).toArray();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i10 : iArrM) {
                linkedHashSet.add(Integer.valueOf(i10));
            }
            if (linkedHashSet.size() == iArrM.length) {
                return iArrM;
            }
            Log.e(this.TAG, "found duplicate mode.", new Object[0]);
            return linkedHashSet.stream().mapToInt(new m()).toArray();
        } catch (NumberFormatException | PatternSyntaxException unused) {
            return f21553k;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList u() {
        ArrayList arrayList;
        boolean z4;
        int i10;
        String strG;
        int i11;
        try {
            this.b = true;
            HashMap mapT = t(this.f21554a, this.e, this.f21556f);
            arrayList = new ArrayList();
            int i12 = this.f21554a;
            if (i12 == 0 || i12 == 7) {
                i(arrayList, mapT);
            } else {
                arrayList.addAll(mapT.values());
            }
            if (this.f21554a == 0) {
                boolean z7 = C3593b.f29847h;
                z4 = C3593b.C0436b.f29857a.e.n2() && !C3290b.Z();
            }
            if (z4) {
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.getClass();
                if (C3593b.i1()) {
                    strG = "coast";
                } else {
                    c3593b.e.getClass();
                    strG = B.g(-1898253120, "\uf4a4\uf4a5\uf4a6\uf4a1\uf4b5\uf4ac\uf4b4");
                }
                strG.getClass();
                switch (strG) {
                    case "kino":
                        i11 = O9.c.mode_icon_edit_kino;
                        break;
                    case "coast":
                        i11 = O9.c.mode_icon_edit_coast;
                        break;
                    case "default":
                        i11 = O9.c.mode_icon_edit_mm;
                        break;
                    default:
                        i11 = -1;
                        break;
                }
                Pair pair = new Pair(Integer.valueOf(O9.c.ic_mode_edit_mm), Integer.valueOf(i11));
                String strValueOf = String.valueOf(255);
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = strValueOf;
                dVar.f12793c = ((Integer) pair.first).intValue();
                dVar.d = ((Integer) pair.second).intValue();
                dVar.f12799k = O9.f.module_name_edit;
                arrayList.add(dVar);
            }
            this.f21555c.clear();
            this.d.clear();
            int i13 = this.f21554a;
            if ((i13 == 0 || i13 == 7) && !arrayList.isEmpty()) {
                i10 = 0;
                while (arrayList.size() > i10 && Integer.parseInt(((com.android.camera.data.data.d) arrayList.get(i10)).f12804p) != 254) {
                    i10++;
                }
                if (i10 == arrayList.size()) {
                    i10 = -1;
                }
            } else {
                i10 = -1;
            }
            if (i10 == -1) {
                this.f21555c.addAll(arrayList);
            } else {
                int iG = i10 + g(this.f21556f, arrayList, i10);
                if (com.android.camera.data.data.h.B0()) {
                    this.f21555c.addAll(arrayList.subList(0, iG));
                } else if (com.android.camera.data.data.h.C() == 0) {
                    this.f21555c.addAll(arrayList.subList(0, iG + 1));
                }
                this.d.addAll(arrayList.subList(iG + 1, arrayList.size()));
            }
            Log.v(this.TAG, "initItems " + arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final boolean v(int i10) {
        int iR = r(i10);
        if (this.f21555c.isEmpty()) {
            this.mItems = u();
        }
        for (com.android.camera.data.data.d dVar : this.f21555c) {
            if (dVar != null && iR == Integer.parseInt(dVar.f12804p)) {
                return true;
            }
        }
        return false;
    }

    public final void x(boolean z4) {
        if (this.mItems != null && !this.mItems.isEmpty() && !z4) {
            if (!(this.f21558h == null ? true : !Z.a.f().g("pref_user_edit_modes", false) ? false : this.f21557g) && this.f21559i == C3290b.Y()) {
                return;
            }
        }
        this.f21559i = C3290b.Y();
        this.mItems = u();
    }

    public final void y(q qVar) {
        if (Z.a.f().g("pref_user_edit_modes", false)) {
            Log.d(this.TAG, "saveNewSortsModes " + Arrays.toString(p()), new Object[0]);
            z(p(), qVar);
            if (qVar != null) {
                qVar.q("pref_camera_sort_modes_key", Arrays.toString(p()));
            } else {
                q qVarF = Z.a.f();
                String string = Arrays.toString(p());
                qVarF.f();
                qVarF.q("pref_camera_sort_modes_key", string);
                qVarF.b();
            }
            this.f21557g = false;
        }
    }

    public final void z(int[] iArr, q qVar) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            sb2.append(iArr[i10]);
            if (i10 != iArr.length - 1) {
                sb2.append(ab.b);
            }
        }
        Log.d(this.TAG, Q.f("setAllSupportModeList  = ", sb2), new Object[0]);
        if (qVar != null) {
            qVar.q("all_support_mode_list", sb2.toString());
            return;
        }
        q qVarF = Z.a.f();
        String string = sb2.toString();
        qVarF.f();
        qVarF.q("all_support_mode_list", string);
        qVarF.b();
    }
}
