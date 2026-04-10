package Hf;

import Hf.C0870a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class D extends z implements Rf.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3531a;

    public D(Object recordComponent) {
        kotlin.jvm.internal.l.f(recordComponent, "recordComponent");
        this.f3531a = recordComponent;
    }

    @Override // Hf.z
    public final Member C() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f3531a;
        kotlin.jvm.internal.l.f(recordComponent, "recordComponent");
        C0870a.C0048a c0048a = C0870a.f3536a;
        Method method = null;
        if (c0048a == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                c0048a = new C0870a.C0048a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c0048a = new C0870a.C0048a(null, null);
            }
            C0870a.f3536a = c0048a;
        }
        Method method2 = c0048a.b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // Rf.v
    public final Rf.w getType() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f3531a;
        kotlin.jvm.internal.l.f(recordComponent, "recordComponent");
        C0870a.C0048a c0048a = C0870a.f3536a;
        Class cls = null;
        if (c0048a == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                c0048a = new C0870a.C0048a(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c0048a = new C0870a.C0048a(null, null);
            }
            C0870a.f3536a = c0048a;
        }
        Method method = c0048a.f3537a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, null);
            kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new t(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
