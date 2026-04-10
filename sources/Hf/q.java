package Hf;

import java.lang.reflect.Method;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.j implements lf.l<Method, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f3558a = new q(1);

    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return kotlin.jvm.internal.D.f23411a.b(A.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final A invoke(Method method) {
        Method p02 = method;
        kotlin.jvm.internal.l.f(p02, "p0");
        return new A(p02);
    }
}
