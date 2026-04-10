package rg;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import hg.C2718b;
import java.util.List;
import kg.q;
import kotlin.jvm.internal.Lambda;
import rg.U;
import tg.C3393i;

/* JADX INFO: renamed from: rg.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3251D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f27974a = 0;

    /* JADX INFO: renamed from: rg.D$a */
    public static final class a extends Lambda implements lf.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f27975a = 0;

        static {
            new a(1);
        }

        @Override // lf.l
        public final Object invoke(Object obj) {
            kotlin.jvm.internal.l.f((sg.g) obj, "<anonymous parameter 0>");
            return null;
        }
    }

    /* JADX INFO: renamed from: rg.D$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: rg.D$c */
    public static final class c extends Lambda implements lf.l<sg.g, J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a0 f27976a;
        public final /* synthetic */ List<f0> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends rg.f0> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(a0 a0Var, List<? extends f0> list, Y y10, boolean z4) {
            super(1);
            this.f27976a = a0Var;
            this.b = list;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final J invoke(sg.g gVar) {
            sg.g refiner = gVar;
            kotlin.jvm.internal.l.f(refiner, "refiner");
            int i10 = C3251D.f27974a;
            C3251D.a(this.f27976a, refiner, this.b);
            return null;
        }
    }

    static {
        int i10 = a.f27975a;
    }

    public static final b a(a0 a0Var, sg.g gVar, List list) {
        InterfaceC0755h interfaceC0755hC = a0Var.c();
        if (interfaceC0755hC == null) {
            return null;
        }
        gVar.f(interfaceC0755hC);
        return null;
    }

    public static final J b(Bf.Y y10, List<? extends f0> arguments) {
        kotlin.jvm.internal.l.f(y10, "<this>");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        T t10 = new T();
        U uA = U.a.a(null, y10, arguments);
        Y.b.getClass();
        Y attributes = Y.f27991c;
        kotlin.jvm.internal.l.f(attributes, "attributes");
        return t10.c(uA, attributes, false, 0, true);
    }

    public static final q0 c(J lowerBound, J upperBound) {
        kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.f(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new C3276x(lowerBound, upperBound);
    }

    public static final J d(Y attributes, InterfaceC0752e descriptor, List<? extends f0> arguments) {
        kotlin.jvm.internal.l.f(attributes, "attributes");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        a0 a0VarI = descriptor.i();
        kotlin.jvm.internal.l.e(a0VarI, "descriptor.typeConstructor");
        return e(attributes, a0VarI, arguments, false, null);
    }

    public static final J e(Y attributes, a0 constructor, List<? extends f0> arguments, boolean z4, sg.g kotlinTypeRefiner) {
        kg.i iVarA;
        Ef.E e;
        kotlin.jvm.internal.l.f(attributes, "attributes");
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z4 && constructor.c() != null) {
            InterfaceC0755h interfaceC0755hC = constructor.c();
            kotlin.jvm.internal.l.c(interfaceC0755hC);
            J jM = interfaceC0755hC.m();
            kotlin.jvm.internal.l.e(jM, "constructor.declarationDescriptor!!.defaultType");
            return jM;
        }
        InterfaceC0755h interfaceC0755hC2 = constructor.c();
        if (interfaceC0755hC2 instanceof Bf.Z) {
            iVarA = ((Bf.Z) interfaceC0755hC2).m().l();
        } else if (interfaceC0755hC2 instanceof InterfaceC0752e) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = C2718b.i(C2718b.j(interfaceC0755hC2));
            }
            if (arguments.isEmpty()) {
                InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0755hC2;
                kotlin.jvm.internal.l.f(interfaceC0752e, "<this>");
                kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                e = interfaceC0752e instanceof Ef.E ? (Ef.E) interfaceC0752e : null;
                if (e == null || (iVarA = e.k0(kotlinTypeRefiner)) == null) {
                    iVarA = interfaceC0752e.C();
                    kotlin.jvm.internal.l.e(iVarA, "this.unsubstitutedMemberScope");
                }
            } else {
                InterfaceC0752e interfaceC0752e2 = (InterfaceC0752e) interfaceC0755hC2;
                i0 i0VarA = c0.b.a(constructor, arguments);
                kotlin.jvm.internal.l.f(interfaceC0752e2, "<this>");
                kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                e = interfaceC0752e2 instanceof Ef.E ? (Ef.E) interfaceC0752e2 : null;
                if (e == null || (iVarA = e.G(i0VarA, kotlinTypeRefiner)) == null) {
                    iVarA = interfaceC0752e2.U(i0VarA);
                    kotlin.jvm.internal.l.e(iVarA, "this.getMemberScope(\n   …ubstitution\n            )");
                }
            }
        } else if (interfaceC0755hC2 instanceof Bf.Y) {
            String str = ((Bf.Y) interfaceC0755hC2).getName().f10869a;
            kotlin.jvm.internal.l.e(str, "descriptor.name.toString()");
            iVarA = C3393i.b(4, new String[]{str}, true);
        } else {
            if (!(constructor instanceof C3248A)) {
                throw new IllegalStateException("Unsupported classifier: " + interfaceC0755hC2 + " for constructor: " + constructor);
            }
            iVarA = q.a.a("member scope for intersection type", ((C3248A) constructor).b);
        }
        return g(attributes, constructor, arguments, z4, iVarA, new c(constructor, arguments, attributes, z4));
    }

    public static final J f(List arguments, kg.i memberScope, Y attributes, a0 constructor, boolean z4) {
        kotlin.jvm.internal.l.f(attributes, "attributes");
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        kotlin.jvm.internal.l.f(memberScope, "memberScope");
        K k10 = new K(constructor, arguments, z4, memberScope, new C3252E(arguments, memberScope, attributes, constructor, z4));
        return attributes.isEmpty() ? k10 : new L(k10, attributes);
    }

    public static final J g(Y attributes, a0 constructor, List<? extends f0> arguments, boolean z4, kg.i memberScope, lf.l<? super sg.g, ? extends J> lVar) {
        kotlin.jvm.internal.l.f(attributes, "attributes");
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        kotlin.jvm.internal.l.f(memberScope, "memberScope");
        K k10 = new K(constructor, arguments, z4, memberScope, lVar);
        return attributes.isEmpty() ? k10 : new L(k10, attributes);
    }
}
