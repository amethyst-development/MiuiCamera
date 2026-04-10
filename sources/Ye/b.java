package Ye;

import Jg.i;
import Xe.AbstractC1123c;
import Xe.AbstractC1125e;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class b<E> extends AbstractC1125e<E> implements RandomAccess, Serializable {
    public static final b d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E[] f10303a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10304c;

    public static final class a<E> extends AbstractC1125e<E> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E[] f10305a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10306c;
        public final a<E> d;
        public final b<E> e;

        /* JADX INFO: renamed from: Ye.b$a$a, reason: collision with other inner class name */
        public static final class C0143a<E> implements ListIterator<E>, InterfaceC2980a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<E> f10307a;
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10308c;
            public int d;

            public C0143a(a<E> list, int i10) {
                l.f(list, "list");
                this.f10307a = list;
                this.b = i10;
                this.f10308c = -1;
                this.d = ((AbstractList) list).modCount;
            }

            @Override // java.util.ListIterator
            public final void add(E e) {
                c();
                int i10 = this.b;
                this.b = i10 + 1;
                a<E> aVar = this.f10307a;
                aVar.add(i10, e);
                this.f10308c = -1;
                this.d = ((AbstractList) aVar).modCount;
            }

            public final void c() {
                if (((AbstractList) this.f10307a.e).modCount != this.d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.b < this.f10307a.f10306c;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                c();
                int i10 = this.b;
                a<E> aVar = this.f10307a;
                if (i10 >= aVar.f10306c) {
                    throw new NoSuchElementException();
                }
                this.b = i10 + 1;
                this.f10308c = i10;
                return aVar.f10305a[aVar.b + i10];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.b;
            }

            @Override // java.util.ListIterator
            public final E previous() {
                c();
                int i10 = this.b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.b = i11;
                this.f10308c = i11;
                a<E> aVar = this.f10307a;
                return aVar.f10305a[aVar.b + i11];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                c();
                int i10 = this.f10308c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a<E> aVar = this.f10307a;
                aVar.d(i10);
                this.b = this.f10308c;
                this.f10308c = -1;
                this.d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(E e) {
                c();
                int i10 = this.f10308c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f10307a.set(i10, e);
            }
        }

        public a(E[] backing, int i10, int i11, a<E> aVar, b<E> root) {
            l.f(backing, "backing");
            l.f(root, "root");
            this.f10305a = backing;
            this.b = i10;
            this.f10306c = i11;
            this.d = aVar;
            this.e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E e) {
            j();
            i();
            h(this.b + this.f10306c, e);
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends E> elements) {
            l.f(elements, "elements");
            j();
            i();
            int size = elements.size();
            g(this.b + this.f10306c, elements, size);
            return size > 0;
        }

        @Override // Xe.AbstractC1125e
        public final int c() {
            i();
            return this.f10306c;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            j();
            i();
            m(this.b, this.f10306c);
        }

        @Override // Xe.AbstractC1125e
        public final E d(int i10) {
            j();
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.a(i10, i11);
            return l(this.b + i10);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            i();
            if (obj != this) {
                if (obj instanceof List) {
                    if (Bg.l.d(this.f10305a, this.b, this.f10306c, (List) obj)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final void g(int i10, Collection<? extends E> collection, int i11) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.e;
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.g(i10, collection, i11);
            } else {
                b bVar2 = b.d;
                bVar.g(i10, collection, i11);
            }
            this.f10305a = bVar.f10303a;
            this.f10306c += i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int i10) {
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.a(i10, i11);
            return this.f10305a[this.b + i10];
        }

        public final void h(int i10, E e) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.e;
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.h(i10, e);
            } else {
                b bVar2 = b.d;
                bVar.h(i10, e);
            }
            this.f10305a = bVar.f10303a;
            this.f10306c++;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            i();
            E[] eArr = this.f10305a;
            int i10 = this.f10306c;
            int iHashCode = 1;
            for (int i11 = 0; i11 < i10; i11++) {
                E e = eArr[this.b + i11];
                iHashCode = (iHashCode * 31) + (e != null ? e.hashCode() : 0);
            }
            return iHashCode;
        }

        public final void i() {
            if (((AbstractList) this.e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            i();
            for (int i10 = 0; i10 < this.f10306c; i10++) {
                if (l.a(this.f10305a[this.b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            i();
            return this.f10306c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<E> iterator() {
            return listIterator(0);
        }

        public final void j() {
            if (this.e.f10304c) {
                throw new UnsupportedOperationException();
            }
        }

        public final E l(int i10) {
            E eL;
            ((AbstractList) this).modCount++;
            a<E> aVar = this.d;
            if (aVar != null) {
                eL = aVar.l(i10);
            } else {
                b bVar = b.d;
                eL = this.e.l(i10);
            }
            this.f10306c--;
            return eL;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            i();
            for (int i10 = this.f10306c - 1; i10 >= 0; i10--) {
                if (l.a(this.f10305a[this.b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator() {
            return listIterator(0);
        }

        public final void m(int i10, int i11) {
            if (i11 > 0) {
                ((AbstractList) this).modCount++;
            }
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.m(i10, i11);
            } else {
                b bVar = b.d;
                this.e.m(i10, i11);
            }
            this.f10306c -= i11;
        }

        public final int n(int i10, int i11, Collection<? extends E> collection, boolean z4) {
            int iN;
            a<E> aVar = this.d;
            if (aVar != null) {
                iN = aVar.n(i10, i11, collection, z4);
            } else {
                b bVar = b.d;
                iN = this.e.n(i10, i11, collection, z4);
            }
            if (iN > 0) {
                ((AbstractList) this).modCount++;
            }
            this.f10306c -= iN;
            return iN;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            j();
            i();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                d(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Collection<?> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection<?> elements) {
            l.f(elements, "elements");
            j();
            i();
            return n(this.b, this.f10306c, elements, false) > 0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Collection<?> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection<?> elements) {
            l.f(elements, "elements");
            j();
            i();
            return n(this.b, this.f10306c, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E set(int i10, E e) {
            j();
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.a(i10, i11);
            E[] eArr = this.f10305a;
            int i12 = this.b + i10;
            E e2 = eArr[i12];
            eArr[i12] = e;
            return e2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<E> subList(int i10, int i11) {
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i12 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.c(i10, i11, i12);
            return new a(this.f10305a, this.b + i10, i11 - i10, this, this.e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final <T> T[] toArray(T[] array) {
            l.f(array, "array");
            i();
            int length = array.length;
            int i10 = this.f10306c;
            int i11 = this.b;
            if (length < i10) {
                T[] tArr = (T[]) Arrays.copyOfRange(this.f10305a, i11, i10 + i11, array.getClass());
                l.e(tArr, "copyOfRange(...)");
                return tArr;
            }
            i.f(this.f10305a, 0, array, i11, i10 + i11);
            int i12 = this.f10306c;
            if (i12 < array.length) {
                array[i12] = null;
            }
            return array;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            i();
            return Bg.l.f(this.f10305a, this.b, this.f10306c, this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator(int i10) {
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.b(i10, i11);
            return new C0143a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, E e) {
            j();
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.b(i10, i11);
            h(this.b + i10, e);
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection<? extends E> elements) {
            l.f(elements, "elements");
            j();
            i();
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10306c;
            companion.getClass();
            AbstractC1123c.Companion.b(i10, i11);
            int size = elements.size();
            g(this.b + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            i();
            E[] eArr = this.f10305a;
            int i10 = this.f10306c;
            int i11 = this.b;
            return i.h(i11, i10 + i11, eArr);
        }
    }

    /* JADX INFO: renamed from: Ye.b$b, reason: collision with other inner class name */
    public static final class C0144b<E> implements ListIterator<E>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<E> f10309a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10310c;
        public int d;

        public C0144b(b<E> list, int i10) {
            l.f(list, "list");
            this.f10309a = list;
            this.b = i10;
            this.f10310c = -1;
            this.d = ((AbstractList) list).modCount;
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            c();
            int i10 = this.b;
            this.b = i10 + 1;
            b<E> bVar = this.f10309a;
            bVar.add(i10, e);
            this.f10310c = -1;
            this.d = ((AbstractList) bVar).modCount;
        }

        public final void c() {
            if (((AbstractList) this.f10309a).modCount != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.b < this.f10309a.b;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            c();
            int i10 = this.b;
            b<E> bVar = this.f10309a;
            if (i10 >= bVar.b) {
                throw new NoSuchElementException();
            }
            this.b = i10 + 1;
            this.f10310c = i10;
            return bVar.f10303a[i10];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            c();
            int i10 = this.b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.b = i11;
            this.f10310c = i11;
            return this.f10309a.f10303a[i11];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            c();
            int i10 = this.f10310c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            b<E> bVar = this.f10309a;
            bVar.d(i10);
            this.b = this.f10310c;
            this.f10310c = -1;
            this.d = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            c();
            int i10 = this.f10310c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f10309a.set(i10, e);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f10304c = true;
        d = bVar;
    }

    public b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f10303a = (E[]) new Object[i10];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        i();
        int i10 = this.b;
        ((AbstractList) this).modCount++;
        j(i10, 1);
        this.f10303a[i10] = e;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        l.f(elements, "elements");
        i();
        int size = elements.size();
        g(this.b, elements, size);
        return size > 0;
    }

    @Override // Xe.AbstractC1125e
    public final int c() {
        return this.b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        m(0, this.b);
    }

    @Override // Xe.AbstractC1125e
    public final E d(int i10) {
        i();
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        return l(i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!Bg.l.d(this.f10303a, 0, this.b, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i10, Collection<? extends E> collection, int i11) {
        ((AbstractList) this).modCount++;
        j(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f10303a[i10 + i12] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        return this.f10303a[i10];
    }

    public final void h(int i10, E e) {
        ((AbstractList) this).modCount++;
        j(i10, 1);
        this.f10303a[i10] = e;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.f10303a;
        int i10 = this.b;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            E e = eArr[i11];
            iHashCode = (iHashCode * 31) + (e != null ? e.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i() {
        if (this.f10304c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.b; i10++) {
            if (l.a(this.f10303a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    public final void j(int i10, int i11) {
        int i12 = this.b + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f10303a;
        if (i12 > eArr.length) {
            AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
            int length = eArr.length;
            companion.getClass();
            int iD = AbstractC1123c.Companion.d(length, i12);
            E[] eArr2 = this.f10303a;
            l.f(eArr2, "<this>");
            E[] eArr3 = (E[]) Arrays.copyOf(eArr2, iD);
            l.e(eArr3, "copyOf(...)");
            this.f10303a = eArr3;
        }
        E[] eArr4 = this.f10303a;
        i.f(eArr4, i10 + i11, eArr4, i10, this.b);
        this.b += i11;
    }

    public final E l(int i10) {
        ((AbstractList) this).modCount++;
        E[] eArr = this.f10303a;
        E e = eArr[i10];
        i.f(eArr, i10, eArr, i10 + 1, this.b);
        E[] eArr2 = this.f10303a;
        int i11 = this.b - 1;
        l.f(eArr2, "<this>");
        eArr2[i11] = null;
        this.b--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.b - 1; i10 >= 0; i10--) {
            if (l.a(this.f10303a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final void m(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        E[] eArr = this.f10303a;
        i.f(eArr, i10, eArr, i10 + i11, this.b);
        E[] eArr2 = this.f10303a;
        int i12 = this.b;
        Bg.l.t(i12 - i11, i12, eArr2);
        this.b -= i11;
    }

    public final int n(int i10, int i11, Collection<? extends E> collection, boolean z4) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f10303a[i14]) == z4) {
                E[] eArr = this.f10303a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f10303a;
        i.f(eArr2, i10 + i13, eArr2, i11 + i10, this.b);
        E[] eArr3 = this.f10303a;
        int i16 = this.b;
        Bg.l.t(i16 - i15, i16, eArr3);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.b -= i15;
        return i15;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            d(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Collection<?> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        l.f(elements, "elements");
        i();
        return n(0, this.b, elements, false) > 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Collection<?> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        l.f(elements, "elements");
        i();
        return n(0, this.b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e) {
        i();
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        E[] eArr = this.f10303a;
        E e2 = eArr[i10];
        eArr[i10] = e;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<E> subList(int i10, int i11) {
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i12 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.c(i10, i11, i12);
        return new a(this.f10303a, i10, i11 - i10, null, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        l.f(array, "array");
        int length = array.length;
        int i10 = this.b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f10303a, 0, i10, array.getClass());
            l.e(tArr, "copyOfRange(...)");
            return tArr;
        }
        i.f(this.f10303a, 0, array, 0, i10);
        int i11 = this.b;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return Bg.l.f(this.f10303a, 0, this.b, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.b(i10, i11);
        return new C0144b(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        l.f(elements, "elements");
        i();
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.b(i10, i11);
        int size = elements.size();
        g(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e) {
        i();
        AbstractC1123c.Companion companion = AbstractC1123c.INSTANCE;
        int i11 = this.b;
        companion.getClass();
        AbstractC1123c.Companion.b(i10, i11);
        ((AbstractList) this).modCount++;
        j(i10, 1);
        this.f10303a[i10] = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return i.h(0, this.b, this.f10303a);
    }
}
