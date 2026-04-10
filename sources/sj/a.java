package sj;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f28378a;

    static {
        HashMap map = new HashMap();
        f28378a = map;
        map.put(Void.class, Void.TYPE);
        map.put(Byte.class, Byte.TYPE);
        map.put(Short.class, Short.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Integer.class, Integer.TYPE);
        map.put(Long.class, Long.TYPE);
        map.put(Float.class, Float.TYPE);
        map.put(Double.class, Double.TYPE);
    }

    public static byte[] a(String str) {
        try {
            return str.getBytes("iso8859-1");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static Object b(Class cls, Object[] objArr) {
        try {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals("probe")) {
                    return method.invoke(null, objArr);
                }
            }
            throw new NoSuchMethodException(cls + ".probe");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T c(Class<T> cls, Object[] objArr) {
        try {
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i10 = 0; i10 < objArr.length; i10++) {
                Class<?> cls2 = objArr[i10].getClass();
                HashMap map = f28378a;
                if (map.containsKey(cls2)) {
                    clsArr[i10] = (Class) map.get(cls2);
                } else {
                    clsArr[i10] = cls2;
                }
            }
            return cls.getConstructor(clsArr).newInstance(objArr);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String d(byte[] bArr) {
        try {
            return new String(bArr, "iso8859-1");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
