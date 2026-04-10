package a7;

import A.C0542c0;
import A.X;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Serializable {
    public static final String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final J6.i[] f10739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f10740g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f10741a;
    public final J6.i[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f10742c;
    public final int d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f10743a;
        public final J6.i[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10744c;

        public a(Class<?> cls, J6.i[] iVarArr, int i10) {
            this.f10743a = cls;
            this.b = iVarArr;
            this.f10744c = i10;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10744c == aVar.f10744c && this.f10743a == aVar.f10743a) {
                J6.i[] iVarArr = this.b;
                int length = iVarArr.length;
                J6.i[] iVarArr2 = aVar.b;
                if (length == iVarArr2.length) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (!iVarArr[i10].equals(iVarArr2[i10])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f10744c;
        }

        public final String toString() {
            return this.f10743a.getName().concat("<>");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TypeVariable<?>[] f10745a = AbstractList.class.getTypeParameters();
        public static final TypeVariable<?>[] b = Collection.class.getTypeParameters();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TypeVariable<?>[] f10746c = Iterable.class.getTypeParameters();
        public static final TypeVariable<?>[] d = List.class.getTypeParameters();
        public static final TypeVariable<?>[] e = ArrayList.class.getTypeParameters();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final TypeVariable<?>[] f10747f = Map.class.getTypeParameters();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final TypeVariable<?>[] f10748g = HashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final TypeVariable<?>[] f10749h = LinkedHashMap.class.getTypeParameters();
    }

    static {
        String[] strArr = new String[0];
        e = strArr;
        J6.i[] iVarArr = new J6.i[0];
        f10739f = iVarArr;
        f10740g = new n(strArr, iVarArr, null);
    }

    public n(String[] strArr, J6.i[] iVarArr, String[] strArr2) {
        strArr = strArr == null ? e : strArr;
        this.f10741a = strArr;
        iVarArr = iVarArr == null ? f10739f : iVarArr;
        this.b = iVarArr;
        if (strArr.length != iVarArr.length) {
            StringBuilder sb2 = new StringBuilder("Mismatching names (");
            sb2.append(strArr.length);
            sb2.append("), types (");
            throw new IllegalArgumentException(C0542c0.k(sb2, ")", iVarArr.length));
        }
        int length = iVarArr.length;
        int i10 = 1;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.b[i11].b;
        }
        this.f10742c = strArr2;
        this.d = i10;
    }

    public static n a(J6.i iVar, Class cls) {
        TypeVariable<?>[] typeParameters;
        if (cls == Collection.class) {
            typeParameters = b.b;
        } else if (cls == List.class) {
            typeParameters = b.d;
        } else if (cls == ArrayList.class) {
            typeParameters = b.e;
        } else if (cls == AbstractList.class) {
            typeParameters = b.f10745a;
        } else if (cls == Iterable.class) {
            typeParameters = b.f10746c;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f10745a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 1) {
            return new n(new String[]{typeParameters[0].getName()}, new J6.i[]{iVar}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static n b(Class<?> cls, J6.i iVar, J6.i iVar2) {
        TypeVariable[] typeParameters;
        if (cls == Map.class) {
            typeParameters = b.f10747f;
        } else if (cls == HashMap.class) {
            typeParameters = b.f10748g;
        } else if (cls == LinkedHashMap.class) {
            typeParameters = b.f10749h;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f10745a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 2) {
            return new n(new String[]{typeParameters[0].getName(), typeParameters[1].getName()}, new J6.i[]{iVar, iVar2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    public static n c(Class<?> cls, J6.i[] iVarArr) {
        String[] strArr;
        if (iVarArr == null) {
            iVarArr = f10739f;
        } else {
            int length = iVarArr.length;
            if (length == 1) {
                return a(iVarArr[0], cls);
            }
            if (length == 2) {
                return b(cls, iVarArr[0], iVarArr[1]);
            }
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = e;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i10 = 0; i10 < length2; i10++) {
                strArr[i10] = typeParameters[i10].getName();
            }
        }
        if (strArr.length == iVarArr.length) {
            return new n(strArr, iVarArr, null);
        }
        StringBuilder sb2 = new StringBuilder("Cannot create TypeBindings for class ");
        X.m(cls, sb2, " with ");
        sb2.append(iVarArr.length);
        sb2.append(" type parameter");
        sb2.append(iVarArr.length == 1 ? "" : "s");
        sb2.append(": class expects ");
        sb2.append(strArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final J6.i d(int i10) {
        if (i10 < 0) {
            return null;
        }
        J6.i[] iVarArr = this.b;
        if (i10 >= iVarArr.length) {
            return null;
        }
        return iVarArr[i10];
    }

    public final List<J6.i> e() {
        J6.i[] iVarArr = this.b;
        return iVarArr.length == 0 ? Collections.emptyList() : Arrays.asList(iVarArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!b7.i.s(n.class, obj)) {
            return false;
        }
        J6.i[] iVarArr = this.b;
        int length = iVarArr.length;
        J6.i[] iVarArr2 = ((n) obj).b;
        if (length != iVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (!iVarArr2[i10].equals(iVarArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return this.b.length == 0;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        J6.i[] iVarArr = this.b;
        if (iVarArr.length == 0) {
            return "<>";
        }
        StringBuilder sb2 = new StringBuilder("<");
        int length = iVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            J6.i iVar = iVarArr[i10];
            StringBuilder sb3 = new StringBuilder(40);
            iVar.m(sb3);
            sb2.append(sb3.toString());
        }
        sb2.append('>');
        return sb2.toString();
    }
}
