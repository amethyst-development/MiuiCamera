package sf;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: sf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3348t implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f28347a;
    public final Type b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type[] f28348c;

    /* JADX INFO: renamed from: sf.t$a */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.k implements lf.l<Type, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28349a = new a(1, C3350v.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final String invoke(Type type) {
            Type p02 = type;
            kotlin.jvm.internal.l.f(p02, "p0");
            return C3350v.a(p02);
        }
    }

    public C3348t(Class cls, Type type, ArrayList arrayList) {
        this.f28347a = cls;
        this.b = type;
        this.f28348c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (kotlin.jvm.internal.l.a(this.f28347a, parameterizedType.getRawType()) && kotlin.jvm.internal.l.a(this.b, parameterizedType.getOwnerType())) {
                if (Arrays.equals(this.f28348c, parameterizedType.getActualTypeArguments())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f28348c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f28347a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Class<?> cls = this.f28347a;
        Type type = this.b;
        if (type != null) {
            sb2.append(C3350v.a(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(C3350v.a(cls));
        }
        Type[] typeArr = this.f28348c;
        if (typeArr.length != 0) {
            Xe.k.L(typeArr, sb2, ", ", "<", ">", -1, "...", a.f28349a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f28347a.hashCode();
        Type type = this.b;
        return Arrays.hashCode(this.f28348c) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
