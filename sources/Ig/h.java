package Ig;

import Eg.A;
import Eg.C0859x;
import Gg.v;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import bf.EnumC1371a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h<S, T> extends f<T> {
    public final InterfaceC0882e<S> d;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.e<? extends S> */
    /* JADX WARN: Multi-variable type inference failed */
    public h(InterfaceC0882e<? extends S> interfaceC0882e, InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        super(interfaceC1191h, i10, aVar);
        this.d = interfaceC0882e;
    }

    @Override // Ig.f
    public final Object b(v<? super T> vVar, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objCollect = ((i) this).d.collect(new r(vVar), interfaceC1188e);
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        if (objCollect != enumC1371a) {
            objCollect = We.s.f9920a;
        }
        return objCollect == enumC1371a ? objCollect : We.s.f9920a;
    }

    @Override // Ig.f, Hg.InterfaceC0882e
    public final Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        if (this.b == -3) {
            InterfaceC1191h context = interfaceC1188e.getContext();
            Boolean bool = Boolean.FALSE;
            C0859x c0859x = new C0859x();
            InterfaceC1191h interfaceC1191h = this.f3768a;
            InterfaceC1191h interfaceC1191hPlus = !((Boolean) interfaceC1191h.fold(bool, c0859x)).booleanValue() ? context.plus(interfaceC1191h) : A.a(context, interfaceC1191h, false);
            if (kotlin.jvm.internal.l.a(interfaceC1191hPlus, context)) {
                Object objCollect = ((i) this).d.collect(interfaceC0883f, interfaceC1188e);
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                if (objCollect != enumC1371a) {
                    objCollect = We.s.f9920a;
                }
                return objCollect == enumC1371a ? objCollect : We.s.f9920a;
            }
            InterfaceC1189f.a aVar = InterfaceC1189f.a.f10856a;
            if (kotlin.jvm.internal.l.a(interfaceC1191hPlus.get(aVar), context.get(aVar))) {
                InterfaceC1191h context2 = interfaceC1188e.getContext();
                if (!(interfaceC0883f instanceof r)) {
                    interfaceC0883f = new t(interfaceC0883f, context2);
                }
                Object objQ = Ti.b.q(interfaceC1191hPlus, interfaceC0883f, Jg.A.b(interfaceC1191hPlus), new g(this, null), interfaceC1188e);
                return objQ == EnumC1371a.f11494a ? objQ : We.s.f9920a;
            }
        }
        Object objCollect2 = super.collect(interfaceC0883f, interfaceC1188e);
        return objCollect2 == EnumC1371a.f11494a ? objCollect2 : We.s.f9920a;
    }

    @Override // Ig.f
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
