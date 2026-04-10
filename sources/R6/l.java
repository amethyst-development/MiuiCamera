package R6;

import J6.AbstractC0891a;
import R6.p;
import R6.t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends u {
    public final t.a d;
    public final boolean e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f8233a;
        public Method b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p f8234c;

        public a(F f10, Method method, p pVar) {
            this.f8233a = f10;
            this.b = method;
            this.f8234c = pVar;
        }
    }

    public l(AbstractC0891a abstractC0891a, t.a aVar, boolean z4) {
        super(abstractC0891a);
        this.d = abstractC0891a == null ? null : aVar;
        this.e = z4;
    }

    public static boolean g(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterCount() > 2) ? false : true;
    }

    public final void e(F f10, Class cls, LinkedHashMap linkedHashMap, Class cls2) {
        if (cls2 != null) {
            f(f10, cls, linkedHashMap, cls2);
        }
        if (cls == null) {
            return;
        }
        for (Method method : b7.i.n(cls)) {
            if (g(method)) {
                y yVar = new y(method);
                a aVar = (a) linkedHashMap.get(yVar);
                if (aVar == null) {
                    linkedHashMap.put(yVar, new a(f10, method, this.f8253a == null ? p.a.b : b(method.getDeclaredAnnotations())));
                } else {
                    if (this.e) {
                        aVar.f8234c = c(aVar.f8234c, method.getDeclaredAnnotations());
                    }
                    Method method2 = aVar.b;
                    if (method2 == null) {
                        aVar.b = method;
                    } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                        aVar.b = method;
                        aVar.f8233a = f10;
                    }
                }
            }
        }
    }

    public final void f(F f10, Class cls, LinkedHashMap linkedHashMap, Class cls2) {
        List listEmptyList;
        if (this.f8253a == null) {
            return;
        }
        Annotation[] annotationArr = b7.i.f11433a;
        if (cls2 == null || cls2 == cls || cls2 == Object.class) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(8);
            b7.i.a(cls2, cls, arrayList);
            listEmptyList = arrayList;
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (g(method)) {
                    y yVar = new y(method);
                    a aVar = (a) linkedHashMap.get(yVar);
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    if (aVar == null) {
                        linkedHashMap.put(yVar, new a(f10, null, b(declaredAnnotations)));
                    } else {
                        aVar.f8234c = c(aVar.f8234c, declaredAnnotations);
                    }
                }
            }
        }
    }
}
