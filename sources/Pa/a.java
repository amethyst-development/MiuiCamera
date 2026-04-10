package Pa;

import Eg.F;
import We.l;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import lf.p;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.location.MiGeocoder$blockingGetFromLocation$1", f = "MiGeocoder.kt", l = {102}, m = "invokeSuspend")
public final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7921a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f7922c;
    public final /* synthetic */ double d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, double d, double d10, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = cVar;
        this.f7922c = d;
        this.d = d10;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new a(this.b, this.f7922c, this.d, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super d> interfaceC1188e) {
        return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f7921a;
        if (i10 == 0) {
            l.b(obj);
            this.f7921a = 1;
            obj = c.a(this.b, this.f7922c, this.d, this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        return obj;
    }
}
