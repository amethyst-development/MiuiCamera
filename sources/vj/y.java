package vj;

import A.N2;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements x {
    public static final y b = new y();

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return x.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof x;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return N2.f(x.class, new StringBuilder("@"), "()");
    }
}
