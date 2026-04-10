package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;

/* JADX INFO: loaded from: classes6.dex */
public final class E<T> implements InterfaceC0883f<T> {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final We.s a(AbstractC1446c abstractC1446c) throws Throwable {
        D d;
        Throwable th2;
        Ig.o oVar;
        if (abstractC1446c instanceof D) {
            d = (D) abstractC1446c;
            int i10 = d.e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d.e = i10 - Integer.MIN_VALUE;
            } else {
                d = new D(this, abstractC1446c);
            }
        }
        Object obj = d.f3571c;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = d.e;
        if (i11 == 0) {
            We.l.b(obj);
            Ig.o oVar2 = new Ig.o(null, d.getContext());
            try {
                d.f3570a = this;
                d.b = oVar2;
                d.e = 1;
                throw null;
            } catch (Throwable th3) {
                th2 = th3;
                oVar = oVar2;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
                return We.s.f9920a;
            }
            oVar = d.b;
            E e = d.f3570a;
            try {
                We.l.b(obj);
                oVar.releaseIntercepted();
                e.getClass();
                return We.s.f9920a;
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        oVar.releaseIntercepted();
        throw th2;
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        throw null;
    }
}
