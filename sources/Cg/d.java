package Cg;

import rf.C3246d;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1792a;
    public final C3246d b;

    public d(String str, C3246d c3246d) {
        this.f1792a = str;
        this.b = c3246d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.l.a(this.f1792a, dVar.f1792a) && kotlin.jvm.internal.l.a(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1792a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f1792a + ", range=" + this.b + ')';
    }
}
