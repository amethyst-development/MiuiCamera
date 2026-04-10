package defpackage;

import android.util.SparseArray;

/* JADX INFO: renamed from: 醛醗醕釖醕醑釖醜醝醎醑醛醝釖醺醝醊醁醔醧醑醖, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0504 extends C0484 {
    @Override // defpackage.C0520, defpackage.C0491
    public final short T() {
        return EnumC0466.f30811c.f30815a;
    }

    @Override // defpackage.C0484, defpackage.C0520, defpackage.C0491
    public final SparseArray<Float[]> X0() {
        SparseArray<Float[]> sparseArray = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        sparseArray.put(163, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray.put(162, new Float[]{fValueOf, fValueOf2, fValueOf3});
        sparseArray.put(173, new Float[]{fValueOf2, fValueOf3});
        sparseArray.put(172, new Float[]{fValueOf2, fValueOf3});
        return sparseArray;
    }

    @Override // defpackage.C0484, defpackage.C0491
    public final int a1() {
        return 3;
    }

    @Override // defpackage.C0484, defpackage.C0491
    public final SparseArray<SparseArray<Float[]>> c1() {
        SparseArray<SparseArray<Float[]>> sparseArray = new SparseArray<>();
        SparseArray<Float[]> sparseArray2 = new SparseArray<>();
        sparseArray2.put(0, new Float[]{Float.valueOf(0.6f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(10.0f), Float.valueOf(20.0f)});
        sparseArray.put(163, sparseArray2);
        return sparseArray;
    }
}
