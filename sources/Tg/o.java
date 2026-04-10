package Tg;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rg.d[] f8697a = new Rg.d[0];

    public static final Set<String> a(Rg.d dVar) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        if (dVar instanceof d) {
            return ((d) dVar).a();
        }
        HashSet hashSet = new HashSet(dVar.e());
        int iE = dVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            hashSet.add(dVar.f(i10));
        }
        return hashSet;
    }
}
