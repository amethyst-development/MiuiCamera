package g4;

import e6.i;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements b<i.a[]> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // g4.b
    public final void a(i.a[] aVarArr) {
        i.a[] aVarArr2 = aVarArr;
        if (aVarArr2 == null || aVarArr2.length <= 0) {
            return;
        }
        C2631a.a("(NoneSemantics)scenes size:" + aVarArr2.length);
        for (i.a aVar : aVarArr2) {
            C2631a.a("(NoneSemantics)-->" + aVar.toString());
        }
    }
}
