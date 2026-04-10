package defpackage;

import P9.B;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: 瘴瘸瘺癹瘺瘾癹瘳瘲瘡瘾瘴瘲癹瘑瘻瘸瘢瘥瘾瘣瘲瘈瘧瘥瘲, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0494 extends C0524 {
    @Override // defpackage.C0524, defpackage.C0481, defpackage.C0491
    public final SparseArray<Float[]> X0() {
        SparseArray<Float[]> sparseArray = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        sparseArray.put(163, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray.put(162, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray.put(171, new Float[]{fValueOf2, fValueOf3});
        sparseArray.put(172, new Float[]{fValueOf2});
        return sparseArray;
    }

    @Override // defpackage.C0524, defpackage.C0491
    public final Map<Integer, SparseArray<String[]>> b1() {
        HashMap map = new HashMap();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(163, sparseArray);
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(0, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(171, sparseArray2);
        return map;
    }

    @Override // defpackage.C0524, defpackage.C0481, defpackage.C0491
    public final SparseArray<SparseArray<Float[]>> c1() {
        SparseArray<SparseArray<Float[]>> sparseArray = new SparseArray<>();
        SparseArray<Float[]> sparseArray2 = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(4.0f);
        Float fValueOf5 = Float.valueOf(10.0f);
        sparseArray2.put(0, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, Float.valueOf(20.0f)});
        sparseArray.put(163, sparseArray2);
        SparseArray<Float[]> sparseArray3 = new SparseArray<>();
        sparseArray3.put(3, new Float[]{fValueOf2, fValueOf3, fValueOf4, fValueOf5});
        sparseArray.put(167, sparseArray3);
        return sparseArray;
    }

    @Override // defpackage.C0524, defpackage.C0481, defpackage.C0491
    public final SparseArray<String[]> d() {
        SparseArray<String[]> sparseArray = new SparseArray<>(1);
        sparseArray.put(0, new String[]{B.g(-1898253120, "\uf490\uf48f\uf483\uf48f"), B.g(-1898253120, "\uf48d\uf4f8\uf4e0\uf490\uf4b2\uf4af\uf4e0\uf4f5\uf487")});
        return sparseArray;
    }

    @Override // defpackage.C0524, defpackage.C0491
    public final boolean d4() {
        return false;
    }

    @Override // defpackage.C0491
    public final boolean s4() {
        return false;
    }

    @Override // defpackage.C0524, defpackage.C0491
    public final boolean t4() {
        return false;
    }
}
