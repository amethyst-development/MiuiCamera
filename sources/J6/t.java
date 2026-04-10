package J6;

import A.Q;
import L6.j;
import M6.l;
import R6.E;
import R6.H;
import R6.w;
import W6.p;
import X6.j;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import y6.EnumC3675P;
import y6.InterfaceC3682f;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.AbstractC3752m;
import z6.C3741b;
import z6.C3743d;
import z6.C3749j;
import z6.EnumC3751l;
import z6.InterfaceC3759t;

/* JADX INFO: loaded from: classes2.dex */
public class t extends AbstractC3752m implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final L6.a f4021k = new L6.a(null, new R6.x(), a7.o.e, b7.B.f11389m, Locale.getDefault(), C3741b.f30567a, new w.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3743d f4022a;
    public a7.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L6.g f4023c;
    public A d;
    public X6.j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X6.f f4024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f4025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M6.l f4026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinkedHashSet f4027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap<i, j<Object>> f4028j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t() {
        this(null);
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(Q.e("argument \"", str, "\" is null"));
        }
    }

    public static void g(AbstractC3748i abstractC3748i, l.a aVar, i iVar) throws IOException {
        EnumC3751l enumC3751lY = abstractC3748i.Y();
        if (enumC3751lY != null) {
            Annotation[] annotationArr = b7.i.f11433a;
            throw new P6.f((Closeable) abstractC3748i, "Trailing token (of type " + enumC3751lY + ") found after value (bound as " + b7.i.z(iVar == null ? null : iVar.f3983a) + "): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`");
        }
    }

    @Override // z6.AbstractC3752m
    public void a(AbstractC3745f abstractC3745f, Object obj) throws IOException {
        b(abstractC3745f, "g");
        A a10 = this.d;
        if (a10.r(B.INDENT_OUTPUT) && abstractC3745f.f30577a == null) {
            I6.e eVarI = a10.f3906l;
            if (eVarI != null) {
                eVarI = eVarI.i();
            }
            abstractC3745f.f30577a = eVarI;
        }
        if (!a10.r(B.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            f(a10).I(abstractC3745f, obj);
            if (a10.r(B.FLUSH_AFTER_WRITE_VALUE)) {
                abstractC3745f.flush();
                return;
            }
            return;
        }
        Closeable closeable = (Closeable) obj;
        try {
            f(a10).I(abstractC3745f, obj);
            if (a10.r(B.FLUSH_AFTER_WRITE_VALUE)) {
                abstractC3745f.flush();
            }
            closeable.close();
        } catch (Exception e) {
            b7.i.g(null, closeable, e);
            throw null;
        }
    }

    public final j c(l.a aVar, i iVar) throws e {
        ConcurrentHashMap<i, j<Object>> concurrentHashMap = this.f4028j;
        j<Object> jVar = concurrentHashMap.get(iVar);
        if (jVar != null) {
            return jVar;
        }
        j<Object> jVarT = aVar.t(iVar);
        if (jVarT != null) {
            concurrentHashMap.put(iVar, jVarT);
            return jVarT;
        }
        aVar.i("Cannot find a deserializer for type " + iVar);
        throw null;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final Object d(i iVar, AbstractC3748i abstractC3748i) throws IOException {
        Object objA0;
        try {
            f fVar = this.f4025g;
            l.a aVar = (l.a) this.f4026h;
            aVar.getClass();
            l.a aVar2 = new l.a(aVar, fVar, abstractC3748i);
            this.f4025g.getClass();
            EnumC3751l enumC3751lE = abstractC3748i.e();
            if (enumC3751lE == null && (enumC3751lE = abstractC3748i.Y()) == null) {
                throw new P6.f(abstractC3748i, "No content to map due to end-of-input");
            }
            if (enumC3751lE == EnumC3751l.VALUE_NULL) {
                objA0 = c(aVar2, iVar).d(aVar2);
            } else if (enumC3751lE == EnumC3751l.END_ARRAY || enumC3751lE == EnumC3751l.END_OBJECT) {
                objA0 = null;
            } else {
                objA0 = aVar2.a0(abstractC3748i, iVar, c(aVar2, iVar));
                aVar2.Z();
            }
            if (fVar.r(h.FAIL_ON_TRAILING_TOKENS)) {
                g(abstractC3748i, aVar2, iVar);
            }
            abstractC3748i.close();
            return objA0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (abstractC3748i != null) {
                    try {
                        abstractC3748i.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final l e(AbstractC3748i abstractC3748i) throws IOException {
        l lVar;
        try {
            i iVarK = this.b.k(l.class);
            f fVar = this.f4025g;
            fVar.getClass();
            EnumC3751l enumC3751lE = abstractC3748i.e();
            W6.l lVar2 = fVar.f3946l;
            if (enumC3751lE == null && (enumC3751lE = abstractC3748i.Y()) == null) {
                lVar2.getClass();
                W6.o oVar = W6.o.f9829a;
                abstractC3748i.close();
                return oVar;
            }
            l.a aVar = (l.a) this.f4026h;
            aVar.getClass();
            l.a aVar2 = new l.a(aVar, fVar, abstractC3748i);
            if (enumC3751lE == EnumC3751l.VALUE_NULL) {
                lVar2.getClass();
                lVar = W6.q.f9838a;
            } else {
                lVar = (l) aVar2.a0(abstractC3748i, iVarK, c(aVar2, iVarK));
            }
            if (fVar.r(h.FAIL_ON_TRAILING_TOKENS)) {
                g(abstractC3748i, aVar2, iVarK);
            }
            abstractC3748i.close();
            return lVar;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (abstractC3748i != null) {
                    try {
                        abstractC3748i.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public final j.a f(A a10) {
        X6.j jVar = this.e;
        X6.f fVar = this.f4024f;
        j.a aVar = (j.a) jVar;
        aVar.getClass();
        return new j.a(aVar, a10, fVar);
    }

    public final void h(AbstractC3745f abstractC3745f, Object obj) throws IOException {
        A a10 = this.d;
        if (!a10.r(B.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            try {
                f(a10).I(abstractC3745f, obj);
                abstractC3745f.close();
                return;
            } catch (Exception e) {
                Annotation[] annotationArr = b7.i.f11433a;
                abstractC3745f.e(AbstractC3745f.a.AUTO_CLOSE_JSON_CONTENT);
                try {
                    abstractC3745f.close();
                } catch (Exception e2) {
                    e.addSuppressed(e2);
                }
                b7.i.D(e);
                b7.i.E(e);
                throw new RuntimeException(e);
            }
        }
        Closeable closeable = (Closeable) obj;
        try {
            f(a10).I(abstractC3745f, obj);
            try {
                closeable.close();
                abstractC3745f.close();
            } catch (Exception e4) {
                e = e4;
                closeable = null;
                b7.i.g(abstractC3745f, closeable, e);
                throw null;
            }
        } catch (Exception e7) {
            e = e7;
        }
    }

    public final L6.q i(Class<?> cls) {
        L6.g gVar = this.f4023c;
        if (gVar.f4772a == null) {
            gVar.f4772a = new HashMap();
        }
        L6.q qVar = (L6.q) gVar.f4772a.get(cls);
        if (qVar != null) {
            return qVar;
        }
        L6.q qVar2 = new L6.q();
        gVar.f4772a.put(cls, qVar2);
        return qVar2;
    }

    public final W6.a j() {
        W6.l lVar = this.f4025g.f3946l;
        lVar.getClass();
        return new W6.a(lVar);
    }

    public final W6.s k() {
        W6.l lVar = this.f4025g.f3946l;
        lVar.getClass();
        return new W6.s(lVar);
    }

    public final l l(String str) throws C3749j {
        b(str, "content");
        try {
            return e(this.f4022a.e(str));
        } catch (C3749j e) {
            throw e;
        } catch (IOException e2) {
            throw k.g(e2);
        }
    }

    public Object m(Class cls, AbstractC3748i abstractC3748i) throws IOException {
        b(abstractC3748i, TtmlNode.TAG_P);
        f fVar = this.f4025g;
        i iVarK = this.b.k(cls);
        this.f4025g.getClass();
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == null && (enumC3751lE = abstractC3748i.Y()) == null) {
            throw new P6.f(abstractC3748i, "No content to map due to end-of-input");
        }
        l.a aVar = (l.a) this.f4026h;
        aVar.getClass();
        l.a aVar2 = new l.a(aVar, fVar, abstractC3748i);
        Object objD = enumC3751lE == EnumC3751l.VALUE_NULL ? c(aVar2, iVarK).d(aVar2) : (enumC3751lE == EnumC3751l.END_ARRAY || enumC3751lE == EnumC3751l.END_OBJECT) ? null : aVar2.a0(abstractC3748i, iVarK, c(aVar2, iVarK));
        abstractC3748i.c();
        if (fVar.r(h.FAIL_ON_TRAILING_TOKENS)) {
            g(abstractC3748i, aVar2, iVarK);
        }
        return objD;
    }

    public final void n(r rVar) {
        String name;
        b(rVar, "module");
        if (rVar.a() == null) {
            throw new IllegalArgumentException("Module without defined name");
        }
        if (rVar.c() == null) {
            throw new IllegalArgumentException("Module without defined version");
        }
        Iterator it = Collections.emptyList().iterator();
        while (it.hasNext()) {
            n((r) it.next());
        }
        if (this.d.k(p.IGNORE_DUPLICATE_MODULE_REGISTRATIONS) && (name = rVar.getClass().getName()) != null) {
            if (this.f4027i == null) {
                this.f4027i = new LinkedHashSet();
            }
            if (!this.f4027i.add(name)) {
                return;
            }
        }
        rVar.b(new s(this));
    }

    public final void o(EnumC3675P enumC3675P, InterfaceC3682f.a aVar) {
        H.a aVar2;
        L6.g gVar = this.f4023c;
        H.a aVar3 = gVar.f4773c;
        int iOrdinal = enumC3675P.ordinal();
        InterfaceC3682f.a aVar4 = InterfaceC3682f.a.b;
        InterfaceC3682f.a aVar5 = InterfaceC3682f.a.d;
        if (iOrdinal != 0) {
            InterfaceC3682f.a aVar6 = InterfaceC3682f.a.f30266a;
            if (iOrdinal == 1) {
                if (aVar != aVar5) {
                    aVar6 = aVar;
                }
                if (aVar3.f8208c != aVar6) {
                    aVar2 = new H.a(aVar3.f8207a, aVar3.b, aVar6, aVar3.d, aVar3.e);
                    aVar3 = aVar2;
                }
            } else if (iOrdinal == 2) {
                InterfaceC3682f.a aVar7 = aVar == aVar5 ? aVar6 : aVar;
                if (aVar3.d != aVar7) {
                    aVar2 = new H.a(aVar3.f8207a, aVar3.b, aVar3.f8208c, aVar7, aVar3.e);
                    aVar3 = aVar2;
                }
            } else if (iOrdinal == 3) {
                InterfaceC3682f.a aVar8 = aVar == aVar5 ? aVar4 : aVar;
                if (aVar3.e != aVar8) {
                    aVar2 = new H.a(aVar3.f8207a, aVar3.b, aVar3.f8208c, aVar3.d, aVar8);
                    aVar3 = aVar2;
                }
            } else if (iOrdinal == 4) {
                InterfaceC3682f.a aVar9 = aVar == aVar5 ? aVar4 : aVar;
                if (aVar3.b != aVar9) {
                    aVar2 = new H.a(aVar3.f8207a, aVar9, aVar3.f8208c, aVar3.d, aVar3.e);
                    aVar3 = aVar2;
                }
            } else if (iOrdinal == 6) {
                aVar2 = aVar == aVar5 ? H.a.f8205f : new H.a(aVar);
                aVar3 = aVar2;
            }
        } else {
            InterfaceC3682f.a aVar10 = aVar == aVar5 ? aVar4 : aVar;
            if (aVar3.f8207a != aVar10) {
                aVar2 = new H.a(aVar10, aVar3.b, aVar3.f8208c, aVar3.d, aVar3.e);
                aVar3 = aVar2;
            }
        }
        gVar.f4773c = aVar3;
    }

    public AbstractC3748i p(InterfaceC3759t interfaceC3759t) {
        b(interfaceC3759t, "n");
        W6.v vVar = new W6.v(0);
        vVar.f9841m = this;
        p.c cVar = new p.c(0, null);
        cVar.f9837g = false;
        cVar.f9836f = (l) interfaceC3759t;
        vVar.f9842n = cVar;
        return vVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: z6.t */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T q(InterfaceC3759t interfaceC3759t, Class<T> cls) throws C3749j, IllegalArgumentException {
        T t10;
        if (interfaceC3759t == 0) {
            return null;
        }
        try {
            return (InterfaceC3759t.class.isAssignableFrom(cls) && cls.isAssignableFrom(interfaceC3759t.getClass())) ? interfaceC3759t : (interfaceC3759t.d() == EnumC3751l.VALUE_EMBEDDED_OBJECT && (interfaceC3759t instanceof W6.t) && ((t10 = (T) ((W6.t) interfaceC3759t).f9839a) == null || cls.isInstance(t10))) ? t10 : (T) m(cls, p(interfaceC3759t));
        } catch (C3749j e) {
            throw e;
        } catch (IOException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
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
    public t(C3743d c3743d) {
        this.f4028j = new ConcurrentHashMap<>(64, 0.6f, 2);
        if (c3743d == null) {
            this.f4022a = new q(this);
        } else {
            this.f4022a = c3743d;
            if (c3743d.f() == null) {
                c3743d.f30574f = this;
            }
        }
        V6.n nVar = new V6.n();
        b7.z zVar = new b7.z();
        zVar.f11458a = new b7.o<>(20, 200);
        this.b = a7.o.e;
        E e = new E();
        R6.r rVar = new R6.r();
        L6.a aVar = f4021k;
        L6.a aVar2 = aVar.b == rVar ? aVar : new L6.a(rVar, aVar.f4761c, aVar.f4760a, aVar.e, aVar.f4762f, aVar.f4763g, aVar.d);
        InterfaceC3694r.b bVar = InterfaceC3694r.b.e;
        H.a aVar3 = H.a.f8205f;
        L6.g gVar = new L6.g();
        gVar.f4772a = null;
        gVar.b = bVar;
        gVar.f4773c = aVar3;
        this.f4023c = gVar;
        L6.c cVar = new L6.c();
        L6.j jVar = j.a.f4778a;
        this.d = new A(aVar2, nVar, e, zVar, gVar, jVar);
        this.f4025g = new f(aVar2, nVar, e, zVar, gVar, cVar, jVar);
        this.f4022a.getClass();
        A a10 = this.d;
        p pVar = p.SORT_PROPERTIES_ALPHABETICALLY;
        if (false ^ a10.k(pVar)) {
            A a11 = this.d;
            a11.getClass();
            long j10 = ~new p[]{pVar}[0].b;
            long j11 = a11.f4789a;
            long j12 = j10 & j11;
            this.d = j12 != j11 ? a11.o(j12) : a11;
            f fVar = this.f4025g;
            fVar.getClass();
            long j13 = ~new p[]{pVar}[0].b;
            long j14 = fVar.f4789a;
            long j15 = j13 & j14;
            this.f4025g = j15 != j14 ? fVar.o(j15) : fVar;
        }
        this.e = new j.a();
        this.f4026h = new l.a(M6.f.d);
        this.f4024f = X6.f.d;
    }
}
