package Gg;

import Eg.F;
import Gg.l;
import We.k;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
public final class n extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super l<? extends We.s>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3192a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y<Object> f3193c;
    public final /* synthetic */ We.s d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y yVar, We.s sVar, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f3193c = yVar;
        this.d = sVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        n nVar = new n(this.f3193c, this.d, interfaceC1188e);
        nVar.b = obj;
        return nVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super l<? extends We.s>> interfaceC1188e) {
        return ((n) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f3192a;
        try {
            if (i10 == 0) {
                We.l.b(obj);
                y<Object> yVar = this.f3193c;
                We.s sVar = this.d;
                this.f3192a = 1;
                if (yVar.s(this, sVar) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            objA = We.s.f9920a;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        return new l(!(objA instanceof k.a) ? We.s.f9920a : new l.a(We.k.a(objA)));
    }
}
