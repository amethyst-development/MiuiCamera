package Sf;

import A.Q;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8438a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(k kVar) {
        this.f8438a = kVar;
        this.b = false;
    }

    public static l a(l lVar, k qualifier, boolean z4, int i10) {
        if ((i10 & 1) != 0) {
            qualifier = lVar.f8438a;
        }
        if ((i10 & 2) != 0) {
            z4 = lVar.b;
        }
        lVar.getClass();
        kotlin.jvm.internal.l.f(qualifier, "qualifier");
        return new l(qualifier, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f8438a == lVar.f8438a && this.b == lVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = this.f8438a.hashCode() * 31;
        boolean z4 = this.b;
        ?? r12 = z4;
        if (z4) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f8438a);
        sb2.append(", isForWarningOnly=");
        return Q.g(sb2, this.b, ')');
    }

    public l(k kVar, boolean z4) {
        this.f8438a = kVar;
        this.b = z4;
    }
}
