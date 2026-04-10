package Kf;

import A.M2;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.L;
import Bf.M;
import Bf.T;
import Kf.H;
import ag.C1199f;
import eg.C2275d;
import hg.C2718b;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import rg.J;
import rg.a0;
import rg.c0;
import rg.f0;
import rg.m0;
import rg.o0;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class G {

    public static final class a extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4424a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
            InterfaceC0749b it = interfaceC0749b;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf(M2.f(C2718b.k(it)));
        }
    }

    public static final class b extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4425a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
            InterfaceC0749b it = interfaceC0749b;
            kotlin.jvm.internal.l.f(it, "it");
            int i10 = C0906g.f4454l;
            T t10 = (T) it;
            return Boolean.valueOf(yf.j.z(t10) && C2718b.b(t10, new C0905f(t10)) != null);
        }
    }

    public static final class c extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f4426a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
            boolean z4;
            InterfaceC0749b interfaceC0749bB;
            String strB;
            InterfaceC0749b it = interfaceC0749b;
            kotlin.jvm.internal.l.f(it, "it");
            if (yf.j.z(it)) {
                int i10 = C0907h.f4455l;
                H.b bVar = null;
                if (H.e.contains(it.getName()) && (interfaceC0749bB = C2718b.b(it, C0908i.f4457a)) != null && (strB = Tf.u.b(interfaceC0749bB)) != null) {
                    bVar = H.b.contains(strB) ? H.b.f4436a : ((H.c) Xe.G.K(H.d, strB)) == H.c.b ? H.b.f4437c : H.b.b;
                }
                z4 = bVar != null;
            }
            return Boolean.valueOf(z4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    public static final String a(InterfaceC0767u interfaceC0767u) {
        C1199f c1199f;
        InterfaceC0749b interfaceC0749bB = yf.j.z(interfaceC0767u) ? b(interfaceC0767u) : null;
        if (interfaceC0749bB == null) {
            return null;
        }
        InterfaceC0749b interfaceC0749bK = C2718b.k(interfaceC0749bB);
        if (interfaceC0749bK instanceof M) {
            yf.j.z(interfaceC0749bK);
            InterfaceC0749b interfaceC0749bB2 = C2718b.b(C2718b.k(interfaceC0749bK), k.f4460a);
            if (interfaceC0749bB2 == null || (c1199f = (C1199f) j.f4458a.get(C2718b.g(interfaceC0749bB2))) == null) {
                return null;
            }
            return c1199f.b();
        }
        if (!(interfaceC0749bK instanceof T)) {
            return null;
        }
        int i10 = C0906g.f4454l;
        LinkedHashMap linkedHashMap = H.f4432i;
        String strB = Tf.u.b((T) interfaceC0749bK);
        C1199f c1199f2 = strB == null ? null : (C1199f) linkedHashMap.get(strB);
        if (c1199f2 != null) {
            return c1199f2.b();
        }
        return null;
    }

    public static final <T extends InterfaceC0749b> T b(T t10) {
        kotlin.jvm.internal.l.f(t10, "<this>");
        if (!H.f4433j.contains(t10.getName()) && !j.d.contains(C2718b.k(t10).getName())) {
            return null;
        }
        if (t10 instanceof M ? true : t10 instanceof L) {
            return (T) C2718b.b(t10, a.f4424a);
        }
        if (t10 instanceof T) {
            return (T) C2718b.b(t10, b.f4425a);
        }
        return null;
    }

    public static final <T extends InterfaceC0749b> T c(T t10) {
        kotlin.jvm.internal.l.f(t10, "<this>");
        T t11 = (T) b(t10);
        if (t11 != null) {
            return t11;
        }
        int i10 = C0907h.f4455l;
        C1199f name = t10.getName();
        kotlin.jvm.internal.l.e(name, "name");
        if (C0907h.b(name)) {
            return (T) C2718b.b(t10, c.f4426a);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x014b, code lost:
    
        if (r6 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0152, code lost:
    
        return !yf.j.z(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(InterfaceC0752e interfaceC0752e, InterfaceC0749b specialCallableDescriptor) {
        kotlin.jvm.internal.l.f(interfaceC0752e, "<this>");
        kotlin.jvm.internal.l.f(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC0758k interfaceC0758kD = specialCallableDescriptor.d();
        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        J jM = ((InterfaceC0752e) interfaceC0758kD).m();
        kotlin.jvm.internal.l.e(jM, "specialCallableDescripto…ssDescriptor).defaultType");
        InterfaceC0752e interfaceC0752eJ = dg.i.j(interfaceC0752e);
        while (interfaceC0752eJ != null) {
            if (!(interfaceC0752eJ instanceof Mf.c)) {
                J jM2 = interfaceC0752eJ.m();
                if (jM2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                q0 q0VarH = null;
                arrayDeque.add(new sg.p(jM2, null));
                a0 a0VarD0 = jM.D0();
                while (true) {
                    if (arrayDeque.isEmpty()) {
                        break;
                    }
                    sg.p pVar = (sg.p) arrayDeque.poll();
                    AbstractC3250C abstractC3250CH = pVar.f28370a;
                    a0 a0VarD02 = abstractC3250CH.D0();
                    if (a0VarD02 == null) {
                        Ag.a.a(3);
                        throw null;
                    }
                    if (a0VarD0 == null) {
                        Ag.a.a(4);
                        throw null;
                    }
                    if (a0VarD02.equals(a0VarD0)) {
                        boolean zE0 = abstractC3250CH.E0();
                        for (sg.p pVar2 = pVar.b; pVar2 != null; pVar2 = pVar2.b) {
                            AbstractC3250C abstractC3250C = pVar2.f28370a;
                            List<f0> listB0 = abstractC3250C.B0();
                            if ((listB0 instanceof Collection) && listB0.isEmpty()) {
                                abstractC3250CH = m0.e(c0.b.a(abstractC3250C.D0(), abstractC3250C.B0())).h(1, abstractC3250CH);
                            } else {
                                Iterator<T> it = listB0.iterator();
                                while (it.hasNext()) {
                                    if (((f0) it.next()).b() != 1) {
                                        abstractC3250CH = wg.d.a(m0.e(C2275d.b(c0.b.a(abstractC3250C.D0(), abstractC3250C.B0()))).h(1, abstractC3250CH)).b;
                                        break;
                                    }
                                }
                                abstractC3250CH = m0.e(c0.b.a(abstractC3250C.D0(), abstractC3250C.B0())).h(1, abstractC3250CH);
                            }
                            zE0 = zE0 || abstractC3250C.E0();
                        }
                        a0 a0VarD03 = abstractC3250CH.D0();
                        if (a0VarD03 == null) {
                            Ag.a.a(3);
                            throw null;
                        }
                        if (!a0VarD03.equals(a0VarD0)) {
                            throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + sg.u.a(a0VarD03) + ", \n\nsupertype: " + sg.u.a(a0VarD0) + " \n" + a0VarD03.equals(a0VarD0));
                        }
                        q0VarH = o0.h(abstractC3250CH, zE0);
                    } else {
                        for (AbstractC3250C immediateSupertype : a0VarD02.g()) {
                            kotlin.jvm.internal.l.e(immediateSupertype, "immediateSupertype");
                            arrayDeque.add(new sg.p(immediateSupertype, pVar));
                        }
                    }
                }
            }
            interfaceC0752eJ = dg.i.j(interfaceC0752eJ);
        }
        return false;
    }
}
