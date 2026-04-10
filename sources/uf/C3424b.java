package uf;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import sf.InterfaceC3335g;
import sf.InterfaceC3339k;
import vf.AbstractC3516H;
import vf.AbstractC3536f;
import vf.X;
import wf.f;

/* JADX INFO: renamed from: uf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3424b {
    /* JADX WARN: Type inference failed for: r1v3, types: [We.f, java.lang.Object] */
    public static final Field a(InterfaceC3339k<?> interfaceC3339k) {
        l.f(interfaceC3339k, "<this>");
        AbstractC3516H<?> abstractC3516HC = X.c(interfaceC3339k);
        if (abstractC3516HC != null) {
            return (Field) abstractC3516HC.f29473j.getValue();
        }
        return null;
    }

    public static final Method b(InterfaceC3339k<?> interfaceC3339k) {
        l.f(interfaceC3339k, "<this>");
        return c(interfaceC3339k.getGetter());
    }

    public static final Method c(InterfaceC3335g<?> interfaceC3335g) {
        f<?> fVarI;
        l.f(interfaceC3335g, "<this>");
        AbstractC3536f abstractC3536fA = X.a(interfaceC3335g);
        Member memberA = (abstractC3536fA == null || (fVarI = abstractC3536fA.i()) == null) ? null : fVarI.a();
        if (memberA instanceof Method) {
            return (Method) memberA;
        }
        return null;
    }
}
