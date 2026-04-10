package Kf;

/* JADX INFO: loaded from: classes6.dex */
public final class v {
    public static final v d = new v(F.STRICT, 6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f4472a;
    public final We.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f4473c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public v(F f10, We.e eVar, F reportLevelAfter) {
        kotlin.jvm.internal.l.f(reportLevelAfter, "reportLevelAfter");
        this.f4472a = f10;
        this.b = eVar;
        this.f4473c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f4472a == vVar.f4472a && kotlin.jvm.internal.l.a(this.b, vVar.b) && this.f4473c == vVar.f4473c;
    }

    public final int hashCode() {
        int iHashCode = this.f4472a.hashCode() * 31;
        We.e eVar = this.b;
        return this.f4473c.hashCode() + ((iHashCode + (eVar == null ? 0 : eVar.d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f4472a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.f4473c + ')';
    }

    public v(F f10, int i10) {
        this(f10, (i10 & 2) != 0 ? new We.e(1, 0, 0) : null, f10);
    }
}
