package wf;

import A.C0535a3;
import We.n;
import Xe.k;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kf.C2850a;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: wf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3603b implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f29926a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f29927c;
    public final n d;
    public final List e;

    public C3603b(Class cls, Map map, n nVar, n nVar2, List list) {
        this.f29926a = cls;
        this.b = map;
        this.f29927c = nVar;
        this.d = nVar2;
        this.e = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x016d  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zA;
        boolean z4;
        Class annotationClass = this.f29926a;
        l.f(annotationClass, "$annotationClass");
        Map map = this.b;
        n nVar = this.f29927c;
        n nVar2 = this.d;
        List methods = this.e;
        l.f(methods, "$methods");
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return annotationClass;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) nVar2.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) nVar.getValue();
            }
        }
        boolean z7 = false;
        if (!l.a(name, "equals") || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb2 = new StringBuilder("Method is not supported: ");
            sb2.append(method);
            sb2.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb2.append(k.T(objArr));
            sb2.append(')');
            throw new C2850a(sb2.toString());
        }
        Object objP = k.P(objArr);
        Annotation annotation = objP instanceof Annotation ? (Annotation) objP : null;
        if (l.a(annotation != null ? C0535a3.m(C0535a3.g(annotation)) : null, annotationClass)) {
            List<Method> list = methods;
            if ((list instanceof Collection) && list.isEmpty()) {
                z4 = true;
                if (z4) {
                }
            } else {
                for (Method method2 : list) {
                    Object obj2 = map.get(method2.getName());
                    Object objInvoke = method2.invoke(objP, null);
                    if (obj2 instanceof boolean[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zA = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zA = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zA = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zA = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zA = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zA = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zA = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zA = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        l.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zA = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zA = l.a(obj2, objInvoke);
                    }
                    if (!zA) {
                        z4 = false;
                        break;
                    }
                }
                z4 = true;
                if (z4) {
                    z7 = true;
                }
            }
        }
        return Boolean.valueOf(z7);
    }
}
