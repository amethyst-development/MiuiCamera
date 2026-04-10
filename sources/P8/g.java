package P8;

import A.N2;
import P8.l;
import P8.q;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends l<T> {
    public static final a d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<T> f7598a;
    public final b<?>[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q.a f7599c;

    public class a implements l.e {
        public static void b(Type type, Class cls) {
            Class<?> clsC = B.c(type);
            if (cls.isAssignableFrom(clsC)) {
                throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsC.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            }
        }

        @Override // P8.l.e
        @Nullable
        public final l<?> a(Type type, Set<? extends Annotation> set, y yVar) {
            f eVar;
            Class<Object> cls;
            Class<?> cls2;
            Type typeF = type;
            boolean z4 = true;
            Class<Object> cls3 = Object.class;
            LinkedHashSet linkedHashSet = null;
            if (!(typeF instanceof Class) && !(typeF instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsC = B.c(type);
            if (clsC.isInterface() || clsC.isEnum()) {
                return null;
            }
            if (!set.isEmpty()) {
                return null;
            }
            if (Q8.c.d(clsC)) {
                b(typeF, List.class);
                b(typeF, Set.class);
                b(typeF, Map.class);
                b(typeF, Collection.class);
                String str = "Platform " + clsC;
                if (typeF instanceof ParameterizedType) {
                    str = str + " in " + typeF;
                }
                throw new IllegalArgumentException(androidx.concurrent.futures.a.g(str, " requires explicit JsonAdapter to be registered"));
            }
            if (clsC.isAnonymousClass()) {
                throw new IllegalArgumentException("Cannot serialize anonymous class ".concat(clsC.getName()));
            }
            if (clsC.isLocalClass()) {
                throw new IllegalArgumentException("Cannot serialize local class ".concat(clsC.getName()));
            }
            if (clsC.getEnclosingClass() != null && !Modifier.isStatic(clsC.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize non-static nested class ".concat(clsC.getName()));
            }
            if (Modifier.isAbstract(clsC.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize abstract class ".concat(clsC.getName()));
            }
            Class<? extends Annotation> cls4 = Q8.c.d;
            if (cls4 != null && clsC.isAnnotationPresent(cls4)) {
                throw new IllegalArgumentException(N2.f(clsC, new StringBuilder("Cannot serialize Kotlin type "), ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact."));
            }
            try {
                try {
                    try {
                        try {
                            Constructor<?> declaredConstructor = clsC.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            eVar = new C1036b(declaredConstructor, clsC);
                        } catch (Exception unused) {
                            throw new IllegalArgumentException("cannot construct instances of ".concat(clsC.getName()));
                        }
                    } catch (NoSuchMethodException unused2) {
                        Class<?> cls5 = Class.forName("sun.misc.Unsafe");
                        Field declaredField = cls5.getDeclaredField("theUnsafe");
                        declaredField.setAccessible(true);
                        eVar = new c(cls5.getMethod("allocateInstance", Class.class), declaredField.get(null), clsC);
                    }
                } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, cls3)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    eVar = new d(declaredMethod2, clsC, iIntValue);
                } catch (IllegalAccessException unused4) {
                    throw new AssertionError();
                }
            } catch (IllegalAccessException unused5) {
                throw new AssertionError();
            } catch (NoSuchMethodException unused6) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                eVar = new e(declaredMethod3, clsC);
            } catch (InvocationTargetException e) {
                Q8.c.g(e);
                throw null;
            }
            TreeMap treeMap = new TreeMap();
            while (typeF != cls3) {
                Class<?> clsC2 = B.c(typeF);
                boolean zD = Q8.c.d(clsC2);
                Field[] declaredFields = clsC2.getDeclaredFields();
                int length = declaredFields.length;
                int i10 = 0;
                while (i10 < length) {
                    Field field = declaredFields[i10];
                    int modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers) || !(Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || !zD)) {
                        cls = cls3;
                        cls2 = clsC2;
                    } else {
                        k kVar = (k) field.getAnnotation(k.class);
                        if (kVar == null || !kVar.ignore()) {
                            Type typeF2 = Q8.c.f(typeF, clsC2, field.getGenericType(), new LinkedHashSet());
                            Annotation[] annotations = field.getAnnotations();
                            int length2 = annotations.length;
                            LinkedHashSet linkedHashSet2 = linkedHashSet;
                            int i11 = 0;
                            while (i11 < length2) {
                                Annotation annotation = annotations[i11];
                                Class<Object> cls6 = cls3;
                                Class<?> cls7 = clsC2;
                                if (annotation.annotationType().isAnnotationPresent(p.class)) {
                                    if (linkedHashSet2 == null) {
                                        linkedHashSet2 = new LinkedHashSet();
                                    }
                                    LinkedHashSet linkedHashSet3 = linkedHashSet2;
                                    linkedHashSet3.add(annotation);
                                    linkedHashSet2 = linkedHashSet3;
                                }
                                z4 = true;
                                i11++;
                                clsC2 = cls7;
                                cls3 = cls6;
                            }
                            cls = cls3;
                            cls2 = clsC2;
                            Set<Annotation> setUnmodifiableSet = linkedHashSet2 != null ? Collections.unmodifiableSet(linkedHashSet2) : Q8.c.f8026a;
                            String name = field.getName();
                            l<T> lVarB = yVar.b(typeF2, setUnmodifiableSet, name);
                            field.setAccessible(z4);
                            if (kVar != null) {
                                String strName = kVar.name();
                                if (!"\u0000".equals(strName)) {
                                    name = strName;
                                }
                            }
                            b bVar = (b) treeMap.put(name, new b(name, field, lVarB));
                            if (bVar != null) {
                                throw new IllegalArgumentException("Conflicting fields:\n    " + bVar.b + "\n    " + field);
                            }
                        } else {
                            cls = cls3;
                            cls2 = clsC2;
                            i10 += z4 ? 1 : 0;
                            clsC2 = cls2;
                            cls3 = cls;
                            linkedHashSet = null;
                        }
                    }
                    z4 = true;
                    i10 += z4 ? 1 : 0;
                    clsC2 = cls2;
                    cls3 = cls;
                    linkedHashSet = null;
                }
                Class<Object> cls8 = cls3;
                Class<?> clsC3 = B.c(typeF);
                typeF = Q8.c.f(typeF, clsC3, clsC3.getGenericSuperclass(), new LinkedHashSet());
                cls3 = cls8;
                linkedHashSet = null;
            }
            return new g(eVar, treeMap).nullSafe();
        }
    }

    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7600a;
        public final Field b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final l<T> f7601c;

        public b(String str, Field field, l<T> lVar) {
            this.f7600a = str;
            this.b = field;
            this.f7601c = lVar;
        }
    }

    public g(f fVar, TreeMap treeMap) {
        this.f7598a = fVar;
        this.b = (b[]) treeMap.values().toArray(new b[treeMap.size()]);
        this.f7599c = q.a.a((String[]) treeMap.keySet().toArray(new String[treeMap.size()]));
    }

    @Override // P8.l
    public final T fromJson(q qVar) throws IOException {
        try {
            T tA = this.f7598a.a();
            try {
                qVar.b();
                while (qVar.e()) {
                    int iQ = qVar.q(this.f7599c);
                    if (iQ == -1) {
                        qVar.s();
                        qVar.t();
                    } else {
                        b<?> bVar = this.b[iQ];
                        bVar.b.set(tA, bVar.f7601c.fromJson(qVar));
                    }
                }
                qVar.d();
                return tA;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            Q8.c.g(e2);
            throw null;
        }
    }

    @Override // P8.l
    public final void toJson(v vVar, T t10) throws IOException {
        try {
            vVar.b();
            for (b<?> bVar : this.b) {
                vVar.f(bVar.f7600a);
                bVar.f7601c.toJson(vVar, bVar.b.get(t10));
            }
            vVar.e();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        return "JsonAdapter(" + this.f7598a + ")";
    }
}
