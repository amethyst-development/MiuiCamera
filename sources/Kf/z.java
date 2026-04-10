package Kf;

import ag.C1196c;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f4479a;
    public final F b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<C1196c, F> f4480c;
    public final boolean d;

    public z() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public z(F f10, F f11) {
        Xe.x xVar = Xe.x.f10169a;
        this.f4479a = f10;
        this.b = f11;
        this.f4480c = xVar;
        Ag.a.w(new y(this));
        F f12 = F.IGNORE;
        this.d = f10 == f12 && f11 == f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f4479a == zVar.f4479a && this.b == zVar.b && kotlin.jvm.internal.l.a(this.f4480c, zVar.f4480c);
    }

    public final int hashCode() {
        int iHashCode = this.f4479a.hashCode() * 31;
        F f10 = this.b;
        return this.f4480c.hashCode() + ((iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f4479a + ", migrationLevel=" + this.b + ", userDefinedLevelForSpecificAnnotation=" + this.f4480c + ')';
    }
}
