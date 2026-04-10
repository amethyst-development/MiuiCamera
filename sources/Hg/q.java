package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements InterfaceC0882e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f3608a;
    public final /* synthetic */ lf.p b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f3609a;
        public int b;
        public r d;

        public a(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f3609a = obj;
            this.b |= Integer.MIN_VALUE;
            return q.this.collect(null, this);
        }
    }

    public q(k kVar, lf.p pVar) {
        this.f3608a = kVar;
        this.b = pVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [Hg.f<java.lang.Object>, af.e<? super We.s>] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Hg.InterfaceC0882e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC0883f<? super Object> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        a aVar;
        r rVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC1188e);
            }
        }
        Object obj = aVar.f3609a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.b;
        if (i11 == 0) {
            We.l.b(obj);
            k kVar = this.f3608a;
            r rVar2 = new r(this.b, interfaceC0883f);
            try {
                aVar.d = rVar2;
                aVar.b = 1;
                if (kVar.collect(rVar2, aVar) == enumC1371a) {
                    return enumC1371a;
                }
            } catch (Ig.a e) {
                e = e;
                rVar = rVar2;
                if (e.f3761a != rVar) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = aVar.d;
            try {
                We.l.b(obj);
            } catch (Ig.a e2) {
                e = e2;
                if (e.f3761a != rVar) {
                    throw e;
                }
            }
        }
        return We.s.f9920a;
    }
}
