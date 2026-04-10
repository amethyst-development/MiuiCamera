package Lf;

import Kf.B;
import Rf.InterfaceC1047a;
import Xe.G;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import com.xiaomi.onetrack.api.al;
import kotlin.jvm.internal.l;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1199f f4973a = C1199f.f(al.f19808o);
    public static final C1199f b = C1199f.f("allowedTargets");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1199f f4974c = C1199f.f("value");
    public static final Object d = G.L(new We.j(m.a.f30500t, B.f4391c), new We.j(m.a.f30503w, B.d), new We.j(m.a.f30504x, B.f4392f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    public static Mf.h a(C1196c kotlinName, Rf.d annotationOwner, Nf.g c6) {
        InterfaceC1047a interfaceC1047aA;
        l.f(kotlinName, "kotlinName");
        l.f(annotationOwner, "annotationOwner");
        l.f(c6, "c");
        if (kotlinName.equals(m.a.f30493m)) {
            C1196c DEPRECATED_ANNOTATION = B.e;
            l.e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC1047a interfaceC1047aA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (interfaceC1047aA2 != null) {
                return new f(interfaceC1047aA2, c6);
            }
        }
        C1196c c1196c = (C1196c) d.get(kotlinName);
        if (c1196c == null || (interfaceC1047aA = annotationOwner.a(c1196c)) == null) {
            return null;
        }
        return b(c6, interfaceC1047aA, false);
    }

    public static Mf.h b(Nf.g c6, InterfaceC1047a annotation, boolean z4) {
        l.f(annotation, "annotation");
        l.f(c6, "c");
        C1195b c1195bD = annotation.d();
        if (c1195bD.equals(C1195b.j(B.f4391c))) {
            return new j(annotation, c6);
        }
        if (c1195bD.equals(C1195b.j(B.d))) {
            return new i(annotation, c6);
        }
        if (c1195bD.equals(C1195b.j(B.f4392f))) {
            return new b(c6, annotation, m.a.f30504x);
        }
        if (c1195bD.equals(C1195b.j(B.e))) {
            return null;
        }
        return new Of.d(c6, annotation, z4);
    }
}
