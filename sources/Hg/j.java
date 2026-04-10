package Hg;

import Eg.E0;
import af.InterfaceC1188e;
import androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements InterfaceC0882e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreImpl$data$1$invokeSuspend$$inlined$map$1 f3588a;
    public final /* synthetic */ lf.q b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, 117, 124}, m = "collect")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f3589a;
        public int b;
        public Object d;
        public InterfaceC0883f e;

        public a(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f3589a = obj;
            this.b |= Integer.MIN_VALUE;
            return j.this.collect(null, this);
        }
    }

    public j(DataStoreImpl$data$1$invokeSuspend$$inlined$map$1 dataStoreImpl$data$1$invokeSuspend$$inlined$map$1, lf.q qVar) {
        this.f3588a = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1;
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
        Ig.o oVar;
        Ig.o oVar2;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC1188e);
            }
        }
        Object obj = aVar.f3589a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.b;
        try {
            try {
                if (i11 == 0) {
                    We.l.b(obj);
                    DataStoreImpl$data$1$invokeSuspend$$inlined$map$1 dataStoreImpl$data$1$invokeSuspend$$inlined$map$1 = this.f3588a;
                    aVar.d = this;
                    aVar.e = interfaceC0883f;
                    aVar.b = 1;
                    if (dataStoreImpl$data$1$invokeSuspend$$inlined$map$1.collect(interfaceC0883f, aVar) == enumC1371a) {
                        return enumC1371a;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            Throwable th2 = (Throwable) aVar.d;
                            We.l.b(obj);
                            throw th2;
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        oVar2 = (Ig.o) aVar.d;
                        try {
                            We.l.b(obj);
                            oVar2.releaseIntercepted();
                            return We.s.f9920a;
                        } catch (Throwable th3) {
                            th = th3;
                            oVar2.releaseIntercepted();
                            throw th;
                        }
                    }
                    interfaceC0883f = aVar.e;
                    this = (j) aVar.d;
                    We.l.b(obj);
                }
                lf.q qVar = this.b;
                aVar.d = oVar;
                aVar.e = null;
                aVar.b = 3;
                if (qVar.invoke(oVar, null, aVar) == enumC1371a) {
                    return enumC1371a;
                }
                oVar2 = oVar;
                oVar2.releaseIntercepted();
                return We.s.f9920a;
            } catch (Throwable th4) {
                th = th4;
                oVar2 = oVar;
                oVar2.releaseIntercepted();
                throw th;
            }
            oVar = new Ig.o(interfaceC0883f, aVar.getContext());
        } catch (Throwable th5) {
            j jVar = this;
            F f10 = new F(th5);
            lf.q qVar2 = jVar.b;
            aVar.d = th5;
            aVar.e = null;
            aVar.b = 2;
            if (E0.b(f10, qVar2, th5, aVar) == enumC1371a) {
                return enumC1371a;
            }
            throw th5;
        }
    }
}
