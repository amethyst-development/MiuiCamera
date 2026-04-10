package Uf;

import Uf.b;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends b.a {
    public final /* synthetic */ b.c b;

    public e(b.c cVar) {
        this.b = cVar;
    }

    @Override // Uf.b.a
    public final void f(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
        }
        b.this.f8810h = strArr;
    }
}
