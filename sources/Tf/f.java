package Tf;

import Tf.t;
import Yf.a;
import Zf.d;
import bg.AbstractC1383h;
import bg.C1381f;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final t a(Vf.m proto, Xf.c nameResolver, Xf.g typeTable, boolean z4, boolean z7, boolean z10) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        AbstractC1383h.e<Vf.m, a.c> propertySignature = Yf.a.d;
        kotlin.jvm.internal.l.e(propertySignature, "propertySignature");
        a.c cVar = (a.c) Xf.e.a(proto, propertySignature);
        if (cVar == null) {
            return null;
        }
        if (z4) {
            C1381f c1381f = Zf.h.f10616a;
            d.a aVarB = Zf.h.b(proto, nameResolver, typeTable, z10);
            if (aVarB == null) {
                return null;
            }
            return t.a.a(aVarB);
        }
        if (!z7 || (cVar.b & 2) != 2) {
            return null;
        }
        a.b bVar = cVar.d;
        kotlin.jvm.internal.l.e(bVar, "signature.syntheticMethod");
        return new t(nameResolver.getString(bVar.f10350c).concat(nameResolver.getString(bVar.d)));
    }
}
