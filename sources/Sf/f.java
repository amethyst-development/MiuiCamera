package Sf;

import Cf.h;
import ag.C1196c;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Cf.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f8428a;

    public f(C1196c fqNameToMatch) {
        kotlin.jvm.internal.l.f(fqNameToMatch, "fqNameToMatch");
        this.f8428a = fqNameToMatch;
    }

    @Override // Cf.h
    public final Cf.c a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        if (fqName.equals(this.f8428a)) {
            return e.f8427a;
        }
        return null;
    }

    @Override // Cf.h
    public final boolean e(C1196c c1196c) {
        return h.b.b(this, c1196c);
    }

    @Override // Cf.h
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<Cf.c> iterator() {
        return Xe.v.f10167a;
    }
}
