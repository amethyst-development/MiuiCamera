package sg;

import Xe.w;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import rg.AbstractC3250C;
import rg.C3248A;
import rg.C3251D;
import rg.C3256c;
import rg.C3270q;
import rg.J;
import rg.N;
import rg.S;
import rg.W;
import rg.Y;
import rg.Z;
import rg.a0;
import rg.q0;
import sg.k;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f28371a = new q();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f28372a;
        public static final C0402a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f28373c;
        public static final b d;
        public static final /* synthetic */ a[] e;

        /* JADX INFO: renamed from: sg.q$a$a, reason: collision with other inner class name */
        public static final class C0402a extends a {
            public C0402a() {
                super("ACCEPT_NULL", 1);
            }

            @Override // sg.q.a
            public final a a(q0 nextType) {
                kotlin.jvm.internal.l.f(nextType, "nextType");
                return a.b(nextType);
            }
        }

        public static final class b extends a {
            public b() {
                super("NOT_NULL", 3);
            }

            @Override // sg.q.a
            public final a a(q0 nextType) {
                kotlin.jvm.internal.l.f(nextType, "nextType");
                return this;
            }
        }

        public static final class c extends a {
            public c() {
                super("START", 0);
            }

            @Override // sg.q.a
            public final a a(q0 nextType) {
                kotlin.jvm.internal.l.f(nextType, "nextType");
                return a.b(nextType);
            }
        }

        public static final class d extends a {
            public d() {
                super("UNKNOWN", 2);
            }

            @Override // sg.q.a
            public final a a(q0 nextType) {
                kotlin.jvm.internal.l.f(nextType, "nextType");
                a aVarB = a.b(nextType);
                return aVarB == a.b ? this : aVarB;
            }
        }

        static {
            c cVar = new c();
            f28372a = cVar;
            C0402a c0402a = new C0402a();
            b = c0402a;
            d dVar = new d();
            f28373c = dVar;
            b bVar = new b();
            d = bVar;
            e = new a[]{cVar, c0402a, dVar, bVar};
        }

        public a() {
            throw null;
        }

        public static a b(q0 q0Var) {
            kotlin.jvm.internal.l.f(q0Var, "<this>");
            if (q0Var.E0()) {
                return b;
            }
            boolean z4 = q0Var instanceof C3270q;
            b bVar = d;
            if (!z4 || !(((C3270q) q0Var).b instanceof S)) {
                boolean z7 = q0Var instanceof S;
                d dVar = f28373c;
                if (z7 || !C3256c.a(C3353a.a(false, true, o.f28369a, null, null, 24), Ae.b.q(q0Var), Z.b.C0397b.f27998a)) {
                    return dVar;
                }
            }
            return bVar;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }

        public abstract a a(q0 q0Var);
    }

    public static ArrayList a(AbstractCollection abstractCollection, lf.p pVar) {
        ArrayList arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.l.e(it, "filteredTypes.iterator()");
        while (it.hasNext()) {
            J upper = (J) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    J lower = (J) it2.next();
                    if (lower != upper) {
                        kotlin.jvm.internal.l.e(lower, "lower");
                        kotlin.jvm.internal.l.e(upper, "upper");
                        if (((Boolean) pVar.mo1invoke(lower, upper)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:123:0x0104 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:125:0x0104 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:140:0x01b0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:142:0x01b0 */
    /* JADX DEBUG: Type inference failed for r12v5. Raw type applied. Possible types: xg.c<T>, xg.c */
    /* JADX DEBUG: Type inference failed for r13v6. Raw type applied. Possible types: xg.c<T>, xg.c */
    /* JADX DEBUG: Type inference failed for r4v23. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [rg.Y] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, rg.Y, xg.a, xg.e] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18, types: [rg.J] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, rg.C, rg.J] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final J b(ArrayList arrayList) {
        J j10;
        J jE;
        arrayList.size();
        ArrayList<J> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            J j11 = (J) it.next();
            if (j11.D0() instanceof C3248A) {
                Collection<AbstractC3250C> collectionG = j11.D0().g();
                kotlin.jvm.internal.l.e(collectionG, "type.constructor.supertypes");
                Collection<AbstractC3250C> collection = collectionG;
                ArrayList arrayList3 = new ArrayList(Xe.m.y(collection, 10));
                for (AbstractC3250C it2 : collection) {
                    kotlin.jvm.internal.l.e(it2, "it");
                    J jS = Ae.b.s(it2);
                    if (j11.E0()) {
                        jS = jS.H0(true);
                    }
                    arrayList3.add(jS);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(j11);
            }
        }
        a aVarA = a.f28372a;
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            aVarA = aVarA.a((q0) it3.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (J jH0 : arrayList2) {
            if (aVarA == a.d) {
                if (jH0 instanceof i) {
                    i iVar = (i) jH0;
                    kotlin.jvm.internal.l.f(iVar, "<this>");
                    jH0 = new i(iVar.b, iVar.f28360c, iVar.d, iVar.e, iVar.f28361f, true);
                }
                kotlin.jvm.internal.l.f(jH0, "<this>");
                J jA = C3270q.a.a(jH0, false);
                jH0 = (jA == null && (jA = N.b(jH0)) == null) ? jH0.H0(false) : jA;
            }
            linkedHashSet.add(jH0);
        }
        ArrayList arrayList4 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((J) it4.next()).C0());
        }
        Iterator it5 = arrayList4.iterator();
        if (!it5.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it5.next();
        while (true) {
            j10 = null;
            if (!it5.hasNext()) {
                break;
            }
            Y other = (Y) it5.next();
            next = (Y) next;
            next.getClass();
            kotlin.jvm.internal.l.f(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection<Integer> collectionValues = Y.b.f30200a.values();
                kotlin.jvm.internal.l.e(collectionValues, "idPerType.values");
                Iterator<Integer> it6 = collectionValues.iterator();
                while (it6.hasNext()) {
                    int iIntValue = it6.next().intValue();
                    W w5 = (W) next.f30158a.get(iIntValue);
                    W w10 = (W) other.f30158a.get(iIntValue);
                    Ag.a.e(arrayList5, w5 == null ? w10 != null ? w10.c(w5) : null : w5.c(w10));
                }
                next = Y.a.c(arrayList5);
            }
        }
        Y y10 = (Y) next;
        if (linkedHashSet.size() == 1) {
            jE = (J) Xe.u.i0(linkedHashSet);
        } else {
            new r(linkedHashSet);
            ArrayList arrayListA = a(linkedHashSet, new s(2, this));
            arrayListA.isEmpty();
            if (!arrayListA.isEmpty()) {
                Iterator it7 = arrayListA.iterator();
                if (!it7.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                ?? next2 = it7.next();
                while (it7.hasNext()) {
                    J j12 = (J) it7.next();
                    next2 = (J) next2;
                    if (next2 != 0 && j12 != null) {
                        a0 a0VarD0 = next2.D0();
                        a0 a0VarD02 = j12.D0();
                        boolean z4 = a0VarD0 instanceof fg.n;
                        if (z4 && (a0VarD02 instanceof fg.n)) {
                            Set<AbstractC3250C> set = ((fg.n) a0VarD0).f22166a;
                            Set<AbstractC3250C> other2 = ((fg.n) a0VarD02).f22166a;
                            kotlin.jvm.internal.l.f(set, "<this>");
                            kotlin.jvm.internal.l.f(other2, "other");
                            Set setV0 = Xe.u.v0(set);
                            Xe.q.H(setV0, other2);
                            fg.n nVar = new fg.n(setV0);
                            Y.b.getClass();
                            Y attributes = Y.f27991c;
                            kotlin.jvm.internal.l.f(attributes, "attributes");
                            next2 = C3251D.f(w.f10168a, C3393i.b(2, new String[]{"unknown integer literal type"}, true), attributes, nVar, false);
                        } else if (z4) {
                            if (!((fg.n) a0VarD0).f22166a.contains(j12)) {
                                j12 = null;
                            }
                            next2 = j12;
                        } else if (!(a0VarD02 instanceof fg.n) || !((fg.n) a0VarD02).f22166a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                j10 = (J) next2;
            }
            if (j10 != null) {
                jE = j10;
            } else {
                k.b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new t(2, k.a.b));
                arrayListA2.isEmpty();
                jE = arrayListA2.size() < 2 ? (J) Xe.u.i0(arrayListA2) : new C3248A(linkedHashSet).e();
            }
        }
        return jE.J0(y10);
    }
}
