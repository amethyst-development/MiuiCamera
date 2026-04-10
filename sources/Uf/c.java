package Uf;

import Uf.b;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b.a {
    public final /* synthetic */ b.C0113b b;

    public c(b.C0113b c0113b) {
        this.b = c0113b;
    }

    @Override // Uf.b.a
    public final void f(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
        }
        b.this.d = strArr;
    }
}
