package Ig;

import Gg.v;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {56}, m = "invokeSuspend")
public final class e extends AbstractC1452i implements lf.p<v<Object>, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3766a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f<Object> f3767c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f<Object> fVar, InterfaceC1188e<? super e> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f3767c = fVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        e eVar = new e(this.f3767c, interfaceC1188e);
        eVar.b = obj;
        return eVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(v<Object> vVar, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((e) create(vVar, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f3766a;
        if (i10 == 0) {
            We.l.b(obj);
            v<? super Object> vVar = (v) this.b;
            this.f3766a = 1;
            if (this.f3767c.b(vVar, this) == enumC1371a) {
                return enumC1371a;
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
