package P8;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class w<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7646i = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w<K, V>.c f7650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w<K, V>.d f7651h;
    public int d = 0;
    public int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<? super K> f7647a = f7646i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f<K, V> f7648c = new f<>();
    public f<K, V>[] b = new f[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7649f = 12;

    public class a implements Comparator<Comparable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f7652a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7653c;
        public int d;

        public final void a(f<K, V> fVar) {
            fVar.f7659c = null;
            fVar.f7658a = null;
            fVar.b = null;
            fVar.f7663i = 1;
            int i10 = this.b;
            if (i10 > 0) {
                int i11 = this.d;
                if ((i11 & 1) == 0) {
                    this.d = i11 + 1;
                    this.b = i10 - 1;
                    this.f7653c++;
                }
            }
            fVar.f7658a = this.f7652a;
            this.f7652a = fVar;
            int i12 = this.d;
            int i13 = i12 + 1;
            this.d = i13;
            int i14 = this.b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.d = i12 + 2;
                this.b = i14 - 1;
                this.f7653c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.d & i16) != i16) {
                    return;
                }
                int i17 = this.f7653c;
                if (i17 == 0) {
                    f<K, V> fVar2 = this.f7652a;
                    f<K, V> fVar3 = fVar2.f7658a;
                    f<K, V> fVar4 = fVar3.f7658a;
                    fVar3.f7658a = fVar4.f7658a;
                    this.f7652a = fVar3;
                    fVar3.b = fVar4;
                    fVar3.f7659c = fVar2;
                    fVar3.f7663i = fVar2.f7663i + 1;
                    fVar4.f7658a = fVar3;
                    fVar2.f7658a = fVar3;
                } else if (i17 == 1) {
                    f<K, V> fVar5 = this.f7652a;
                    f<K, V> fVar6 = fVar5.f7658a;
                    this.f7652a = fVar6;
                    fVar6.f7659c = fVar5;
                    fVar6.f7663i = fVar5.f7663i + 1;
                    fVar5.f7658a = fVar6;
                    this.f7653c = 0;
                } else if (i17 == 2) {
                    this.f7653c = 0;
                }
                i15 *= 2;
            }
        }
    }

    public final class c extends AbstractSet<Map.Entry<K, V>> {

        public class a extends w<K, V>.e<Map.Entry<K, V>> {
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            w.this.clear();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P8.w */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            f fVarA;
            V v2;
            Object value;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            w wVar = w.this;
            wVar.getClass();
            Object key = entry.getKey();
            f fVar = null;
            if (key != null) {
                try {
                    fVarA = wVar.a(key, false);
                } catch (ClassCastException unused) {
                    fVarA = null;
                }
            } else {
                fVarA = null;
            }
            if (fVarA != null && ((v2 = fVarA.f7662h) == (value = entry.getValue()) || (v2 != null && v2.equals(value)))) {
                fVar = fVarA;
            }
            return fVar != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: P8.w */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            f fVarA;
            V v2;
            Object value;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            w wVar = w.this;
            wVar.getClass();
            Object key = entry.getKey();
            f fVar = null;
            if (key != null) {
                try {
                    fVarA = wVar.a(key, false);
                } catch (ClassCastException unused) {
                    fVarA = null;
                }
            } else {
                fVarA = null;
            }
            if (fVarA != null && ((v2 = fVarA.f7662h) == (value = entry.getValue()) || (v2 != null && v2.equals(value)))) {
                fVar = fVarA;
            }
            if (fVar == null) {
                return false;
            }
            wVar.d(fVar, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return w.this.d;
        }
    }

    public final class d extends AbstractSet<K> {

        public class a extends w<K, V>.e<K> {
            @Override // P8.w.e, java.util.Iterator
            public final K next() {
                return a().f7660f;
            }
        }

        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            w.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return w.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            w wVar = w.this;
            wVar.getClass();
            f<K, V> fVarA = null;
            if (obj != null) {
                try {
                    fVarA = wVar.a(obj, false);
                } catch (ClassCastException unused) {
                }
            }
            if (fVarA != null) {
                wVar.d(fVarA, true);
            }
            return fVarA != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return w.this.d;
        }
    }

    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f7656a;
        public f<K, V> b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7657c;

        public e() {
            this.f7656a = w.this.f7648c.d;
            this.f7657c = w.this.e;
        }

        public final f<K, V> a() {
            f<K, V> fVar = this.f7656a;
            w wVar = w.this;
            if (fVar == wVar.f7648c) {
                throw new NoSuchElementException();
            }
            if (wVar.e != this.f7657c) {
                throw new ConcurrentModificationException();
            }
            this.f7656a = fVar.d;
            this.b = fVar;
            return fVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f7656a != w.this.f7648c;
        }

        @Override // java.util.Iterator
        public Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public final void remove() {
            f<K, V> fVar = this.b;
            if (fVar == null) {
                throw new IllegalStateException();
            }
            w wVar = w.this;
            wVar.d(fVar, true);
            this.b = null;
            this.f7657c = wVar.e;
        }
    }

    public final f<K, V> a(K k10, boolean z4) {
        f<K, V> fVar;
        int i10;
        f<K, V> fVar2;
        f<K, V> fVar3;
        f<K, V> fVar4;
        f<K, V> fVar5;
        f<K, V> fVar6;
        f<K, V> fVar7;
        f<K, V>[] fVarArr = this.b;
        int iHashCode = k10.hashCode();
        int i11 = iHashCode ^ ((iHashCode >>> 20) ^ (iHashCode >>> 12));
        int i12 = ((i11 >>> 7) ^ i11) ^ (i11 >>> 4);
        int length = i12 & (fVarArr.length - 1);
        f<K, V> fVar8 = fVarArr[length];
        a aVar = f7646i;
        f<K, V> fVar9 = null;
        Comparator<? super K> comparator = this.f7647a;
        if (fVar8 != null) {
            Comparable comparable = comparator == aVar ? (Comparable) k10 : null;
            while (true) {
                K k11 = fVar8.f7660f;
                int iCompareTo = comparable != null ? comparable.compareTo(k11) : comparator.compare(k10, k11);
                if (iCompareTo == 0) {
                    return fVar8;
                }
                f<K, V> fVar10 = iCompareTo < 0 ? fVar8.b : fVar8.f7659c;
                if (fVar10 == null) {
                    i10 = iCompareTo;
                    fVar = fVar8;
                    break;
                }
                fVar8 = fVar10;
            }
        } else {
            fVar = fVar8;
            i10 = 0;
        }
        if (!z4) {
            return null;
        }
        f<K, V> fVar11 = this.f7648c;
        if (fVar != null) {
            f<K, V> fVar12 = new f<>(fVar, k10, i12, fVar11, fVar11.e);
            if (i10 < 0) {
                fVar.b = fVar12;
            } else {
                fVar.f7659c = fVar12;
            }
            c(fVar, true);
            fVar2 = fVar12;
        } else {
            if (comparator == aVar && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName().concat(" is not Comparable"));
            }
            fVar2 = new f<>(fVar, k10, i12, fVar11, fVar11.e);
            fVarArr[length] = fVar2;
        }
        int i13 = this.d;
        this.d = i13 + 1;
        if (i13 > this.f7649f) {
            f<K, V>[] fVarArr2 = this.b;
            int length2 = fVarArr2.length;
            int i14 = length2 * 2;
            f<K, V>[] fVarArr3 = new f[i14];
            b bVar = new b();
            b bVar2 = new b();
            int i15 = 0;
            while (i15 < length2) {
                f<K, V> fVar13 = fVarArr2[i15];
                if (fVar13 == null) {
                    fVar4 = fVar9;
                } else {
                    f<K, V> fVar14 = fVar9;
                    for (f<K, V> fVar15 = fVar13; fVar15 != null; fVar15 = fVar15.b) {
                        fVar15.f7658a = fVar14;
                        fVar14 = fVar15;
                    }
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (fVar14 != null) {
                            f<K, V> fVar16 = fVar14.f7658a;
                            fVar14.f7658a = fVar9;
                            f<K, V> fVar17 = fVar14.f7659c;
                            while (true) {
                                f<K, V> fVar18 = fVar16;
                                fVar16 = fVar17;
                                fVar3 = fVar18;
                                if (fVar16 == null) {
                                    break;
                                }
                                fVar16.f7658a = fVar3;
                                fVar17 = fVar16.b;
                            }
                        } else {
                            f<K, V> fVar19 = fVar14;
                            fVar14 = fVar9;
                            fVar3 = fVar19;
                        }
                        if (fVar14 == null) {
                            break;
                        }
                        if ((fVar14.f7661g & length2) == 0) {
                            i16++;
                        } else {
                            i17++;
                        }
                        fVar14 = fVar3;
                        fVar9 = null;
                    }
                    bVar.b = ((Integer.highestOneBit(i16) * 2) - 1) - i16;
                    bVar.d = 0;
                    bVar.f7653c = 0;
                    fVar4 = null;
                    bVar.f7652a = null;
                    bVar2.b = ((Integer.highestOneBit(i17) * 2) - 1) - i17;
                    bVar2.d = 0;
                    bVar2.f7653c = 0;
                    bVar2.f7652a = null;
                    f<K, V> fVar20 = null;
                    while (fVar13 != null) {
                        fVar13.f7658a = fVar20;
                        fVar20 = fVar13;
                        fVar13 = fVar13.b;
                    }
                    while (true) {
                        if (fVar20 != null) {
                            f<K, V> fVar21 = fVar20.f7658a;
                            fVar20.f7658a = null;
                            f<K, V> fVar22 = fVar20.f7659c;
                            while (true) {
                                f<K, V> fVar23 = fVar22;
                                fVar5 = fVar21;
                                fVar21 = fVar23;
                                if (fVar21 == null) {
                                    break;
                                }
                                fVar21.f7658a = fVar5;
                                fVar22 = fVar21.b;
                            }
                        } else {
                            fVar5 = fVar20;
                            fVar20 = null;
                        }
                        if (fVar20 == null) {
                            break;
                        }
                        if ((fVar20.f7661g & length2) == 0) {
                            bVar.a(fVar20);
                        } else {
                            bVar2.a(fVar20);
                        }
                        fVar20 = fVar5;
                    }
                    if (i16 > 0) {
                        fVar6 = bVar.f7652a;
                        if (fVar6.f7658a != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        fVar6 = null;
                    }
                    fVarArr3[i15] = fVar6;
                    int i18 = i15 + length2;
                    if (i17 > 0) {
                        fVar7 = bVar2.f7652a;
                        if (fVar7.f7658a != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        fVar7 = null;
                    }
                    fVarArr3[i18] = fVar7;
                }
                i15++;
                fVar9 = fVar4;
            }
            this.b = fVarArr3;
            this.f7649f = (i14 / 4) + (i14 / 2);
        }
        this.e++;
        return fVar2;
    }

    public final void c(f<K, V> fVar, boolean z4) {
        while (fVar != null) {
            f<K, V> fVar2 = fVar.b;
            f<K, V> fVar3 = fVar.f7659c;
            int i10 = fVar2 != null ? fVar2.f7663i : 0;
            int i11 = fVar3 != null ? fVar3.f7663i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                f<K, V> fVar4 = fVar3.b;
                f<K, V> fVar5 = fVar3.f7659c;
                int i13 = (fVar4 != null ? fVar4.f7663i : 0) - (fVar5 != null ? fVar5.f7663i : 0);
                if (i13 != -1 && (i13 != 0 || z4)) {
                    g(fVar3);
                }
                f(fVar);
                if (z4) {
                    return;
                }
            } else if (i12 == 2) {
                f<K, V> fVar6 = fVar2.b;
                f<K, V> fVar7 = fVar2.f7659c;
                int i14 = (fVar6 != null ? fVar6.f7663i : 0) - (fVar7 != null ? fVar7.f7663i : 0);
                if (i14 != 1 && (i14 != 0 || z4)) {
                    f(fVar2);
                }
                g(fVar);
                if (z4) {
                    return;
                }
            } else if (i12 == 0) {
                fVar.f7663i = i10 + 1;
                if (z4) {
                    return;
                }
            } else {
                fVar.f7663i = Math.max(i10, i11) + 1;
                if (!z4) {
                    return;
                }
            }
            fVar = fVar.f7658a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.b, (Object) null);
        this.d = 0;
        this.e++;
        f<K, V> fVar = this.f7648c;
        f<K, V> fVar2 = fVar.d;
        while (fVar2 != fVar) {
            f<K, V> fVar3 = fVar2.d;
            fVar2.e = null;
            fVar2.d = null;
            fVar2 = fVar3;
        }
        fVar.e = fVar;
        fVar.d = fVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        f<K, V> fVarA = null;
        if (obj != 0) {
            try {
                fVarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return fVarA != null;
    }

    public final void d(f<K, V> fVar, boolean z4) {
        f<K, V> fVar2;
        f<K, V> fVar3;
        int i10;
        if (z4) {
            f<K, V> fVar4 = fVar.e;
            fVar4.d = fVar.d;
            fVar.d.e = fVar4;
            fVar.e = null;
            fVar.d = null;
        }
        f<K, V> fVar5 = fVar.b;
        f<K, V> fVar6 = fVar.f7659c;
        f<K, V> fVar7 = fVar.f7658a;
        int i11 = 0;
        if (fVar5 == null || fVar6 == null) {
            if (fVar5 != null) {
                e(fVar, fVar5);
                fVar.b = null;
            } else if (fVar6 != null) {
                e(fVar, fVar6);
                fVar.f7659c = null;
            } else {
                e(fVar, null);
            }
            c(fVar7, false);
            this.d--;
            this.e++;
            return;
        }
        if (fVar5.f7663i > fVar6.f7663i) {
            f<K, V> fVar8 = fVar5.f7659c;
            while (true) {
                f<K, V> fVar9 = fVar8;
                fVar3 = fVar5;
                fVar5 = fVar9;
                if (fVar5 == null) {
                    break;
                } else {
                    fVar8 = fVar5.f7659c;
                }
            }
        } else {
            f<K, V> fVar10 = fVar6.b;
            while (true) {
                fVar2 = fVar6;
                fVar6 = fVar10;
                if (fVar6 == null) {
                    break;
                } else {
                    fVar10 = fVar6.b;
                }
            }
            fVar3 = fVar2;
        }
        d(fVar3, false);
        f<K, V> fVar11 = fVar.b;
        if (fVar11 != null) {
            i10 = fVar11.f7663i;
            fVar3.b = fVar11;
            fVar11.f7658a = fVar3;
            fVar.b = null;
        } else {
            i10 = 0;
        }
        f<K, V> fVar12 = fVar.f7659c;
        if (fVar12 != null) {
            i11 = fVar12.f7663i;
            fVar3.f7659c = fVar12;
            fVar12.f7658a = fVar3;
            fVar.f7659c = null;
        }
        fVar3.f7663i = Math.max(i10, i11) + 1;
        e(fVar, fVar3);
    }

    public final void e(f<K, V> fVar, f<K, V> fVar2) {
        f<K, V> fVar3 = fVar.f7658a;
        fVar.f7658a = null;
        if (fVar2 != null) {
            fVar2.f7658a = fVar3;
        }
        if (fVar3 == null) {
            this.b[fVar.f7661g & (r2.length - 1)] = fVar2;
        } else if (fVar3.b == fVar) {
            fVar3.b = fVar2;
        } else {
            fVar3.f7659c = fVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        w<K, V>.c cVar = this.f7650g;
        if (cVar != null) {
            return cVar;
        }
        w<K, V>.c cVar2 = new c();
        this.f7650g = cVar2;
        return cVar2;
    }

    public final void f(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.b;
        f<K, V> fVar3 = fVar.f7659c;
        f<K, V> fVar4 = fVar3.b;
        f<K, V> fVar5 = fVar3.f7659c;
        fVar.f7659c = fVar4;
        if (fVar4 != null) {
            fVar4.f7658a = fVar;
        }
        e(fVar, fVar3);
        fVar3.b = fVar;
        fVar.f7658a = fVar3;
        int iMax = Math.max(fVar2 != null ? fVar2.f7663i : 0, fVar4 != null ? fVar4.f7663i : 0) + 1;
        fVar.f7663i = iMax;
        fVar3.f7663i = Math.max(iMax, fVar5 != null ? fVar5.f7663i : 0) + 1;
    }

    public final void g(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.b;
        f<K, V> fVar3 = fVar.f7659c;
        f<K, V> fVar4 = fVar2.b;
        f<K, V> fVar5 = fVar2.f7659c;
        fVar.b = fVar5;
        if (fVar5 != null) {
            fVar5.f7658a = fVar;
        }
        e(fVar, fVar2);
        fVar2.f7659c = fVar;
        fVar.f7658a = fVar2;
        int iMax = Math.max(fVar3 != null ? fVar3.f7663i : 0, fVar5 != null ? fVar5.f7663i : 0) + 1;
        fVar.f7663i = iMax;
        fVar2.f7663i = Math.max(iMax, fVar4 != null ? fVar4.f7663i : 0) + 1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        f<K, V> fVarA;
        if (obj != 0) {
            try {
                fVarA = a(obj, false);
            } catch (ClassCastException unused) {
                fVarA = null;
            }
        } else {
            fVarA = null;
        }
        if (fVarA != null) {
            return fVarA.f7662h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        w<K, V>.d dVar = this.f7651h;
        if (dVar != null) {
            return dVar;
        }
        w<K, V>.d dVar2 = new d();
        this.f7651h = dVar2;
        return dVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v2) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        f<K, V> fVarA = a(k10, true);
        V v10 = fVarA.f7662h;
        fVarA.f7662h = v2;
        return v10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        f<K, V> fVarA;
        if (obj != 0) {
            try {
                fVarA = a(obj, false);
            } catch (ClassCastException unused) {
                fVarA = null;
            }
        } else {
            fVarA = null;
        }
        if (fVarA != null) {
            d(fVarA, true);
        }
        if (fVarA != null) {
            return fVarA.f7662h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }

    public static final class f<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f7658a;
        public f<K, V> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f<K, V> f7659c;
        public f<K, V> d;
        public f<K, V> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f7660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f7661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public V f7662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f7663i;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public f() {
            this.f7660f = null;
            this.f7661g = -1;
            this.e = this;
            this.d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k10 = this.f7660f;
            if (k10 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k10.equals(entry.getKey())) {
                return false;
            }
            V v2 = this.f7662h;
            if (v2 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v2.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f7660f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f7662h;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f7660f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v2 = this.f7662h;
            return iHashCode ^ (v2 != null ? v2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            V v10 = this.f7662h;
            this.f7662h = v2;
            return v10;
        }

        public final String toString() {
            return this.f7660f + "=" + this.f7662h;
        }

        public f(f<K, V> fVar, K k10, int i10, f<K, V> fVar2, f<K, V> fVar3) {
            this.f7658a = fVar;
            this.f7660f = k10;
            this.f7661g = i10;
            this.f7663i = 1;
            this.d = fVar2;
            this.e = fVar3;
            fVar3.d = this;
            fVar2.e = this;
        }
    }
}
