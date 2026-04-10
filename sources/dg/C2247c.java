package dg;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0755h;
import Bf.Z;
import rg.a0;
import sg.d;

/* JADX INFO: renamed from: dg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2247c implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21520a;
    public final InterfaceC0748a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0748a f21521c;

    public C2247c(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2, boolean z4) {
        this.f21520a = z4;
        this.b = interfaceC0748a;
        this.f21521c = interfaceC0748a2;
    }

    @Override // sg.d.a
    public final boolean a(a0 c12, a0 c22) {
        InterfaceC0748a a10 = this.b;
        kotlin.jvm.internal.l.f(a10, "$a");
        InterfaceC0748a b = this.f21521c;
        kotlin.jvm.internal.l.f(b, "$b");
        kotlin.jvm.internal.l.f(c12, "c1");
        kotlin.jvm.internal.l.f(c22, "c2");
        if (c12.equals(c22)) {
            return true;
        }
        InterfaceC0755h interfaceC0755hC = c12.c();
        InterfaceC0755h interfaceC0755hC2 = c22.c();
        if (!(interfaceC0755hC instanceof Z) || !(interfaceC0755hC2 instanceof Z)) {
            return false;
        }
        return g.f21525a.b((Z) interfaceC0755hC, (Z) interfaceC0755hC2, this.f21520a, new e(a10, b));
    }
}
