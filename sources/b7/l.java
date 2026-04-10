package b7;

import J6.AbstractC0891a;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<Enum<?>> f11441a;
    public final Enum<?>[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Enum<?>> f11442c;
    public final Enum<?> d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11443f;

    public l(Class<Enum<?>> cls, Enum<?>[] enumArr, HashMap<String, Enum<?>> map, Enum<?> r42, boolean z4, boolean z7) {
        this.f11441a = cls;
        this.b = enumArr;
        this.f11442c = map;
        this.d = r42;
        this.e = z4;
        this.f11443f = z7;
    }

    public static Enum<?>[] a(Class<?> cls) {
        Enum<?>[] enumArr = (Enum[]) cls.getEnumConstants();
        if (enumArr != null) {
            return enumArr;
        }
        throw new IllegalArgumentException("No enum constants for class ".concat(cls.getName()));
    }

    public static l c(J6.f fVar, Class<?> cls) {
        AbstractC0891a abstractC0891aD = fVar.d();
        boolean zK = fVar.k(J6.p.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Enum<?>[] enumArrA = a(cls);
        HashMap map = new HashMap();
        String[][] strArr = new String[enumArrA.length][];
        if (abstractC0891aD != null) {
            abstractC0891aD.k(cls, enumArrA, strArr);
        }
        int length = enumArrA.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Enum<?> r22 = enumArrA[length];
            map.put(r22.toString(), r22);
            String[] strArr2 = strArr[length];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!map.containsKey(str)) {
                        map.put(str, r22);
                    }
                }
            }
        }
        return new l(cls, enumArrA, map, abstractC0891aD != null ? abstractC0891aD.g(cls) : null, zK, false);
    }

    public final j b() {
        int i10;
        HashMap<String, Enum<?>> map = this.f11442c;
        if (map.isEmpty()) {
            return j.d;
        }
        int size = map.size();
        if (size <= 5) {
            i10 = 8;
        } else if (size <= 12) {
            i10 = 16;
        } else {
            int i11 = 32;
            while (i11 < size + (size >> 2)) {
                i11 += i11;
            }
            i10 = i11;
        }
        int i12 = i10 - 1;
        int i13 = (i10 >> 1) + i10;
        Object[] objArrCopyOf = new Object[i13 * 2];
        int i14 = 0;
        for (Map.Entry<String, Enum<?>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                int iHashCode = key.hashCode() & i12;
                int i15 = iHashCode + iHashCode;
                if (objArrCopyOf[i15] != null) {
                    i15 = ((iHashCode >> 1) + i10) << 1;
                    if (objArrCopyOf[i15] != null) {
                        i15 = (i13 << 1) + i14;
                        i14 += 2;
                        if (i15 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i15] = key;
                objArrCopyOf[i15 + 1] = entry.getValue();
            }
        }
        return new j(i12, i14, objArrCopyOf);
    }
}
