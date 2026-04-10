package Ye;

import Xe.AbstractC1123c;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.l;
import mf.InterfaceC2980a;
import mf.InterfaceC2983d;

/* JADX INFO: loaded from: classes6.dex */
public final class c<K, V> implements Map<K, V>, Serializable, InterfaceC2983d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f10311n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K[] f10312a;
    public V[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10313c;
    public int[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ye.e<K> f10318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ye.f<V> f10319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Ye.d<K, V> f10320l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10321m;

    public static final class a {
    }

    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC2980a {
        @Override // java.util.Iterator
        public final Object next() {
            c();
            int i10 = this.b;
            c<K, V> cVar = this.f10324a;
            if (i10 >= cVar.f10314f) {
                throw new NoSuchElementException();
            }
            this.b = i10 + 1;
            this.f10325c = i10;
            C0145c c0145c = new C0145c(cVar, i10);
            d();
            return c0145c;
        }
    }

    /* JADX INFO: renamed from: Ye.c$c, reason: collision with other inner class name */
    public static final class C0145c<K, V> implements Map.Entry<K, V>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f10322a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10323c;

        public C0145c(c<K, V> map, int i10) {
            l.f(map, "map");
            this.f10322a = map;
            this.b = i10;
            this.f10323c = map.f10316h;
        }

        public final void c() {
            if (this.f10322a.f10316h != this.f10323c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (l.a(entry.getKey(), getKey()) && l.a(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            c();
            return this.f10322a.f10312a[this.b];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            c();
            V[] vArr = this.f10322a.b;
            l.c(vArr);
            return vArr[this.b];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            c();
            c<K, V> cVar = this.f10322a;
            cVar.f();
            V[] vArr = cVar.b;
            if (vArr == null) {
                int length = cVar.f10312a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                cVar.b = vArr;
            }
            int i10 = this.b;
            V v10 = vArr[i10];
            vArr[i10] = v2;
            return v10;
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:K:INVOKE), 61, (wrap:V:INVOKE) */
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    public static class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f10324a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10325c;
        public int d;

        public d(c<K, V> map) {
            l.f(map, "map");
            this.f10324a = map;
            this.f10325c = -1;
            this.d = map.f10316h;
            d();
        }

        public final void c() {
            if (this.f10324a.f10316h != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        public final void d() {
            while (true) {
                int i10 = this.b;
                c<K, V> cVar = this.f10324a;
                if (i10 >= cVar.f10314f || cVar.f10313c[i10] >= 0) {
                    return;
                } else {
                    this.b = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.b < this.f10324a.f10314f;
        }

        public final void remove() {
            c();
            if (this.f10325c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            c<K, V> cVar = this.f10324a;
            cVar.f();
            cVar.o(this.f10325c);
            this.f10325c = -1;
            this.d = cVar.f10316h;
        }
    }

    public static final class e<K, V> extends d<K, V> implements Iterator<K>, InterfaceC2980a {
        @Override // java.util.Iterator
        public final K next() {
            c();
            int i10 = this.b;
            c<K, V> cVar = this.f10324a;
            if (i10 >= cVar.f10314f) {
                throw new NoSuchElementException();
            }
            this.b = i10 + 1;
            this.f10325c = i10;
            K k10 = cVar.f10312a[i10];
            d();
            return k10;
        }
    }

    public static final class f<K, V> extends d<K, V> implements Iterator<V>, InterfaceC2980a {
        @Override // java.util.Iterator
        public final V next() {
            c();
            int i10 = this.b;
            c<K, V> cVar = this.f10324a;
            if (i10 >= cVar.f10314f) {
                throw new NoSuchElementException();
            }
            this.b = i10 + 1;
            this.f10325c = i10;
            V[] vArr = cVar.b;
            l.c(vArr);
            V v2 = vArr[this.f10325c];
            d();
            return v2;
        }
    }

    static {
        c cVar = new c(0);
        cVar.f10321m = true;
        f10311n = cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this(8);
    }

    public final int c(K k10) {
        f();
        while (true) {
            int iM = m(k10);
            int i10 = this.e * 2;
            int length = this.d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.d;
                int i12 = iArr[iM];
                if (i12 <= 0) {
                    int i13 = this.f10314f;
                    K[] kArr = this.f10312a;
                    if (i13 < kArr.length) {
                        int i14 = i13 + 1;
                        this.f10314f = i14;
                        kArr[i13] = k10;
                        this.f10313c[i13] = iM;
                        iArr[iM] = i14;
                        this.f10317i++;
                        this.f10316h++;
                        if (i11 > this.e) {
                            this.e = i11;
                        }
                        return i13;
                    }
                    j(1);
                } else {
                    if (l.a(this.f10312a[i12 - 1], k10)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > i10) {
                        n(this.d.length * 2);
                        break;
                    }
                    iM = iM == 0 ? this.d.length - 1 : iM - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        f();
        int i10 = this.f10314f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f10313c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        Bg.l.t(0, this.f10314f, this.f10312a);
        V[] vArr = this.b;
        if (vArr != null) {
            Bg.l.t(0, this.f10314f, vArr);
        }
        this.f10317i = 0;
        this.f10314f = 0;
        this.f10316h++;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return k(obj) >= 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return l(obj) >= 0;
    }

    public final c d() {
        f();
        this.f10321m = true;
        if (this.f10317i > 0) {
            return this;
        }
        c cVar = f10311n;
        l.d(cVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return cVar;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Ye.d<K, V> dVar = this.f10320l;
        if (dVar != null) {
            return dVar;
        }
        Ye.d<K, V> dVar2 = new Ye.d<>(this);
        this.f10320l = dVar2;
        return dVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f10317i != map.size() || !h(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        if (this.f10321m) {
            throw new UnsupportedOperationException();
        }
    }

    public final void g(boolean z4) {
        int i10;
        V[] vArr = this.b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f10314f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f10313c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f10312a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z4) {
                    iArr[i12] = i13;
                    this.d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        Bg.l.t(i12, i10, this.f10312a);
        if (vArr != null) {
            Bg.l.t(i12, this.f10314f, vArr);
        }
        this.f10314f = i12;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V get(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return null;
        }
        V[] vArr = this.b;
        l.c(vArr);
        return vArr[iK];
    }

    public final boolean h(Collection<?> m4) {
        l.f(m4, "m");
        for (Object obj : m4) {
            if (obj != null) {
                try {
                    if (!i((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            int i11 = bVar.b;
            c<K, V> cVar = bVar.f10324a;
            if (i11 >= cVar.f10314f) {
                throw new NoSuchElementException();
            }
            bVar.b = i11 + 1;
            bVar.f10325c = i11;
            K k10 = cVar.f10312a[i11];
            int iHashCode = k10 != null ? k10.hashCode() : 0;
            V[] vArr = cVar.b;
            l.c(vArr);
            V v2 = vArr[bVar.f10325c];
            int iHashCode2 = v2 != null ? v2.hashCode() : 0;
            bVar.d();
            i10 += iHashCode ^ iHashCode2;
        }
        return i10;
    }

    public final boolean i(Map.Entry<? extends K, ? extends V> entry) {
        l.f(entry, "entry");
        int iK = k(entry.getKey());
        if (iK < 0) {
            return false;
        }
        V[] vArr = this.b;
        l.c(vArr);
        return l.a(vArr[iK], entry.getValue());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10317i == 0;
    }

    public final void j(int i10) {
        V[] vArr;
        K[] kArr = this.f10312a;
        int length = kArr.length;
        int i11 = this.f10314f;
        int i12 = length - i11;
        int i13 = i11 - this.f10317i;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4) {
            g(true);
            return;
        }
        int i14 = i11 + i10;
        if (i14 < 0) {
            throw new OutOfMemoryError();
        }
        if (i14 > kArr.length) {
            AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
            int length2 = kArr.length;
            aVar.getClass();
            int iD = AbstractC1123c.Companion.d(length2, i14);
            K[] kArr2 = this.f10312a;
            l.f(kArr2, "<this>");
            K[] kArr3 = (K[]) Arrays.copyOf(kArr2, iD);
            l.e(kArr3, "copyOf(...)");
            this.f10312a = kArr3;
            V[] vArr2 = this.b;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, iD);
                l.e(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.b = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.f10313c, iD);
            l.e(iArrCopyOf, "copyOf(...)");
            this.f10313c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((iD >= 1 ? iD : 1) * 3);
            if (iHighestOneBit > this.d.length) {
                n(iHighestOneBit);
            }
        }
    }

    public final int k(K k10) {
        int iM = m(k10);
        int i10 = this.e;
        while (true) {
            int i11 = this.d[iM];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (l.a(this.f10312a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iM = iM == 0 ? this.d.length - 1 : iM - 1;
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        Ye.e<K> eVar = this.f10318j;
        if (eVar != null) {
            return eVar;
        }
        Ye.e<K> eVar2 = new Ye.e<>(this);
        this.f10318j = eVar2;
        return eVar2;
    }

    public final int l(V v2) {
        int i10 = this.f10314f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f10313c[i10] >= 0) {
                V[] vArr = this.b;
                l.c(vArr);
                if (l.a(vArr[i10], v2)) {
                    return i10;
                }
            }
        }
    }

    public final int m(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * (-1640531527)) >>> this.f10315g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f10313c[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i10) {
        this.f10316h++;
        int i11 = 0;
        if (this.f10314f > this.f10317i) {
            g(false);
        }
        this.d = new int[i10];
        this.f10315g = Integer.numberOfLeadingZeros(i10) + 1;
        while (i11 < this.f10314f) {
            int i12 = i11 + 1;
            int iM = m(this.f10312a[i11]);
            int i13 = this.e;
            while (true) {
                int[] iArr = this.d;
                if (iArr[iM] == 0) {
                    break;
                }
                i13--;
                if (i13 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iM = iM == 0 ? iArr.length - 1 : iM - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[LOOP:0: B:9:0x0024->B:33:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(int i10) {
        K[] kArr = this.f10312a;
        l.f(kArr, "<this>");
        kArr[i10] = null;
        V[] vArr = this.b;
        if (vArr != null) {
            vArr[i10] = null;
        }
        int length = this.f10313c[i10];
        int i11 = this.e * 2;
        int length2 = this.d.length / 2;
        if (i11 > length2) {
            i11 = length2;
        }
        int i12 = i11;
        int i13 = 0;
        int i14 = length;
        while (true) {
            length = length == 0 ? this.d.length - 1 : length - 1;
            i13++;
            if (i13 > this.e) {
                this.d[i14] = 0;
                break;
            }
            int[] iArr = this.d;
            int i15 = iArr[length];
            if (i15 == 0) {
                iArr[i14] = 0;
                break;
            }
            if (i15 < 0) {
                iArr[i14] = -1;
            } else {
                int i16 = i15 - 1;
                int iM = m(this.f10312a[i16]) - length;
                int[] iArr2 = this.d;
                if ((iM & (iArr2.length - 1)) >= i13) {
                    iArr2[i14] = i15;
                    this.f10313c[i16] = i14;
                }
                i12--;
                if (i12 >= 0) {
                    this.d[i14] = -1;
                    break;
                }
            }
            i14 = length;
            i13 = 0;
            i12--;
            if (i12 >= 0) {
            }
        }
        this.f10313c[i10] = -1;
        this.f10317i--;
        this.f10316h++;
    }

    @Override // java.util.Map
    public final V put(K k10, V v2) {
        f();
        int iC = c(k10);
        V[] vArr = this.b;
        if (vArr == null) {
            int length = this.f10312a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            vArr = (V[]) new Object[length];
            this.b = vArr;
        }
        if (iC >= 0) {
            vArr[iC] = v2;
            return null;
        }
        int i10 = (-iC) - 1;
        V v10 = vArr[i10];
        vArr[i10] = v2;
        return v10;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        l.f(from, "from");
        f();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        j(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iC = c(entry.getKey());
            V[] vArr = this.b;
            if (vArr == null) {
                int length = this.f10312a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                this.b = vArr;
            }
            if (iC >= 0) {
                vArr[iC] = entry.getValue();
            } else {
                int i10 = (-iC) - 1;
                if (!l.a(entry.getValue(), vArr[i10])) {
                    vArr[i10] = entry.getValue();
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        f();
        int iK = k(obj);
        if (iK < 0) {
            return null;
        }
        V[] vArr = this.b;
        l.c(vArr);
        V v2 = vArr[iK];
        o(iK);
        return v2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10317i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f10317i * 3) + 2);
        sb2.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            int i11 = bVar.b;
            c<K, V> cVar = bVar.f10324a;
            if (i11 >= cVar.f10314f) {
                throw new NoSuchElementException();
            }
            bVar.b = i11 + 1;
            bVar.f10325c = i11;
            K k10 = cVar.f10312a[i11];
            if (k10 == cVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(k10);
            }
            sb2.append('=');
            V[] vArr = cVar.b;
            l.c(vArr);
            V v2 = vArr[bVar.f10325c];
            if (v2 == cVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(v2);
            }
            bVar.d();
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        l.e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        Ye.f<V> fVar = this.f10319k;
        if (fVar != null) {
            return fVar;
        }
        Ye.f<V> fVar2 = new Ye.f<>(this);
        this.f10319k = fVar2;
        return fVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public c(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i10];
        int[] iArr = new int[i10];
        int iHighestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f10312a = kArr;
        this.b = null;
        this.f10313c = iArr;
        this.d = new int[iHighestOneBit];
        this.e = 2;
        this.f10314f = 0;
        this.f10315g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
