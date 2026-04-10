package com.android.camera.data.data;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import P5.O;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import d6.C2215h;
import defpackage.C0480;
import defpackage.C0491;
import defpackage.C0509;
import java.util.ArrayList;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static int a() {
        int iL = F3.f.T().l();
        if (iL <= 0) {
            iL = F3.f.T().x();
        }
        C0996g c0996gO = F3.f.T().O(iL);
        byte bByteValue = (c0996gO == null ? (byte) 0 : c0996gO.s()).byteValue();
        Log.d("FeatureUtil", C0644w3.i("get CvLens version from tag: ", bByteValue), new Object[0]);
        if (bByteValue != 0) {
            return bByteValue;
        }
        C3593b.C0436b.f29857a.e.getClass();
        return 0;
    }

    public static ArrayList<Integer> b() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.I6()) {
            arrayList.add(167);
        }
        if (c3593b.E1() || c3593b.D1()) {
            arrayList.add(180);
        }
        c3593b.W();
        C0491 c0491 = c3593b.e;
        if (c0491.l3()) {
            arrayList.add(169);
        }
        if (c3593b.N1()) {
            if (c3593b.w1()) {
                arrayList.add(191);
            } else {
                arrayList.add(187);
            }
        }
        c0491.getClass();
        if (c0491 instanceof C0480) {
            arrayList.add(227);
        }
        c3593b.n0();
        if (C0998h.x1()) {
            arrayList.add(171);
        }
        if (c0491.q3()) {
            arrayList.add(226);
        }
        return arrayList;
    }

    public static long c(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        long jE = Wb.f.e("camera.debug.timeDelayRecord", 0);
        if (jE > 0) {
            return jE;
        }
        long[] jArrE1 = c3593b.e.e1();
        if (jArrE1 != null && jArrE1.length != 0) {
            int i11 = i10 != 172 ? (i10 == 183 || i10 == 190) ? 1 : 2 : 0;
            if (i11 < jArrE1.length) {
                return jArrE1[i11];
            }
        }
        return 0L;
    }

    public static boolean d() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.K5() && j.y();
    }

    public static boolean e(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.e5()) {
            return C0996g.e() <= i10 || i10 == 1;
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean f() {
        return a() == 21;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean g() {
        return a() == 4;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightUW", type = 0)
    public static boolean h(int i10) {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.c5() && i10 == 173;
    }

    public static boolean i(@Nullable C0996g c0996g) {
        ArrayList arrayList;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (c0996g == null) {
            c0996g = F3.f.T().P();
        }
        if (c0996g == null) {
            arrayList = null;
        } else {
            if (c0996g.f7075C3 == null) {
                c0996g.f7075C3 = c0996g.G0(C2215h.v2);
            }
            arrayList = c0996g.f7075C3;
        }
        return arrayList != null && arrayList.size() > 1;
    }

    public static boolean j() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.H2() && j.y();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSwitchZoomButton", type = 0)
    public static boolean k() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        SparseArray<Float[]> sparseArrayX0 = c3593b.e.X0();
        return c3593b.f(false).length >= 2 || !(sparseArrayX0 == null || sparseArrayX0.get(171) == null) || c3593b.d1(171);
    }

    public static boolean l() {
        boolean z4 = C3593b.f29847h;
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        return c0491.S4() && !m() && !F3.f.T().f2680a.B() && F3.f.T().f2680a.e();
    }

    public static boolean m() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.a1() && F3.f.T().M();
    }

    public static boolean n(int i10) {
        if (i10 == 164 || i10 == 180 || i10 == 166 || i10 == 167) {
            return true;
        }
        if (i10 != 175) {
            return i10 == 176;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.d4() && O.f() && !O.g();
    }

    public static boolean o(int i10, int i11) {
        if ((i11 & 4) != 0) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h5()) {
            return (h.b1() && j.m() >= 60) ? j.e0(i10) : false;
        }
        return false;
    }

    public static boolean p() {
        int i10 = L.f15593a;
        if (i10 == 186 || i10 == 182 || i10 == 228) {
            return true;
        }
        if (i10 == 184 || i10 == 203) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        return false;
    }

    public static boolean q() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.p3() || C3290b.Z()) {
            return false;
        }
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        return c0491 instanceof C0509;
    }
}
