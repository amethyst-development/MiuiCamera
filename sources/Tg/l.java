package Tg;

import Rg.f;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l implements Rg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rg.d f8694a;
    public final Rg.d b;

    public l(Rg.d dVar, Rg.d dVar2) {
        this.f8694a = dVar;
        this.b = dVar2;
    }

    @Override // Rg.d
    public final boolean b() {
        return false;
    }

    @Override // Rg.d
    public final int c(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        Integer numE = Cg.l.E(name);
        if (numE != null) {
            return numE.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // Rg.d
    public final Rg.d d(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(K2.j.g(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f8694a;
        }
        if (i11 == 1) {
            return this.b;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // Rg.d
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        lVar.getClass();
        return this.f8694a.equals(lVar.f8694a) && this.b.equals(lVar.b);
    }

    @Override // Rg.d
    public final String f(int i10) {
        return String.valueOf(i10);
    }

    @Override // Rg.d
    public final List<Annotation> g(int i10) {
        if (i10 >= 0) {
            return Xe.w.f10168a;
        }
        throw new IllegalArgumentException(K2.j.g(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // Rg.d
    public final List<Annotation> getAnnotations() {
        return Xe.w.f10168a;
    }

    @Override // Rg.d
    public final Rg.e getKind() {
        return f.c.f8289a;
    }

    @Override // Rg.d
    public final String h() {
        return "kotlin.collections.LinkedHashMap";
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.f8694a.hashCode() + 710441009) * 31);
    }

    @Override // Rg.d
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(K2.j.g(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // Rg.d
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f8694a + ", " + this.b + ')';
    }
}
