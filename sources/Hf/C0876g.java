package Hf;

import ag.C1199f;
import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: Hf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0876g extends AbstractC0875f implements Rf.c {
    public final Annotation b;

    public C0876g(C1199f c1199f, Annotation annotation) {
        super(c1199f);
        this.b = annotation;
    }

    @Override // Rf.c
    public final C0874e getAnnotation() {
        return new C0874e(this.b);
    }
}
