package vf;

import A.C0535a3;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import Hf.C0873d;
import cg.C1456d;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.f0;
import rg.o0;
import sf.C3345q;
import sf.EnumC3346r;
import sf.InterfaceC3333e;
import sf.InterfaceC3339k;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3521M implements kotlin.jvm.internal.m {
    public static final /* synthetic */ InterfaceC3339k<Object>[] e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3250C f29489a;
    public final C3525Q.a<Type> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3525Q.a f29490c;
    public final C3525Q.a d;

    /* JADX INFO: renamed from: vf.M$a */
    public static final class a extends Lambda implements InterfaceC2906a<List<? extends C3345q>> {
        public final /* synthetic */ InterfaceC2906a<Type> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.a<? extends java.lang.reflect.Type> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2906a<? extends Type> interfaceC2906a) {
            super(0);
            this.b = interfaceC2906a;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends C3345q> invoke() {
            C3345q c3345q;
            C3521M c3521m = C3521M.this;
            List<f0> listB0 = c3521m.f29489a.B0();
            if (listB0.isEmpty()) {
                return Xe.w.f10168a;
            }
            We.f fVarV = Ag.a.v(We.g.b, new C3520L(c3521m));
            List<f0> list = listB0;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Xe.m.E();
                    throw null;
                }
                f0 f0Var = (f0) obj;
                if (f0Var.a()) {
                    c3345q = C3345q.f28340c;
                } else {
                    AbstractC3250C type = f0Var.getType();
                    kotlin.jvm.internal.l.e(type, "typeProjection.type");
                    C3521M c3521m2 = new C3521M(type, this.b != null ? new C3519K(c3521m, i10, fVarV) : null);
                    int iA = t.i.a(f0Var.b());
                    if (iA == 0) {
                        c3345q = new C3345q(EnumC3346r.f28343a, c3521m2);
                    } else if (iA == 1) {
                        c3345q = new C3345q(EnumC3346r.b, c3521m2);
                    } else {
                        if (iA != 2) {
                            throw new We.h();
                        }
                        c3345q = new C3345q(EnumC3346r.f28344c, c3521m2);
                    }
                }
                arrayList.add(c3345q);
                i10 = i11;
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: vf.M$b */
    public static final class b extends Lambda implements InterfaceC2906a<InterfaceC3333e> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final InterfaceC3333e invoke() {
            C3521M c3521m = C3521M.this;
            return c3521m.e(c3521m.f29489a);
        }
    }

    static {
        kotlin.jvm.internal.E e2 = kotlin.jvm.internal.D.f23411a;
        e = new InterfaceC3339k[]{e2.f(new kotlin.jvm.internal.v(e2.b(C3521M.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), e2.f(new kotlin.jvm.internal.v(e2.b(C3521M.class), "arguments", "getArguments()Ljava/util/List;"))};
    }

    public C3521M(AbstractC3250C type, InterfaceC2906a<? extends Type> interfaceC2906a) {
        kotlin.jvm.internal.l.f(type, "type");
        this.f29489a = type;
        C3525Q.a<Type> aVar = interfaceC2906a instanceof C3525Q.a ? (C3525Q.a) interfaceC2906a : null;
        this.b = aVar == null ? interfaceC2906a != null ? C3525Q.a(null, interfaceC2906a) : null : aVar;
        this.f29490c = C3525Q.a(null, new b());
        this.d = C3525Q.a(null, new a(interfaceC2906a));
    }

    @Override // kotlin.jvm.internal.m
    public final Type c() {
        C3525Q.a<Type> aVar = this.b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public final InterfaceC3333e e(AbstractC3250C abstractC3250C) {
        AbstractC3250C type;
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (!(interfaceC0755hC instanceof InterfaceC0752e)) {
            if (interfaceC0755hC instanceof Z) {
                return new C3522N(null, (Z) interfaceC0755hC);
            }
            if (interfaceC0755hC instanceof Bf.Y) {
                throw new We.i("An operation is not implemented: Type alias classifiers are not yet supported");
            }
            return null;
        }
        Class<?> clsJ = X.j((InterfaceC0752e) interfaceC0755hC);
        if (clsJ == null) {
            return null;
        }
        if (!clsJ.isArray()) {
            if (o0.f(abstractC3250C)) {
                return new C3541k(clsJ);
            }
            Class<? extends Object> cls = C0873d.b.get(clsJ);
            if (cls != null) {
                clsJ = cls;
            }
            return new C3541k(clsJ);
        }
        f0 f0Var = (f0) Xe.u.l0(abstractC3250C.B0());
        if (f0Var == null || (type = f0Var.getType()) == null) {
            return new C3541k(clsJ);
        }
        InterfaceC3333e interfaceC3333eE = e(type);
        if (interfaceC3333eE != null) {
            return new C3541k(Array.newInstance((Class<?>) C0535a3.m(Bg.l.m(interfaceC3333eE)), 0).getClass());
        }
        throw new C2850a("Cannot determine classifier for array element type: " + this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3521M) {
            C3521M c3521m = (C3521M) obj;
            if (kotlin.jvm.internal.l.a(this.f29489a, c3521m.f29489a) && kotlin.jvm.internal.l.a(f(), c3521m.f()) && h().equals(c3521m.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // sf.InterfaceC3343o
    public final InterfaceC3333e f() {
        InterfaceC3339k<Object> interfaceC3339k = e[0];
        return (InterfaceC3333e) this.f29490c.invoke();
    }

    @Override // sf.InterfaceC3330b
    public final List<Annotation> getAnnotations() {
        return X.d(this.f29489a);
    }

    @Override // sf.InterfaceC3343o
    public final List<C3345q> h() {
        InterfaceC3339k<Object> interfaceC3339k = e[1];
        Object objInvoke = this.d.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-arguments>(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        int iHashCode = this.f29489a.hashCode() * 31;
        InterfaceC3333e interfaceC3333eF = f();
        return h().hashCode() + ((iHashCode + (interfaceC3333eF != null ? interfaceC3333eF.hashCode() : 0)) * 31);
    }

    public final String toString() {
        C1456d c1456d = C3527T.f29500a;
        return C3527T.d(this.f29489a);
    }
}
