package R6;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class z {
    public static ParameterizedType a(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return a(upperBounds[0]);
            }
        }
        return null;
    }

    public static TypeVariable<?> b(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return b(upperBounds[0]);
            }
        }
        return null;
    }

    public static boolean c(C1042d c1042d, J6.i iVar, Type type) {
        if (!iVar.C(c1042d.a(type).f3983a)) {
            return false;
        }
        ParameterizedType parameterizedTypeA = a(type);
        if (parameterizedTypeA == null) {
            return true;
        }
        if (!Objects.equals(iVar.f3983a, parameterizedTypeA.getRawType())) {
            return true;
        }
        Type[] actualTypeArguments = parameterizedTypeA.getActualTypeArguments();
        a7.n nVarJ = iVar.j();
        if (nVarJ.b.length != actualTypeArguments.length) {
            return false;
        }
        for (int i10 = 0; i10 < nVarJ.b.length; i10++) {
            if (!c(c1042d, nVarJ.d(i10), actualTypeArguments[i10])) {
                return false;
            }
        }
        return true;
    }
}
