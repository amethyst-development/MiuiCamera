package dg;

import Bf.C;
import Bf.C0768v;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.M;
import Bf.N;
import Bf.b0;
import Bf.e0;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import hg.C2718b;
import rg.AbstractC3250C;
import rg.J;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    static {
        C1195b.j(new C1196c("kotlin.jvm.JvmInline"));
    }

    public static final boolean a(InterfaceC0749b interfaceC0749b) {
        kotlin.jvm.internal.l.f(interfaceC0749b, "<this>");
        if (interfaceC0749b instanceof N) {
            M correspondingProperty = ((N) interfaceC0749b).d0();
            kotlin.jvm.internal.l.e(correspondingProperty, "correspondingProperty");
            if (d(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(InterfaceC0758k interfaceC0758k) {
        kotlin.jvm.internal.l.f(interfaceC0758k, "<this>");
        return (interfaceC0758k instanceof InterfaceC0752e) && (((InterfaceC0752e) interfaceC0758k).c0() instanceof C0768v);
    }

    public static final boolean c(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC != null) {
            return b(interfaceC0755hC);
        }
        return false;
    }

    public static final boolean d(e0 e0Var) {
        if (e0Var.b0() == null) {
            InterfaceC0758k interfaceC0758kD = e0Var.d();
            C1199f c1199f = null;
            InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
            if (interfaceC0752e != null) {
                int i10 = C2718b.f22506a;
                b0<J> b0VarC0 = interfaceC0752e.c0();
                C0768v c0768v = b0VarC0 instanceof C0768v ? (C0768v) b0VarC0 : null;
                if (c0768v != null) {
                    c1199f = c0768v.f1244a;
                }
            }
            if (kotlin.jvm.internal.l.a(c1199f, e0Var.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e(InterfaceC0758k interfaceC0758k) {
        return b(interfaceC0758k) || ((interfaceC0758k instanceof InterfaceC0752e) && (((InterfaceC0752e) interfaceC0758k).c0() instanceof C));
    }

    public static final J f(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
        if (interfaceC0752e == null) {
            return null;
        }
        int i10 = C2718b.f22506a;
        b0<J> b0VarC0 = interfaceC0752e.c0();
        C0768v c0768v = b0VarC0 instanceof C0768v ? (C0768v) b0VarC0 : null;
        if (c0768v != null) {
            return (J) c0768v.b;
        }
        return null;
    }
}
