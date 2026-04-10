package sg;

import A3.s2;
import E2.x;
import eg.C2274c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3248A;
import rg.C3251D;
import rg.J;
import rg.a0;
import rg.f0;
import rg.q0;
import ug.EnumC3427b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e extends Wg.b {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28357a = new a();
    }

    public static J C(J j10) {
        AbstractC3250C type;
        a0 a0VarD0 = j10.D0();
        C3248A c3248a = null;
        q0VarG0 = null;
        q0 q0VarG0 = null;
        if (a0VarD0 instanceof C2274c) {
            C2274c c2274c = (C2274c) a0VarD0;
            f0 f0Var = c2274c.f21690a;
            if (f0Var.b() != 2) {
                f0Var = null;
            }
            if (f0Var != null && (type = f0Var.getType()) != null) {
                q0VarG0 = type.G0();
            }
            q0 q0Var = q0VarG0;
            if (c2274c.b == null) {
                Collection<AbstractC3250C> collectionG = c2274c.g();
                ArrayList arrayList = new ArrayList(Xe.m.y(collectionG, 10));
                Iterator<T> it = collectionG.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC3250C) it.next()).G0());
                }
                f0 projection = c2274c.f21690a;
                kotlin.jvm.internal.l.f(projection, "projection");
                c2274c.b = new j(projection, new Af.q(arrayList, 1), null, null, 8);
            }
            EnumC3427b enumC3427b = EnumC3427b.f28838a;
            j jVar = c2274c.b;
            kotlin.jvm.internal.l.c(jVar);
            return new i(enumC3427b, jVar, q0Var, j10.C0(), j10.E0(), 32);
        }
        if (a0VarD0 instanceof fg.q) {
            ((fg.q) a0VarD0).getClass();
            Xe.m.y(null, 10);
            throw null;
        }
        if (!(a0VarD0 instanceof C3248A) || !j10.E0()) {
            return j10;
        }
        C3248A c3248a2 = (C3248A) a0VarD0;
        LinkedHashSet<AbstractC3250C> linkedHashSet = c3248a2.b;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(linkedHashSet, 10));
        Iterator<T> it2 = linkedHashSet.iterator();
        boolean z4 = false;
        while (it2.hasNext()) {
            arrayList2.add(s2.q((AbstractC3250C) it2.next()));
            z4 = true;
        }
        if (z4) {
            AbstractC3250C abstractC3250C = c3248a2.f27967a;
            q0 q0VarQ = abstractC3250C != null ? s2.q(abstractC3250C) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C3248A c3248a3 = new C3248A(linkedHashSet2);
            c3248a3.f27967a = q0VarQ;
            c3248a = c3248a3;
        }
        if (c3248a != null) {
            c3248a2 = c3248a;
        }
        return c3248a2.e();
    }

    public final q0 B(ug.g type) {
        q0 q0VarC;
        kotlin.jvm.internal.l.f(type, "type");
        if (!(type instanceof AbstractC3250C)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        q0 q0VarG0 = ((AbstractC3250C) type).G0();
        if (q0VarG0 instanceof J) {
            q0VarC = C((J) q0VarG0);
        } else {
            if (!(q0VarG0 instanceof AbstractC3275w)) {
                throw new We.h();
            }
            AbstractC3275w abstractC3275w = (AbstractC3275w) q0VarG0;
            J j10 = abstractC3275w.b;
            J jC = C(j10);
            J j11 = abstractC3275w.f28034c;
            J jC2 = C(j11);
            q0VarC = (jC == j10 && jC2 == j11) ? q0VarG0 : C3251D.c(jC, jC2);
        }
        f fVar = new f(1, this);
        AbstractC3250C abstractC3250CH = x.h(q0VarG0);
        return x.w(q0VarC, abstractC3250CH != null ? (AbstractC3250C) fVar.invoke(abstractC3250CH) : null);
    }
}
