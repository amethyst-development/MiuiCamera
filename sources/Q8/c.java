package Q8;

import A.N;
import A.P;
import P8.B;
import P8.n;
import P8.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<Annotation> f8026a = Collections.emptySet();
    public static final Type[] b = new Type[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static final Class<?> f8027c;

    @Nullable
    public static final Class<? extends Annotation> d;
    public static final Map<Class<?>, Class<?>> e;

    public static final class a implements GenericArrayType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f8028a;

        public a(Type type) {
            this.f8028a = c.a(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && B.b(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f8028a;
        }

        public final int hashCode() {
            return this.f8028a.hashCode();
        }

        public final String toString() {
            return c.i(this.f8028a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    public static final class b implements ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Type f8029a;
        public final Type b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Type[] f8030c;

        public b(@Nullable Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class<?> enclosingClass = ((Class) type2).getEnclosingClass();
                if (type != null) {
                    if (enclosingClass == null || B.c(type) != enclosingClass) {
                        throw new IllegalArgumentException("unexpected owner type for " + type2 + ": " + type);
                    }
                } else if (enclosingClass != null) {
                    throw new IllegalArgumentException("unexpected owner type for " + type2 + ": null");
                }
            }
            this.f8029a = type == null ? null : c.a(type);
            this.b = c.a(type2);
            this.f8030c = (Type[]) typeArr.clone();
            int i10 = 0;
            while (true) {
                Type[] typeArr2 = this.f8030c;
                if (i10 >= typeArr2.length) {
                    return;
                }
                typeArr2[i10].getClass();
                c.b(this.f8030c[i10]);
                Type[] typeArr3 = this.f8030c;
                typeArr3[i10] = c.a(typeArr3[i10]);
                i10++;
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && B.b(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f8030c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public final Type getOwnerType() {
            return this.f8029a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.b;
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.f8030c) ^ this.b.hashCode();
            Set<Annotation> set = c.f8026a;
            Type type = this.f8029a;
            return (type != null ? type.hashCode() : 0) ^ iHashCode;
        }

        public final String toString() {
            Type[] typeArr = this.f8030c;
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(c.i(this.b));
            if (typeArr.length == 0) {
                return sb2.toString();
            }
            sb2.append("<");
            sb2.append(c.i(typeArr[0]));
            for (int i10 = 1; i10 < typeArr.length; i10++) {
                sb2.append(", ");
                sb2.append(c.i(typeArr[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Q8.c$c, reason: collision with other inner class name */
    public static final class C0091c implements WildcardType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f8031a;

        @Nullable
        public final Type b;

        public C0091c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                c.b(typeArr[0]);
                this.b = null;
                this.f8031a = c.a(typeArr[0]);
                return;
            }
            typeArr2[0].getClass();
            c.b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.b = c.a(typeArr2[0]);
            this.f8031a = Object.class;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && B.b(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.b;
            return type != null ? new Type[]{type} : c.b;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.f8031a};
        }

        public final int hashCode() {
            Type type = this.b;
            return (this.f8031a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
        }

        public final String toString() {
            Type type = this.b;
            if (type != null) {
                return "? super " + c.i(type);
            }
            Type type2 = this.f8031a;
            if (type2 == Object.class) {
                return "?";
            }
            return "? extends " + c.i(type2);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Class<? extends java.lang.annotation.Annotation> */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Class<? extends java.lang.annotation.Annotation> */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: java.lang.Class<? extends java.lang.annotation.Annotation> */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<? extends Annotation> cls;
        try {
            cls = Class.forName(getKotlinMetadataClassName());
        } catch (ClassNotFoundException unused) {
            cls = 0;
        }
        d = cls;
        f8027c = DefaultConstructorMarker.class;
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        linkedHashMap.put(Boolean.TYPE, Boolean.class);
        linkedHashMap.put(Byte.TYPE, Byte.class);
        linkedHashMap.put(Character.TYPE, Character.class);
        linkedHashMap.put(Double.TYPE, Double.class);
        linkedHashMap.put(Float.TYPE, Float.class);
        linkedHashMap.put(Integer.TYPE, Integer.class);
        linkedHashMap.put(Long.TYPE, Long.class);
        linkedHashMap.put(Short.TYPE, Short.class);
        linkedHashMap.put(Void.TYPE, Void.class);
        e = Collections.unmodifiableMap(linkedHashMap);
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            if (type instanceof b) {
                return type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return type instanceof a ? type : new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType) || (type instanceof C0091c)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new C0091c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException("Unexpected primitive " + type + ". Use the boxed type.");
        }
    }

    public static Type c(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return c(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return c(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static boolean d(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("android.") || name.startsWith("androidx.") || name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    public static n e(String str, String str2, q qVar) {
        String string;
        String path = qVar.getPath();
        if (str2.equals(str)) {
            string = N.g("Required value '", str, "' missing at ", path);
        } else {
            StringBuilder sbG = P.g("Required value '", str, "' (JSON name '", str2, "') missing at ");
            sbG.append(path);
            string = sbG.toString();
        }
        return new n(string);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:88:0x004c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:? */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type f(Type type, Class cls, Type type2, LinkedHashSet linkedHashSet) {
        while (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            if (linkedHashSet.contains(typeVariable)) {
                return type2;
            }
            linkedHashSet.add(typeVariable);
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls2 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls2 == null) {
                type2 = typeVariable;
            } else {
                Type typeC = c(type, cls, cls2);
                if (typeC instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls2.getTypeParameters();
                    for (int i10 = 0; i10 < typeParameters.length; i10++) {
                        if (typeVariable.equals(typeParameters[i10])) {
                            type2 = ((ParameterizedType) typeC).getActualTypeArguments()[i10];
                        }
                    }
                    throw new NoSuchElementException();
                }
            }
            if (type2 == typeVariable) {
                return type2;
            }
        }
        if (type2 instanceof Class) {
            Class cls3 = (Class) type2;
            if (cls3.isArray()) {
                Class<?> componentType = cls3.getComponentType();
                Type typeF = f(type, cls, componentType, linkedHashSet);
                return componentType == typeF ? cls3 : new a(typeF);
            }
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeF2 = f(type, cls, genericComponentType, linkedHashSet);
            return genericComponentType == typeF2 ? genericArrayType : new a(typeF2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeF3 = f(type, cls, ownerType, linkedHashSet);
            boolean z4 = typeF3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeF4 = f(type, cls, actualTypeArguments[i11], linkedHashSet);
                if (typeF4 != actualTypeArguments[i11]) {
                    if (!z4) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z4 = true;
                    }
                    actualTypeArguments[i11] = typeF4;
                }
            }
            return z4 ? new b(typeF3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z7 = type2 instanceof WildcardType;
        Type type3 = type2;
        if (z7) {
            WildcardType wildcardType = (WildcardType) type2;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeF5 = f(type, cls, lowerBounds[0], linkedHashSet);
                type3 = wildcardType;
                if (typeF5 != lowerBounds[0]) {
                    return new C0091c(new Type[]{Object.class}, typeF5 instanceof WildcardType ? ((WildcardType) typeF5).getLowerBounds() : new Type[]{typeF5});
                }
            } else {
                type3 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeF6 = f(type, cls, upperBounds[0], linkedHashSet);
                    type3 = wildcardType;
                    if (typeF6 != upperBounds[0]) {
                        return new C0091c(typeF6 instanceof WildcardType ? ((WildcardType) typeF6).getUpperBounds() : new Type[]{typeF6}, b);
                    }
                }
            }
        }
        return type3;
    }

    public static void g(InvocationTargetException invocationTargetException) {
        Throwable targetException = invocationTargetException.getTargetException();
        if (targetException instanceof RuntimeException) {
            throw ((RuntimeException) targetException);
        }
        if (!(targetException instanceof Error)) {
            throw new RuntimeException(targetException);
        }
        throw ((Error) targetException);
    }

    private static String getKotlinMetadataClassName() {
        return "kotlin.Metadata";
    }

    public static String h(Type type, Set<? extends Annotation> set) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(type);
        if (set.isEmpty()) {
            str = " (with no annotations)";
        } else {
            str = " annotated " + set;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static String i(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static n j(String str, String str2, q qVar) {
        String string;
        String path = qVar.getPath();
        if (str2.equals(str)) {
            string = N.g("Non-null value '", str, "' was null at ", path);
        } else {
            StringBuilder sbG = P.g("Non-null value '", str, "' (JSON name '", str2, "') was null at ");
            sbG.append(path);
            string = sbG.toString();
        }
        return new n(string);
    }
}
