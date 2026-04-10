package rg;

import A3.C0671c2;
import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import qg.c;
import tg.C3390f;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0671c2 f28003a;
    public final We.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.k f28004c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bf.Z f28005a;
        public final Pf.a b;

        public a(Bf.Z typeParameter, Pf.a typeAttr) {
            kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
            kotlin.jvm.internal.l.f(typeAttr, "typeAttr");
            this.f28005a = typeParameter;
            this.b = typeAttr;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.a(aVar.f28005a, this.f28005a) && kotlin.jvm.internal.l.a(aVar.b, this.b);
        }

        public final int hashCode() {
            int iHashCode = this.f28005a.hashCode();
            return this.b.hashCode() + (iHashCode * 31) + iHashCode;
        }

        public final String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f28005a + ", typeAttr=" + this.b + ')';
        }
    }

    public d0(C0671c2 c0671c2) {
        this.f28003a = c0671c2;
        qg.c cVar = new qg.c("Type parameter upper bound erasure results");
        this.b = Ag.a.w(new H7.a(this, 1));
        this.f28004c = cVar.c(new e0(this));
    }

    public final q0 a(Pf.a aVar) {
        q0 q0VarS;
        J j10 = aVar.f7937f;
        return (j10 == null || (q0VarS = s2.s(j10)) == null) ? (C3390f) this.b.getValue() : q0VarS;
    }

    public final AbstractC3250C b(Bf.Z typeParameter, Pf.a typeAttr) {
        kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
        kotlin.jvm.internal.l.f(typeAttr, "typeAttr");
        return (AbstractC3250C) this.f28004c.invoke(new a(typeParameter, typeAttr));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Ye.g c(m0 m0Var, List list, Pf.a aVar) {
        q0 q0VarD;
        Ye.g gVar = new Ye.g();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC3250C abstractC3250C = (AbstractC3250C) it.next();
            InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
            if (interfaceC0755hC instanceof InterfaceC0752e) {
                Set<Bf.Z> setB = aVar.b();
                q0 q0VarG0 = abstractC3250C.G0();
                if (q0VarG0 instanceof AbstractC3275w) {
                    AbstractC3275w abstractC3275w = (AbstractC3275w) q0VarG0;
                    J jD = abstractC3275w.b;
                    if (!jD.D0().getParameters().isEmpty() && jD.D0().c() != null) {
                        List<Bf.Z> parameters = jD.D0().getParameters();
                        kotlin.jvm.internal.l.e(parameters, "constructor.parameters");
                        List<Bf.Z> list2 = parameters;
                        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
                        for (Bf.Z z4 : list2) {
                            f0 p10 = (f0) Xe.u.X(z4.getIndex(), abstractC3250C.B0());
                            boolean z7 = setB != null && setB.contains(z4);
                            if (p10 == null || z7) {
                                p10 = new P(z4);
                            } else {
                                i0 i0VarG = m0Var.g();
                                AbstractC3250C type = p10.getType();
                                kotlin.jvm.internal.l.e(type, "argument.type");
                                if (i0VarG.d(type) == null) {
                                }
                            }
                            arrayList.add(p10);
                        }
                        jD = k0.d(jD, arrayList, null, 2);
                    }
                    J jD2 = abstractC3275w.f28034c;
                    if (!jD2.D0().getParameters().isEmpty() && jD2.D0().c() != null) {
                        List<Bf.Z> parameters2 = jD2.D0().getParameters();
                        kotlin.jvm.internal.l.e(parameters2, "constructor.parameters");
                        List<Bf.Z> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(Xe.m.y(list3, 10));
                        for (Bf.Z z10 : list3) {
                            f0 p11 = (f0) Xe.u.X(z10.getIndex(), abstractC3250C.B0());
                            boolean z11 = setB != null && setB.contains(z10);
                            if (p11 == null || z11) {
                                p11 = new P(z10);
                            } else {
                                i0 i0VarG2 = m0Var.g();
                                AbstractC3250C type2 = p11.getType();
                                kotlin.jvm.internal.l.e(type2, "argument.type");
                                if (i0VarG2.d(type2) == null) {
                                }
                            }
                            arrayList2.add(p11);
                        }
                        jD2 = k0.d(jD2, arrayList2, null, 2);
                    }
                    q0VarD = C3251D.c(jD, jD2);
                } else {
                    if (!(q0VarG0 instanceof J)) {
                        throw new We.h();
                    }
                    J j10 = (J) q0VarG0;
                    if (j10.D0().getParameters().isEmpty() || j10.D0().c() == null) {
                        q0VarD = j10;
                    } else {
                        List<Bf.Z> parameters3 = j10.D0().getParameters();
                        kotlin.jvm.internal.l.e(parameters3, "constructor.parameters");
                        List<Bf.Z> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(Xe.m.y(list4, 10));
                        for (Bf.Z z12 : list4) {
                            f0 p12 = (f0) Xe.u.X(z12.getIndex(), abstractC3250C.B0());
                            boolean z13 = setB != null && setB.contains(z12);
                            if (p12 == null || z13) {
                                p12 = new P(z12);
                            } else {
                                i0 i0VarG3 = m0Var.g();
                                AbstractC3250C type3 = p12.getType();
                                kotlin.jvm.internal.l.e(type3, "argument.type");
                                if (i0VarG3.d(type3) == null) {
                                }
                            }
                            arrayList3.add(p12);
                        }
                        q0VarD = k0.d(j10, arrayList3, null, 2);
                    }
                }
                gVar.add(m0Var.h(3, E2.x.k(q0VarD, q0VarG0)));
            } else if (interfaceC0755hC instanceof Bf.Z) {
                Set<Bf.Z> setB2 = aVar.b();
                if (setB2 == null || !setB2.contains(interfaceC0755hC)) {
                    List<AbstractC3250C> upperBounds = ((Bf.Z) interfaceC0755hC).getUpperBounds();
                    kotlin.jvm.internal.l.e(upperBounds, "declaration.upperBounds");
                    gVar.addAll(c(m0Var, upperBounds, aVar));
                } else {
                    gVar.add(a(aVar));
                }
            }
        }
        return Jg.i.c(gVar);
    }
}
