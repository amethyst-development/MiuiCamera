package sf;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: renamed from: sf.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3352x implements WildcardType, Type {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3352x f28353c = new C3352x(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f28354a;
    public final Type b;

    public C3352x(Type type, Type type2) {
        this.f28354a = type;
        this.b = type2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.b;
        if (type != null) {
            return "? super " + C3350v.a(type);
        }
        Type type2 = this.f28354a;
        if (type2 == null || kotlin.jvm.internal.l.a(type2, Object.class)) {
            return "?";
        }
        return "? extends " + C3350v.a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f28354a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getLowerBounds()) ^ Arrays.hashCode(getUpperBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
