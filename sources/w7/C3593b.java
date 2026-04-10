package w7;

import A.C0644w3;
import Ge.a;
import P9.B;
import Wb.f;
import android.app.ActivityManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import com.android.camera.log.Log;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.util.ab;
import defpackage.C0471;
import defpackage.C0491;
import defpackage.C0527;
import defpackage.C0529;
import j6.C2797b;
import j6.C2801f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import y7.C3698a;

/* JADX INFO: renamed from: w7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3593b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f29847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f29848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f29849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f29850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet f29851l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29854f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f29852a = null;
    public Boolean b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f29853c = null;
    public Boolean d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f29855g = new a();
    public final C0491 e = Ag.a.r();

    /* JADX INFO: renamed from: w7.b$a */
    public class a extends A5.a {
        public a() {
            super(3);
        }

        @Override // A5.a
        public final Object c() {
            C3593b c3593b = C3593b.this;
            int iD1 = c3593b.e.d1();
            Log.d("DataItemFeature", C0644w3.i("TextureColorSpace: ", iD1), new Object[0]);
            int iK = c3593b.e.K();
            Log.d("DataItemFeature", C0644w3.i("DisplayColorSpace: ", iK), new Object[0]);
            int iE = f.e("persist.vendor.EnableP3ColorSpace", 1);
            Log.d("DataItemFeature", C0644w3.i("PROP_P3_ENABLED: ", iE), new Object[0]);
            if (iK != 4 || iE != 0) {
                return new a.j(iD1, iK);
            }
            Log.d("DataItemFeature", "Display P3 disabled by property", new Object[0]);
            return a.j.f3102c;
        }
    }

    /* JADX INFO: renamed from: w7.b$b, reason: collision with other inner class name */
    public static class C0436b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3593b f29857a = new C3593b();
    }

    static {
        boolean z4 = C2797b.f22983a;
        boolean z7 = false;
        f29847h = z4 && C2797b.f23009y;
        f29848i = z4 && C2797b.f23008x;
        if (z4 && C2797b.f23007w) {
            z7 = true;
        }
        f29849j = z7;
        C3593b c3593b = C0436b.f29857a;
        int i10 = c3593b.a1() ? 2 : 1;
        int iA1 = c3593b.e.a1();
        if (iA1 >= 0) {
            i10 = iA1;
        }
        f29850k = i10;
        f29851l = new HashSet(Arrays.asList(182, Integer.valueOf(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR), 186, 163, 224));
    }

    public static boolean B() {
        if (Ag.a.b == null) {
            Ag.a.r();
        }
        return Ag.a.b.booleanValue();
    }

    public static boolean F() {
        return C2797b.f23005u && !C3594c.d;
    }

    public static boolean G() {
        return C3594c.d() || C3594c.c();
    }

    public static boolean J() {
        return C2797b.f23003s.equals("LCC") && !C2797b.f23004t;
    }

    public static boolean P() {
        C3593b c3593b = C0436b.f29857a;
        return c3593b.y0() || c3593b.e.J3();
    }

    public static boolean T() {
        return C3594c.f29859c || C3594c.d();
    }

    public static boolean Z() {
        return d0() || f.c("ro.vendor.audio.unite.record.type", false);
    }

    public static boolean d0() {
        return f.e("ro.vendor.audio.zoom.type", 0) == 2;
    }

    public static int g() {
        if (C3594c.f29863i) {
            return 8;
        }
        return C0436b.f29857a.U() ? 64 : 16;
    }

    public static boolean i1() {
        return C2797b.f23002r.equals("WestCoast");
    }

    public static boolean j1() {
        return C2797b.f23002r.equals("WestCoast3");
    }

    public static Size l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf(58) + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        String[] strArrSplit = strSubstring.replace(" ", "").split("x");
        if (strArrSplit.length >= 2) {
            return new Size(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
        }
        return null;
    }

    public static C3593b s() {
        return C0436b.f29857a;
    }

    public static boolean t() {
        return f29850k <= 2;
    }

    public static boolean u() {
        return f29850k >= 3;
    }

    public static boolean x0() {
        C0436b.f29857a.w();
        return C2797b.f22978V == 3;
    }

    public final void A() {
        this.e.getClass();
    }

    public final void A0() {
        this.e.getClass();
    }

    public final boolean A1() {
        return C3594c.f29863i && this.e.C6();
    }

    public final boolean B0() {
        return this.e.V0() == 4;
    }

    public final boolean B1() {
        return C3594c.f29863i && this.e.D6();
    }

    public final void C() {
        this.e.getClass();
    }

    public final boolean C0() {
        return this.e.V0() == 2;
    }

    public final void C1() {
        this.e.getClass();
    }

    public final void D() {
        this.e.getClass();
    }

    public final boolean D0() {
        return this.e.V0() == 3;
    }

    public final boolean D1() {
        boolean z4 = C3594c.f29859c;
        C0491 c0491 = this.e;
        if (z4 && c0491.A1()) {
            return true;
        }
        return c0491.J6() && c0491.A1();
    }

    public final void E() {
        this.e.getClass();
    }

    public final boolean E0() {
        return z1() == 4;
    }

    public final boolean E1() {
        C0491 c0491 = this.e;
        return c0491.I6() && c0491.J6();
    }

    public final boolean F0() {
        return (C3594c.f29863i && this.e.S3()) || C3594c.f29866l;
    }

    public final boolean F1() {
        return C3594c.f29863i && C2801f.f23014a >= 6 && this.e.K6();
    }

    public final boolean G0() {
        return this.e.Z3() && C2797b.f22966I && x();
    }

    public final void G1() {
        this.e.R6();
    }

    public final void H() {
        this.e.getClass();
    }

    public final boolean H0() {
        return this.e.a4() && !f.c("ro.vendor.audio.us.proximity", false);
    }

    public final boolean H1() {
        if (!C3594c.f29863i) {
            return false;
        }
        this.e.getClass();
        return false;
    }

    public final void I() {
        this.e.getClass();
    }

    public final void I0() {
        this.e.getClass();
    }

    public final boolean I1() {
        long j10 = C2801f.f23014a;
        C0491 c0491 = this.e;
        return j10 < 6 ? c0491.T6() : c0491.S6();
    }

    public final boolean J0() {
        C0491 c0491 = this.e;
        return c0491.b() && c0491.c4();
    }

    public final boolean J1() {
        return this.e.Z0().equals("tele");
    }

    public final boolean K() {
        if (this.f29852a == null) {
            boolean z4 = true;
            if (!((ActivityManager) Global.getApplication().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY)).isLowRamDevice()) {
                if (this.b == null) {
                    int iE = f.e("ro.config.low_ram.threshold_gb", 0);
                    int i10 = C2801f.f23015c;
                    this.b = Boolean.valueOf(i10 > 0 && i10 <= iE);
                }
                if (!this.b.booleanValue()) {
                    z4 = false;
                }
            }
            this.f29852a = Boolean.valueOf(z4);
        }
        return this.f29852a.booleanValue();
    }

    public final boolean K0() {
        return this.e.d4();
    }

    public final boolean K1(int i10, int i11) {
        if (C3594c.c()) {
            return true;
        }
        C0491 c0491 = this.e;
        if (c0491.u1()) {
            return true;
        }
        return c0491.b7().contains(Integer.valueOf((i10 << 8) | i11));
    }

    public final boolean L() {
        return C3594c.f29863i && this.e.a2();
    }

    public final boolean L0() {
        C0491 c0491 = this.e;
        c0491.getClass();
        return c0491 instanceof C0529;
    }

    public final boolean L1() {
        return this.e.Z0().equals("ultra_tele");
    }

    public final boolean M() {
        return C3594c.f29863i && this.e.b2();
    }

    public final boolean M0() {
        C0491 c0491 = this.e;
        c0491.getClass();
        return c0491 instanceof C0527;
    }

    public final boolean M1() {
        int i10 = C2797b.f22962E;
        if (i10 != 1) {
            return this.e.e7() && i10 != -1;
        }
        Log.d("DataItemFeature", "supportVideoSAT: debug prop force true", new Object[0]);
        return true;
    }

    public final boolean N() {
        C0491 c0491 = this.e;
        return c0491.M3() && c0491.c2();
    }

    public final boolean N0() {
        if (C2797b.b() || C2797b.c()) {
            return this.e.v4();
        }
        return false;
    }

    public final boolean N1() {
        String strO = this.e.o();
        if (TextUtils.isEmpty(strO)) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        if (!strO.toLowerCase(locale).contains(":")) {
            return Boolean.parseBoolean(strO);
        }
        String[] strArrSplit = strO.toLowerCase(locale).split(":");
        if (strArrSplit.length > 0) {
            return Boolean.parseBoolean(strArrSplit[0]);
        }
        return false;
    }

    public final boolean O() {
        if (g0()) {
            return f1() || e1() || this.e.X5() == 1;
        }
        return false;
    }

    public final boolean O0() {
        t0();
        C0491 c0491 = this.e;
        c0491.getClass();
        return ((c0491 instanceof C0471) && C3594c.d()) || C3594c.c();
    }

    public final boolean O1() {
        C0491 c0491 = this.e;
        return c0491.u0() > 0 || c0491.T() > 0;
    }

    public final boolean P0() {
        return this.e.y4() && x();
    }

    public final void Q() {
        this.e.getClass();
    }

    public final boolean Q0() {
        C0491 c0491 = this.e;
        return c0491.z4() && c0491.A4();
    }

    public final boolean R() {
        return C3594c.f29863i && this.e.u2();
    }

    public final boolean R0(boolean z4) {
        int iU6 = this.e.U6();
        return iU6 == 3 || (z4 && (iU6 & 1) > 0) || (!z4 && (iU6 & 2) > 0);
    }

    public final boolean S() {
        return this.e.Q0() == C0491.a.f30823a;
    }

    public final void S0() {
        this.e.getClass();
    }

    public final void T0() {
        this.e.getClass();
    }

    public final boolean U() {
        return C3594c.f29864j && this.e.z2();
    }

    public final void U0() {
        this.e.getClass();
    }

    public final boolean V() {
        return androidx.concurrent.futures.a.j(this.e.Q5(), Locale.ENGLISH, ":", "MACRO");
    }

    public final void V0() {
        this.e.getClass();
    }

    public final void W() {
        this.e.getClass();
    }

    public final boolean W0() {
        return ((a.j) this.f29855g.d()).f3103a == Ge.a.b;
    }

    public final boolean X() {
        return this.e.F2();
    }

    public final boolean X0() {
        C0491 c0491 = this.e;
        return c0491.P4() && c0491.Y4();
    }

    public final boolean Y() {
        this.e.M3();
        return false;
    }

    public final boolean Y0() {
        return this.e.n1() > 0;
    }

    public final void Z0() {
        this.e.getClass();
    }

    public final boolean a() {
        return !C3594c.e && this.e.a();
    }

    public final void a0() {
        this.e.getClass();
    }

    public final boolean a1() {
        return this.e.X4() && C2797b.f22962E != -1;
    }

    public final SparseArray<C3698a> b() {
        this.e.getClass();
        return null;
    }

    public final boolean b0() {
        return D.a.b() && this.e.L2();
    }

    public final boolean b1(int i10) {
        C0491 c0491 = this.e;
        if (i10 == 0) {
            c0491.getClass();
            return false;
        }
        c0491.getClass();
        return false;
    }

    public final List<Float> c() {
        Float[] fArrD0 = this.e.d0();
        return (fArrD0 == null || fArrD0.length == 0) ? new ArrayList() : Arrays.asList(fArrD0);
    }

    public final void c0() {
        if (D.a.b()) {
            this.e.getClass();
        }
    }

    public final boolean c1() {
        return this.e.b5();
    }

    public final int[] d() {
        this.e.getClass();
        return new int[]{100, 50, 1024, 5};
    }

    public final boolean d1(int i10) {
        Map<Integer, SparseArray<String[]>> mapB1 = this.e.b1();
        if (mapB1 != null) {
            if (((HashMap) mapB1).containsKey(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        this.e.getClass();
    }

    public final boolean e0() {
        return D.a.b() && !this.e.L2();
    }

    public final boolean e1() {
        return g0() && this.e.X5() == 4;
    }

    @Deprecated
    public final int[] f(boolean z4) {
        C0491 c0491 = this.e;
        if (z4) {
            c0491.getClass();
            return new int[][]{new int[]{0}, new int[]{0}}[1];
        }
        c0491.getClass();
        return new int[][]{new int[]{0}, new int[]{0}}[0];
    }

    public final boolean f0() {
        long j10 = C2801f.f23014a;
        C0491 c0491 = this.e;
        return j10 < 4 ? c0491.U2() : c0491.T2();
    }

    public final boolean f1() {
        if (!g0()) {
            return false;
        }
        C0491 c0491 = this.e;
        return c0491.X5() == 2 || c0491.X5() == 3;
    }

    public final boolean g0() {
        return (C3594c.f29867m || this.e.X5() == -1) ? false : true;
    }

    public final boolean g1() {
        return androidx.concurrent.futures.a.j(this.e.Q5(), Locale.ENGLISH, ":", "ULTRA_WIDE");
    }

    public final int h() {
        int iE = f.e("screen_light_delay_time", 0);
        return iE != 0 ? iE : this.e.J0();
    }

    public final void h0() {
        this.e.getClass();
    }

    public final boolean h1() {
        this.e.l3();
        return false;
    }

    public final int i() {
        int i10 = this.f29854f;
        if (i10 != 0) {
            return i10;
        }
        this.f29854f = 35;
        b();
        return this.f29854f;
    }

    public final boolean i0() {
        return this.e.Q0() == C0491.a.f30824c;
    }

    public final Range<Long> j(int i10) {
        int i11;
        try {
        } catch (Exception unused) {
            Log.e("DataItemFeature", "Error for exposure time config, please double check !!!", new Object[0]);
        }
        for (String str : this.e.S0().split(";")) {
            String[] strArrSplit = str.split(":");
            if (i10 == Integer.parseInt(strArrSplit[0])) {
                return new Range<>(Long.valueOf(Long.parseLong(strArrSplit[1])), Long.valueOf(Long.parseLong(strArrSplit[2])));
            }
            Log.e("DataItemFeature", "Mismatch for exposure time config, please double check !!!", new Object[0]);
            return new Range<>(250000L, 33300000L);
        }
        Log.e("DataItemFeature", "Mismatch for exposure time config, please double check !!!", new Object[0]);
        return new Range<>(250000L, 33300000L);
    }

    public final boolean j0() {
        return Ec.a.o() && x();
    }

    public final int[] k() {
        this.e.getClass();
        return new int[]{0};
    }

    public final void k0() {
        this.e.getClass();
    }

    public final boolean k1() {
        return (this.e.P5() || y0() || C2801f.f23014a >= 4) ? false : true;
    }

    public final boolean l0() {
        return this.e.L() > 0;
    }

    public final boolean l1() {
        return this.e.n5() && C2801f.f23014a < 6;
    }

    public final String m() {
        String strK1 = this.e.k1();
        if (TextUtils.isEmpty(strK1)) {
            return null;
        }
        return strK1;
    }

    public final boolean m0() {
        return this.e.L() == 2;
    }

    public final boolean m1() {
        boolean zF = C3594c.f();
        C0491 c0491 = this.e;
        if (zF) {
            c0491.getClass();
        }
        return c0491.Z2();
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String[] n() {
        int i10;
        i10 = 4;
        SparseArray<String[]> sparseArrayD = this.e.d();
        String str = C3594c.f29858a;
        str.getClass();
        switch (str) {
            case "aurora":
            case "shennong":
                if (C3594c.f29862h.contains("Ti")) {
                    i10 = 3;
                    break;
                } else {
                    i10 = -1;
                    break;
                }
                break;
            case "breeze":
            case "spring":
            case "air":
            case "sky":
            case "blue":
            case "dizi":
            case "gale":
            case "gust":
            case "lake":
            case "ruan":
            case "warm":
            case "creek":
            case "flame":
            case "flute":
                if (!Build.PRODUCT.contains("_p")) {
                    i10 = -1;
                    break;
                }
                break;
            case "miro":
                if (!Build.MODEL.contains("24127RK2CC")) {
                    i10 = -1;
                    break;
                }
                break;
            case "moon":
                String str2 = Build.PRODUCT;
                if (!str2.contains("_p")) {
                    if (!str2.contains("_r_")) {
                        i10 = -1;
                    }
                    break;
                }
                break;
            case "pond":
                if (!Build.PRODUCT.contains("_y")) {
                    i10 = -1;
                    break;
                }
                break;
            case "manet":
                if (!C3594c.f29862h.contains("ALSC")) {
                    i10 = -1;
                    break;
                }
                break;
            case "tides":
                if (!Build.PRODUCT.contains("_r")) {
                    i10 = -1;
                    break;
                }
                break;
            default:
                i10 = -1;
                break;
        }
        return (i10 == -1 || sparseArrayD.get(i10) == null) ? (!C3594c.f() || sparseArrayD.get(2) == null) ? (x() || sparseArrayD.get(1) == null) ? sparseArrayD.get(0) != null ? sparseArrayD.get(0) : new String[3] : sparseArrayD.get(1) : sparseArrayD.get(2) : sparseArrayD.get(i10);
    }

    public final void n0() {
        this.e.getClass();
    }

    public final boolean n1() {
        C0491 c0491 = this.e;
        return c0491.M5() && ((C3594c.e() && f.b("ro.miui.region", "CN").endsWith("IN")) || C3594c.b()) && (c0491.J3() || c0491.P5());
    }

    public final String o() {
        String[] strArrN = n();
        if (strArrN.length > 2) {
            return strArrN[2];
        }
        return null;
    }

    public final boolean o0() {
        if (!O0()) {
            v();
            w();
            if (!this.e.f3()) {
                return false;
            }
        }
        return true;
    }

    public final boolean o1() {
        return this.e.O5() && !y0() && C3594c.f29864j;
    }

    public final String p() {
        return n()[0];
    }

    public final boolean p0() {
        long j10 = C2801f.f23014a;
        C0491 c0491 = this.e;
        return (j10 >= 4 || x()) ? c0491.h3() : c0491.i3();
    }

    public final boolean p1() {
        C0491 c0491 = this.e;
        return c0491.b6() && c0491.c6();
    }

    public final String q() {
        return n()[1];
    }

    public final boolean q0() {
        C0491 c0491 = this.e;
        return c0491.l3() && c0491.m3();
    }

    public final boolean q1() {
        if (!C3594c.f29863i) {
            return false;
        }
        this.e.getClass();
        return false;
    }

    public final boolean r() {
        return (this.e.s2() & 1) > 0;
    }

    public final boolean r0() {
        C0491 c0491 = this.e;
        return c0491.l3() && c0491.n3();
    }

    public final boolean r1() {
        int iM6 = this.e.m6();
        return (iM6 & 2) > 0 && (iM6 & 1) > 0;
    }

    public final void s0() {
        this.e.getClass();
    }

    public final String s1() {
        this.e.getClass();
        return B.g(-1898253120, "");
    }

    public final void t0() {
        this.e.getClass();
    }

    public final boolean t1() {
        int[] iArr;
        String strY = this.e.Y();
        if (TextUtils.isEmpty(strY)) {
            iArr = new int[0];
        } else {
            String[] strArrSplit = strY.split(ab.b);
            int[] iArr2 = new int[strArrSplit.length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                iArr2[i10] = Integer.parseInt(strArrSplit[i10]);
            }
            iArr = iArr2;
        }
        return iArr.length > 0;
    }

    public final boolean u0() {
        return this.e.D3() && x();
    }

    public final boolean u1() {
        return this.e.s6() || C2797b.f22977U;
    }

    public final void v() {
        this.e.getClass();
    }

    public final boolean v0() {
        if (!w0() && !x0()) {
            return false;
        }
        this.e.getClass();
        return true;
    }

    public final boolean v1() {
        return this.e.U1() && !C2797b.f23002r.equals("NoMadrid");
    }

    public final void w() {
        this.e.getClass();
    }

    public final boolean w0() {
        C0436b.f29857a.w();
        return this.e.E3() || C2797b.f22978V == 2;
    }

    public final boolean w1() {
        return this.e.a0() != -1;
    }

    public final boolean x() {
        if (C3594c.f29867m) {
            return false;
        }
        w();
        v();
        return true;
    }

    public final boolean x1() {
        return this.e.v6() || C2797b.f22976T;
    }

    public final boolean y() {
        if (!x()) {
            if (C2797b.f22985b0.contains(!TextUtils.isEmpty(C2797b.f22987c0) ? C2797b.f22987c0 : Locale.getDefault().getCountry())) {
                return true;
            }
        }
        return false;
    }

    public final boolean y0() {
        if (this.f29853c == null) {
            boolean z4 = true;
            if (!f.c("camera.debug.mivi2", this.e.I3()) && f.e("persist.vendor.camera.mivi.version", 1) != 2) {
                z4 = false;
            }
            this.f29853c = Boolean.valueOf(z4);
        }
        return this.f29853c.booleanValue();
    }

    public final String y1() {
        long j10 = C2801f.f23014a;
        C0491 c0491 = this.e;
        return j10 < 6 ? c0491.z6() : c0491.y6();
    }

    public final void z() {
        this.e.getClass();
    }

    public final void z0() {
        this.e.M3();
    }

    public final int z1() {
        int i10 = C2797b.f23010z;
        int iA6 = x() ? this.e.A6() : 0;
        if (i10 <= -1) {
            return iA6;
        }
        if (i10 > 2) {
            return Math.min(i10, 4);
        }
        if (i10 == 0) {
            return 0;
        }
        return iA6;
    }
}
