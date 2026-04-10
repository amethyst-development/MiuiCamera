package g9;

import A.X;
import fc.C2588a;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f22229a;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(Boolean.class);
        hashSet.add(Character.class);
        hashSet.add(Byte.class);
        hashSet.add(Short.class);
        hashSet.add(Integer.class);
        hashSet.add(Long.class);
        hashSet.add(Float.class);
        hashSet.add(Double.class);
        hashSet.add(Void.class);
        f22229a = hashSet;
    }

    public static void a(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            sb2.append("null");
            return;
        }
        if (obj instanceof J6.l) {
            sb2.append(obj);
            return;
        }
        String strG = androidx.concurrent.futures.a.g(str, "  ");
        Class<?> superclass = obj.getClass();
        if (superclass.isPrimitive() || f22229a.contains(superclass) || superclass.isEnum()) {
            sb2.append(obj);
            return;
        }
        if (superclass == String.class) {
            sb2.append("\"");
            sb2.append(obj);
            sb2.append("\"");
            return;
        }
        if (superclass.equals(C2588a.class)) {
            C2588a c2588a = (C2588a) obj;
            if (c2588a.b()) {
                a(sb2, -1, str, c2588a.a());
                return;
            } else {
                sb2.append(" // [Optional, Not Present] ");
                return;
            }
        }
        int i11 = 0;
        if (superclass.isArray()) {
            sb2.append("[");
            int length = Array.getLength(obj);
            while (i11 < length) {
                a(sb2, i11, strG, Array.get(obj, i11));
                i11++;
            }
            X.n(sb2, "\n", str, "]");
            return;
        }
        if (Map.class.isAssignableFrom(superclass)) {
            sb2.append("{");
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                sb2.append(strG);
                sb2.append(entry.getKey());
                sb2.append(": ");
                a(sb2, i11, strG, entry.getValue());
                i11++;
            }
            X.n(sb2, "\n", str, "}");
            return;
        }
        if (Collection.class.isAssignableFrom(superclass)) {
            sb2.append("[");
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                a(sb2, i11, strG, it.next());
                i11++;
            }
            X.n(sb2, "\n", str, "]");
            return;
        }
        if (i10 >= 0) {
            sb2.append("\n");
            sb2.append(str);
            sb2.append("{ // ");
            sb2.append(i10);
        }
        ArrayList<Field> arrayList = new ArrayList();
        while (superclass != null && !superclass.getName().startsWith("java")) {
            for (Field field : superclass.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            superclass = superclass.getSuperclass();
        }
        for (Field field2 : arrayList) {
            sb2.append("\n");
            field2.setAccessible(true);
            sb2.append(strG);
            sb2.append(field2.getName());
            sb2.append(": ");
            a(sb2, -1, strG, field2.get(obj));
            field2.setAccessible(false);
        }
        if (i10 >= 0) {
            X.n(sb2, "\n", str, "}");
        }
    }
}
