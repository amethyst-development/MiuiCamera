package sg;

import A.B2;
import A.C0535a3;
import A3.s2;
import Bf.A;
import Bf.C0768v;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import Eg.J;
import ag.C1196c;
import eg.InterfaceC2273b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.D;
import rg.AbstractC3250C;
import rg.AbstractC3257d;
import rg.AbstractC3275w;
import rg.C3248A;
import rg.C3251D;
import rg.C3270q;
import rg.C3273u;
import rg.M;
import rg.N;
import rg.S;
import rg.Y;
import rg.a0;
import rg.c0;
import rg.f0;
import rg.h0;
import rg.m0;
import rg.o0;
import rg.q0;
import sg.e;
import ug.EnumC3427b;
import ug.InterfaceC3428c;
import ug.InterfaceC3429d;
import ug.InterfaceC3430e;
import yf.m;

/* JADX INFO: renamed from: sg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3354b extends ug.m {

    /* JADX INFO: renamed from: sg.b$a */
    public static final class a {
        public static boolean A(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return J.f((AbstractC3250C) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean B(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                InterfaceC0755h interfaceC0755hC = ((a0) receiver).c();
                InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
                return (interfaceC0752e != null ? interfaceC0752e.c0() : null) instanceof C0768v;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean C(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return receiver instanceof fg.n;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean D(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return receiver instanceof C3248A;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean E(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                return ((rg.J) receiver).E0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean F(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return yf.j.H((a0) receiver, m.a.b);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean G(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return o0.f((AbstractC3250C) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ug.h */
        /* JADX WARN: Multi-variable type inference failed */
        public static boolean H(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return yf.j.G((AbstractC3250C) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean I(InterfaceC3428c interfaceC3428c) {
            if (interfaceC3428c instanceof i) {
                return ((i) interfaceC3428c).f28362g;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC3428c);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3428c.getClass(), sb2).toString());
        }

        public static boolean J(ug.j receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof f0) {
                return ((f0) receiver).a();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ug.h */
        /* JADX WARN: Multi-variable type inference failed */
        public static boolean K(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                AbstractC3250C abstractC3250C = (AbstractC3250C) receiver;
                return (abstractC3250C instanceof AbstractC3257d) || ((abstractC3250C instanceof C3270q) && (((C3270q) abstractC3250C).b instanceof AbstractC3257d));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ug.h */
        /* JADX WARN: Multi-variable type inference failed */
        public static boolean L(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                AbstractC3250C abstractC3250C = (AbstractC3250C) receiver;
                return (abstractC3250C instanceof S) || ((abstractC3250C instanceof C3270q) && (((C3270q) abstractC3250C).b instanceof S));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static rg.J M(InterfaceC3430e interfaceC3430e) {
            if (interfaceC3430e instanceof AbstractC3275w) {
                return ((AbstractC3275w) interfaceC3430e).b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC3430e);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3430e.getClass(), sb2).toString());
        }

        public static q0 N(InterfaceC3428c interfaceC3428c) {
            if (interfaceC3428c instanceof i) {
                return ((i) interfaceC3428c).d;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC3428c);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3428c.getClass(), sb2).toString());
        }

        public static q0 O(ug.g gVar) {
            if (gVar instanceof q0) {
                return N.a((q0) gVar, false);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(gVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, gVar.getClass(), sb2).toString());
        }

        public static rg.J P(InterfaceC3429d interfaceC3429d) {
            if (interfaceC3429d instanceof C3270q) {
                return ((C3270q) interfaceC3429d).b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC3429d);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3429d.getClass(), sb2).toString());
        }

        public static int Q(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return ((a0) receiver).getParameters().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static Set R(InterfaceC3354b interfaceC3354b, ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            a0 a0VarX = interfaceC3354b.X(receiver);
            if (a0VarX instanceof fg.n) {
                return ((fg.n) a0VarX).f22166a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static f0 S(InterfaceC2273b receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof j) {
                return ((j) receiver).f28363a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ug.h */
        /* JADX WARN: Multi-variable type inference failed */
        public static C3355c T(InterfaceC3354b interfaceC3354b, ug.h hVar) {
            if (hVar instanceof rg.J) {
                AbstractC3250C abstractC3250C = (AbstractC3250C) hVar;
                return new C3355c(interfaceC3354b, m0.e(c0.b.a(abstractC3250C.D0(), abstractC3250C.B0())));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(hVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, hVar.getClass(), sb2).toString());
        }

        public static Collection U(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                Collection<AbstractC3250C> collectionG = ((a0) receiver).g();
                kotlin.jvm.internal.l.e(collectionG, "this.supertypes");
                return collectionG;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static a0 V(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                return ((rg.J) receiver).D0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static j W(InterfaceC3428c receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f28360c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static rg.J X(InterfaceC3430e interfaceC3430e) {
            if (interfaceC3430e instanceof AbstractC3275w) {
                return ((AbstractC3275w) interfaceC3430e).f28034c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC3430e);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3430e.getClass(), sb2).toString());
        }

        public static rg.J Y(ug.h receiver, boolean z4) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                return ((rg.J) receiver).H0(z4);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static ug.g Z(InterfaceC3354b interfaceC3354b, ug.g gVar) {
            if (gVar instanceof ug.h) {
                return interfaceC3354b.t((ug.h) gVar, true);
            }
            if (!(gVar instanceof InterfaceC3430e)) {
                throw new IllegalStateException("sealed");
            }
            InterfaceC3430e interfaceC3430e = (InterfaceC3430e) gVar;
            return interfaceC3354b.Z(interfaceC3354b.t(interfaceC3354b.a0(interfaceC3430e), true), interfaceC3354b.t(interfaceC3354b.o(interfaceC3430e), true));
        }

        public static boolean a(ug.k c12, ug.k c22) {
            kotlin.jvm.internal.l.f(c12, "c1");
            kotlin.jvm.internal.l.f(c22, "c2");
            if (!(c12 instanceof a0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(c12);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(D.f23411a, c12.getClass(), sb2).toString());
            }
            if (c22 instanceof a0) {
                return c12.equals(c22);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(c22);
            sb3.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, c22.getClass(), sb3).toString());
        }

        public static int b(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return ((AbstractC3250C) receiver).B0().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static ug.i c(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                return (ug.i) receiver;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static InterfaceC3428c d(InterfaceC3354b interfaceC3354b, ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                if (receiver instanceof M) {
                    return interfaceC3354b.r(((M) receiver).b);
                }
                if (receiver instanceof i) {
                    return (i) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static C3270q e(ug.h receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof rg.J) {
                if (receiver instanceof C3270q) {
                    return (C3270q) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static C3273u f(AbstractC3275w abstractC3275w) {
            if (abstractC3275w instanceof C3273u) {
                return (C3273u) abstractC3275w;
            }
            return null;
        }

        public static AbstractC3275w g(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                q0 q0VarG0 = ((AbstractC3250C) receiver).G0();
                if (q0VarG0 instanceof AbstractC3275w) {
                    return (AbstractC3275w) q0VarG0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static rg.J h(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                q0 q0VarG0 = ((AbstractC3250C) receiver).G0();
                if (q0VarG0 instanceof rg.J) {
                    return (rg.J) q0VarG0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static h0 i(ug.g receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return s2.d((AbstractC3250C) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static rg.J j(ug.h hVar) {
            ArrayList arrayList;
            EnumC3427b enumC3427b = EnumC3427b.f28838a;
            if (!(hVar instanceof rg.J)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(hVar);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(D.f23411a, hVar.getClass(), sb2).toString());
            }
            rg.J j10 = (rg.J) hVar;
            if (j10.B0().size() != j10.D0().getParameters().size()) {
                arrayList = null;
            } else {
                List<f0> listB0 = j10.B0();
                List<f0> list = listB0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((f0) it.next()).b() != 1) {
                            List<Z> parameters = j10.D0().getParameters();
                            kotlin.jvm.internal.l.e(parameters, "type.constructor.parameters");
                            ArrayList<We.j> arrayListY0 = Xe.u.y0(list, parameters);
                            arrayList = new ArrayList(Xe.m.y(arrayListY0, 10));
                            for (We.j jVar : arrayListY0) {
                                f0 f0VarD = (f0) jVar.f9910a;
                                Z parameter = (Z) jVar.b;
                                if (f0VarD.b() != 1) {
                                    q0 q0VarG0 = (f0VarD.a() || f0VarD.b() != 2) ? null : f0VarD.getType().G0();
                                    kotlin.jvm.internal.l.e(parameter, "parameter");
                                    f0VarD = s2.d(new i(enumC3427b, new j(f0VarD, null, null, parameter, 6), q0VarG0, (Y) null, false, 56));
                                }
                                arrayList.add(f0VarD);
                            }
                            m0 m0VarE = m0.e(c0.b.a(j10.D0(), arrayList));
                            int size = listB0.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                f0 f0Var = listB0.get(i10);
                                f0 f0Var2 = (f0) arrayList.get(i10);
                                if (f0Var.b() != 1) {
                                    List<AbstractC3250C> upperBounds = j10.D0().getParameters().get(i10).getUpperBounds();
                                    kotlin.jvm.internal.l.e(upperBounds, "type.constructor.parameters[index].upperBounds");
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<T> it2 = upperBounds.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(e.a.f28357a.B(m0VarE.h(1, (AbstractC3250C) it2.next()).G0()));
                                    }
                                    if (!f0Var.a() && f0Var.b() == 3) {
                                        arrayList2.add(e.a.f28357a.B(f0Var.getType().G0()));
                                    }
                                    AbstractC3250C type = f0Var2.getType();
                                    kotlin.jvm.internal.l.d(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                    j jVar2 = ((i) type).f28360c;
                                    jVar2.getClass();
                                    jVar2.b = new Bf.S(arrayList2, 1);
                                }
                            }
                        }
                    }
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                return C3251D.e(j10.C0(), j10.D0(), arrayList, j10.E0(), null);
            }
            return null;
        }

        public static EnumC3427b k(InterfaceC3428c receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static q0 l(InterfaceC3354b interfaceC3354b, ug.h lowerBound, ug.h upperBound) {
            kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
            kotlin.jvm.internal.l.f(upperBound, "upperBound");
            if (!(lowerBound instanceof rg.J)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(interfaceC3354b);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3354b.getClass(), sb2).toString());
            }
            if (upperBound instanceof rg.J) {
                return C3251D.c((rg.J) lowerBound, (rg.J) upperBound);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(interfaceC3354b);
            sb3.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, interfaceC3354b.getClass(), sb3).toString());
        }

        public static ug.j m(ug.g receiver, int i10) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof AbstractC3250C) {
                return ((AbstractC3250C) receiver).B0().get(i10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static ug.l n(ug.k receiver, int i10) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                Z z4 = ((a0) receiver).getParameters().get(i10);
                kotlin.jvm.internal.l.e(z4, "this.parameters[index]");
                return z4;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static q0 o(ug.j receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof f0) {
                return ((f0) receiver).getType().G0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static Z p(ug.o oVar) {
            if (oVar instanceof m) {
                return ((m) oVar).a();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(oVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, oVar.getClass(), sb2).toString());
        }

        public static Z q(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                InterfaceC0755h interfaceC0755hC = ((a0) receiver).c();
                if (interfaceC0755hC instanceof Z) {
                    return (Z) interfaceC0755hC;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static int r(ug.j receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof f0) {
                int iB = ((f0) receiver).b();
                androidx.appcompat.widget.a.i(iB, "this.projectionKind");
                return C0535a3.d(iB);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static int s(ug.l receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof Z) {
                int iR = ((Z) receiver).r();
                androidx.appcompat.widget.a.i(iR, "this.variance");
                return C0535a3.d(iR);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean t(AbstractC3250C receiver, C1196c fqName) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            kotlin.jvm.internal.l.f(fqName, "fqName");
            return receiver.getAnnotations().e(fqName);
        }

        /* JADX DEBUG: Class process forced to load method for inline: A3.s2.m(Bf.Z, rg.a0, int):boolean */
        public static boolean u(ug.l lVar, ug.k kVar) {
            if (!(lVar instanceof Z)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(lVar);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(D.f23411a, lVar.getClass(), sb2).toString());
            }
            if (kVar == null ? true : kVar instanceof a0) {
                return s2.m((Z) lVar, (a0) kVar, 4);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(lVar);
            sb3.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, lVar.getClass(), sb3).toString());
        }

        public static boolean v(ug.h a10, ug.h b) {
            kotlin.jvm.internal.l.f(a10, "a");
            kotlin.jvm.internal.l.f(b, "b");
            if (!(a10 instanceof rg.J)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(a10);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(D.f23411a, a10.getClass(), sb2).toString());
            }
            if (b instanceof rg.J) {
                return ((rg.J) a10).B0() == ((rg.J) b).B0();
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(b);
            sb3.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, b.getClass(), sb3).toString());
        }

        public static boolean w(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return yf.j.H((a0) receiver, m.a.f30481a);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean x(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return ((a0) receiver).c() instanceof InterfaceC0752e;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }

        public static boolean y(ug.k kVar) {
            if (kVar instanceof a0) {
                InterfaceC0755h interfaceC0755hC = ((a0) kVar).c();
                InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
                return (interfaceC0752e == null || interfaceC0752e.f() != A.f1182a || interfaceC0752e.getKind() == EnumC0753f.f1213c || interfaceC0752e.getKind() == EnumC0753f.d || interfaceC0752e.getKind() == EnumC0753f.e) ? false : true;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(kVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, kVar.getClass(), sb2).toString());
        }

        public static boolean z(ug.k receiver) {
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (receiver instanceof a0) {
                return ((a0) receiver).d();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, receiver.getClass(), sb2).toString());
        }
    }

    q0 Z(ug.h hVar, ug.h hVar2);
}
