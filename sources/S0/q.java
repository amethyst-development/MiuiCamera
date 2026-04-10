package S0;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager$requestFilterConfig$1", f = "FilterConfigManager.kt", l = {38}, m = "invokeSuspend")
public final class q extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8363a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z4, InterfaceC1188e<? super q> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = z4;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new q(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((q) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f8363a;
        if (i10 == 0) {
            We.l.b(obj);
            We.n nVar = r.f8364a;
            this.f8363a = 1;
            if (r.a(this.b, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        Log.v("FilterConfigManager", "initFilterList");
        return s.f9920a;
    }
}
