package zd;

import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30771a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f30772c;
    public final h d;

    public f(String str, String str2, g gVar) {
        h hVar = new h(0);
        this.f30771a = str;
        this.b = str2;
        this.f30772c = gVar;
        this.d = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.a(this.f30771a, fVar.f30771a) && l.a(this.b, fVar.b) && l.a(this.f30772c, fVar.f30772c) && l.a(this.d, fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.f30772c.hashCode() + H2.b(this.f30771a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SubCategoryBean(key=" + this.f30771a + ", name=" + this.b + ", params=" + this.f30772c + ", viewRelationParams=" + this.d + ")";
    }
}
