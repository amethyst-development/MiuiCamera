package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements InterfaceC0882e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf.p f3591a;
    public final /* synthetic */ InterfaceC0882e b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {112, 116}, m = "collect")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f3592a;
        public int b;
        public k d;
        public InterfaceC0883f e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Ig.o f3594f;

        public a(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f3592a = obj;
            this.b |= Integer.MIN_VALUE;
            return k.this.collect(null, this);
        }
    }

    public k(lf.p pVar, InterfaceC0882e interfaceC0882e) {
        this.f3591a = pVar;
        this.b = interfaceC0882e;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [Hg.f<java.lang.Object>, af.e<? super We.s>] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Hg.InterfaceC0882e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC0883f<? super Object> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) throws Throwable {
        a aVar;
        Ig.o oVar;
        k kVar;
        InterfaceC0882e interfaceC0882e;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC1188e);
            }
        }
        Object obj = aVar.f3592a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.b;
        if (i11 == 0) {
            We.l.b(obj);
            Ig.o oVar2 = new Ig.o(interfaceC0883f, aVar.getContext());
            try {
                lf.p pVar = this.f3591a;
                aVar.d = this;
                aVar.e = interfaceC0883f;
                aVar.f3594f = oVar2;
                aVar.b = 1;
                if (pVar.mo1invoke(oVar2, aVar) == enumC1371a) {
                    return enumC1371a;
                }
                kVar = this;
                oVar = oVar2;
                oVar.releaseIntercepted();
                interfaceC0882e = kVar.b;
                aVar.d = null;
                aVar.e = null;
                aVar.f3594f = null;
                aVar.b = 2;
                if (interfaceC0882e.collect(interfaceC0883f, aVar) == enumC1371a) {
                }
            } catch (Throwable th2) {
                th = th2;
                oVar = oVar2;
                oVar.releaseIntercepted();
                throw th;
            }
        } else if (i11 == 1) {
            oVar = aVar.f3594f;
            interfaceC0883f = aVar.e;
            kVar = aVar.d;
            try {
                We.l.b(obj);
                oVar.releaseIntercepted();
                interfaceC0882e = kVar.b;
                aVar.d = null;
                aVar.e = null;
                aVar.f3594f = null;
                aVar.b = 2;
                if (interfaceC0882e.collect(interfaceC0883f, aVar) == enumC1371a) {
                    return enumC1371a;
                }
            } catch (Throwable th3) {
                th = th3;
                oVar.releaseIntercepted();
                throw th;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return We.s.f9920a;
    }
}
