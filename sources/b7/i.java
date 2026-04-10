package b7;

import A.N2;
import A.P;
import A.W;
import A.X;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import z6.AbstractC3742c;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Annotation[] f11433a = new Annotation[0];
    public static final a[] b = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Iterator<?> f11434c = Collections.emptyIterator();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Constructor<?> f11435a;
        public transient Annotation[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient Annotation[][] f11436c;
        public int d = -1;

        public a(Constructor<?> constructor) {
            this.f11435a = constructor;
        }
    }

    public static class b {
        public static final b e = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f11437a;
        public final Field b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11438c;
        public final String d;

        public b() throws Exception {
            String string;
            Field fieldA;
            String string2;
            Field fieldA2 = null;
            try {
                fieldA = a(EnumSet.class, "elementType");
                string = null;
            } catch (Exception e2) {
                string = e2.toString();
                fieldA = null;
            }
            this.f11437a = fieldA;
            this.f11438c = string;
            try {
                string2 = null;
                fieldA2 = a(EnumMap.class, "keyType");
            } catch (Exception e4) {
                string2 = e4.toString();
            }
            this.b = fieldA2;
            this.d = string2;
        }

        public static Field a(Class cls, String str) throws Exception {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName()) && field.getType() == Class.class) {
                    field.setAccessible(true);
                    return field;
                }
            }
            throw new IllegalStateException(N2.h("No field named '", str, "' in class '", cls.getName(), "'"));
        }
    }

    public static Class<?> A(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    public static void B(J6.g gVar, IOException iOException) throws J6.k {
        if (iOException instanceof J6.k) {
            throw ((J6.k) iOException);
        }
        J6.k kVar = new J6.k(gVar == null ? null : gVar.f3951f, iOException.getMessage());
        kVar.initCause(iOException);
        throw kVar;
    }

    public static void C(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
    }

    public static void D(Throwable th2) throws IOException {
        if (th2 instanceof IOException) {
            throw ((IOException) th2);
        }
    }

    public static void E(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
    }

    public static void F(Object obj, Class cls, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(W.h(P.g("Sub-class ", obj.getClass().getName(), " (of class ", cls.getName(), ") must override method '"), str, "'"));
        }
    }

    public static Class<?> G(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException(N2.f(cls, new StringBuilder("Class "), " is not a primitive type"));
    }

    public static void a(Class cls, Class cls2, ArrayList arrayList) {
        if (cls == cls2 || cls == null || cls == Object.class || arrayList.contains(cls)) {
            return;
        }
        arrayList.add(cls);
        for (Class<?> cls3 : cls.getInterfaces()) {
            a(cls3, cls2, arrayList);
        }
        a(cls.getSuperclass(), cls2, arrayList);
    }

    public static void b(Class cls, Throwable th2) throws IllegalArgumentException {
        String name = cls.getName();
        String name2 = th2.getClass().getName();
        String message = th2.getMessage();
        StringBuilder sbG = P.g("Failed on call to `getDeclaredMethods()` on class `", name, "`, problem: (", name2, ") ");
        sbG.append(message);
        throw new IllegalArgumentException(sbG.toString(), th2);
    }

    public static String c(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('\'');
        sb2.append(str);
        sb2.append('\'');
        return sb2.toString();
    }

    public static String d(Class<?> cls) {
        if (cls.isAnnotation()) {
            return JamXmlElements.ANNOTATION;
        }
        if (cls.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.lang.reflect.Member */
    /* JADX WARN: Multi-variable type inference failed */
    public static void e(Member member, boolean z4) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z4 || u(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e.getMessage());
        } catch (RuntimeException e2) {
            if (!"InaccessibleObjectException".equals(e2.getClass().getSimpleName())) {
                throw e2;
            }
            String simpleName = member.getClass().getSimpleName();
            String name = member.getName();
            String strZ = z(member.getDeclaringClass());
            String name2 = e2.getClass().getName();
            String message = e2.getMessage();
            StringBuilder sbG = P.g("Failed to call `setAccess()` on ", simpleName, " '", name, "' (of class ");
            X.o(sbG, strZ, ") due to `", name2, "`, problem: ");
            sbG.append(message);
            throw new IllegalArgumentException(sbG.toString(), e2);
        }
    }

    public static String f(Object obj) {
        if (obj == null) {
            return "[null]";
        }
        return z(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    public static void g(AbstractC3745f abstractC3745f, Closeable closeable, Exception exc) throws IOException {
        if (abstractC3745f != null) {
            abstractC3745f.e(AbstractC3745f.a.AUTO_CLOSE_JSON_CONTENT);
            try {
                abstractC3745f.close();
            } catch (Exception e) {
                exc.addSuppressed(e);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e2) {
                exc.addSuppressed(e2);
            }
        }
        D(exc);
        E(exc);
        throw new RuntimeException(exc);
    }

    public static <T> T h(Class<T> cls, boolean z4) throws IllegalArgumentException {
        Constructor constructorK = k(cls, z4);
        if (constructorK == null) {
            throw new IllegalArgumentException(N2.f(cls, new StringBuilder("Class "), " has no default (no arg) constructor"));
        }
        try {
            return (T) constructorK.newInstance(null);
        } catch (Exception e) {
            String str = "Failed to instantiate class " + cls.getName() + ", problem: " + e.getMessage();
            Throwable thQ = q(e);
            E(thQ);
            C(thQ);
            throw new IllegalArgumentException(str, thQ);
        }
    }

    public static String i(Throwable th2) {
        return th2 instanceof AbstractC3742c ? ((AbstractC3742c) th2).b() : (!(th2 instanceof InvocationTargetException) || th2.getCause() == null) ? th2.getMessage() : th2.getCause().getMessage();
    }

    public static Annotation[] j(Class<?> cls) {
        return w(cls) ? f11433a : cls.getDeclaredAnnotations();
    }

    public static <T> Constructor<T> k(Class<T> cls, boolean z4) throws IllegalArgumentException {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (z4) {
                e(declaredConstructor, z4);
            } else if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e) {
            String str = "Failed to find default constructor of class " + cls.getName() + ", problem: " + e.getMessage();
            Throwable thQ = q(e);
            E(thQ);
            C(thQ);
            throw new IllegalArgumentException(str, thQ);
        }
    }

    public static ArrayList l(Class cls, Class cls2, boolean z4) {
        ArrayList arrayList = new ArrayList(8);
        if (cls != null && cls != cls2) {
            if (z4) {
                arrayList.add(cls);
            }
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls == cls2) {
                    break;
                }
                arrayList.add(cls);
            }
        }
        return arrayList;
    }

    public static String m(Object obj) {
        return z(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    public static Method[] n(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                throw null;
            }
            try {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } finally {
                }
            } catch (ClassNotFoundException e2) {
                e.addSuppressed(e2);
                throw null;
            }
        } finally {
        }
    }

    public static a[] o(Class<?> cls) {
        if (cls.isInterface() || w(cls)) {
            return b;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = new a(declaredConstructors[i10]);
        }
        return aVarArr;
    }

    public static Class<?> p(Class<?> cls) {
        if (Modifier.isStatic(cls.getModifiers())) {
            return null;
        }
        try {
            if (!((w(cls) || cls.getEnclosingMethod() == null) ? false : true) && !w(cls)) {
                return cls.getEnclosingClass();
            }
            return null;
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static Throwable q(Exception exc) {
        Throwable cause = exc;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }

    public static String r(J6.i iVar) {
        if (iVar == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(80);
        sb2.append('`');
        sb2.append(iVar.d());
        sb2.append('`');
        return sb2.toString();
    }

    public static boolean s(Class cls, Object obj) {
        return obj != null && obj.getClass() == cls;
    }

    public static boolean t(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == K6.j.class;
    }

    public static boolean u(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.");
    }

    public static boolean v(Object obj) {
        return obj == null || obj.getClass().getAnnotation(K6.a.class) != null;
    }

    public static boolean w(Class<?> cls) {
        return cls == Object.class || cls.isPrimitive();
    }

    public static boolean x(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        return superclass != null && "com.android.tools.r8.RecordTag".equals(superclass.getName());
    }

    public static String y(String str) {
        return str == null ? "[null]" : c(str);
    }

    public static String z(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i10 > 0) {
            StringBuilder sb2 = new StringBuilder(simpleName);
            do {
                sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                i10--;
            } while (i10 > 0);
            simpleName = sb2.toString();
        }
        if (simpleName == null) {
            return "[null]";
        }
        StringBuilder sb3 = new StringBuilder(simpleName.length() + 2);
        sb3.append('`');
        sb3.append(simpleName);
        sb3.append('`');
        return sb3.toString();
    }
}
