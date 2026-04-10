package vj;

import Eg.X;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f29688a;
        public final /* synthetic */ Exception b;

        public a(b bVar, Exception exc) {
            this.f29688a = bVar;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ae.b.m(this.f29688a).resumeWith(We.l.a(this.b));
        }
    }

    @InterfaceC1448e(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    public static final class b extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f29689a;
        public int b;

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f29689a = obj;
            this.b |= Integer.MIN_VALUE;
            return l.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Exception exc, InterfaceC1188e<?> interfaceC1188e) {
        b bVar;
        if (interfaceC1188e instanceof b) {
            bVar = (b) interfaceC1188e;
            int i10 = bVar.b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.b = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC1188e);
            }
        }
        Object obj = bVar.f29689a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = bVar.b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
            return We.s.f9920a;
        }
        We.l.b(obj);
        bVar.b = 1;
        X.f2441a.dispatch(bVar.getContext(), new a(bVar, exc));
        return enumC1371a;
    }
}
