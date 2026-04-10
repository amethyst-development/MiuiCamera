package Kf;

import A.Q;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sf.l f4466a;
    public final Collection<EnumC0902c> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4467c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Collection<? extends Kf.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public r(Sf.l lVar, Collection<? extends EnumC0902c> qualifierApplicabilityTypes, boolean z4) {
        kotlin.jvm.internal.l.f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f4466a = lVar;
        this.b = qualifierApplicabilityTypes;
        this.f4467c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.l.a(this.f4466a, rVar.f4466a) && kotlin.jvm.internal.l.a(this.b, rVar.b) && this.f4467c == rVar.f4467c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f4466a.hashCode() * 31)) * 31;
        boolean z4 = this.f4467c;
        ?? r22 = z4;
        if (z4) {
            r22 = 1;
        }
        return iHashCode + r22;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f4466a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.b);
        sb2.append(", definitelyNotNull=");
        return Q.g(sb2, this.f4467c, ')');
    }

    public r(Sf.l lVar, Collection collection) {
        this(lVar, collection, lVar.f8438a == Sf.k.f8437c);
    }
}
