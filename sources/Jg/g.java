package Jg;

import Eg.AbstractC0830d0;
import Eg.C0856u;
import Eg.G0;
import Eg.K0;
import Eg.U;
import Eg.p0;
import Xe.C1128h;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ja.a f4103a = new Ja.a("UNDEFINED", 1);
    public static final Ja.a b = new Ja.a("REUSABLE_CLAIMED", 1);

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[Catch: all -> 0x0076, DONT_GENERATE, TryCatch #1 {all -> 0x0076, blocks: (B:18:0x0056, B:20:0x0064, B:22:0x006a, B:35:0x009c, B:25:0x0078, B:27:0x0086, B:32:0x0093, B:34:0x0099, B:40:0x00a9, B:43:0x00b2, B:42:0x00af, B:30:0x008c), top: B:53:0x0056, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void a(InterfaceC1188e<? super T> interfaceC1188e, Object obj) {
        p0 p0Var;
        if (!(interfaceC1188e instanceof C0899f)) {
            interfaceC1188e.resumeWith(obj);
            return;
        }
        C0899f c0899f = (C0899f) interfaceC1188e;
        Throwable thA = We.k.a(obj);
        Object c0856u = thA == null ? obj : new C0856u(thA, false);
        InterfaceC1188e<T> interfaceC1188e2 = c0899f.e;
        InterfaceC1191h context = interfaceC1188e2.getContext();
        Eg.C c6 = c0899f.d;
        if (c6.isDispatchNeeded(context)) {
            c0899f.f4101f = c0856u;
            c0899f.f2439c = 1;
            c6.dispatch(interfaceC1188e2.getContext(), c0899f);
            return;
        }
        AbstractC0830d0 abstractC0830d0A = G0.a();
        if (abstractC0830d0A.f2452a >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            c0899f.f4101f = c0856u;
            c0899f.f2439c = 1;
            C1128h<U<?>> c1128h = abstractC0830d0A.f2453c;
            if (c1128h == null) {
                c1128h = new C1128h<>();
                abstractC0830d0A.f2453c = c1128h;
            }
            c1128h.addLast(c0899f);
            return;
        }
        abstractC0830d0A.n(true);
        try {
            p0Var = (p0) interfaceC1188e2.getContext().get(p0.a.f2475a);
        } finally {
            try {
            } finally {
            }
        }
        if (p0Var == null || p0Var.isActive()) {
            Object obj2 = c0899f.f4102g;
            InterfaceC1191h context2 = interfaceC1188e2.getContext();
            Object objC = A.c(context2, obj2);
            K0<?> k0C = objC != A.f4087a ? Eg.A.c(interfaceC1188e2, context2, objC) : null;
            try {
                interfaceC1188e2.resumeWith(obj);
                We.s sVar = We.s.f9920a;
            } finally {
                if (k0C == null || k0C.k0()) {
                    A.a(context2, objC);
                }
            }
        }
        c0899f.resumeWith(We.l.a(p0Var.t()));
        while (abstractC0830d0A.q()) {
        }
    }
}
