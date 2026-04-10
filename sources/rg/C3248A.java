package rg;

import Bf.InterfaceC0755h;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kg.q;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: rg.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3248A implements a0, ug.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3250C f27967a;
    public final LinkedHashSet<AbstractC3250C> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27968c;

    /* JADX INFO: renamed from: rg.A$a */
    public static final class a extends Lambda implements lf.l<sg.g, J> {
        public a() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final J invoke(sg.g gVar) {
            sg.g kotlinTypeRefiner = gVar;
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            C3248A c3248a = C3248A.this;
            c3248a.getClass();
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            LinkedHashSet<AbstractC3250C> linkedHashSet = c3248a.b;
            ArrayList arrayList = new ArrayList(Xe.m.y(linkedHashSet, 10));
            Iterator<T> it = linkedHashSet.iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                arrayList.add(((AbstractC3250C) it.next()).F0(kotlinTypeRefiner));
                z4 = true;
            }
            C3248A c3248a2 = null;
            if (z4) {
                AbstractC3250C abstractC3250C = c3248a.f27967a;
                AbstractC3250C abstractC3250CF0 = abstractC3250C != null ? abstractC3250C.F0(kotlinTypeRefiner) : null;
                C3248A c3248a3 = new C3248A(new C3248A(arrayList).b);
                c3248a3.f27967a = abstractC3250CF0;
                c3248a2 = c3248a3;
            }
            if (c3248a2 != null) {
                c3248a = c3248a2;
            }
            return c3248a.e();
        }
    }

    /* JADX INFO: renamed from: rg.A$b */
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ lf.l f27970a;

        public b(lf.l lVar) {
            this.f27970a = lVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            AbstractC3250C it = (AbstractC3250C) t10;
            kotlin.jvm.internal.l.e(it, "it");
            lf.l lVar = this.f27970a;
            String string = lVar.invoke(it).toString();
            AbstractC3250C it2 = (AbstractC3250C) t11;
            kotlin.jvm.internal.l.e(it2, "it");
            return Ti.b.c(string, lVar.invoke(it2).toString());
        }
    }

    /* JADX INFO: renamed from: rg.A$c */
    public static final class c extends Lambda implements lf.l<AbstractC3250C, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ lf.l<AbstractC3250C, Object> f27971a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l<? super rg.C, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(lf.l<? super AbstractC3250C, ? extends Object> lVar) {
            super(1);
            this.f27971a = lVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final CharSequence invoke(AbstractC3250C abstractC3250C) {
            AbstractC3250C it = abstractC3250C;
            kotlin.jvm.internal.l.e(it, "it");
            return this.f27971a.invoke(it).toString();
        }
    }

    public C3248A() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3248A(AbstractCollection typesToIntersect) {
        kotlin.jvm.internal.l.f(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<AbstractC3250C> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.b = linkedHashSet;
        this.f27968c = linkedHashSet.hashCode();
    }

    @Override // rg.a0
    public final InterfaceC0755h c() {
        return null;
    }

    @Override // rg.a0
    public final boolean d() {
        return false;
    }

    public final J e() {
        Y.b.getClass();
        return C3251D.g(Y.f27991c, this, Xe.w.f10168a, false, q.a.a("member scope for intersection type", this.b), new a());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3248A) {
            return kotlin.jvm.internal.l.a(this.b, ((C3248A) obj).b);
        }
        return false;
    }

    public final String f(lf.l<? super AbstractC3250C, ? extends Object> getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.l.f(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return Xe.u.a0(Xe.u.n0(this.b, new b(getProperTypeRelatedToStringify)), " & ", "{", "}", new c(getProperTypeRelatedToStringify), 24);
    }

    @Override // rg.a0
    public final Collection<AbstractC3250C> g() {
        return this.b;
    }

    @Override // rg.a0
    public final List<Bf.Z> getParameters() {
        return Xe.w.f10168a;
    }

    public final int hashCode() {
        return this.f27968c;
    }

    @Override // rg.a0
    public final yf.j j() {
        yf.j jVarJ = this.b.iterator().next().D0().j();
        kotlin.jvm.internal.l.e(jVarJ, "intersectedTypes.iterato…xt().constructor.builtIns");
        return jVarJ;
    }

    public final String toString() {
        return f(C3249B.f27972a);
    }
}
