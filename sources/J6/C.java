package J6;

import A.N;
import A.P;
import L6.i;
import R6.AbstractC1040b;
import R6.C1042d;
import Y6.m;
import Z6.C1149u;
import Z6.J;
import Z6.Q;
import b7.E;
import java.io.IOException;
import java.text.DateFormat;
import java.util.concurrent.atomic.AtomicReference;
import miuix.animation.internal.AnimTask;
import y6.AbstractC3670K;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Y6.c f3929k = new Y6.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y6.q f3930l = new Y6.q(Object.class, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f3931a;
    public final X6.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X6.o f3932c;
    public transient i.a d;
    public final Y6.q e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f3933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y6.c f3934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y6.m f3935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DateFormat f3936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3937j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C() {
        this.e = f3930l;
        this.f3933f = C1149u.f10486c;
        this.f3934g = f3929k;
        this.f3931a = null;
        this.b = null;
        X6.o oVar = new X6.o();
        oVar.f10074a = new b7.o(Math.min(64, 1000), AnimTask.MAX_MAIN_THREAD_TASK_SIZE);
        oVar.b = new AtomicReference();
        this.f3932c = oVar;
        this.f3935h = null;
        this.d = null;
        this.f3937j = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: J6.n<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> A(n<?> nVar, InterfaceC0893c interfaceC0893c) throws k {
        return (nVar == 0 || !(nVar instanceof X6.i)) ? nVar : ((X6.i) nVar).a(this, interfaceC0893c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: J6.n<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> B(n<?> nVar, InterfaceC0893c interfaceC0893c) throws k {
        return (nVar == 0 || !(nVar instanceof X6.i)) ? nVar : ((X6.i) nVar).a(this, interfaceC0893c);
    }

    public abstract Object C(Class cls) throws k;

    public abstract boolean D(Object obj) throws k;

    public final void E(R6.q qVar, R6.s sVar, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        StringBuilder sbG = P.g("Invalid definition for property ", d.b(sVar.getName()), " (of type ", b7.i.z(qVar.f3941a.f3983a), "): ");
        sbG.append(str);
        throw new P6.b(((X6.j) this).f10070o, sbG.toString());
    }

    public final void F(AbstractC0892b abstractC0892b, String str, Object... objArr) throws k {
        String strZ = b7.i.z(abstractC0892b.f3941a.f3983a);
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new P6.b(((X6.j) this).f10070o, N.g("Invalid type definition for type ", strZ, ": ", str));
    }

    public abstract n<Object> G(AbstractC1040b abstractC1040b, Object obj) throws k;

    @Override // J6.d
    public final L6.n d() {
        return this.f3931a;
    }

    @Override // J6.d
    public final a7.o e() {
        return this.f3931a.b.f4760a;
    }

    @Override // J6.d
    public final Object i(String str) throws k {
        throw new P6.b(((X6.j) this).f10070o, str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: J6.n<java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v1 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final J6.n<java.lang.Object> j(J6.i r6) throws J6.k {
        /*
            r5 = this;
            J6.n r0 = r5.l(r6)     // Catch: java.lang.IllegalArgumentException -> L35
            if (r0 == 0) goto L34
            X6.o r1 = r5.f3932c
            monitor-enter(r1)
            java.io.Serializable r2 = r1.f10074a     // Catch: java.lang.Throwable -> L24
            b7.o r2 = (b7.o) r2     // Catch: java.lang.Throwable -> L24
            b7.E r3 = new b7.E     // Catch: java.lang.Throwable -> L24
            r4 = 0
            r3.<init>(r6, r4)     // Catch: java.lang.Throwable -> L24
            c7.c<K, V> r6 = r2.f11446a     // Catch: java.lang.Throwable -> L24
            java.lang.Object r6 = r6.g(r3, r0, r4)     // Catch: java.lang.Throwable -> L24
            if (r6 != 0) goto L26
            java.io.Serializable r6 = r1.b     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.atomic.AtomicReference r6 = (java.util.concurrent.atomic.AtomicReference) r6     // Catch: java.lang.Throwable -> L24
            r2 = 0
            r6.set(r2)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r5 = move-exception
            goto L32
        L26:
            boolean r6 = r0 instanceof X6.n     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L30
            r6 = r0
            X6.n r6 = (X6.n) r6     // Catch: java.lang.Throwable -> L24
            r6.b(r5)     // Catch: java.lang.Throwable -> L24
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            goto L34
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r5
        L34:
            return r0
        L35:
            r6 = move-exception
            java.lang.String r0 = b7.i.i(r6)
            X6.j r5 = (X6.j) r5
            z6.f r5 = r5.f10070o
            J6.k r1 = new J6.k
            r1.<init>(r5, r0, r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J6.C.j(J6.i):J6.n");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: J6.n<java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v2 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final J6.n<java.lang.Object> k(java.lang.Class<?> r8) throws J6.k {
        /*
            r7 = this;
            J6.A r0 = r7.f3931a
            J6.i r0 = r0.c(r8)
            r1 = 0
            J6.n r2 = r7.l(r0)     // Catch: java.lang.IllegalArgumentException -> L4c
            if (r2 == 0) goto L4b
            X6.o r3 = r7.f3932c
            monitor-enter(r3)
            java.io.Serializable r4 = r3.f10074a     // Catch: java.lang.Throwable -> L45
            b7.o r4 = (b7.o) r4     // Catch: java.lang.Throwable -> L45
            b7.E r5 = new b7.E     // Catch: java.lang.Throwable -> L45
            r6 = 0
            r5.<init>(r8, r6)     // Catch: java.lang.Throwable -> L45
            c7.c<K, V> r8 = r4.f11446a     // Catch: java.lang.Throwable -> L45
            java.lang.Object r8 = r8.g(r5, r2, r6)     // Catch: java.lang.Throwable -> L45
            java.io.Serializable r4 = r3.f10074a     // Catch: java.lang.Throwable -> L45
            b7.o r4 = (b7.o) r4     // Catch: java.lang.Throwable -> L45
            b7.E r5 = new b7.E     // Catch: java.lang.Throwable -> L45
            r5.<init>(r0, r6)     // Catch: java.lang.Throwable -> L45
            c7.c<K, V> r0 = r4.f11446a     // Catch: java.lang.Throwable -> L45
            java.lang.Object r0 = r0.g(r5, r2, r6)     // Catch: java.lang.Throwable -> L45
            if (r8 == 0) goto L33
            if (r0 != 0) goto L3a
        L33:
            java.io.Serializable r8 = r3.b     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.atomic.AtomicReference r8 = (java.util.concurrent.atomic.AtomicReference) r8     // Catch: java.lang.Throwable -> L45
            r8.set(r1)     // Catch: java.lang.Throwable -> L45
        L3a:
            boolean r8 = r2 instanceof X6.n     // Catch: java.lang.Throwable -> L45
            if (r8 == 0) goto L47
            r8 = r2
            X6.n r8 = (X6.n) r8     // Catch: java.lang.Throwable -> L45
            r8.b(r7)     // Catch: java.lang.Throwable -> L45
            goto L47
        L45:
            r7 = move-exception
            goto L49
        L47:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L45
            goto L4b
        L49:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L45
            throw r7
        L4b:
            return r2
        L4c:
            r8 = move-exception
            java.lang.String r8 = b7.i.i(r8)
            r7.i(r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J6.C.k(java.lang.Class):J6.n");
    }

    public final n<Object> l(i iVar) throws k {
        i iVarR0;
        X6.f fVar = this.b;
        fVar.getClass();
        A a10 = this.f3931a;
        R6.q qVarQ = a10.q(iVar);
        C1042d c1042d = qVarQ.e;
        n<Object> nVarE = X6.b.e(this, c1042d);
        if (nVarE != null) {
            return nVarE;
        }
        AbstractC0891a abstractC0891aD = a10.d();
        boolean z4 = false;
        if (abstractC0891aD == null) {
            iVarR0 = iVar;
        } else {
            try {
                iVarR0 = abstractC0891aD.r0(a10, c1042d, iVar);
            } catch (k e) {
                F(qVarQ, e.getMessage(), new Object[0]);
                throw null;
            }
        }
        if (iVarR0 != iVar) {
            if (!iVarR0.u(iVar.f3983a)) {
                qVarQ = a10.q(iVarR0);
            }
            z4 = true;
        }
        AbstractC0891a abstractC0891a = qVarQ.d;
        b7.k<Object, Object> kVarB = abstractC0891a != null ? qVarQ.b(abstractC0891a.R(qVarQ.e)) : null;
        if (kVarB == null) {
            return fVar.h(this, iVarR0, qVarQ, z4);
        }
        e();
        i outputType = kVarB.getOutputType();
        if (!outputType.u(iVarR0.f3983a)) {
            qVarQ = a10.q(outputType);
            nVarE = X6.b.e(this, qVarQ.e);
        }
        if (nVarE == null && !outputType.A()) {
            nVarE = fVar.h(this, outputType, qVarQ, true);
        }
        return new J(kVarB, outputType, nVarE);
    }

    public final DateFormat m() {
        DateFormat dateFormat = this.f3936i;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f3931a.b.e.clone();
        this.f3936i = dateFormat2;
        return dateFormat2;
    }

    public final i n(i iVar, Class<?> cls) throws IllegalArgumentException {
        return iVar.u(cls) ? iVar : this.f3931a.b.f4760a.j(iVar, cls, true);
    }

    public final void o(AbstractC3745f abstractC3745f) throws IOException {
        if (this.f3937j) {
            abstractC3745f.t();
        } else {
            this.f3933f.f(null, abstractC3745f, this);
        }
    }

    public final n<Object> p(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        n nVarA = this.f3935h.a(iVar);
        return (nVarA == null && (nVarA = this.f3932c.a(iVar)) == null && (nVarA = j(iVar)) == null) ? z(iVar.f3983a) : B(nVarA, interfaceC0893c);
    }

    public final n<Object> q(Class<?> cls, InterfaceC0893c interfaceC0893c) throws k {
        n nVarB = this.f3935h.b(cls);
        if (nVarB == null) {
            X6.o oVar = this.f3932c;
            n nVarB2 = oVar.b(cls);
            if (nVarB2 == null) {
                nVarB = oVar.a(this.f3931a.c(cls));
                if (nVarB == null && (nVarB = k(cls)) == null) {
                    return z(cls);
                }
            } else {
                nVarB = nVarB2;
            }
        }
        return B(nVarB, interfaceC0893c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: J6.C */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: J6.n */
    /* JADX WARN: Multi-variable type inference failed */
    public final n<Object> r(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        n nVarB = this.b.b(this, iVar);
        if (nVarB instanceof X6.n) {
            ((X6.n) nVarB).b(this);
        }
        return B(nVarB, interfaceC0893c);
    }

    public abstract Y6.u s(Object obj, AbstractC3670K<?> abstractC3670K);

    public final n<Object> t(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        n nVarA = this.f3935h.a(iVar);
        return (nVarA == null && (nVarA = this.f3932c.a(iVar)) == null && (nVarA = j(iVar)) == null) ? z(iVar.f3983a) : A(nVarA, interfaceC0893c);
    }

    public final n<Object> u(Class<?> cls, InterfaceC0893c interfaceC0893c) throws k {
        n nVarB = this.f3935h.b(cls);
        if (nVarB == null) {
            X6.o oVar = this.f3932c;
            n nVarB2 = oVar.b(cls);
            if (nVarB2 == null) {
                nVarB = oVar.a(this.f3931a.c(cls));
                if (nVarB == null && (nVarB = k(cls)) == null) {
                    return z(cls);
                }
            } else {
                nVarB = nVarB2;
            }
        }
        return A(nVarB, interfaceC0893c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: J6.n */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: J6.n */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: J6.n */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final n v(Class cls) throws k {
        n<Object> nVar;
        n nVar2;
        Y6.m mVar = this.f3935h;
        mVar.getClass();
        m.a aVar = mVar.f10281a[(cls.getName().hashCode() + 1) & mVar.b];
        if (aVar == null) {
            nVar = null;
        } else if (aVar.f10283c != cls || !aVar.e) {
            while (true) {
                aVar = aVar.b;
                if (aVar == null) {
                    break;
                }
                if (aVar.f10283c == cls && aVar.e) {
                    nVar = aVar.f10282a;
                    break;
                }
            }
        } else {
            nVar = aVar.f10282a;
        }
        if (nVar != null) {
            return nVar;
        }
        X6.o oVar = this.f3932c;
        synchronized (oVar) {
            nVar2 = (n) ((b7.o) oVar.f10074a).f11446a.get(new E((Class<?>) cls, true));
        }
        if (nVar2 != null) {
            return nVar2;
        }
        n<Object> nVarY = y(cls, null);
        X6.f fVar = this.b;
        A a10 = this.f3931a;
        U6.h hVarC = fVar.c(a10, a10.c(cls));
        n pVar = nVarY;
        if (hVarC != null) {
            pVar = new Y6.p(hVarC.a(null), nVarY);
        }
        X6.o oVar2 = this.f3932c;
        synchronized (oVar2) {
            try {
                if (((b7.o) oVar2.f10074a).f11446a.g((K) new E((Class<?>) cls, true), (V) pVar, false) == null) {
                    ((AtomicReference) oVar2.b).set(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pVar;
    }

    public final n<Object> w(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        if (iVar == null) {
            throw new k(((X6.j) this).f10070o, "Null passed for `valueType` of `findValueSerializer()`", (Throwable) null);
        }
        n nVarA = this.f3935h.a(iVar);
        return (nVarA == null && (nVarA = this.f3932c.a(iVar)) == null && (nVarA = j(iVar)) == null) ? z(iVar.f3983a) : B(nVarA, interfaceC0893c);
    }

    public final n<Object> x(Class<?> cls) throws k {
        n<Object> nVarB = this.f3935h.b(cls);
        if (nVarB != null) {
            return nVarB;
        }
        X6.o oVar = this.f3932c;
        n<Object> nVarB2 = oVar.b(cls);
        if (nVarB2 != null) {
            return nVarB2;
        }
        n<Object> nVarA = oVar.a(this.f3931a.c(cls));
        if (nVarA != null) {
            return nVarA;
        }
        n<Object> nVarK = k(cls);
        return nVarK == null ? z(cls) : nVarK;
    }

    public final n<Object> y(Class<?> cls, InterfaceC0893c interfaceC0893c) throws k {
        n nVarB = this.f3935h.b(cls);
        if (nVarB == null) {
            X6.o oVar = this.f3932c;
            n nVarB2 = oVar.b(cls);
            if (nVarB2 == null) {
                nVarB = oVar.a(this.f3931a.c(cls));
                if (nVarB == null && (nVarB = k(cls)) == null) {
                    return z(cls);
                }
            } else {
                nVarB = nVarB2;
            }
        }
        return B(nVarB, interfaceC0893c);
    }

    public final n<Object> z(Class<?> cls) {
        return cls == Object.class ? this.e : new Y6.q(cls, 0);
    }

    public C(C c6, A a10, X6.f fVar) {
        this.e = f3930l;
        this.f3933f = C1149u.f10486c;
        Y6.c cVar = f3929k;
        this.f3934g = cVar;
        this.b = fVar;
        this.f3931a = a10;
        X6.o oVar = c6.f3932c;
        this.f3932c = oVar;
        this.e = c6.e;
        Q q10 = c6.f3933f;
        this.f3933f = q10;
        this.f3934g = c6.f3934g;
        this.f3937j = q10 == cVar;
        a10.getClass();
        this.d = a10.e;
        Y6.m mVar = (Y6.m) ((AtomicReference) oVar.b).get();
        if (mVar == null) {
            synchronized (oVar) {
                mVar = (Y6.m) ((AtomicReference) oVar.b).get();
                if (mVar == null) {
                    Y6.m mVar2 = new Y6.m((b7.o) oVar.f10074a);
                    ((AtomicReference) oVar.b).set(mVar2);
                    mVar = mVar2;
                }
            }
        }
        this.f3935h = mVar;
    }
}
