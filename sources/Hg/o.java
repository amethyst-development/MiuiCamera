package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements InterfaceC0882e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f3603a;
    public final /* synthetic */ lf.p b;

    public o(q qVar, lf.p pVar) {
        this.f3603a = qVar;
        this.b = pVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [Hg.f<java.lang.Object>, af.e<? super We.s>] */
    @Override // Hg.InterfaceC0882e
    public final Object collect(InterfaceC0883f<? super Object> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objCollect = this.f3603a.collect(new p(new kotlin.jvm.internal.z(), interfaceC0883f, this.b), interfaceC1188e);
        return objCollect == EnumC1371a.f11494a ? objCollect : We.s.f9920a;
    }
}
