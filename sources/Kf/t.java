package Kf;

import A3.s2;
import Ag.e;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.d0;
import Tf.n;
import ag.C1199f;
import dg.j;
import hg.C2718b;
import ig.EnumC2777c;
import java.util.ArrayList;
import java.util.List;
import rg.AbstractC3250C;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements dg.j {

    public static final class a {
        public static boolean a(InterfaceC0748a superDescriptor, InterfaceC0748a subDescriptor) {
            kotlin.jvm.internal.l.f(superDescriptor, "superDescriptor");
            kotlin.jvm.internal.l.f(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof Mf.e) && (superDescriptor instanceof InterfaceC0767u)) {
                Mf.e eVar = (Mf.e) subDescriptor;
                eVar.e().size();
                InterfaceC0767u interfaceC0767u = (InterfaceC0767u) superDescriptor;
                interfaceC0767u.e().size();
                List<d0> listE = eVar.a().e();
                kotlin.jvm.internal.l.e(listE, "subDescriptor.original.valueParameters");
                List<d0> listE2 = interfaceC0767u.a().e();
                kotlin.jvm.internal.l.e(listE2, "superDescriptor.original.valueParameters");
                for (We.j jVar : Xe.u.y0(listE, listE2)) {
                    d0 subParameter = (d0) jVar.f9910a;
                    d0 superParameter = (d0) jVar.b;
                    kotlin.jvm.internal.l.e(subParameter, "subParameter");
                    boolean z4 = b((InterfaceC0767u) subDescriptor, subParameter) instanceof n.c;
                    kotlin.jvm.internal.l.e(superParameter, "superParameter");
                    if (z4 != (b(interfaceC0767u, superParameter) instanceof n.c)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0114, code lost:
        
            if (hg.C2718b.g(r0).equals(hg.C2718b.g(r2)) == false) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Tf.n b(InterfaceC0767u f10, d0 d0Var) {
            InterfaceC0767u interfaceC0767uA;
            kotlin.jvm.internal.l.f(f10, "f");
            if (!kotlin.jvm.internal.l.a(f10.getName().b(), "remove") || f10.e().size() != 1 || (C2718b.k(f10).d() instanceof Mf.c) || yf.j.z(f10)) {
                if (f10.e().size() == 1) {
                    InterfaceC0758k interfaceC0758kD = f10.d();
                    InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
                    if (interfaceC0752e != null) {
                        List<d0> listE = f10.e();
                        kotlin.jvm.internal.l.e(listE, "f.valueParameters");
                        InterfaceC0755h interfaceC0755hC = ((d0) Xe.u.j0(listE)).getType().D0().c();
                        InterfaceC0752e interfaceC0752e2 = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
                        if (interfaceC0752e2 != null) {
                            if (yf.j.t(interfaceC0752e) != null) {
                            }
                        }
                    }
                }
                AbstractC3250C type = d0Var.getType();
                kotlin.jvm.internal.l.e(type, "valueParameterDescriptor.type");
                return (Tf.n) Ag.a.x(type, Tf.z.f8679k, Ag.e.b);
            }
            List<d0> listE2 = f10.a().e();
            kotlin.jvm.internal.l.e(listE2, "f.original.valueParameters");
            AbstractC3250C type2 = ((d0) Xe.u.j0(listE2)).getType();
            kotlin.jvm.internal.l.e(type2, "f.original.valueParameters.single().type");
            Tf.z zVar = Tf.z.f8679k;
            e.C0004e c0004e = Ag.e.b;
            Tf.n nVar = (Tf.n) Ag.a.x(type2, zVar, c0004e);
            n.c cVar = nVar instanceof n.c ? (n.c) nVar : null;
            if ((cVar != null ? cVar.f8671i : null) == EnumC2777c.INT && (interfaceC0767uA = C0907h.a(f10)) != null) {
                List<d0> listE3 = interfaceC0767uA.a().e();
                kotlin.jvm.internal.l.e(listE3, "overridden.original.valueParameters");
                AbstractC3250C type3 = ((d0) Xe.u.j0(listE3)).getType();
                kotlin.jvm.internal.l.e(type3, "overridden.original.valueParameters.single().type");
                Tf.n nVar2 = (Tf.n) Ag.a.x(type3, zVar, c0004e);
                InterfaceC0758k interfaceC0758kD2 = interfaceC0767uA.d();
                kotlin.jvm.internal.l.e(interfaceC0758kD2, "overridden.containingDeclaration");
                if (!C2718b.h(interfaceC0758kD2).equals(m.a.f30465J.i()) || !(nVar2 instanceof n.b) || !kotlin.jvm.internal.l.a(((n.b) nVar2).f8670i, "java/lang/Object")) {
                }
            }
            AbstractC3250C type4 = d0Var.getType();
            kotlin.jvm.internal.l.e(type4, "valueParameterDescriptor.type");
            return (Tf.n) Ag.a.x(s2.q(type4), Tf.z.f8679k, Ag.e.b);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a4, code lost:
    
        if (r5.equals(Tf.u.a(r1, 2)) != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    @Override // dg.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j.b a(InterfaceC0748a superDescriptor, InterfaceC0748a subDescriptor, InterfaceC0752e interfaceC0752e) {
        kotlin.jvm.internal.l.f(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.l.f(subDescriptor, "subDescriptor");
        boolean z4 = superDescriptor instanceof InterfaceC0749b;
        j.b bVar = j.b.b;
        if (z4 && (subDescriptor instanceof InterfaceC0767u) && !yf.j.z(subDescriptor)) {
            int i10 = C0907h.f4455l;
            InterfaceC0767u interfaceC0767u = (InterfaceC0767u) subDescriptor;
            C1199f name = interfaceC0767u.getName();
            kotlin.jvm.internal.l.e(name, "subDescriptor.name");
            if (!C0907h.b(name)) {
                ArrayList arrayList = H.f4427a;
                C1199f name2 = interfaceC0767u.getName();
                kotlin.jvm.internal.l.e(name2, "subDescriptor.name");
                if (H.f4433j.contains(name2)) {
                    InterfaceC0749b interfaceC0749bC = G.c((InterfaceC0749b) superDescriptor);
                    boolean z7 = superDescriptor instanceof InterfaceC0767u;
                    InterfaceC0767u interfaceC0767u2 = z7 ? (InterfaceC0767u) superDescriptor : null;
                    if ((interfaceC0767u2 != null && interfaceC0767u.y0() == interfaceC0767u2.y0()) || (interfaceC0749bC != null && interfaceC0767u.y0())) {
                        if ((interfaceC0752e instanceof Mf.c) && interfaceC0767u.t0() == null && interfaceC0749bC != null && !G.d(interfaceC0752e, interfaceC0749bC)) {
                            if ((interfaceC0749bC instanceof InterfaceC0767u) && z7 && C0907h.a((InterfaceC0767u) interfaceC0749bC) != null) {
                                String strA = Tf.u.a(interfaceC0767u, 2);
                                InterfaceC0767u interfaceC0767uA = ((InterfaceC0767u) superDescriptor).a();
                                kotlin.jvm.internal.l.e(interfaceC0767uA, "superDescriptor.original");
                            }
                        }
                    }
                    return bVar;
                }
            }
        }
        return a.a(superDescriptor, subDescriptor) ? bVar : j.b.f21530c;
    }

    @Override // dg.j
    public j.a b() {
        return j.a.f21527a;
    }
}
