package Hf;

import ag.C1195b;
import ag.C1199f;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends AbstractC0875f implements Rf.m {
    public final Enum<?> b;

    public w(C1199f c1199f, Enum<?> r22) {
        super(c1199f);
        this.b = r22;
    }

    @Override // Rf.m
    public final C1195b b() {
        Class<?> enumClass = this.b.getClass();
        if (!enumClass.isEnum()) {
            enumClass = enumClass.getEnclosingClass();
        }
        kotlin.jvm.internal.l.e(enumClass, "enumClass");
        return C0873d.a(enumClass);
    }

    @Override // Rf.m
    public final C1199f c() {
        return C1199f.f(this.b.name());
    }
}
