package Eg;

import af.InterfaceC1189f;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1446c;

/* JADX INFO: loaded from: classes6.dex */
public final class Q {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(AbstractC1446c abstractC1446c) {
        P p10;
        if (abstractC1446c instanceof P) {
            p10 = (P) abstractC1446c;
            int i10 = p10.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                p10.b = i10 - Integer.MIN_VALUE;
            } else {
                p10 = new P(abstractC1446c);
            }
        }
        Object obj = p10.f2438a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = p10.b;
        if (i11 == 0) {
            We.l.b(obj);
            p10.b = 1;
            C0843k c0843k = new C0843k(1, Ae.b.m(p10));
            c0843k.s();
            if (c0843k.q() == enumC1371a) {
                return;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        throw new We.c();
    }

    public static final Object b(long j10, AbstractC1446c abstractC1446c) throws Throwable {
        if (j10 <= 0) {
            return We.s.f9920a;
        }
        C0843k c0843k = new C0843k(1, Ae.b.m(abstractC1446c));
        c0843k.s();
        if (j10 < Long.MAX_VALUE) {
            c(c0843k.e).h(j10, c0843k);
        }
        Object objQ = c0843k.q();
        return objQ == EnumC1371a.f11494a ? objQ : We.s.f9920a;
    }

    public static final O c(InterfaceC1191h interfaceC1191h) {
        InterfaceC1191h.a aVar = interfaceC1191h.get(InterfaceC1189f.a.f10856a);
        O o10 = aVar instanceof O ? (O) aVar : null;
        return o10 == null ? L.f2435a : o10;
    }
}
