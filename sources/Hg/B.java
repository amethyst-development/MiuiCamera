package Hg;

import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ja.a f3568a;
    public static final Ja.a b;

    static {
        int i10 = 1;
        f3568a = new Ja.a("NONE", i10);
        b = new Ja.a("PENDING", i10);
    }

    public static final A a(Object obj) {
        if (obj == null) {
            obj = Ig.m.f3774a;
        }
        return new A(obj);
    }

    public static final <T> InterfaceC0882e<T> b(z<? extends T> zVar, InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != Gg.a.b) ? ((i10 == 0 || i10 == -3) && aVar == Gg.a.f3157a) ? zVar : new Ig.i(zVar, interfaceC1191h, i10, aVar) : zVar;
    }
}
