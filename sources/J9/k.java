package J9;

import Eg.C0843k;
import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.concurrent.TimeUnit;
import lf.p;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WatermarkRepository$getNetworkTimeSafe$2$1", f = "WatermarkRepository.kt", l = {88}, m = "invokeSuspend")
public final class k extends AbstractC1452i implements p<F, InterfaceC1188e<? super Long>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4055a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4056c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, String str, InterfaceC1188e<? super k> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = nVar;
        this.f4056c = str;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new k(this.b, this.f4056c, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super Long> interfaceC1188e) {
        return ((k) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f4055a;
        if (i10 == 0) {
            We.l.b(obj);
            this.f4055a = 1;
            Object obj2 = n.f4063c;
            this.b.getClass();
            C0843k c0843k = new C0843k(1, Ae.b.m(this));
            c0843k.s();
            new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(this.f4056c).get().build()).enqueue(new i(c0843k));
            obj = c0843k.q();
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return obj;
    }
}
