package defpackage;

import P9.B;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: 潋潇潅漆潅潁漆潌潍潞潁潋潍漆潤潉潘潁潛潷潘潚潇, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0489 extends C0483 {
    @Override // defpackage.C0491
    public final int W0() {
        return 4;
    }

    @Override // defpackage.C0483, defpackage.C0481, defpackage.C0491
    public final SparseArray<Float[]> X0() {
        SparseArray<Float[]> sparseArray = new SparseArray<>();
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(4.0f);
        sparseArray.put(163, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(162, new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4});
        sparseArray.put(173, new Float[]{fValueOf, fValueOf2});
        sparseArray.put(172, new Float[]{fValueOf2});
        sparseArray.put(171, new Float[]{fValueOf2, fValueOf3});
        return sparseArray;
    }

    @Override // defpackage.C0483, defpackage.C0491
    public final Map<Integer, SparseArray<String[]>> b1() {
        HashMap map = new HashMap();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(163, sparseArray);
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(0, new String[]{B.g(-1898253120, "\uf4f1\uf4ee\uf4f0"), B.g(-1898253120, "\uf4f2\uf4f8\uf4ad\uf4ad"), B.g(-1898253120, "\uf4f3\uf4f5\uf4ad\uf4ad")});
        map.put(171, sparseArray2);
        return map;
    }

    @Override // defpackage.C0483, defpackage.C0491
    public final String[] c0() {
        return new String[]{B.g(-1898253120, "\uf4f2\uf4f8"), B.g(-1898253120, "\uf4f3\uf4f5")};
    }

    @Override // defpackage.C0483, defpackage.C0481, defpackage.C0491
    public final String w0() {
        return B.g(-1898253120, "\uf4f6\uf4fa\uf4f1\uf4f6\uf4f3\uf4f2\uf4f0\uf4b8\uf4f1\uf4f2\uf4f2\uf4f4\uf4f0");
    }
}
