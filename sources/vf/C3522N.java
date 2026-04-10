package vf;

import A.C0535a3;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import sf.EnumC3346r;
import sf.InterfaceC3339k;
import sf.InterfaceC3343o;
import sf.InterfaceC3344p;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.N, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3522N implements InterfaceC3344p, InterfaceC3544n {
    public static final /* synthetic */ InterfaceC3339k<Object>[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f29493a;
    public final C3525Q.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3523O f29494c;

    /* JADX INFO: renamed from: vf.N$a */
    public static final class a extends Lambda implements InterfaceC2906a<List<? extends C3521M>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends C3521M> invoke() {
            List<AbstractC3250C> upperBounds = C3522N.this.f29493a.getUpperBounds();
            kotlin.jvm.internal.l.e(upperBounds, "descriptor.upperBounds");
            List<AbstractC3250C> list = upperBounds;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3521M((AbstractC3250C) it.next(), null));
            }
            return arrayList;
        }
    }

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        d = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(C3522N.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    }

    public C3522N(InterfaceC3523O interfaceC3523O, Z descriptor) {
        Class<?> cls;
        C3541k c3541kA;
        Object objN0;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f29493a = descriptor;
        this.b = C3525Q.a(null, new a());
        if (interfaceC3523O == null) {
            InterfaceC0758k interfaceC0758kD = descriptor.d();
            kotlin.jvm.internal.l.e(interfaceC0758kD, "descriptor.containingDeclaration");
            if (interfaceC0758kD instanceof InterfaceC0752e) {
                objN0 = a((InterfaceC0752e) interfaceC0758kD);
            } else {
                if (!(interfaceC0758kD instanceof InterfaceC0749b)) {
                    throw new C2850a("Unknown type parameter container: " + interfaceC0758kD);
                }
                InterfaceC0758k interfaceC0758kD2 = ((InterfaceC0749b) interfaceC0758kD).d();
                kotlin.jvm.internal.l.e(interfaceC0758kD2, "declaration.containingDeclaration");
                if (interfaceC0758kD2 instanceof InterfaceC0752e) {
                    c3541kA = a((InterfaceC0752e) interfaceC0758kD2);
                } else {
                    pg.k kVar = interfaceC0758kD instanceof pg.k ? (pg.k) interfaceC0758kD : null;
                    if (kVar == null) {
                        throw new C2850a("Non-class callable descriptor must be deserialized: " + interfaceC0758kD);
                    }
                    pg.j jVarY = kVar.Y();
                    Tf.m mVar = jVarY instanceof Tf.m ? (Tf.m) jVarY : null;
                    Tf.r rVar = mVar != null ? mVar.f8663c : null;
                    Gf.d dVar = rVar instanceof Gf.d ? (Gf.d) rVar : null;
                    if (dVar == null || (cls = dVar.f3151a) == null) {
                        throw new C2850a("Container of deserialized member is not resolved: " + kVar);
                    }
                    c3541kA = (C3541k) C0535a3.p(cls);
                }
                objN0 = interfaceC0758kD.n0(new Af.m(c3541kA), We.s.f9920a);
            }
            kotlin.jvm.internal.l.e(objN0, "when (val declaration = … $declaration\")\n        }");
            interfaceC3523O = (InterfaceC3523O) objN0;
        }
        this.f29494c = interfaceC3523O;
    }

    public static C3541k a(InterfaceC0752e interfaceC0752e) {
        Class<?> clsJ = X.j(interfaceC0752e);
        C3541k c3541k = (C3541k) (clsJ != null ? C0535a3.p(clsJ) : null);
        if (c3541k != null) {
            return c3541k;
        }
        throw new C2850a("Type parameter container is not resolved: " + interfaceC0752e.d());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3522N) {
            C3522N c3522n = (C3522N) obj;
            if (kotlin.jvm.internal.l.a(this.f29494c, c3522n.f29494c) && getName().equals(c3522n.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // vf.InterfaceC3544n
    public final InterfaceC0755h getDescriptor() {
        return this.f29493a;
    }

    @Override // sf.InterfaceC3344p
    public final String getName() {
        String strB = this.f29493a.getName().b();
        kotlin.jvm.internal.l.e(strB, "descriptor.name.asString()");
        return strB;
    }

    @Override // sf.InterfaceC3344p
    public final List<InterfaceC3343o> getUpperBounds() {
        InterfaceC3339k<Object> interfaceC3339k = d[0];
        Object objInvoke = this.b.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-upperBounds>(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return getName().hashCode() + (this.f29494c.hashCode() * 31);
    }

    public final String toString() {
        EnumC3346r enumC3346r;
        StringBuilder sb2 = new StringBuilder();
        int iA = t.i.a(this.f29493a.r());
        if (iA == 0) {
            enumC3346r = EnumC3346r.f28343a;
        } else if (iA == 1) {
            enumC3346r = EnumC3346r.b;
        } else {
            if (iA != 2) {
                throw new We.h();
            }
            enumC3346r = EnumC3346r.f28344c;
        }
        int iOrdinal = enumC3346r.ordinal();
        if (iOrdinal == 0) {
            We.s sVar = We.s.f9920a;
        } else if (iOrdinal == 1) {
            sb2.append("in ");
        } else {
            if (iOrdinal != 2) {
                throw new We.h();
            }
            sb2.append("out ");
        }
        sb2.append(getName());
        return sb2.toString();
    }
}
