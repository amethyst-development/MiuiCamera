package dg;

import Bf.E;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0772z;
import Bf.U;
import Bf.Z;
import dg.m;
import java.util.Collection;
import sg.e;
import sg.g;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f21525a = new g();

    public static U d(InterfaceC0748a interfaceC0748a) {
        while (interfaceC0748a instanceof InterfaceC0749b) {
            InterfaceC0749b interfaceC0749b = (InterfaceC0749b) interfaceC0748a;
            if (interfaceC0749b.getKind() != InterfaceC0749b.a.b) {
                break;
            }
            Collection<? extends InterfaceC0749b> overriddenDescriptors = interfaceC0749b.k();
            kotlin.jvm.internal.l.e(overriddenDescriptors, "overriddenDescriptors");
            interfaceC0748a = (InterfaceC0749b) Xe.u.k0(overriddenDescriptors);
            if (interfaceC0748a == null) {
                return null;
            }
        }
        return interfaceC0748a.getSource();
    }

    public final boolean a(InterfaceC0758k interfaceC0758k, InterfaceC0758k interfaceC0758k2, boolean z4, boolean z7) {
        if ((interfaceC0758k instanceof InterfaceC0752e) && (interfaceC0758k2 instanceof InterfaceC0752e)) {
            return kotlin.jvm.internal.l.a(((InterfaceC0752e) interfaceC0758k).i(), ((InterfaceC0752e) interfaceC0758k2).i());
        }
        if ((interfaceC0758k instanceof Z) && (interfaceC0758k2 instanceof Z)) {
            return b((Z) interfaceC0758k, (Z) interfaceC0758k2, z4, f.f21524a);
        }
        if (!(interfaceC0758k instanceof InterfaceC0748a) || !(interfaceC0758k2 instanceof InterfaceC0748a)) {
            return ((interfaceC0758k instanceof E) && (interfaceC0758k2 instanceof E)) ? kotlin.jvm.internal.l.a(((E) interfaceC0758k).c(), ((E) interfaceC0758k2).c()) : kotlin.jvm.internal.l.a(interfaceC0758k, interfaceC0758k2);
        }
        InterfaceC0748a a10 = (InterfaceC0748a) interfaceC0758k;
        InterfaceC0748a b = (InterfaceC0748a) interfaceC0758k2;
        g.a kotlinTypeRefiner = g.a.f28358a;
        kotlin.jvm.internal.l.f(a10, "a");
        kotlin.jvm.internal.l.f(b, "b");
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        boolean z10 = true;
        if (!a10.equals(b)) {
            if (!kotlin.jvm.internal.l.a(a10.getName(), b.getName()) || ((z7 && (a10 instanceof InterfaceC0772z) && (b instanceof InterfaceC0772z) && ((InterfaceC0772z) a10).m0() != ((InterfaceC0772z) b).m0()) || ((kotlin.jvm.internal.l.a(a10.d(), b.d()) && (!z4 || !kotlin.jvm.internal.l.a(d(a10), d(b)))) || i.o(a10) || i.o(b) || !c(a10, b, d.f21522a, z4)))) {
                return false;
            }
            m mVar = new m(new C2247c(a10, b, z4), kotlinTypeRefiner, e.a.f28357a);
            m.b.a aVarC = mVar.m(a10, b, null, true).c();
            m.b.a aVar = m.b.a.f21536a;
            if (aVarC != aVar || mVar.m(b, a10, null, true).c() != aVar) {
                z10 = false;
            }
        }
        return z10;
    }

    public final boolean b(Z a10, Z b, boolean z4, lf.p<? super InterfaceC0758k, ? super InterfaceC0758k, Boolean> equivalentCallables) {
        kotlin.jvm.internal.l.f(a10, "a");
        kotlin.jvm.internal.l.f(b, "b");
        kotlin.jvm.internal.l.f(equivalentCallables, "equivalentCallables");
        if (a10.equals(b)) {
            return true;
        }
        return !kotlin.jvm.internal.l.a(a10.d(), b.d()) && c(a10, b, equivalentCallables, z4) && a10.getIndex() == b.getIndex();
    }

    public final boolean c(InterfaceC0758k interfaceC0758k, InterfaceC0758k interfaceC0758k2, lf.p<? super InterfaceC0758k, ? super InterfaceC0758k, Boolean> pVar, boolean z4) {
        InterfaceC0758k interfaceC0758kD = interfaceC0758k.d();
        InterfaceC0758k interfaceC0758kD2 = interfaceC0758k2.d();
        return ((interfaceC0758kD instanceof InterfaceC0749b) || (interfaceC0758kD2 instanceof InterfaceC0749b)) ? pVar.mo1invoke(interfaceC0758kD, interfaceC0758kD2).booleanValue() : a(interfaceC0758kD, interfaceC0758kD2, z4, true);
    }
}
