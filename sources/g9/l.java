package g9;

import A.C0542c0;
import A.N2;
import J6.C;
import Z6.Q;
import java.util.HashSet;
import z6.AbstractC3745f;
import z6.AbstractC3750k;
import z6.C3744e;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Q<Object> {
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(AbstractC3745f abstractC3745f) throws C3744e {
        StringBuilder sb2;
        String strK;
        StringBuilder sb3 = new StringBuilder();
        F6.f fVarG = abstractC3745f.g();
        Object objB = fVarG.f2780g;
        for (AbstractC3750k abstractC3750kC = fVarG; abstractC3750kC != null; abstractC3750kC = abstractC3750kC.c()) {
            String strA = "]";
            if (abstractC3750kC.f()) {
                sb2 = new StringBuilder("[");
                sb2.append(objB.getClass().getName());
            } else if (abstractC3750kC.d()) {
                StringBuilder sb4 = new StringBuilder("/[");
                int i10 = abstractC3750kC.b;
                if (i10 < 0) {
                    i10 = 0;
                }
                strK = C0542c0.k(sb4, "]", i10);
                sb3.insert(0, strK);
                if (abstractC3750kC.b() == null) {
                    objB = abstractC3750kC.b();
                }
            } else {
                sb2 = new StringBuilder("/");
                strA = abstractC3750kC.a();
            }
            sb2.append(strA);
            strK = sb2.toString();
            sb3.insert(0, strK);
            if (abstractC3750kC.b() == null) {
            }
        }
        HashSet hashSet = k.f22229a;
        if (objB != null) {
            try {
                sb3.append("\n");
                sb3.append(objB.getClass().getName());
            } catch (IllegalAccessException e) {
                throw new IllegalArgumentException(e);
            }
        }
        k.a(sb3, -1, "", objB);
        throw new C3744e(N2.g("Missing required value: ", sb3.toString()), null, 0);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws C3744e {
        o(abstractC3745f);
        throw null;
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws C3744e {
        o(abstractC3745f);
        throw null;
    }
}
