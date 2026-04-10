package Hf;

import A.X;
import Rf.InterfaceC1047a;
import ag.C1196c;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class B extends v implements Rf.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f3529a;

    public B(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        this.f3529a = fqName;
    }

    @Override // Rf.d
    public final InterfaceC1047a a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        return null;
    }

    @Override // Rf.t
    public final C1196c c() {
        return this.f3529a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            if (kotlin.jvm.internal.l.a(this.f3529a, ((B) obj).f3529a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Rf.d
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return Xe.w.f10168a;
    }

    public final int hashCode() {
        return this.f3529a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        X.m(B.class, sb2, ": ");
        sb2.append(this.f3529a);
        return sb2.toString();
    }

    @Override // Rf.t
    public final void u(lf.l nameFilter) {
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
    }
}
