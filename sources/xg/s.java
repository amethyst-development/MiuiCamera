package xg;

import A3.s2;
import Bf.C0766t;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.P;
import Bf.Y;
import Bf.d0;
import ag.C1195b;
import ag.C1199f;
import cg.AbstractC1455c;
import cg.C1456d;
import hg.C2718b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lg.C2920d;
import lg.InterfaceC2922f;
import rg.AbstractC3250C;
import rg.J;
import rg.q0;
import xg.n;
import xg.v;
import xg.z;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends AbstractC3639b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f30172a = new s();
    public static final List<k> b;

    public static final class a extends Lambda implements lf.l<InterfaceC0767u, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30173a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final String invoke(InterfaceC0767u interfaceC0767u) {
            InterfaceC0767u $receiver = interfaceC0767u;
            kotlin.jvm.internal.l.f($receiver, "$this$$receiver");
            List<d0> valueParameters = $receiver.e();
            kotlin.jvm.internal.l.e(valueParameters, "valueParameters");
            d0 d0Var = (d0) Xe.u.d0(valueParameters);
            boolean z4 = false;
            if (d0Var != null && !C2718b.a(d0Var) && d0Var.v0() == null) {
                z4 = true;
            }
            s sVar = s.f30172a;
            if (z4) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
    }

    public static final class b extends Lambda implements lf.l<InterfaceC0767u, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f30174a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String invoke(InterfaceC0767u interfaceC0767u) {
            boolean z4;
            J jM;
            q0 q0VarS;
            AbstractC3250C returnType;
            InterfaceC0767u $receiver = interfaceC0767u;
            kotlin.jvm.internal.l.f($receiver, "$this$$receiver");
            s sVar = s.f30172a;
            InterfaceC0758k containingDeclaration = $receiver.d();
            kotlin.jvm.internal.l.e(containingDeclaration, "containingDeclaration");
            if (containingDeclaration instanceof InterfaceC0752e) {
                C1199f c1199f = yf.j.e;
                z4 = yf.j.b((InterfaceC0752e) containingDeclaration, m.a.f30481a);
            }
            if (z4) {
                return null;
            }
            Collection<? extends InterfaceC0749b> overriddenDescriptors = $receiver.k();
            kotlin.jvm.internal.l.e(overriddenDescriptors, "overriddenDescriptors");
            Collection<? extends InterfaceC0749b> collection = overriddenDescriptors;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    InterfaceC0758k interfaceC0758kD = ((InterfaceC0767u) it.next()).d();
                    kotlin.jvm.internal.l.e(interfaceC0758kD, "it.containingDeclaration");
                    if (interfaceC0758kD instanceof InterfaceC0752e) {
                        C1199f c1199f2 = yf.j.e;
                        if (yf.j.b((InterfaceC0752e) interfaceC0758kD, m.a.f30481a)) {
                            return null;
                        }
                    }
                }
            }
            InterfaceC0758k interfaceC0758kD2 = $receiver.d();
            InterfaceC0752e interfaceC0752e = interfaceC0758kD2 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD2 : null;
            if (interfaceC0752e != null) {
                if (!dg.k.e(interfaceC0752e)) {
                    interfaceC0752e = null;
                }
                if (interfaceC0752e != null && (jM = interfaceC0752e.m()) != null && (q0VarS = s2.s(jM)) != null && (returnType = $receiver.getReturnType()) != null && kotlin.jvm.internal.l.a($receiver.getName(), t.d)) {
                    C1199f c1199f3 = yf.j.e;
                    if ((yf.j.B(returnType, m.a.f30488h) || yf.j.E(returnType)) && $receiver.e().size() == 1) {
                        AbstractC3250C type = $receiver.e().get(0).getType();
                        kotlin.jvm.internal.l.e(type, "valueParameters[0].type");
                        if (kotlin.jvm.internal.l.a(s2.s(type), q0VarS) && $receiver.w0().isEmpty() && $receiver.b0() == null) {
                            return null;
                        }
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
            InterfaceC0758k containingDeclaration2 = $receiver.d();
            kotlin.jvm.internal.l.e(containingDeclaration2, "containingDeclaration");
            if (dg.k.e(containingDeclaration2)) {
                C1456d c1456d = AbstractC1455c.b;
                InterfaceC0758k interfaceC0758kD3 = $receiver.d();
                kotlin.jvm.internal.l.d(interfaceC0758kD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                J jM2 = ((InterfaceC0752e) interfaceC0758kD3).m();
                kotlin.jvm.internal.l.e(jM2, "containingDeclaration as…ssDescriptor).defaultType");
                sb2.append(" or define ''equals(other: " + c1456d.Y(s2.s(jM2)) + "): Boolean''");
            }
            String string = sb2.toString();
            kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    public static final class c extends Lambda implements lf.l<InterfaceC0767u, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f30175a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String invoke(InterfaceC0767u interfaceC0767u) {
            boolean zO;
            C1195b c1195bF;
            AbstractC3250C returnType;
            boolean zO2;
            InterfaceC0767u $receiver = interfaceC0767u;
            kotlin.jvm.internal.l.f($receiver, "$this$$receiver");
            P pZ = $receiver.Z();
            if (pZ == null) {
                pZ = $receiver.b0();
            }
            s sVar = s.f30172a;
            boolean z4 = false;
            if (pZ != null) {
                AbstractC3250C returnType2 = $receiver.getReturnType();
                if (returnType2 != null) {
                    AbstractC3250C type = pZ.getType();
                    kotlin.jvm.internal.l.e(type, "receiver.type");
                    zO = s2.o(returnType2, type);
                } else {
                    zO = false;
                }
                if (!zO) {
                    sVar.getClass();
                    InterfaceC2922f value = pZ.getValue();
                    kotlin.jvm.internal.l.e(value, "receiver.value");
                    if (value instanceof C2920d) {
                        InterfaceC0752e interfaceC0752e = ((C2920d) value).f23885a;
                        if (interfaceC0752e.m0() && (c1195bF = C2718b.f(interfaceC0752e)) != null) {
                            InterfaceC0755h interfaceC0755hB = C0766t.b(C2718b.j(interfaceC0752e), c1195bF);
                            Y y10 = interfaceC0755hB instanceof Y ? (Y) interfaceC0755hB : null;
                            if (y10 != null && (returnType = $receiver.getReturnType()) != null) {
                                zO2 = s2.o(returnType, y10.W());
                            }
                            if (zO2) {
                            }
                        }
                    } else {
                        zO2 = false;
                        if (zO2) {
                            z4 = true;
                        }
                    }
                }
            }
            if (z4) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
    }

    static {
        C1199f c1199f = t.f30181i;
        n.b bVar = n.b.b;
        k kVar = new k(c1199f, new f[]{bVar, new z.a(1)});
        k kVar2 = new k(t.f30182j, new f[]{bVar, new z.a(2)}, a.f30173a);
        C1199f c1199f2 = t.f30176a;
        p pVar = p.f30169a;
        z.a aVar = new z.a(2);
        m mVar = m.f30166a;
        k kVar3 = new k(c1199f2, new f[]{bVar, pVar, aVar, mVar});
        k kVar4 = new k(t.b, new f[]{bVar, pVar, new z.a(3), mVar});
        k kVar5 = new k(t.f30177c, new f[]{bVar, pVar, new z.b(), mVar});
        k kVar6 = new k(t.f30179g, new f[]{bVar});
        C1199f c1199f3 = t.f30178f;
        z.d dVar = z.d.b;
        v.a aVar2 = v.a.f30195c;
        k kVar7 = new k(c1199f3, new f[]{bVar, dVar, pVar, aVar2});
        C1199f c1199f4 = t.f30180h;
        z.c cVar = z.c.b;
        k kVar8 = new k(c1199f4, new f[]{bVar, cVar});
        k kVar9 = new k(t.f30183k, new f[]{bVar, cVar});
        k kVar10 = new k(t.f30184l, new f[]{bVar, cVar, aVar2});
        k kVar11 = new k(t.f30188p, new f[]{bVar, dVar, pVar});
        k kVar12 = new k(t.f30189q, new f[]{bVar, dVar, pVar});
        k kVar13 = new k(t.d, new f[]{n.a.b}, b.f30174a);
        k kVar14 = new k(t.e, new f[]{bVar, v.b.f30196c, dVar, pVar});
        k kVar15 = new k(t.f30191s, new f[]{bVar, dVar, pVar});
        k kVar16 = new k(t.f30190r, new f[]{bVar, cVar});
        k kVar17 = new k(Xe.m.A(t.f30186n, t.f30187o), new f[]{bVar}, c.f30175a);
        k kVar18 = new k(t.f30192t, new f[]{bVar, v.c.f30197c, dVar, pVar});
        Cg.g regex = t.f30185m;
        f[] fVarArr = {bVar, cVar};
        i additionalChecks = i.f30161a;
        kotlin.jvm.internal.l.f(regex, "regex");
        kotlin.jvm.internal.l.f(additionalChecks, "additionalChecks");
        b = Xe.m.A(kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9, kVar10, kVar11, kVar12, kVar13, kVar14, kVar15, kVar16, kVar17, kVar18, new k(null, regex, null, additionalChecks, (f[]) Arrays.copyOf(fVarArr, 2)));
    }
}
