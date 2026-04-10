package defpackage;

import P9.B;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: 䄅䄉䄋䅈䄋䄏䅈䄂䄃䄐䄏䄅䄃䅈䄥䄎䄇䄔䄉䄏䄒䄃, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0472 extends C0481 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f30817c = {0, 0, 0, 0, -5};
    public static final int[] d = {0, 0, 0, 0, -5};

    @Override // defpackage.C0491
    public final int A5() {
        return 10;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final String B() {
        return B.g(-1898253120, "\uf4f1\uf4ee\uf4f4");
    }

    @Override // defpackage.C0491
    public final int[] C() {
        return new int[]{4194304, 2000000, 4194560, 2200000, 16777216, 0, 12582912, 0};
    }

    @Override // defpackage.C0491
    public final int D0() {
        return 6;
    }

    @Override // defpackage.C0491
    public final int[] G() {
        return new int[]{0, 0, 0, 0, -12, -24};
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final int[] H() {
        return new int[]{175, 162, 163, 171, 167, 254};
    }

    @Override // defpackage.C0491
    public final int H0() {
        return 800;
    }

    @Override // defpackage.C0491
    public final int J0() {
        return 900;
    }

    @Override // defpackage.C0491
    public final int M() {
        return 800;
    }

    @Override // defpackage.C0491
    public final int O() {
        return 300;
    }

    @Override // defpackage.C0491
    public final int[] P0(boolean z4) {
        return z4 ? f30817c : d;
    }

    @Override // defpackage.C0491
    public final int[] R() {
        return G();
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final String S() {
        return B.g(-1898253120, "\uf4f2\uf4ee\uf4f8");
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final short T() {
        return EnumC0466.f30811c.f30815a;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final int[] T0() {
        return new int[]{17};
    }

    @Override // defpackage.C0491
    public final int U0() {
        return 6;
    }

    @Override // defpackage.C0491
    public final int U6() {
        return 0;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final int V0() {
        return -1;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final SparseArray<Float[]> X0() {
        SparseArray<Float[]> sparseArray = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(4.0f);
        sparseArray.put(163, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(186, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(162, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(169, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(171, new Float[]{fValueOf2, fValueOf3});
        sparseArray.put(167, new Float[]{fValueOf, fValueOf2});
        return sparseArray;
    }

    @Override // defpackage.C0491
    public final int a1() {
        return 3;
    }

    @Override // defpackage.C0491
    public final Map<Integer, SparseArray<String[]>> b1() {
        HashMap map = new HashMap();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f3\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(163, sparseArray);
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(0, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f3\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(171, sparseArray2);
        return map;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final SparseArray<SparseArray<Float[]>> c1() {
        SparseArray<SparseArray<Float[]>> sparseArray = new SparseArray<>();
        SparseArray<Float[]> sparseArray2 = new SparseArray<>();
        SparseArray<Float[]> sparseArray3 = new SparseArray<>();
        SparseArray<Float[]> sparseArray4 = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(4.0f);
        Float fValueOf5 = Float.valueOf(10.0f);
        sparseArray2.put(0, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, Float.valueOf(20.0f)});
        sparseArray3.put(0, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, Float.valueOf(6.0f)});
        sparseArray4.put(3, new Float[]{fValueOf2, fValueOf3, fValueOf4, fValueOf5});
        sparseArray.put(163, sparseArray2);
        sparseArray.put(162, sparseArray3);
        sparseArray.put(167, sparseArray4);
        return sparseArray;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final SparseArray<String[]> d() {
        SparseArray<String[]> sparseArray = new SparseArray<>(2);
        String[] strArr = {B.g(-1898253120, "\uf492\uf485\uf484\uf48d\uf489"), B.g(-1898253120, "\uf48e\uf4af\uf4b4\uf4a5\uf4e0\uf4f1\uf4f5\uf4e0\uf490\uf4b2\uf4af")};
        sparseArray.put(1, strArr);
        sparseArray.put(2, strArr);
        return sparseArray;
    }

    @Override // defpackage.C0491
    public final HashMap i0() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(B.g(-1898253120, "\uf4b6\uf4a9\uf4a4\uf4a5\uf4af\uf482\uf4a9\uf4b4\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f1\uf4f5\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0\uf4f0"));
        map2.put(B.g(-1898253120, "\uf4b3\uf4a1\uf4ad\uf4b0\uf4ac\uf4a5\uf492\uf4a1\uf4b4\uf4a5"), B.g(-1898253120, "\uf4f2\uf4f2\uf4f0\uf4f5\uf4f0"));
        map.put(String.format(Locale.ENGLISH, B.g(-1898253120, "\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3\uf4fa\uf4e5\uf4b3"), 6, 60, B.g(-1898253120, ""), B.g(-1898253120, "")), map2);
        return map;
    }

    @Override // defpackage.C0491
    public final int j() {
        return 2;
    }

    @Override // defpackage.C0491
    public final String k1() {
        return B.g(-1898253120, "\uf4f3\uf4ee\uf4f7\uf4f5");
    }

    @Override // defpackage.C0491
    public final String l() {
        return B.g(-1898253120, "\uf4ad\uf4a6\uf4ae\uf4b2\uf4fa\uf4f1");
    }

    @Override // defpackage.C0491
    public final int m5() {
        return 34;
    }

    @Override // defpackage.C0491
    public final int m6() {
        return 2;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final String o() {
        return B.g(-1898253120, "\uf4a6\uf4a1\uf4ac\uf4b3\uf4a5");
    }

    @Override // defpackage.C0491
    public final int p1() {
        return 2;
    }

    @Override // defpackage.C0491
    public final int u() {
        return -2650;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final short u0() {
        return EnumC0466.f30811c.f30815a;
    }

    @Override // defpackage.C0491
    public final int v() {
        return -650;
    }

    @Override // defpackage.C0491
    public final int w() {
        return -4200;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final String w0() {
        return B.g(-1898253120, "\uf4f6\uf4fa\uf4f1\uf4f6\uf4f3\uf4f2\uf4f0\uf4b8\uf4f1\uf4f2\uf4f2\uf4f8\uf4f8");
    }

    @Override // defpackage.C0491
    public final boolean w2() {
        return false;
    }

    @Override // defpackage.C0481, defpackage.C0491
    public final int x() {
        return 10485761;
    }

    @Override // defpackage.C0491
    public final String z0() {
        return B.g(-1898253120, "\uf4f6\uf4fa\uf4f1\uf4f6\uf4f3\uf4f2\uf4f0\uf4b8\uf4f1\uf4f2\uf4f2\uf4f8\uf4f8");
    }

    @Override // defpackage.C0491
    public final boolean z3() {
        return true;
    }
}
