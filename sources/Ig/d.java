package Ig;

import Eg.A;
import Eg.F;
import Eg.H;
import Gg.u;
import Hg.InterfaceC0883f;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend")
public final class d extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3764a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0883f<Object> f3765c;
    public final /* synthetic */ f<Object> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InterfaceC0883f<Object> interfaceC0883f, f<Object> fVar, InterfaceC1188e<? super d> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f3765c = interfaceC0883f;
        this.d = fVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        d dVar = new d(this.f3765c, this.d, interfaceC1188e);
        dVar.b = obj;
        return dVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((d) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = EnumC1371a.f11494a;
        int i10 = this.f3764a;
        if (i10 == 0) {
            We.l.b(obj);
            F f10 = (F) this.b;
            f<Object> fVar = this.d;
            int i11 = fVar.b;
            if (i11 == -3) {
                i11 = -2;
            }
            H h10 = H.b;
            lf.p eVar = new e(fVar, null);
            u uVar = new u(A.b(f10, fVar.f3768a), Gg.k.a(i11, fVar.f3769c, 4));
            uVar.j0(h10, uVar, eVar);
            this.f3764a = 1;
            Object objC = Ch.j.c(this.f3765c, uVar, true, this);
            if (objC != obj2) {
                objC = We.s.f9920a;
            }
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return We.s.f9920a;
    }
}
