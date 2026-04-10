package Tg;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements Rg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8711a;
    public final Rg.c b;

    public v(String str, Rg.c kind) {
        kotlin.jvm.internal.l.f(kind, "kind");
        this.f8711a = str;
        this.b = kind;
    }

    @Override // Rg.d
    public final boolean b() {
        return false;
    }

    @Override // Rg.d
    public final int c(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Rg.d
    public final Rg.d d(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Rg.d
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (kotlin.jvm.internal.l.a(this.f8711a, vVar.f8711a)) {
            if (kotlin.jvm.internal.l.a(this.b, vVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // Rg.d
    public final String f(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Rg.d
    public final List<Annotation> g(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Rg.d
    public final List<Annotation> getAnnotations() {
        return Xe.w.f10168a;
    }

    @Override // Rg.d
    public final Rg.e getKind() {
        return this.b;
    }

    @Override // Rg.d
    public final String h() {
        return this.f8711a;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.f8711a.hashCode();
    }

    @Override // Rg.d
    public final boolean i(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Rg.d
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("PrimitiveDescriptor("), this.f8711a, ')');
    }
}
