package Sf;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0759l;
import Kf.C0904e;
import Kf.EnumC0902c;
import ag.C1197d;
import rg.J;
import rg.o0;
import tg.C3390f;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends a<Cf.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0759l f8477a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nf.g f8478c;
    public final EnumC0902c d;
    public final boolean e;

    public u(InterfaceC0759l interfaceC0759l, boolean z4, Nf.g containerContext, EnumC0902c enumC0902c, boolean z7) {
        kotlin.jvm.internal.l.f(containerContext, "containerContext");
        this.f8477a = interfaceC0759l;
        this.b = z4;
        this.f8478c = containerContext;
        this.d = enumC0902c;
        this.e = z7;
    }

    public final C0904e e() {
        return this.f8478c.f5867a.f5853q;
    }

    public final C1197d f(J j10) {
        C3390f c3390f = o0.f28029a;
        InterfaceC0755h interfaceC0755hC = j10.D0().c();
        InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
        if (interfaceC0752e != null) {
            return dg.i.g(interfaceC0752e);
        }
        return null;
    }
}
