package defpackage;

import A.O;
import P9.B;
import Wb.f;
import android.os.Build;
import android.util.Range;
import android.util.SparseArray;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: 炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0491 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f30822a = {-18, -12, -6, 0, 0, 0, 0, 0};
    public static final int[] b = {-18, -12, -6, 0, 6, 6, 6, 6};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: 炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30823a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30824c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("BACK", 0);
            f30823a = aVar;
            a aVar2 = new a("FRONT", 1);
            b = aVar2;
            a aVar3 = new a("ALL", 2);
            f30824c = aVar3;
            a aVar4 = new a("NONE", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public int A() {
        return 0;
    }

    public int[] A0() {
        return null;
    }

    public boolean A1() {
        return this instanceof C0480;
    }

    public boolean A2() {
        return this instanceof C0474;
    }

    public boolean A3() {
        return this instanceof C0474;
    }

    public boolean A4() {
        return this instanceof C0480;
    }

    public int A5() {
        return 60;
    }

    public int A6() {
        return 0;
    }

    @Deprecated
    public String B() {
        return B.g(-1898253120, "\uf4f4\uf4ee\uf4f0");
    }

    public int B0() {
        return 5;
    }

    public boolean B1() {
        return true;
    }

    public boolean B2() {
        return this instanceof C0526;
    }

    public boolean B3() {
        return !(this instanceof C0523);
    }

    public boolean B4() {
        return this instanceof C0480;
    }

    public int B5() {
        return 180;
    }

    public boolean B6() {
        return this instanceof C0474;
    }

    public int[] C() {
        return null;
    }

    public int C0() {
        return B0();
    }

    public boolean C1() {
        return this instanceof C0523;
    }

    public boolean C2() {
        return this instanceof C0497;
    }

    public boolean C3() {
        return this instanceof C0474;
    }

    public boolean C4() {
        return this instanceof C0497;
    }

    public int C5() {
        return 0;
    }

    public boolean C6() {
        return this instanceof C0526;
    }

    public int D() {
        return 50;
    }

    public int D0() {
        return -1;
    }

    public boolean D1() {
        return this instanceof C0523;
    }

    public boolean D2() {
        return this instanceof C0472;
    }

    public boolean D3() {
        return this instanceof C0497;
    }

    public boolean D4() {
        return this instanceof C0527;
    }

    public boolean D5() {
        return this instanceof C0523;
    }

    public boolean D6() {
        return this instanceof C0526;
    }

    public int E() {
        return 7;
    }

    public float[] E0() {
        return new float[]{0.5f, 1.0f, 2.0f, 5.0f, 10.0f, 15.0f, 50.0f, 125.0f};
    }

    public boolean E1() {
        return this instanceof C0523;
    }

    public boolean E2() {
        return !(this instanceof C0474);
    }

    public boolean E3() {
        return true;
    }

    public boolean E4() {
        return !(this instanceof C0472);
    }

    public boolean E5() {
        return this instanceof C0474;
    }

    public boolean E6() {
        return this instanceof C0474;
    }

    public int F() {
        return 0;
    }

    public float[] F0() {
        return new float[]{0.0f, 126.0f, 253.0f, 420.0f, 547.0f, 621.0f, 840.0f, 1000.0f};
    }

    public boolean F1() {
        return true;
    }

    public boolean F2() {
        return this instanceof C0497;
    }

    public boolean F3() {
        return true;
    }

    public boolean F4() {
        return this instanceof C0527;
    }

    public int F5() {
        return 1;
    }

    public boolean F6() {
        return this instanceof C0523;
    }

    public int[] G() {
        return new int[]{-6, 0, 6};
    }

    public int G0() {
        return 1;
    }

    public boolean G1() {
        return true;
    }

    public boolean G2() {
        return this instanceof C0526;
    }

    public boolean G3() {
        return true;
    }

    public boolean G4() {
        return !(this instanceof C0474);
    }

    public int G5() {
        return 12;
    }

    public boolean G6() {
        return this instanceof C0472;
    }

    public int[] H() {
        return new int[]{167, 162, 163, 171, 186, 254};
    }

    public int H0() {
        return 0;
    }

    public boolean H1() {
        return this instanceof C0527;
    }

    public boolean H2() {
        return false;
    }

    public boolean H3() {
        return this instanceof C0509;
    }

    public boolean H4() {
        return this instanceof C0474;
    }

    public int H5() {
        return 1;
    }

    public int H6() {
        return 12;
    }

    public int I() {
        return 6;
    }

    public int I0() {
        return 0;
    }

    public boolean I1() {
        return this instanceof C0523;
    }

    public boolean I2() {
        return this instanceof C0497;
    }

    public boolean I3() {
        return this instanceof C0497;
    }

    public boolean I4() {
        return this instanceof C0527;
    }

    public boolean I5() {
        return this instanceof C0472;
    }

    public boolean I6() {
        return !(this instanceof C0479);
    }

    public int J() {
        return 0;
    }

    public int J0() {
        return 0;
    }

    public boolean J1() {
        return this instanceof C0474;
    }

    public boolean J2() {
        return !(this instanceof C0527);
    }

    public boolean J3() {
        return false;
    }

    public boolean J4() {
        return this instanceof C0472;
    }

    public int J5() {
        return Integer.MAX_VALUE;
    }

    public boolean J6() {
        return this instanceof C0497;
    }

    public int K() {
        return 0;
    }

    public int K0() {
        return 0;
    }

    public boolean K1() {
        return this instanceof C0472;
    }

    public boolean K2() {
        return this instanceof C0497;
    }

    public boolean K3() {
        return true;
    }

    public boolean K4() {
        return this instanceof C0497;
    }

    public boolean K5() {
        return false;
    }

    public boolean K6() {
        return false;
    }

    public int L() {
        return 0;
    }

    public int L0() {
        return 1;
    }

    public boolean L1() {
        return this instanceof C0472;
    }

    public boolean L2() {
        return this instanceof C0480;
    }

    public boolean L3() {
        return this instanceof C0472;
    }

    public boolean L4() {
        return !(this instanceof C0474);
    }

    public boolean L5() {
        return this instanceof C0497;
    }

    public boolean L6() {
        return this instanceof C0526;
    }

    public int M() {
        return 1000;
    }

    public Range<Float> M0() {
        return null;
    }

    public boolean M1() {
        return this instanceof C0472;
    }

    public boolean M2() {
        return !(this instanceof C0474);
    }

    public boolean M3() {
        return this instanceof C0497;
    }

    @Deprecated
    public boolean M4() {
        return this instanceof C0497;
    }

    public boolean M5() {
        return this instanceof C0497;
    }

    public boolean M6() {
        return !(this instanceof C0474);
    }

    public String N() {
        return B.g(-1898253120, "\uf4f1\uf4f2\uf4f0");
    }

    public int N0() {
        return 3;
    }

    public boolean N1() {
        return this instanceof C0479;
    }

    public boolean N2() {
        return this instanceof C0527;
    }

    public boolean N3() {
        return this instanceof C0527;
    }

    public boolean N4() {
        return this instanceof C0497;
    }

    public boolean N5() {
        return this instanceof C0474;
    }

    public boolean N6() {
        return this instanceof C0474;
    }

    public int O() {
        return -1;
    }

    public Float[] O0() {
        return new Float[]{Float.valueOf(5.0f), Float.valueOf(20.0f), Float.valueOf(30.0f), Float.valueOf(40.0f), Float.valueOf(50.0f), Float.valueOf(60.0f)};
    }

    public boolean O1() {
        return false;
    }

    public boolean O2() {
        return this instanceof C0497;
    }

    public boolean O3() {
        return !(this instanceof C0523);
    }

    public boolean O4() {
        return this instanceof C0480;
    }

    public boolean O5() {
        return this instanceof C0474;
    }

    public boolean O6() {
        return !(this instanceof C0472);
    }

    public int P() {
        return 120;
    }

    public int[] P0(boolean z4) {
        return z4 ? f30822a : b;
    }

    public boolean P1() {
        return false;
    }

    public boolean P2() {
        return !(this instanceof C0479);
    }

    public boolean P3() {
        return true;
    }

    @Deprecated
    public boolean P4() {
        return false;
    }

    public boolean P5() {
        return this instanceof C0474;
    }

    public boolean P6() {
        return this instanceof C0474;
    }

    public int Q() {
        return 30;
    }

    public a Q0() {
        return a.d;
    }

    public boolean Q1() {
        return this instanceof C0523;
    }

    public boolean Q2() {
        return true;
    }

    public boolean Q3() {
        return this instanceof C0474;
    }

    public boolean Q4() {
        return this instanceof C0529;
    }

    public String Q5() {
        return B.g(-1898253120, "");
    }

    public boolean Q6() {
        return this instanceof C0472;
    }

    public int[] R() {
        return null;
    }

    public String R0() {
        return B.g(-1898253120, "");
    }

    public boolean R1() {
        return !(this instanceof C0527);
    }

    public boolean R2() {
        return this instanceof C0472;
    }

    public boolean R3() {
        return this instanceof C0523;
    }

    public boolean R4() {
        return this instanceof C0474;
    }

    public int R5() {
        return 0;
    }

    public boolean R6() {
        return this instanceof C0523;
    }

    public String S() {
        return B.g(-1898253120, "\uf4f2\uf4ee\uf4f0");
    }

    public String S0() {
        return B.g(-1898253120, "\uf4f1\uf4f6\uf4f7\uf4fa\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4fa\uf4f3\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4fb\uf4f1\uf4f8\uf4f0\uf4fa\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4fa\uf4f1\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4fb\uf4f1\uf4f6\uf4f4\uf4fa\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4fa\uf4f1\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4fb\uf4f1\uf4f6\uf4f9\uf4fa\uf4f2\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4fa\uf4f3\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0");
    }

    public boolean S1() {
        return this instanceof C0523;
    }

    public boolean S2() {
        return this instanceof C0472;
    }

    public boolean S3() {
        return false;
    }

    public boolean S4() {
        return true;
    }

    public boolean S5() {
        return false;
    }

    public boolean S6() {
        return true;
    }

    public short T() {
        return EnumC0466.b.f30815a;
    }

    public int[] T0() {
        return new int[]{0};
    }

    public boolean T1() {
        return false;
    }

    public boolean T2() {
        return !(this instanceof C0474);
    }

    public boolean T3() {
        return false;
    }

    public boolean T4() {
        return this instanceof C0474;
    }

    public boolean T5() {
        return this instanceof C0474;
    }

    public boolean T6() {
        return S6();
    }

    public int U() {
        return e0();
    }

    public int U0() {
        return 4;
    }

    public boolean U1() {
        return this instanceof C0480;
    }

    public boolean U2() {
        return !(this instanceof C0474);
    }

    public boolean U3() {
        return this instanceof C0523;
    }

    public boolean U4() {
        return true;
    }

    public boolean U5() {
        return this instanceof C0523;
    }

    public int U6() {
        return 3;
    }

    public int V() {
        return 2;
    }

    public int V0() {
        return 0;
    }

    public boolean V1() {
        return this instanceof C0480;
    }

    public boolean V2() {
        return this instanceof C0472;
    }

    @ChecksSdkIntAtLeast(api = 35)
    public boolean V3() {
        return Build.VERSION.SDK_INT > 34;
    }

    public boolean V4() {
        return this instanceof C0527;
    }

    public boolean V5() {
        return this instanceof C0474;
    }

    public boolean V6() {
        return this instanceof C0523;
    }

    public String W() {
        return B.g(-1898253120, "\uf4af\uf4a6\uf4a6");
    }

    public int W0() {
        return 0;
    }

    public boolean W1() {
        return this instanceof C0497;
    }

    public boolean W2() {
        return true;
    }

    public boolean W3() {
        return false;
    }

    public boolean W4() {
        return !(this instanceof C0479);
    }

    public boolean W5() {
        return this instanceof C0497;
    }

    public boolean W6() {
        return this instanceof C0523;
    }

    public int X() {
        return 3;
    }

    public SparseArray<Float[]> X0() {
        return null;
    }

    public boolean X1() {
        return this instanceof C0497;
    }

    public boolean X2() {
        return true;
    }

    public boolean X3() {
        return this instanceof C0472;
    }

    public boolean X4() {
        return this instanceof C0472;
    }

    public int X5() {
        return -1;
    }

    public boolean X6() {
        return this instanceof C0527;
    }

    public String Y() {
        return B.g(-1898253120, "");
    }

    public SparseArray<SparseArray<Float[]>> Y0() {
        return null;
    }

    public boolean Y1() {
        return this instanceof C0472;
    }

    public boolean Y2() {
        return false;
    }

    public boolean Y3() {
        return this instanceof C0497;
    }

    public boolean Y4() {
        return !(this instanceof C0474);
    }

    public boolean Y5() {
        return !(this instanceof C0472);
    }

    public boolean Y6() {
        return !(this instanceof C0518);
    }

    public HashMap<String, Object> Z() {
        return null;
    }

    public String Z0() {
        return B.g(-1898253120, "");
    }

    public boolean Z1() {
        return false;
    }

    public boolean Z2() {
        return this instanceof C0474;
    }

    public boolean Z3() {
        return this instanceof C0527;
    }

    public boolean Z4() {
        return this instanceof C0474;
    }

    public boolean Z5() {
        return this instanceof C0509;
    }

    public boolean Z6() {
        return this instanceof C0497;
    }

    public boolean a() {
        return this instanceof C0474;
    }

    public int a0() {
        return -1;
    }

    public int a1() {
        return -1;
    }

    public boolean a2() {
        return this instanceof C0526;
    }

    public boolean a3() {
        return false;
    }

    public boolean a4() {
        return !(this instanceof C0523);
    }

    public boolean a5() {
        return this instanceof C0474;
    }

    public boolean a6() {
        return this instanceof C0523;
    }

    public boolean a7() {
        return this instanceof C0474;
    }

    public boolean b() {
        return this instanceof C0527;
    }

    public int b0() {
        return -1;
    }

    public Map<Integer, SparseArray<String[]>> b1() {
        return null;
    }

    public boolean b2() {
        return false;
    }

    public boolean b3() {
        return this instanceof C0480;
    }

    public boolean b4() {
        return this instanceof C0497;
    }

    public boolean b5() {
        return this instanceof C0497;
    }

    public boolean b6() {
        return this instanceof C0497;
    }

    public ArrayList b7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(2108);
        arrayList.add(2168);
        arrayList.add(768280);
        arrayList.add(768286);
        return arrayList;
    }

    public long c() {
        return 0L;
    }

    public String[] c0() {
        return new String[]{B.g(-1898253120, "\uf4f2\uf4f8"), B.g(-1898253120, "\uf4f3\uf4f5")};
    }

    public SparseArray<SparseArray<Float[]>> c1() {
        return null;
    }

    public boolean c2() {
        return true;
    }

    public boolean c3() {
        return this instanceof C0480;
    }

    public boolean c4() {
        return this instanceof C0527;
    }

    public boolean c5() {
        return this instanceof C0527;
    }

    public boolean c6() {
        return this instanceof C0518;
    }

    public boolean c7() {
        return this instanceof C0497;
    }

    public SparseArray<String[]> d() {
        return new SparseArray<>(0);
    }

    public Float[] d0() {
        return null;
    }

    public int d1() {
        return 0;
    }

    public boolean d2() {
        return this instanceof C0474;
    }

    public boolean d3() {
        return this instanceof C0474;
    }

    public boolean d4() {
        return this instanceof C0518;
    }

    public boolean d5() {
        return this instanceof C0474;
    }

    public SparseArray<Integer[]> d6() {
        SparseArray<Integer[]> sparseArray = new SparseArray<>(2);
        sparseArray.put(163, new Integer[]{19});
        sparseArray.put(173, new Integer[]{19});
        return sparseArray;
    }

    public boolean d7() {
        return this instanceof C0472;
    }

    public String e() {
        return B.g(-1898253120, "\uf4f1");
    }

    public int e0() {
        return 10;
    }

    public long[] e1() {
        return null;
    }

    public boolean e2() {
        return false;
    }

    public boolean e3() {
        return this instanceof C0500;
    }

    public boolean e4() {
        return this instanceof C0474;
    }

    public boolean e5() {
        return this instanceof C0497;
    }

    public boolean e6() {
        return false;
    }

    public boolean e7() {
        return this instanceof C0472;
    }

    public String f() {
        return B.g(-1898253120, "\uf4f6");
    }

    public int[] f0() {
        return null;
    }

    public float f1() {
        return -1.5f;
    }

    public boolean f2() {
        return this instanceof C0523;
    }

    public boolean f3() {
        return !(this instanceof C0523);
    }

    public boolean f4() {
        return this instanceof C0529;
    }

    public boolean f5() {
        return this instanceof C0480;
    }

    public boolean f6() {
        return this instanceof C0509;
    }

    public String f7() {
        return B.g(-1898253120, "");
    }

    public boolean g() {
        return this instanceof C0474;
    }

    @Deprecated
    public float g0() {
        return 12.0f;
    }

    public int g1() {
        return -1;
    }

    public boolean g2() {
        return !(this instanceof C0472);
    }

    public boolean g3() {
        return !(this instanceof C0523);
    }

    public boolean g4() {
        return !(this instanceof C0472);
    }

    public boolean g5() {
        return true;
    }

    public boolean g6() {
        return this instanceof C0472;
    }

    public boolean g7() {
        return this instanceof C0472;
    }

    public boolean h() {
        return false;
    }

    public HashMap h0() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f3\uf4f7\uf4f9\uf4f8\uf4f4\uf4f0"));
        Locale locale = Locale.ENGLISH;
        HashMap mapE = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{4, 30, 5, B.g(-1898253120, "")}, map, map2);
        mapE.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f0\uf4f7\uf4f8\uf4f0\uf4f0\uf4f0\uf4f0"));
        HashMap mapE2 = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{5, 30, 5, B.g(-1898253120, "")}, map, mapE);
        mapE2.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f5\uf4f4\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0"));
        HashMap mapE3 = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{6, 30, 5, B.g(-1898253120, "")}, map, mapE2);
        mapE3.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f3\uf4f8\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0"));
        map.put(String.format(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), 8, 30, 5, B.g(-1898253120, "")), mapE3);
        return map;
    }

    public int h1() {
        return 0;
    }

    @Deprecated
    public boolean h2() {
        return false;
    }

    public boolean h3() {
        return !(this instanceof C0523);
    }

    public boolean h4() {
        return this instanceof C0472;
    }

    public boolean h5() {
        return this instanceof C0497;
    }

    public boolean h6() {
        return this instanceof C0523;
    }

    public boolean h7() {
        return this instanceof C0474;
    }

    public boolean i() {
        return this instanceof C0509;
    }

    public HashMap i0() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f3\uf4f7\uf4f9\uf4f8\uf4f4\uf4f0"));
        Locale locale = Locale.ENGLISH;
        HashMap mapE = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{4, 30, 5, B.g(-1898253120, "")}, map, map2);
        mapE.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f0\uf4f7\uf4f8\uf4f0\uf4f0\uf4f0\uf4f0"));
        HashMap mapE2 = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{5, 30, 5, B.g(-1898253120, "")}, map, mapE);
        mapE2.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f5\uf4f4\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0"));
        HashMap mapE3 = O.e(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), new Object[]{6, 30, 5, B.g(-1898253120, "")}, map, mapE2);
        mapE3.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f3\uf4f8\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0"));
        map.put(String.format(locale, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), 8, 30, 5, B.g(-1898253120, "")), mapE3);
        return map;
    }

    public float[] i1() {
        return E0();
    }

    public boolean i2() {
        return this instanceof C0523;
    }

    public boolean i3() {
        return !(this instanceof C0523);
    }

    public boolean i4() {
        return this instanceof C0527;
    }

    public boolean i5() {
        return this instanceof C0527;
    }

    public boolean i6() {
        return this instanceof C0527;
    }

    public String i7() {
        return B.g(-1898253120, "\uf4a8\uf4f2\uf4f6\uf4f5");
    }

    public int j() {
        return 1;
    }

    public int j0() {
        return -1;
    }

    public float[] j1() {
        return F0();
    }

    public boolean j2() {
        return this instanceof C0523;
    }

    public boolean j3() {
        return !(this instanceof C0523);
    }

    public boolean j4() {
        return this instanceof C0523;
    }

    public boolean j5() {
        return this instanceof C0497;
    }

    public boolean j6() {
        return this instanceof C0474;
    }

    public Boolean j7() {
        return Boolean.valueOf(f.c(B.g(-1898253120, "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf4ee\uf4a3\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf4ee\uf4b3\uf4b5\uf4b0\uf4a5\uf4b2\uf48e\uf4a9\uf4a7\uf4a8\uf4b4\uf496\uf4a9\uf4a4\uf4a5\uf4af"), false));
    }

    public boolean k() {
        return !(this instanceof C0497);
    }

    public int k0() {
        return 0;
    }

    public String k1() {
        return B.g(-1898253120, "");
    }

    public boolean k2() {
        return this instanceof C0472;
    }

    public boolean k3() {
        return true;
    }

    public boolean k4() {
        return this instanceof C0479;
    }

    public boolean k5() {
        return this instanceof C0527;
    }

    public boolean k6() {
        return this instanceof C0527;
    }

    public Boolean k7() {
        return Boolean.FALSE;
    }

    public String l() {
        return B.g(-1898253120, "");
    }

    public int l0() {
        return 315;
    }

    public int l1() {
        return 0;
    }

    public boolean l2() {
        return this instanceof C0497;
    }

    public boolean l3() {
        return !(this instanceof C0479);
    }

    public boolean l4() {
        return this instanceof C0472;
    }

    public boolean l5() {
        return this instanceof C0523;
    }

    public boolean l6() {
        return this instanceof C0527;
    }

    public boolean m() {
        return this instanceof C0509;
    }

    public long m0() {
        return -1L;
    }

    public int m1() {
        return 0;
    }

    @Deprecated
    public boolean m2() {
        return false;
    }

    public boolean m3() {
        return this instanceof C0474;
    }

    @Deprecated
    public boolean m4() {
        return this instanceof C0479;
    }

    public int m5() {
        return 24;
    }

    public int m6() {
        return 1;
    }

    public boolean n() {
        return false;
    }

    public int[] n0() {
        return null;
    }

    public int n1() {
        return 0;
    }

    public boolean n2() {
        return !(this instanceof C0523);
    }

    public boolean n3() {
        return this instanceof C0523;
    }

    public boolean n4() {
        return !(this instanceof C0523);
    }

    public boolean n5() {
        return false;
    }

    public int n6() {
        return 0;
    }

    public String o() {
        return B.g(-1898253120, "");
    }

    public Range<Integer> o0() {
        return null;
    }

    public float o1() {
        return 15.0f;
    }

    @Deprecated
    public String o2() {
        return B.g(-1898253120, "");
    }

    public boolean o3() {
        return this instanceof C0497;
    }

    public boolean o4() {
        return !(this instanceof C0523);
    }

    public boolean o5() {
        return false;
    }

    public boolean o6() {
        return this instanceof C0474;
    }

    public boolean p() {
        return this instanceof C0472;
    }

    public int p0() {
        return 280;
    }

    public int p1() {
        return 0;
    }

    public boolean p2() {
        return this instanceof C0474;
    }

    public boolean p3() {
        return this instanceof C0472;
    }

    public boolean p4() {
        return this instanceof C0497;
    }

    public boolean p5() {
        return true;
    }

    public boolean p6() {
        return this instanceof C0497;
    }

    public boolean q() {
        return this instanceof C0523;
    }

    public int q0() {
        return 0;
    }

    public boolean q1() {
        return this instanceof C0497;
    }

    public boolean q2() {
        return this instanceof C0472;
    }

    public boolean q3() {
        return this instanceof C0518;
    }

    public boolean q4() {
        return false;
    }

    public boolean q5() {
        return this instanceof C0474;
    }

    public boolean q6() {
        return this instanceof C0474;
    }

    public long r() {
        return 0L;
    }

    public int r0() {
        return -1;
    }

    @Deprecated
    public boolean r1() {
        return true;
    }

    public boolean r2() {
        return !(this instanceof C0497);
    }

    public boolean r3() {
        return this instanceof C0523;
    }

    public boolean r4() {
        return true;
    }

    public boolean r5() {
        return false;
    }

    public boolean r6() {
        return false;
    }

    public long s() {
        return 0L;
    }

    public int s0() {
        return 200;
    }

    public boolean s1() {
        return this instanceof C0497;
    }

    public int s2() {
        return 0;
    }

    public boolean s3() {
        return false;
    }

    public boolean s4() {
        return this instanceof C0490;
    }

    public int s5() {
        return 30;
    }

    public boolean s6() {
        return this instanceof C0527;
    }

    public int t() {
        return 2000;
    }

    public int t0() {
        return 11;
    }

    public boolean t1() {
        return this instanceof C0472;
    }

    public boolean t2() {
        return this instanceof C0472;
    }

    public boolean t3() {
        return this instanceof C0474;
    }

    @Deprecated
    public boolean t4() {
        return false;
    }

    public int t5() {
        return s5();
    }

    public boolean t6() {
        return this instanceof C0497;
    }

    public int u() {
        return CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }

    public short u0() {
        return EnumC0466.b.f30815a;
    }

    public boolean u1() {
        return true;
    }

    public boolean u2() {
        return !(this instanceof C0472);
    }

    public boolean u3() {
        return this instanceof C0523;
    }

    public boolean u4() {
        return this instanceof C0526;
    }

    public int u5() {
        return 35;
    }

    public boolean u6() {
        return this instanceof C0523;
    }

    public int v() {
        return 300;
    }

    public String v0() {
        return B.g(-1898253120, "");
    }

    public boolean v1() {
        return false;
    }

    @Deprecated
    public boolean v2() {
        return this instanceof C0500;
    }

    public boolean v3() {
        return this instanceof C0472;
    }

    public boolean v4() {
        return true;
    }

    public int v5() {
        return 4;
    }

    public boolean v6() {
        return this instanceof C0527;
    }

    public int w() {
        return 350;
    }

    public String w0() {
        return B.g(-1898253120, "");
    }

    public boolean w1() {
        return this instanceof C0474;
    }

    public boolean w2() {
        return !(this instanceof C0488);
    }

    public boolean w3() {
        return this instanceof C0474;
    }

    public boolean w4() {
        return this instanceof C0474;
    }

    public boolean w5() {
        return this instanceof C0497;
    }

    public boolean w6() {
        return true;
    }

    public int x() {
        return 8781825;
    }

    public int[] x0() {
        return new int[0];
    }

    public boolean x1() {
        return this instanceof C0478;
    }

    public boolean x2() {
        return this instanceof C0472;
    }

    public boolean x3() {
        return this instanceof C0509;
    }

    public boolean x4() {
        return false;
    }

    public int x5() {
        return 0;
    }

    public boolean x6() {
        return this instanceof C0472;
    }

    public String[] y() {
        return new String[]{B.g(-1898253120, "\uf4f5"), B.g(-1898253120, "\uf4f6")};
    }

    public String y0() {
        return B.g(-1898253120, "");
    }

    public boolean y1() {
        return this instanceof C0474;
    }

    public boolean y2() {
        return this instanceof C0500;
    }

    public boolean y3() {
        return false;
    }

    public boolean y4() {
        return true;
    }

    public int y5() {
        return 0;
    }

    public String y6() {
        return B.g(-1898253120, "");
    }

    public int z() {
        return 0;
    }

    public String z0() {
        return B.g(-1898253120, "");
    }

    public boolean z1() {
        return !(this instanceof C0523);
    }

    public boolean z2() {
        return false;
    }

    public boolean z3() {
        return this instanceof C0504;
    }

    public boolean z4() {
        return this instanceof C0527;
    }

    public int z5() {
        return Integer.MAX_VALUE;
    }

    public String z6() {
        return y6();
    }
}
