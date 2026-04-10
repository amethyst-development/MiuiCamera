package Bf;

import A3.s2;
import Ef.AbstractC0799b;
import hg.C2718b;
import kg.i;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class Q<T extends kg.i> {
    public static final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f1198f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0799b f1199a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sg.g f1200c;
    public final qg.i d;

    public static final class a {
    }

    static {
        kotlin.jvm.internal.E e2 = kotlin.jvm.internal.D.f23411a;
        f1198f = new InterfaceC3339k[]{e2.f(new kotlin.jvm.internal.v(e2.b(Q.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
        e = new a();
    }

    public Q() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Q(AbstractC0799b abstractC0799b, qg.l lVar, lf.l lVar2, sg.g gVar) {
        this.f1199a = abstractC0799b;
        this.b = lVar2;
        this.f1200c = gVar;
        this.d = lVar.e(new S(this, 0));
    }

    public final T a(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.e(C2718b.j(this.f1199a));
        return (T) s2.k(this.d, f1198f[0]);
    }
}
