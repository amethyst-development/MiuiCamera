package Hg;

import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: renamed from: Hg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0879b<T> extends C0880c<T> {
    public final AbstractC1452i e;

    /* JADX INFO: renamed from: Hg.b$a */
    @InterfaceC1448e(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Gg.v f3575a;
        public /* synthetic */ Object b;
        public int d;

        public a(AbstractC1446c abstractC1446c) {
            super(abstractC1446c);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0879b.this.b(null, this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.p<? super Gg.v<? super T>, ? super af.e<? super We.s>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0879b(lf.p<? super Gg.v<? super T>, ? super InterfaceC1188e<? super We.s>, ? extends Object> pVar, InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        super(pVar, interfaceC1191h, i10, aVar);
        this.e = (AbstractC1452i) pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Hg.C0880c, Ig.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Gg.v<? super T> vVar, InterfaceC1188e<? super We.s> interfaceC1188e) {
        a aVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC1446c) interfaceC1188e);
            }
        }
        Object obj = aVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.d;
        if (i11 == 0) {
            We.l.b(obj);
            aVar.f3575a = vVar;
            aVar.d = 1;
            if (super.b(vVar, aVar) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = aVar.f3575a;
            We.l.b(obj);
        }
        if (vVar.n()) {
            return We.s.f9920a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cf.i, lf.p] */
    @Override // Hg.C0880c, Ig.f
    public final Ig.f<T> c(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return new C0879b(this.e, interfaceC1191h, i10, aVar);
    }
}
