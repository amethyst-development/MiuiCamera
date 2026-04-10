package rg;

import java.util.Collection;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: rg.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3262i extends Lambda implements lf.l<a0, Iterable<? extends AbstractC3250C>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3261h f28017a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3262i(AbstractC3261h abstractC3261h) {
        super(1);
        this.f28017a = abstractC3261h;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Iterable<? extends AbstractC3250C> invoke(a0 a0Var) {
        Collection<AbstractC3250C> supertypes;
        a0 it = a0Var;
        kotlin.jvm.internal.l.f(it, "it");
        this.f28017a.getClass();
        AbstractC3261h abstractC3261h = it instanceof AbstractC3261h ? (AbstractC3261h) it : null;
        if (abstractC3261h != null) {
            supertypes = Xe.u.h0(abstractC3261h.b.invoke().f28012a, abstractC3261h.i());
        } else {
            supertypes = it.g();
            kotlin.jvm.internal.l.e(supertypes, "supertypes");
        }
        return supertypes;
    }
}
