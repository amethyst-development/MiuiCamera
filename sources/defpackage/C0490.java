package defpackage;

import P9.B;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: 澂澎澌濏澌澈濏澅澄澗澈澂澄濏澠澌澄澕澉澘澒澕澾澑澓澎, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0490 extends C0530 {
    @Override // defpackage.C0530, defpackage.C0520, defpackage.C0491
    public final SparseArray<Float[]> X0() {
        SparseArray<Float[]> sparseArray = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(2.5f);
        Float fValueOf5 = Float.valueOf(5.0f);
        sparseArray.put(163, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5});
        sparseArray.put(162, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5});
        sparseArray.put(173, new Float[]{fValueOf, fValueOf2, fValueOf4});
        sparseArray.put(175, new Float[]{fValueOf2, fValueOf4});
        sparseArray.put(172, new Float[]{fValueOf2, fValueOf4});
        sparseArray.put(171, new Float[]{fValueOf2, fValueOf4});
        return sparseArray;
    }

    @Override // defpackage.C0491
    public final SparseArray<SparseArray<Float[]>> Y0() {
        SparseArray<SparseArray<Float[]>> sparseArray = new SparseArray<>();
        SparseArray<Float[]> sparseArray2 = new SparseArray<>();
        SparseArray<Float[]> sparseArray3 = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.5f);
        sparseArray2.put(0, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray3.put(0, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray.put(163, sparseArray2);
        sparseArray.put(162, sparseArray3);
        return sparseArray;
    }

    @Override // defpackage.C0491
    public final Map<Integer, SparseArray<String[]>> b1() {
        HashMap map = new HashMap();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        sparseArray.put(3, new String[]{B.g(-1898253120, "\uf4f2\uf4ee\uf4f5"), B.g(-1898253120, "\uf4f7\uf4f5\uf4ad\uf4ad")});
        sparseArray.put(4, new String[]{B.g(-1898253120, "\uf4f5\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f1\uf4f0")});
        map.put(163, sparseArray);
        return map;
    }

    @Override // defpackage.C0530, defpackage.C0491
    public final SparseArray<SparseArray<Float[]>> c1() {
        SparseArray<SparseArray<Float[]>> sparseArray = new SparseArray<>();
        SparseArray<Float[]> sparseArray2 = new SparseArray<>();
        sparseArray2.put(0, new Float[]{Float.valueOf(0.6f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(5.0f), Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(30.0f)});
        sparseArray.put(163, sparseArray2);
        return sparseArray;
    }

    @Override // defpackage.C0530, defpackage.C0520, defpackage.C0491
    public final SparseArray<String[]> d() {
        SparseArray<String[]> sparseArray = new SparseArray<>(1);
        String[] strArr = {B.g(-1898253120, "\uf492\uf485\uf484\uf48d\uf489"), B.g(-1898253120, "\uf48e\uf4af\uf4b4\uf4a5\uf4e0\uf4f1\uf4f4\uf4e0\uf490\uf4b2\uf4af\uf4eb")};
        String[] strArr2 = {B.g(-1898253120, "\uf492\uf485\uf484\uf48d\uf489"), B.g(-1898253120, "\uf48e\uf4af\uf4b4\uf4a5\uf4e0\uf4f1\uf4f4\uf4e0\uf490\uf4b2\uf4af\uf4eb\uf4e0\uf4f5\uf487")};
        sparseArray.put(0, strArr);
        sparseArray.put(2, strArr2);
        return sparseArray;
    }

    @Override // defpackage.C0530, defpackage.C0520, defpackage.C0491
    public final String w0() {
        return B.g(-1898253120, "\uf4f4\uf4fa\uf4f8\uf4f1\uf4f9\uf4f2\uf4b8\uf4f6\uf4f1\uf4f4\uf4f4");
    }
}
