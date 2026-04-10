package uf;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import sf.InterfaceC3331c;
import sf.InterfaceC3335g;
import sf.InterfaceC3336h;
import sf.InterfaceC3339k;
import vf.AbstractC3536f;
import vf.X;
import wf.f;

/* JADX INFO: renamed from: uf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3423a {
    public static final boolean a(InterfaceC3331c<?> interfaceC3331c) {
        f<?> fVarI;
        f<?> fVarK;
        if (interfaceC3331c instanceof InterfaceC3336h) {
            InterfaceC3339k interfaceC3339k = (InterfaceC3339k) interfaceC3331c;
            Field fieldA = C3424b.a(interfaceC3339k);
            if (!(fieldA != null ? fieldA.isAccessible() : true)) {
                return false;
            }
            Method methodB = C3424b.b(interfaceC3339k);
            if (!(methodB != null ? methodB.isAccessible() : true)) {
                return false;
            }
            Method methodC = C3424b.c(((InterfaceC3336h) interfaceC3331c).getSetter());
            if (!(methodC != null ? methodC.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC3331c instanceof InterfaceC3339k) {
            InterfaceC3339k interfaceC3339k2 = (InterfaceC3339k) interfaceC3331c;
            Field fieldA2 = C3424b.a(interfaceC3339k2);
            if (!(fieldA2 != null ? fieldA2.isAccessible() : true)) {
                return false;
            }
            Method methodB2 = C3424b.b(interfaceC3339k2);
            if (!(methodB2 != null ? methodB2.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC3331c instanceof InterfaceC3339k.b) {
            Field fieldA3 = C3424b.a(((InterfaceC3339k.b) interfaceC3331c).e());
            if (!(fieldA3 != null ? fieldA3.isAccessible() : true)) {
                return false;
            }
            Method methodC2 = C3424b.c((InterfaceC3335g) interfaceC3331c);
            if (!(methodC2 != null ? methodC2.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC3331c instanceof InterfaceC3336h.a) {
            Field fieldA4 = C3424b.a(((InterfaceC3336h.a) interfaceC3331c).e());
            if (!(fieldA4 != null ? fieldA4.isAccessible() : true)) {
                return false;
            }
            Method methodC3 = C3424b.c((InterfaceC3335g) interfaceC3331c);
            if (!(methodC3 != null ? methodC3.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(interfaceC3331c instanceof InterfaceC3335g)) {
                throw new UnsupportedOperationException("Unknown callable: " + interfaceC3331c + " (" + interfaceC3331c.getClass() + ')');
            }
            InterfaceC3335g interfaceC3335g = (InterfaceC3335g) interfaceC3331c;
            Method methodC4 = C3424b.c(interfaceC3335g);
            if (!(methodC4 != null ? methodC4.isAccessible() : true)) {
                return false;
            }
            AbstractC3536f abstractC3536fA = X.a(interfaceC3331c);
            Member memberA = (abstractC3536fA == null || (fVarK = abstractC3536fA.k()) == null) ? null : fVarK.a();
            AccessibleObject accessibleObject = memberA instanceof AccessibleObject ? (AccessibleObject) memberA : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            l.f(interfaceC3335g, "<this>");
            AbstractC3536f abstractC3536fA2 = X.a(interfaceC3335g);
            Member memberA2 = (abstractC3536fA2 == null || (fVarI = abstractC3536fA2.i()) == null) ? null : fVarI.a();
            Constructor constructor = memberA2 instanceof Constructor ? (Constructor) memberA2 : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }
}
