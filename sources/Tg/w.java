package Tg;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements Rg.d, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rg.d f8712a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f8713c;

    public w(Rg.d original) {
        kotlin.jvm.internal.l.f(original, "original");
        this.f8712a = original;
        this.b = original.h() + '?';
        this.f8713c = o.a(original);
    }

    @Override // Tg.d
    public final Set<String> a() {
        return this.f8713c;
    }

    @Override // Rg.d
    public final boolean b() {
        return true;
    }

    @Override // Rg.d
    public final int c(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        return this.f8712a.c(name);
    }

    @Override // Rg.d
    public final Rg.d d(int i10) {
        return this.f8712a.d(i10);
    }

    @Override // Rg.d
    public final int e() {
        return this.f8712a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return kotlin.jvm.internal.l.a(this.f8712a, ((w) obj).f8712a);
        }
        return false;
    }

    @Override // Rg.d
    public final String f(int i10) {
        return this.f8712a.f(i10);
    }

    @Override // Rg.d
    public final List<Annotation> g(int i10) {
        return this.f8712a.g(i10);
    }

    @Override // Rg.d
    public final List<Annotation> getAnnotations() {
        return this.f8712a.getAnnotations();
    }

    @Override // Rg.d
    public final Rg.e getKind() {
        return this.f8712a.getKind();
    }

    @Override // Rg.d
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return this.f8712a.hashCode() * 31;
    }

    @Override // Rg.d
    public final boolean i(int i10) {
        return this.f8712a.i(i10);
    }

    @Override // Rg.d
    public final boolean isInline() {
        return this.f8712a.isInline();
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:Rg.d:IGET), 63 */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8712a);
        sb2.append('?');
        return sb2.toString();
    }
}
