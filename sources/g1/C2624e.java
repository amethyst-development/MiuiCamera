package g1;

import A3.H2;
import V1.C1055f;
import android.util.SparseArray;
import c1.AbstractC1414c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: g1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2624e extends AbstractC1414c {
    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        return new ArrayList();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return new C1055f(H2.e());
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(21, 268435445);
        m(22, 268435446);
        return this.b;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 224;
    }
}
