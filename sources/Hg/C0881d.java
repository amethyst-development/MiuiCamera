package Hg;

import af.InterfaceC1188e;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: renamed from: Hg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0881d<T> implements InterfaceC0882e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1 f3577a;

    /* JADX INFO: renamed from: Hg.d$a */
    public static final class a<T> implements InterfaceC0883f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0881d<T> f3578a;
        public final /* synthetic */ kotlin.jvm.internal.C<Object> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0883f<T> f3579c;

        /* JADX INFO: renamed from: Hg.d$a$a, reason: collision with other inner class name */
        @InterfaceC1448e(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {73}, m = "emit")
        public static final class C0050a extends AbstractC1446c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f3580a;
            public final /* synthetic */ a<T> b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f3581c;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.d$a<? super T> */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0050a(a<? super T> aVar, InterfaceC1188e<? super C0050a> interfaceC1188e) {
                super(interfaceC1188e);
                this.b = aVar;
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                this.f3580a = obj;
                this.f3581c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: Hg.f<? super T> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C0881d<T> c0881d, kotlin.jvm.internal.C<Object> c6, InterfaceC0883f<? super T> interfaceC0883f) {
            this.f3578a = c0881d;
            this.b = c6;
            this.f3579c = interfaceC0883f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // Hg.InterfaceC0883f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
            C0050a c0050a;
            if (interfaceC1188e instanceof C0050a) {
                c0050a = (C0050a) interfaceC1188e;
                int i10 = c0050a.f3581c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0050a.f3581c = i10 - Integer.MIN_VALUE;
                } else {
                    c0050a = new C0050a(this, interfaceC1188e);
                }
            }
            Object obj = c0050a.f3580a;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i11 = c0050a.f3581c;
            if (i11 == 0) {
                We.l.b(obj);
                this.f3578a.getClass();
                kotlin.jvm.internal.C<Object> c6 = this.b;
                Object obj2 = c6.f23410a;
                if (obj2 != Ig.m.f3774a && kotlin.jvm.internal.l.a(obj2, t10)) {
                    return We.s.f9920a;
                }
                c6.f23410a = t10;
                c0050a.f3581c = 1;
                if (this.f3579c.emit(t10, c0050a) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return We.s.f9920a;
        }
    }

    public C0881d(FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1 foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1) {
        this.f3577a = foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1;
    }

    @Override // Hg.InterfaceC0882e
    public final Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        kotlin.jvm.internal.C c6 = new kotlin.jvm.internal.C();
        c6.f23410a = (T) Ig.m.f3774a;
        Object objCollect = collect(new a(this, c6, interfaceC0883f), interfaceC1188e);
        return objCollect == EnumC1371a.f11494a ? objCollect : We.s.f9920a;
    }
}
