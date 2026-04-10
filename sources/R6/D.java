package R6;

import A.C0627t1;
import A.N;
import A.S;
import A3.H2;
import J6.AbstractC0891a;
import J6.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;
import y6.EnumC3669J;
import y6.InterfaceC3661B;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends s implements Comparable<D> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AbstractC0891a.C0054a f8186m = new AbstractC0891a.C0054a(AbstractC0891a.C0054a.EnumC0055a.f3939a, "");
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L6.n<?> f8187c;
    public final AbstractC0891a d;
    public final J6.x e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.x f8188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e<C1046h> f8189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e<n> f8190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e<k> f8191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e<k> f8192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient J6.w f8193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient AbstractC0891a.C0054a f8194l;

    public class a implements g<Class<?>[]> {
        public a() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // R6.D.g
        public final Class<?>[] a(j jVar) {
            return D.this.d.c0(jVar);
        }
    }

    public class b implements g<AbstractC0891a.C0054a> {
        public b() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // R6.D.g
        public final AbstractC0891a.C0054a a(j jVar) {
            return D.this.d.N(jVar);
        }
    }

    public class c implements g<Boolean> {
        public c() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // R6.D.g
        public final Boolean a(j jVar) {
            return D.this.d.p0(jVar);
        }
    }

    public class d implements g<B> {
        public d() {
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // R6.D.g
        public final B a(j jVar) {
            D d = D.this;
            B bY = d.d.y(jVar);
            return bY != null ? d.d.z(jVar, bY) : bY;
        }
    }

    public static final class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f8199a;
        public final e<T> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final J6.x f8200c;
        public final boolean d;
        public final boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f8201f;

        public e(j jVar, e eVar, J6.x xVar, boolean z4, boolean z7, boolean z10) {
            this.f8199a = jVar;
            this.b = eVar;
            J6.x xVar2 = (xVar == null || xVar.d()) ? null : xVar;
            this.f8200c = xVar2;
            if (z4) {
                if (xVar2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (!xVar.c()) {
                    z4 = false;
                }
            }
            this.d = z4;
            this.e = z7;
            this.f8201f = z10;
        }

        public final e<T> a(e<T> eVar) {
            e<T> eVar2 = this.b;
            return eVar2 == null ? c(eVar) : c(eVar2.a(eVar));
        }

        public final e<T> b() {
            e<T> eVar = this.b;
            if (eVar == null) {
                return this;
            }
            e<T> eVarB = eVar.b();
            if (this.f8200c != null) {
                return eVarB.f8200c == null ? c(null) : c(eVarB);
            }
            if (eVarB.f8200c != null) {
                return eVarB;
            }
            boolean z4 = eVarB.e;
            boolean z7 = this.e;
            return z7 == z4 ? c(eVarB) : z7 ? c(null) : eVarB;
        }

        public final e<T> c(e<T> eVar) {
            if (eVar == this.b) {
                return this;
            }
            return new e<>(this.f8199a, eVar, this.f8200c, this.d, this.e, this.f8201f);
        }

        public final e<T> d() {
            e<T> eVarD;
            boolean z4 = this.f8201f;
            e<T> eVar = this.b;
            if (!z4) {
                return (eVar == null || (eVarD = eVar.d()) == eVar) ? this : c(eVarD);
            }
            if (eVar == null) {
                return null;
            }
            return eVar.d();
        }

        public final e<T> e() {
            if (this.b == null) {
                return this;
            }
            return new e<>(this.f8199a, null, this.f8200c, this.d, this.e, this.f8201f);
        }

        public final e<T> f() {
            e<T> eVar = this.b;
            e<T> eVarF = eVar == null ? null : eVar.f();
            return this.e ? c(eVarF) : eVarF;
        }

        public final String toString() {
            StringBuilder sbI = H2.i(this.f8199a.toString(), "[visible=");
            sbI.append(this.e);
            sbI.append(",ignore=");
            sbI.append(this.f8201f);
            sbI.append(",explicitName=");
            String strJ = S.j(sbI, this.d, "]");
            e<T> eVar = this.b;
            if (eVar == null) {
                return strJ;
            }
            StringBuilder sbI2 = H2.i(strJ, ", ");
            sbI2.append(eVar.toString());
            return sbI2.toString();
        }
    }

    public static class f<T extends j> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e<T> f8202a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8202a != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            e<T> eVar = this.f8202a;
            if (eVar == null) {
                throw new NoSuchElementException();
            }
            this.f8202a = eVar.b;
            return eVar.f8199a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public interface g<T> {
        T a(j jVar);
    }

    public D() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(L6.n<?> nVar, AbstractC0891a abstractC0891a, boolean z4, J6.x xVar, J6.x xVar2) {
        this.f8187c = nVar;
        this.d = abstractC0891a;
        this.f8188f = xVar;
        this.e = xVar2;
        this.b = z4;
    }

    public static boolean B(e eVar) {
        while (eVar != null) {
            if (eVar.f8200c != null && eVar.d) {
                return true;
            }
            eVar = eVar.b;
        }
        return false;
    }

    public static boolean C(e eVar) {
        while (eVar != null) {
            J6.x xVar = eVar.f8200c;
            if (xVar != null && xVar.c()) {
                return true;
            }
            eVar = eVar.b;
        }
        return false;
    }

    public static boolean D(e eVar) {
        J6.x xVar;
        while (eVar != null) {
            if (!eVar.f8201f && (xVar = eVar.f8200c) != null && xVar.c()) {
                return true;
            }
            eVar = eVar.b;
        }
        return false;
    }

    public static boolean E(e eVar) {
        while (eVar != null) {
            if (eVar.f8201f) {
                return true;
            }
            eVar = eVar.b;
        }
        return false;
    }

    public static boolean F(e eVar) {
        while (eVar != null) {
            if (eVar.e) {
                return true;
            }
            eVar = eVar.b;
        }
        return false;
    }

    public static e G(e eVar, G1.l lVar) {
        j jVar = (j) eVar.f8199a.n(lVar);
        e<T> eVar2 = eVar.b;
        if (eVar2 != 0) {
            eVar = eVar.c(G(eVar2, lVar));
        }
        if (jVar == eVar.f8199a) {
            return eVar;
        }
        return new e(jVar, eVar.b, eVar.f8200c, eVar.d, eVar.e, eVar.f8201f);
    }

    public static Set I(e eVar, Set set) {
        J6.x xVar;
        while (eVar != null) {
            if (eVar.d && (xVar = eVar.f8200c) != null) {
                if (set == null) {
                    set = new HashSet();
                }
                set.add(xVar);
            }
            eVar = eVar.b;
        }
        return set;
    }

    public static G1.l J(e eVar) {
        G1.l lVar = eVar.f8199a.b;
        e<T> eVar2 = eVar.b;
        return eVar2 != 0 ? G1.l.i(lVar, J(eVar2)) : lVar;
    }

    public static int K(k kVar) {
        String name = kVar.d.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith("is") || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    public static G1.l L(int i10, e... eVarArr) {
        G1.l lVarJ = J(eVarArr[i10]);
        do {
            i10++;
            if (i10 >= eVarArr.length) {
                return lVarJ;
            }
        } while (eVarArr[i10] == null);
        return G1.l.i(lVarJ, L(i10, eVarArr));
    }

    @Override // R6.s
    public final boolean A() {
        Boolean bool = (Boolean) O(new c());
        return bool != null && bool.booleanValue();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0023: INVOKE (r11v0 ?? I:java.util.HashMap), (r1v4 ?? I:java.lang.Object), (r8v0 ?? I:java.lang.Object) VIRTUAL call: java.util.HashMap.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void H(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0023: INVOKE (r11v0 ?? I:java.util.HashMap), (r1v4 ?? I:java.lang.Object), (r8v0 ?? I:java.lang.Object) VIRTUAL call: java.util.HashMap.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    public final k M(k kVar, k kVar2) {
        Class<?> declaringClass = kVar.d.getDeclaringClass();
        Class<?> declaringClass2 = kVar2.d.getDeclaringClass();
        if (declaringClass != declaringClass2) {
            if (declaringClass.isAssignableFrom(declaringClass2)) {
                return kVar2;
            }
            if (declaringClass2.isAssignableFrom(declaringClass)) {
                return kVar;
            }
        }
        String name = kVar2.d.getName();
        char c6 = 2;
        char c10 = (!name.startsWith("set") || name.length() <= 3) ? (char) 2 : (char) 1;
        String name2 = kVar.d.getName();
        if (name2.startsWith("set") && name2.length() > 3) {
            c6 = 1;
        }
        if (c10 != c6) {
            return c10 < c6 ? kVar2 : kVar;
        }
        AbstractC0891a abstractC0891a = this.d;
        if (abstractC0891a == null) {
            return null;
        }
        return abstractC0891a.s0(this.f8187c, kVar, kVar2);
    }

    public final void N(D d10) {
        e<C1046h> eVarA = this.f8189g;
        e<C1046h> eVar = d10.f8189g;
        if (eVarA == null) {
            eVarA = eVar;
        } else if (eVar != null) {
            eVarA = eVarA.a(eVar);
        }
        this.f8189g = eVarA;
        e<n> eVarA2 = this.f8190h;
        e<n> eVar2 = d10.f8190h;
        if (eVarA2 == null) {
            eVarA2 = eVar2;
        } else if (eVar2 != null) {
            eVarA2 = eVarA2.a(eVar2);
        }
        this.f8190h = eVarA2;
        e<k> eVarA3 = this.f8191i;
        e<k> eVar3 = d10.f8191i;
        if (eVarA3 == null) {
            eVarA3 = eVar3;
        } else if (eVar3 != null) {
            eVarA3 = eVarA3.a(eVar3);
        }
        this.f8191i = eVarA3;
        e<k> eVarA4 = this.f8192j;
        e<k> eVar4 = d10.f8192j;
        if (eVarA4 == null) {
            eVarA4 = eVar4;
        } else if (eVar4 != null) {
            eVarA4 = eVarA4.a(eVar4);
        }
        this.f8192j = eVarA4;
    }

    public final <T> T O(g<T> gVar) {
        e<k> eVar;
        e<C1046h> eVar2;
        if (this.d == null) {
            return null;
        }
        if (this.b) {
            e<k> eVar3 = this.f8191i;
            if (eVar3 != null) {
                tA = gVar.a(eVar3.f8199a);
            }
        } else {
            e<n> eVar4 = this.f8190h;
            tA = eVar4 != null ? gVar.a(eVar4.f8199a) : null;
            if (tA == null && (eVar = this.f8192j) != null) {
                tA = gVar.a(eVar.f8199a);
            }
        }
        return (tA != null || (eVar2 = this.f8189g) == null) ? tA : gVar.a(eVar2.f8199a);
    }

    public final j P() {
        if (this.b) {
            return l();
        }
        j jVarM = m();
        if (jVarM == null && (jVarM = s()) == null) {
            jVarM = o();
        }
        return jVarM == null ? l() : jVarM;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(D d10) {
        D d11 = d10;
        if (this.f8190h != null) {
            if (d11.f8190h == null) {
                return -1;
            }
        } else if (d11.f8190h != null) {
            return 1;
        }
        return getName().compareTo(d11.getName());
    }

    @Override // R6.s
    public final boolean e() {
        return (this.f8190h == null && this.f8192j == null && this.f8189g == null) ? false : true;
    }

    @Override // R6.s
    public final boolean f() {
        return (this.f8191i == null && this.f8189g == null) ? false : true;
    }

    @Override // R6.s
    public final J6.x getFullName() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    @Override // R6.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.w getMetadata() {
        j jVar;
        boolean z4;
        EnumC3669J enumC3669J;
        EnumC3669J enumC3669J2;
        Boolean boolT;
        if (this.f8193k == null) {
            boolean z7 = this.b;
            if (z7) {
                e<k> eVar = this.f8191i;
                if (eVar != null) {
                    jVar = eVar.f8199a;
                } else {
                    e<C1046h> eVar2 = this.f8189g;
                    jVar = eVar2 != null ? eVar2.f8199a : null;
                }
                if (jVar != null) {
                    this.f8193k = J6.w.f4035j;
                } else {
                    AbstractC0891a abstractC0891a = this.d;
                    Boolean boolM0 = abstractC0891a.m0(jVar);
                    String strG = abstractC0891a.G(jVar);
                    Integer numL = abstractC0891a.L(jVar);
                    String strF = abstractC0891a.F(jVar);
                    if (boolM0 == null && numL == null && strF == null) {
                        J6.w wVar = J6.w.f4035j;
                        if (strG != null) {
                            wVar = new J6.w(wVar.f4036a, strG, wVar.f4037c, wVar.d, wVar.e, wVar.f4038f, wVar.f4039g);
                        }
                        this.f8193k = wVar;
                    } else {
                        this.f8193k = J6.w.a(boolM0, strG, numL, strF);
                    }
                    if (!z7) {
                        J6.w wVarB = this.f8193k;
                        j jVarL = l();
                        if (jVarL == null || (boolT = abstractC0891a.t(jVar)) == null) {
                            z4 = true;
                        } else {
                            if (boolT.booleanValue()) {
                                wVarB = wVarB.b(new w.a(jVarL, false));
                            }
                            z4 = false;
                        }
                        InterfaceC3661B.a aVarW = abstractC0891a.W(jVar);
                        if (aVarW != null) {
                            EnumC3669J enumC3669J3 = EnumC3669J.d;
                            enumC3669J2 = aVarW.f30247a;
                            if (enumC3669J2 == enumC3669J3) {
                                enumC3669J2 = null;
                            }
                            enumC3669J = aVarW.b;
                            if (enumC3669J == enumC3669J3) {
                                enumC3669J = null;
                            }
                        } else {
                            enumC3669J = null;
                            enumC3669J2 = null;
                        }
                        L6.n<?> nVar = this.f8187c;
                        if (z4 || enumC3669J2 == null || enumC3669J == null) {
                            if (jVar instanceof k) {
                                k kVar = (k) jVar;
                                Class<?> cls = kVar.d.getParameterCount() > 0 ? kVar.t(0).f3983a : jVar.f().f3983a;
                                nVar.e(cls).getClass();
                            }
                        }
                        if (z4 || enumC3669J2 == null || enumC3669J == null) {
                            L6.o oVar = (L6.o) nVar;
                            oVar.f4795g.getClass();
                            if (enumC3669J2 == null) {
                                enumC3669J2 = null;
                            }
                            if (enumC3669J == null) {
                                enumC3669J = null;
                            }
                            if (z4) {
                                oVar.f4795g.getClass();
                                if (Boolean.TRUE.equals(null) && jVarL != null) {
                                    wVarB = wVarB.b(new w.a(jVarL, true));
                                }
                            }
                        }
                        EnumC3669J enumC3669J4 = enumC3669J2;
                        EnumC3669J enumC3669J5 = enumC3669J;
                        if (enumC3669J4 != null || enumC3669J5 != null) {
                            wVarB = new J6.w(wVarB.f4036a, wVarB.b, wVarB.f4037c, wVarB.d, wVarB.e, enumC3669J4, enumC3669J5);
                        }
                        this.f8193k = wVarB;
                    }
                }
            } else {
                e<n> eVar3 = this.f8190h;
                if (eVar3 != null) {
                    jVar = eVar3.f8199a;
                } else {
                    e<k> eVar4 = this.f8192j;
                    if (eVar4 != null) {
                        jVar = eVar4.f8199a;
                    } else {
                        e<C1046h> eVar5 = this.f8189g;
                        if (eVar5 != null) {
                            jVar = eVar5.f8199a;
                        } else {
                            e<k> eVar6 = this.f8191i;
                            if (eVar6 != null) {
                                jVar = eVar6.f8199a;
                            }
                        }
                    }
                }
                if (jVar != null) {
                }
            }
        }
        return this.f8193k;
    }

    @Override // b7.u
    public final String getName() {
        J6.x xVar = this.e;
        if (xVar == null) {
            return null;
        }
        return xVar.f4041a;
    }

    @Override // R6.s
    public final InterfaceC3694r.b h() {
        j jVarL = l();
        AbstractC0891a abstractC0891a = this.d;
        InterfaceC3694r.b bVarJ = abstractC0891a == null ? null : abstractC0891a.J(jVarL);
        return bVarJ == null ? InterfaceC3694r.b.e : bVarJ;
    }

    @Override // R6.s
    public final B i() {
        return (B) O(new d());
    }

    @Override // R6.s
    public final AbstractC0891a.C0054a j() {
        AbstractC0891a.C0054a c0054a = this.f8194l;
        AbstractC0891a.C0054a c0054a2 = f8186m;
        if (c0054a != null) {
            if (c0054a == c0054a2) {
                return null;
            }
            return c0054a;
        }
        AbstractC0891a.C0054a c0054a3 = (AbstractC0891a.C0054a) O(new b());
        if (c0054a3 != null) {
            c0054a2 = c0054a3;
        }
        this.f8194l = c0054a2;
        return c0054a3;
    }

    @Override // R6.s
    public final Class<?>[] k() {
        return (Class[]) O(new a());
    }

    @Override // R6.s
    public final n m() {
        e eVar = this.f8190h;
        if (eVar == null) {
            return null;
        }
        do {
            n nVar = (n) eVar.f8199a;
            if (nVar.f8236c instanceof C1044f) {
                return nVar;
            }
            eVar = eVar.b;
        } while (eVar != null);
        return (n) this.f8190h.f8199a;
    }

    /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: java.util.Iterator<?>, java.util.Iterator<R6.n> */
    @Override // R6.s
    public final Iterator<n> n() {
        e<n> eVar = this.f8190h;
        if (eVar == null) {
            return b7.i.f11434c;
        }
        f fVar = new f();
        fVar.f8202a = eVar;
        return fVar;
    }

    @Override // R6.s
    public final C1046h o() {
        e<C1046h> eVar = this.f8189g;
        if (eVar == null) {
            return null;
        }
        C1046h c1046h = (C1046h) eVar.f8199a;
        for (e eVar2 = eVar.b; eVar2 != null; eVar2 = eVar2.b) {
            C1046h c1046h2 = (C1046h) eVar2.f8199a;
            Class<?> declaringClass = c1046h.f8228c.getDeclaringClass();
            Class<?> declaringClass2 = c1046h2.f8228c.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    c1046h = c1046h2;
                } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + c1046h.i() + " vs " + c1046h2.i());
        }
        return c1046h;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // R6.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k p() {
        e eVar = this.f8191i;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.b;
        if (eVar2 == null) {
            return (k) eVar.f8199a;
        }
        while (true) {
            j jVar = eVar.f8199a;
            if (eVar2 == null) {
                this.f8191i = eVar.e();
                return (k) jVar;
            }
            k kVar = (k) jVar;
            Class<?> declaringClass = kVar.d.getDeclaringClass();
            k kVar2 = (k) eVar2.f8199a;
            Class<?> declaringClass2 = kVar2.d.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                int iK = K(kVar2);
                int iK2 = K(kVar);
                if (iK == iK2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + getName() + "\": " + kVar.i() + " vs " + kVar2.i());
                }
                if (iK < iK2) {
                    eVar = eVar2;
                }
            } else if (!declaringClass.isAssignableFrom(declaringClass2)) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    continue;
                }
            }
            eVar2 = eVar2.b;
        }
    }

    @Override // R6.s
    public final J6.i q() {
        if (this.b) {
            AbstractC1040b abstractC1040bP = p();
            return (abstractC1040bP == null && (abstractC1040bP = o()) == null) ? a7.o.o() : abstractC1040bP.f();
        }
        AbstractC1040b abstractC1040bM = m();
        if (abstractC1040bM == null) {
            k kVarS = s();
            if (kVarS != null) {
                return kVarS.t(0);
            }
            abstractC1040bM = o();
        }
        return (abstractC1040bM == null && (abstractC1040bM = p()) == null) ? a7.o.o() : abstractC1040bM.f();
    }

    @Override // R6.s
    public final Class<?> r() {
        return q().f3983a;
    }

    @Override // R6.s
    public final k s() {
        j jVar;
        e eVar = this.f8192j;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.b;
        if (eVar2 == null) {
            return (k) eVar.f8199a;
        }
        while (true) {
            j jVar2 = eVar.f8199a;
            if (eVar2 == null) {
                this.f8192j = eVar.e();
                return (k) jVar2;
            }
            j jVar3 = eVar2.f8199a;
            k kVarM = M((k) jVar2, (k) jVar3);
            e eVar3 = eVar2.b;
            if (kVarM != jVar2) {
                if (kVarM != jVar3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(jVar2);
                    arrayList.add(jVar3);
                    while (true) {
                        jVar = eVar.f8199a;
                        if (eVar3 == null) {
                            break;
                        }
                        j jVar4 = eVar3.f8199a;
                        k kVarM2 = M((k) jVar, (k) jVar4);
                        if (kVarM2 != jVar) {
                            if (kVarM2 == jVar4) {
                                arrayList.clear();
                                eVar = eVar3;
                            } else {
                                arrayList.add(jVar4);
                            }
                        }
                        eVar3 = eVar3.b;
                    }
                    if (arrayList.isEmpty()) {
                        this.f8192j = eVar.e();
                        return (k) jVar;
                    }
                    throw new IllegalArgumentException(N.g("Conflicting setter definitions for property \"", getName(), "\": ", (String) arrayList.stream().map(new C0627t1(7)).collect(Collectors.joining(" vs "))));
                }
                eVar = eVar2;
            }
            eVar2 = eVar3;
        }
    }

    @Override // R6.s
    public final J6.x t() {
        AbstractC0891a abstractC0891a;
        j jVarP = P();
        if (jVarP == null || (abstractC0891a = this.d) == null) {
            return null;
        }
        return abstractC0891a.d0(jVarP);
    }

    public final String toString() {
        return "[Property '" + this.e + "'; ctors: " + this.f8190h + ", field(s): " + this.f8189g + ", getter(s): " + this.f8191i + ", setter(s): " + this.f8192j + "]";
    }

    @Override // R6.s
    public final boolean u() {
        return this.f8190h != null;
    }

    @Override // R6.s
    public final boolean v() {
        return this.f8189g != null;
    }

    @Override // R6.s
    public final boolean w(J6.x xVar) {
        return this.e.equals(xVar);
    }

    @Override // R6.s
    public final boolean x() {
        return this.f8192j != null;
    }

    @Override // R6.s
    public final boolean y() {
        return C(this.f8189g) || C(this.f8191i) || C(this.f8192j) || B(this.f8190h);
    }

    @Override // R6.s
    public final boolean z() {
        return B(this.f8189g) || B(this.f8191i) || B(this.f8192j) || B(this.f8190h);
    }

    public D(D d10, J6.x xVar) {
        this.f8187c = d10.f8187c;
        this.d = d10.d;
        this.f8188f = d10.f8188f;
        this.e = xVar;
        this.f8189g = d10.f8189g;
        this.f8190h = d10.f8190h;
        this.f8191i = d10.f8191i;
        this.f8192j = d10.f8192j;
        this.b = d10.b;
    }
}
