package N6;

import A.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: N6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0963c implements Iterable<M6.u>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5624a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5625c;
    public int d;
    public Object[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M6.u[] f5626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, List<J6.x>> f5627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, String> f5628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Locale f5629i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x006b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.HashMap] */
    public C0963c(boolean z4, Collection<M6.u> collection, Map<String, List<J6.x>> map, Locale locale) {
        ?? EmptyMap;
        this.f5624a = z4;
        this.f5626f = (M6.u[]) collection.toArray(new M6.u[collection.size()]);
        this.f5627g = map;
        this.f5629i = locale;
        if (map == null || map.isEmpty()) {
            EmptyMap = Collections.emptyMap();
        } else {
            EmptyMap = new HashMap();
            for (Map.Entry<String, List<J6.x>> entry : map.entrySet()) {
                String key = entry.getKey();
                key = z4 ? key.toLowerCase(locale) : key;
                Iterator<J6.x> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    String lowerCase = it.next().f4041a;
                    if (z4) {
                        lowerCase = lowerCase.toLowerCase(locale);
                    }
                    EmptyMap.put(lowerCase, key);
                }
            }
        }
        this.f5628h = EmptyMap;
        h(collection);
    }

    public final int b(M6.u uVar) {
        M6.u[] uVarArr = this.f5626f;
        int length = uVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (uVarArr[i10] == uVar) {
                return i10;
            }
        }
        throw new IllegalStateException(W.h(new StringBuilder("Illegal state: property '"), uVar.f5171c.f4041a, "' missing from _propsInOrder"));
    }

    public final M6.u c(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode() & this.b;
        int i10 = iHashCode << 1;
        Object obj = this.e[i10];
        if (str.equals(obj)) {
            return (M6.u) this.e[i10 + 1];
        }
        if (obj == null) {
            return null;
        }
        int i11 = this.b + 1;
        int i12 = ((iHashCode >> 1) + i11) << 1;
        Object obj2 = this.e[i12];
        if (str.equals(obj2)) {
            return (M6.u) this.e[i12 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i13 = (i11 + (i11 >> 1)) << 1;
        int i14 = this.d + i13;
        while (i13 < i14) {
            Object obj3 = this.e[i13];
            if (obj3 == str || str.equals(obj3)) {
                return (M6.u) this.e[i13 + 1];
            }
            i13 += 2;
        }
        return null;
    }

    public final void d() {
        int length = this.e.length;
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11 += 2) {
            M6.u uVar = (M6.u) this.e[i11];
            if (uVar != null) {
                uVar.e(i10);
                i10++;
            }
        }
    }

    public final M6.u f(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot pass null property name");
        }
        if (this.f5624a) {
            str = str.toLowerCase(this.f5629i);
        }
        int iHashCode = str.hashCode() & this.b;
        int i10 = iHashCode << 1;
        Object obj = this.e[i10];
        if (obj == str || str.equals(obj)) {
            return (M6.u) this.e[i10 + 1];
        }
        Map<String, String> map = this.f5628h;
        if (obj == null) {
            return c(map.get(str));
        }
        int i11 = this.b + 1;
        int i12 = ((iHashCode >> 1) + i11) << 1;
        Object obj2 = this.e[i12];
        if (str.equals(obj2)) {
            return (M6.u) this.e[i12 + 1];
        }
        if (obj2 != null) {
            int i13 = (i11 + (i11 >> 1)) << 1;
            int i14 = this.d + i13;
            while (i13 < i14) {
                Object obj3 = this.e[i13];
                if (obj3 == str || str.equals(obj3)) {
                    return (M6.u) this.e[i13 + 1];
                }
                i13 += 2;
            }
        }
        return c(map.get(str));
    }

    public final String g(M6.u uVar) {
        return this.f5624a ? uVar.f5171c.f4041a.toLowerCase(this.f5629i) : uVar.f5171c.f4041a;
    }

    public final void h(Collection<M6.u> collection) {
        int i10;
        int size = collection.size();
        this.f5625c = size;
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
        this.b = i10 - 1;
        int i12 = (i10 >> 1) + i10;
        Object[] objArrCopyOf = new Object[i12 * 2];
        int i13 = 0;
        for (M6.u uVar : collection) {
            if (uVar != null) {
                String strG = g(uVar);
                int iHashCode = strG.hashCode() & this.b;
                int i14 = iHashCode << 1;
                if (objArrCopyOf[i14] != null) {
                    i14 = ((iHashCode >> 1) + i10) << 1;
                    if (objArrCopyOf[i14] != null) {
                        i14 = (i12 << 1) + i13;
                        i13 += 2;
                        if (i14 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i14] = strG;
                objArrCopyOf[i14 + 1] = uVar;
            }
        }
        this.e = objArrCopyOf;
        this.d = i13;
    }

    public final void i(M6.u uVar) {
        ArrayList arrayList = new ArrayList(this.f5625c);
        String strG = g(uVar);
        int length = this.e.length;
        boolean zEquals = false;
        for (int i10 = 1; i10 < length; i10 += 2) {
            Object[] objArr = this.e;
            M6.u uVar2 = (M6.u) objArr[i10];
            if (uVar2 != null) {
                if (zEquals || !(zEquals = strG.equals(objArr[i10 - 1]))) {
                    arrayList.add(uVar2);
                } else {
                    this.f5626f[b(uVar2)] = null;
                }
            }
        }
        if (!zEquals) {
            throw new NoSuchElementException(W.h(new StringBuilder("No entry '"), uVar.f5171c.f4041a, "' found, can't remove"));
        }
        h(arrayList);
    }

    @Override // java.lang.Iterable
    public final Iterator<M6.u> iterator() {
        ArrayList arrayList = new ArrayList(this.f5625c);
        int length = this.e.length;
        for (int i10 = 1; i10 < length; i10 += 2) {
            M6.u uVar = (M6.u) this.e[i10];
            if (uVar != null) {
                arrayList.add(uVar);
            }
        }
        return arrayList.iterator();
    }

    public final C0963c j(u uVar) {
        String strG = g(uVar);
        int length = this.e.length;
        for (int i10 = 1; i10 < length; i10 += 2) {
            M6.u uVar2 = (M6.u) this.e[i10];
            if (uVar2 != null && uVar2.f5171c.f4041a.equals(strG)) {
                return new C0963c(this, uVar, i10, b(uVar2));
            }
        }
        return new C0963c(this, uVar, strG, strG.hashCode() & this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Properties=[");
        int i10 = 0;
        for (M6.u uVar : this) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(uVar.f5171c.f4041a);
            sb2.append('(');
            sb2.append(uVar.d);
            sb2.append(')');
            i10 = i11;
        }
        sb2.append(']');
        Map<String, List<J6.x>> map = this.f5627g;
        if (!map.isEmpty()) {
            sb2.append("(aliases: ");
            sb2.append(map);
            sb2.append(")");
        }
        return sb2.toString();
    }

    public C0963c(C0963c c0963c, u uVar, int i10, int i11) {
        this.f5624a = c0963c.f5624a;
        this.f5629i = c0963c.f5629i;
        this.b = c0963c.b;
        this.f5625c = c0963c.f5625c;
        this.d = c0963c.d;
        this.f5627g = c0963c.f5627g;
        this.f5628h = c0963c.f5628h;
        Object[] objArr = c0963c.e;
        this.e = Arrays.copyOf(objArr, objArr.length);
        M6.u[] uVarArr = c0963c.f5626f;
        M6.u[] uVarArr2 = (M6.u[]) Arrays.copyOf(uVarArr, uVarArr.length);
        this.f5626f = uVarArr2;
        this.e[i10] = uVar;
        uVarArr2[i11] = uVar;
    }

    public C0963c(C0963c c0963c, u uVar, String str, int i10) {
        this.f5624a = c0963c.f5624a;
        this.f5629i = c0963c.f5629i;
        this.b = c0963c.b;
        this.f5625c = c0963c.f5625c;
        this.d = c0963c.d;
        this.f5627g = c0963c.f5627g;
        this.f5628h = c0963c.f5628h;
        Object[] objArr = c0963c.e;
        this.e = Arrays.copyOf(objArr, objArr.length);
        M6.u[] uVarArr = c0963c.f5626f;
        int length = uVarArr.length;
        M6.u[] uVarArr2 = (M6.u[]) Arrays.copyOf(uVarArr, length + 1);
        this.f5626f = uVarArr2;
        uVarArr2[length] = uVar;
        int i11 = this.b + 1;
        int i12 = i10 << 1;
        Object[] objArr2 = this.e;
        if (objArr2[i12] != null) {
            i12 = ((i10 >> 1) + i11) << 1;
            if (objArr2[i12] != null) {
                int i13 = this.d;
                i12 = ((i11 + (i11 >> 1)) << 1) + i13;
                this.d = i13 + 2;
                if (i12 >= objArr2.length) {
                    this.e = Arrays.copyOf(objArr2, objArr2.length + 4);
                }
            }
        }
        Object[] objArr3 = this.e;
        objArr3[i12] = str;
        objArr3[i12 + 1] = uVar;
    }

    public C0963c(C0963c c0963c, boolean z4) {
        this.f5624a = z4;
        this.f5629i = c0963c.f5629i;
        this.f5627g = c0963c.f5627g;
        this.f5628h = c0963c.f5628h;
        M6.u[] uVarArr = c0963c.f5626f;
        M6.u[] uVarArr2 = (M6.u[]) Arrays.copyOf(uVarArr, uVarArr.length);
        this.f5626f = uVarArr2;
        h(Arrays.asList(uVarArr2));
    }
}
