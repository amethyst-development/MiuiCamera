package bg;

import A.P;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: bg.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C1396u<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f11542f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11543a;
    public List<C1396u<K, V>.b> b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f11544c = Collections.emptyMap();
    public boolean d;
    public volatile C1396u<K, V>.d e;

    /* JADX INFO: renamed from: bg.u$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0192a f11545a = new C0192a();
        public static final b b = new b();

        /* JADX INFO: renamed from: bg.u$a$a, reason: collision with other inner class name */
        public static class C0192a implements Iterator<Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: bg.u$a$b */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return a.f11545a;
            }
        }
    }

    /* JADX INFO: renamed from: bg.u$b */
    public class b implements Comparable<C1396u<K, V>.b>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f11546a;
        public V b;

        public b() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(K k10, V v2) {
            this.f11546a = k10;
            this.b = v2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f11546a.compareTo(((b) obj).f11546a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            K k10 = this.f11546a;
            if (k10 == null ? key == null : k10.equals(key)) {
                V v2 = this.b;
                Object value = entry.getValue();
                if (v2 == null ? value == null : v2.equals(value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f11546a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f11546a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v2 = this.b;
            return iHashCode ^ (v2 != null ? v2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            int i10 = C1396u.f11542f;
            C1396u.this.c();
            V v10 = this.b;
            this.b = v2;
            return v10;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f11546a);
            String strValueOf2 = String.valueOf(this.b);
            return P.f(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, "=", strValueOf2);
        }
    }

    /* JADX INFO: renamed from: bg.u$c */
    public class c implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11548a = -1;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f11549c;

        public c() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f11549c == null) {
                this.f11549c = C1396u.this.f11544c.entrySet().iterator();
            }
            return this.f11549c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11548a + 1 < C1396u.this.b.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.b = true;
            int i10 = this.f11548a + 1;
            this.f11548a = i10;
            C1396u c1396u = C1396u.this;
            return i10 < c1396u.b.size() ? c1396u.b.get(this.f11548a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.b = false;
            int i10 = C1396u.f11542f;
            C1396u c1396u = C1396u.this;
            c1396u.c();
            if (this.f11548a >= c1396u.b.size()) {
                a().remove();
                return;
            }
            int i11 = this.f11548a;
            this.f11548a = i11 - 1;
            c1396u.g(i11);
        }
    }

    /* JADX INFO: renamed from: bg.u$d */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: bg.u */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            C1396u.this.f((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C1396u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C1396u.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C1396u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C1396u.this.size();
        }
    }

    public C1396u(int i10) {
        this.f11543a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(K k10) {
        int i10;
        int i11;
        int size = this.b.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i10 = 0;
            while (i10 <= i12) {
                int i13 = (i10 + i12) / 2;
                int iCompareTo = k10.compareTo(this.b.get(i13).f11546a);
                if (iCompareTo < 0) {
                    i12 = i13 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i13;
                    }
                    i10 = i13 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.b.get(i12).f11546a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i10 = 0;
                while (i10 <= i12) {
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    public final void c() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (!this.b.isEmpty()) {
            this.b.clear();
        }
        if (this.f11544c.isEmpty()) {
            return;
        }
        this.f11544c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f11544c.containsKey(comparable);
    }

    public final Iterable<Map.Entry<K, V>> d() {
        return this.f11544c.isEmpty() ? a.b : this.f11544c.entrySet();
    }

    public final SortedMap<K, V> e() {
        c();
        if (this.f11544c.isEmpty() && !(this.f11544c instanceof TreeMap)) {
            this.f11544c = new TreeMap();
        }
        return (SortedMap) this.f11544c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new d();
        }
        return this.e;
    }

    public final V f(K k10, V v2) {
        c();
        int iA = a(k10);
        if (iA >= 0) {
            return this.b.get(iA).setValue(v2);
        }
        c();
        boolean zIsEmpty = this.b.isEmpty();
        int i10 = this.f11543a;
        if (zIsEmpty && !(this.b instanceof ArrayList)) {
            this.b = new ArrayList(i10);
        }
        int i11 = -(iA + 1);
        if (i11 >= i10) {
            return e().put(k10, v2);
        }
        if (this.b.size() == i10) {
            C1396u<K, V>.b bVarRemove = this.b.remove(i10 - 1);
            e().put(bVarRemove.f11546a, bVarRemove.b);
        }
        this.b.add(i11, new b(k10, v2));
        return null;
    }

    public final V g(int i10) {
        c();
        V v2 = this.b.remove(i10).b;
        if (!this.f11544c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = e().entrySet().iterator();
            List<C1396u<K, V>.b> list = this.b;
            Map.Entry<K, V> next = it.next();
            list.add(new b(next.getKey(), next.getValue()));
            it.remove();
        }
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.b.get(iA).b : this.f11544c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        c();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
        }
        if (this.f11544c.isEmpty()) {
            return null;
        }
        return this.f11544c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f11544c.size() + this.b.size();
    }
}
