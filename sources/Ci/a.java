package Ci;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.xmlbeans.XmlErrorCodes;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f1821a;
    public static final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f1822c;
    public static Method d;
    public static Method e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f1823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f1824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f1825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f1826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f1827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Method f1828k;

    static {
        HashMap map = new HashMap();
        map.put("byte", Byte.TYPE);
        map.put("short", Short.TYPE);
        map.put(XmlErrorCodes.INT, Integer.TYPE);
        map.put(XmlErrorCodes.LONG, Long.TYPE);
        map.put("char", Character.TYPE);
        map.put("boolean", Boolean.TYPE);
        map.put("float", Float.TYPE);
        map.put(XmlErrorCodes.DOUBLE, Double.TYPE);
        map.put("byte[]", byte[].class);
        map.put("short[]", short[].class);
        map.put("int[]", int[].class);
        map.put("long[]", long[].class);
        map.put("char[]", char[].class);
        map.put("boolean[]", boolean[].class);
        map.put("float[]", float[].class);
        map.put("double[]", double[].class);
        f1821a = new HashMap();
        b = new HashMap();
        f1822c = new HashMap();
        d = null;
        e = null;
        f1823f = null;
        f1824g = null;
        f1825h = null;
        f1826i = null;
        f1827j = null;
        f1828k = null;
    }

    public static <T> T a(Class<?> cls, Class<?>[] clsArr, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String str = cls.toString() + "/" + Arrays.toString(clsArr);
        HashMap map = f1822c;
        Constructor constructor = (Constructor) map.get(str);
        if (constructor == null) {
            if (f1825h == null) {
                f1825h = Class.class.getMethod("getDeclaredConstructor", Class[].class);
            }
            constructor = (Constructor) f1825h.invoke(cls, clsArr);
            g(constructor);
            map.put(str, constructor);
        }
        if (constructor == null) {
            return null;
        }
        if (f1826i == null) {
            f1826i = Constructor.class.getMethod("newInstance", Object[].class);
        }
        return (T) f1826i.invoke(constructor, objArr);
    }

    public static Field b(Class<?> cls, String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String str2 = cls.toString() + "/" + str;
        HashMap map = b;
        Field field = (Field) map.get(str2);
        if (field != null) {
            return field;
        }
        if (e == null) {
            e = Class.class.getMethod("getDeclaredField", String.class);
        }
        Field field2 = (Field) e.invoke(cls, str);
        g(field2);
        map.put(str2, field2);
        return field2;
    }

    public static Object c(Object obj, Class cls, String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Field fieldB = b(cls, str);
        if (fieldB == null) {
            return null;
        }
        if (f1828k == null) {
            f1828k = Field.class.getMethod("get", Object.class);
        }
        return f1828k.invoke(fieldB, obj);
    }

    public static Method d(Class<?> cls, String str, Class<?>... clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String str2 = cls.toString() + "/" + str + "/" + Arrays.toString(clsArr);
        HashMap map = f1821a;
        Method method = (Method) map.get(str2);
        if (method != null) {
            return method;
        }
        if (f1823f == null) {
            f1823f = Class.class.getMethod("getDeclaredMethod", String.class, Class[].class);
        }
        Method method2 = (Method) f1823f.invoke(cls, str, clsArr);
        g(method2);
        map.put(str2, method2);
        return method2;
    }

    public static void e(Class<?> cls, Object obj, String str, Class<?>[] clsArr, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method methodD = d(cls, str, clsArr);
        if (methodD != null) {
            Object[] objArr2 = {obj, objArr};
            if (d == null) {
                d = Method.class.getMethod("invoke", Object.class, Object[].class);
            }
            d.invoke(methodD, objArr2);
        }
    }

    public static <T> T f(Class<?> cls, Object obj, String str, Class<?>[] clsArr, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method methodD = d(cls, str, clsArr);
        if (methodD == null) {
            return null;
        }
        Object[] objArr2 = {obj, objArr};
        if (d == null) {
            d = Method.class.getMethod("invoke", Object.class, Object[].class);
        }
        return (T) d.invoke(methodD, objArr2);
    }

    public static void g(AccessibleObject accessibleObject) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (f1824g == null) {
            f1824g = AccessibleObject.class.getMethod("setAccessible", Boolean.TYPE);
        }
        f1824g.invoke(accessibleObject, Boolean.TRUE);
    }

    public static void h(Object obj, Class cls, String str, Object obj2) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Field fieldB = b(cls, str);
        if (fieldB != null) {
            if (f1827j == null) {
                f1827j = Field.class.getMethod("set", Object.class, Object.class);
            }
            f1827j.invoke(fieldB, obj, obj2);
        }
    }
}
