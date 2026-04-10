package ng;

import A3.H2;
import ag.C1195b;

/* JADX INFO: loaded from: classes6.dex */
public final class t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zf.e f26887a;
    public final Zf.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zf.e f26888c;
    public final Zf.e d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1195b f26889f;

    public t(Zf.e eVar, Zf.e eVar2, Zf.e eVar3, Zf.e eVar4, String filePath, C1195b classId) {
        kotlin.jvm.internal.l.f(filePath, "filePath");
        kotlin.jvm.internal.l.f(classId, "classId");
        this.f26887a = eVar;
        this.b = eVar2;
        this.f26888c = eVar3;
        this.d = eVar4;
        this.e = filePath;
        this.f26889f = classId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f26887a.equals(tVar.f26887a) && kotlin.jvm.internal.l.a(this.b, tVar.b) && kotlin.jvm.internal.l.a(this.f26888c, tVar.f26888c) && this.d.equals(tVar.d) && kotlin.jvm.internal.l.a(this.e, tVar.e) && kotlin.jvm.internal.l.a(this.f26889f, tVar.f26889f);
    }

    public final int hashCode() {
        int iHashCode = this.f26887a.hashCode() * 31;
        Zf.e eVar = this.b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Zf.e eVar2 = this.f26888c;
        return this.f26889f.hashCode() + H2.b((this.d.hashCode() + ((iHashCode2 + (eVar2 != null ? eVar2.hashCode() : 0)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f26887a + ", compilerVersion=" + this.b + ", languageVersion=" + this.f26888c + ", expectedVersion=" + this.d + ", filePath=" + this.e + ", classId=" + this.f26889f + ')';
    }
}
