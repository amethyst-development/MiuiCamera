package Uf;

import Uf.b;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends b.a {
    public final /* synthetic */ b.d b;

    public f(b.d dVar) {
        this.b = dVar;
    }

    @Override // Uf.b.a
    public final void f(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
        }
        b.this.d = strArr;
    }
}
