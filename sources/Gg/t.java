package Gg;

import Eg.C0843k;
import Eg.p0;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class t {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(v vVar, InterfaceC2906a interfaceC2906a, AbstractC1446c abstractC1446c) {
        r rVar;
        if (abstractC1446c instanceof r) {
            rVar = (r) abstractC1446c;
            int i10 = rVar.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.d = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(abstractC1446c);
            }
        }
        Object obj = rVar.f3196c;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = rVar.d;
        try {
            if (i11 == 0) {
                We.l.b(obj);
                if (rVar.getContext().get(p0.a.f2475a) != vVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                rVar.f3195a = vVar;
                rVar.b = interfaceC2906a;
                rVar.d = 1;
                C0843k c0843k = new C0843k(1, Ae.b.m(rVar));
                c0843k.s();
                vVar.q(new s(c0843k));
                if (c0843k.q() == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC2906a = rVar.b;
                We.l.b(obj);
            }
            interfaceC2906a.invoke();
            return We.s.f9920a;
        } catch (Throwable th2) {
            interfaceC2906a.invoke();
            throw th2;
        }
    }
}
