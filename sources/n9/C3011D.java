package n9;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import n9.C3012E;

/* JADX INFO: renamed from: n9.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.cam.watermark.WmManager$SafeInited$makeInited$1", f = "WmManager.kt", l = {731}, m = "invokeSuspend")
public final class C3011D extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ng.d f26689a;
    public C3012E.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26690c;
    public final /* synthetic */ C3012E.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3011D(C3012E.a aVar, InterfaceC1188e<? super C3011D> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.d = aVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new C3011D(this.d, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
        return ((C3011D) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        C3012E.a aVar;
        Ng.d dVar;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f26690c;
        if (i10 == 0) {
            We.l.b(obj);
            C3012E.a aVar2 = this.d;
            Ng.d dVar2 = aVar2.f26702a;
            this.f26689a = dVar2;
            this.b = aVar2;
            this.f26690c = 1;
            if (dVar2.b(this) == enumC1371a) {
                return enumC1371a;
            }
            aVar = aVar2;
            dVar = dVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = this.b;
            dVar = this.f26689a;
            We.l.b(obj);
        }
        try {
            return Boolean.valueOf(aVar.b.U(We.s.f9920a));
        } finally {
            dVar.c(null);
        }
    }
}
