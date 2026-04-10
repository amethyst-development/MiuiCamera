package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: renamed from: Hg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0878a<T> implements InterfaceC0882e<T> {

    /* JADX INFO: renamed from: Hg.a$a, reason: collision with other inner class name */
    @InterfaceC1448e(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect")
    public static final class C0049a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ig.o f3573a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC0878a<T> f3574c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0049a(AbstractC0878a<T> abstractC0878a, InterfaceC1188e<? super C0049a> interfaceC1188e) {
            super(interfaceC1188e);
            this.f3574c = abstractC0878a;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.f3574c.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [cf.i, lf.p] */
    @Override // Hg.InterfaceC0882e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) throws Throwable {
        C0049a c0049a;
        Ig.o oVar;
        if (interfaceC1188e instanceof C0049a) {
            c0049a = (C0049a) interfaceC1188e;
            int i10 = c0049a.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0049a.d = i10 - Integer.MIN_VALUE;
            } else {
                c0049a = new C0049a(this, interfaceC1188e);
            }
        }
        Object obj = c0049a.b;
        Object obj2 = EnumC1371a.f11494a;
        int i11 = c0049a.d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = c0049a.f3573a;
            try {
                We.l.b(obj);
                oVar.releaseIntercepted();
                return We.s.f9920a;
            } catch (Throwable th2) {
                th = th2;
                oVar.releaseIntercepted();
                throw th;
            }
        }
        We.l.b(obj);
        Ig.o oVar2 = new Ig.o(interfaceC0883f, c0049a.getContext());
        try {
            c0049a.f3573a = oVar2;
            c0049a.d = 1;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            Object objMo1invoke = ((y) this).f3621a.mo1invoke(oVar2, c0049a);
            if (objMo1invoke != obj2) {
                objMo1invoke = We.s.f9920a;
            }
            if (objMo1invoke == obj2) {
                return obj2;
            }
            oVar = oVar2;
            oVar.releaseIntercepted();
            return We.s.f9920a;
        } catch (Throwable th4) {
            th = th4;
            oVar = oVar2;
            oVar.releaseIntercepted();
            throw th;
        }
    }
}
