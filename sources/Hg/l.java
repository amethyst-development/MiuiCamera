package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements InterfaceC0882e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0882e f3595a;
    public final /* synthetic */ lf.q b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {109, 110}, m = "collect")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f3596a;
        public int b;
        public l d;
        public InterfaceC0883f e;

        public a(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f3596a = obj;
            this.b |= Integer.MIN_VALUE;
            return l.this.collect(null, this);
        }
    }

    public l(InterfaceC0882e interfaceC0882e, lf.q qVar) {
        this.f3595a = interfaceC0882e;
        this.b = qVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [Hg.f<java.lang.Object>, af.e<? super We.s>] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Hg.InterfaceC0882e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC0883f<? super Object> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) throws Throwable {
        a aVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC1188e);
            }
        }
        Object objE = aVar.f3596a;
        Object obj = EnumC1371a.f11494a;
        int i11 = aVar.b;
        if (i11 == 0) {
            We.l.b(objE);
            aVar.d = this;
            aVar.e = interfaceC0883f;
            aVar.b = 1;
            objE = g.e(this.f3595a, interfaceC0883f, aVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(objE);
                return We.s.f9920a;
            }
            interfaceC0883f = aVar.e;
            this = aVar.d;
            We.l.b(objE);
        }
        Throwable th2 = (Throwable) objE;
        if (th2 != null) {
            lf.q qVar = this.b;
            aVar.d = null;
            aVar.e = null;
            aVar.b = 2;
            if (qVar.invoke(interfaceC0883f, th2, aVar) == obj) {
                return obj;
            }
        }
        return We.s.f9920a;
    }
}
