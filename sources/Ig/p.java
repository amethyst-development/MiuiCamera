package Ig;

import Hg.InterfaceC0883f;
import af.InterfaceC1188e;
import kotlin.jvm.internal.H;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3777a;

    public /* synthetic */ class a extends kotlin.jvm.internal.k implements lf.q<InterfaceC0883f<? super Object>, Object, InterfaceC1188e<? super We.s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3778a = new a(3, InterfaceC0883f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // lf.q
        public final Object invoke(InterfaceC0883f<? super Object> interfaceC0883f, Object obj, InterfaceC1188e<? super We.s> interfaceC1188e) {
            return interfaceC0883f.emit(obj, interfaceC1188e);
        }
    }

    static {
        a aVar = a.f3778a;
        kotlin.jvm.internal.l.d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        H.d(3, aVar);
        f3777a = aVar;
    }
}
