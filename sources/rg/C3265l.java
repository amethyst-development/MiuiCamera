package rg;

import Cf.h;
import rg.Y;
import sf.InterfaceC3332d;
import sf.InterfaceC3339k;

/* JADX INFO: renamed from: rg.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3265l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f28021a;
    public static final xg.q b;

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        f28021a = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.c(C3265l.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};
        Y.a aVar = Y.b;
        InterfaceC3332d interfaceC3332dB = e.b(C3264k.class);
        aVar.getClass();
        b = new xg.q(interfaceC3332dB, aVar.b(interfaceC3332dB));
    }

    public static final Cf.h a(Y y10) {
        Cf.h hVar;
        kotlin.jvm.internal.l.f(y10, "<this>");
        C3264k c3264k = (C3264k) b.getValue(y10, f28021a[0]);
        return (c3264k == null || (hVar = c3264k.f28020a) == null) ? h.a.f1738a : hVar;
    }
}
