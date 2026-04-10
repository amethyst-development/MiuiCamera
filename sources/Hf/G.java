package Hf;

import A.X;
import Rf.InterfaceC1047a;
import ag.C1196c;
import ag.C1199f;
import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class G extends v implements Rf.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f3533a;
    public final Annotation[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3534c;
    public final boolean d;

    public G(E e, Annotation[] reflectAnnotations, String str, boolean z4) {
        kotlin.jvm.internal.l.f(reflectAnnotations, "reflectAnnotations");
        this.f3533a = e;
        this.b = reflectAnnotations;
        this.f3534c = str;
        this.d = z4;
    }

    @Override // Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        return Ti.b.h(this.b, fqName);
    }

    @Override // Rf.z
    public final boolean b() {
        return this.d;
    }

    @Override // Rf.d
    public final Collection getAnnotations() {
        return Ti.b.k(this.b);
    }

    @Override // Rf.z
    public final C1199f getName() {
        String str = this.f3534c;
        if (str != null) {
            return C1199f.e(str);
        }
        return null;
    }

    @Override // Rf.z
    public final Rf.w getType() {
        return this.f3533a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(G.class, sb2, ": ");
        sb2.append(this.d ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(this.f3533a);
        return sb2.toString();
    }
}
