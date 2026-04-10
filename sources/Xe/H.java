package Xe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class H<T> extends AbstractC1125e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10150a;

    public static final class a implements ListIterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator<T> f10151a;
        public final /* synthetic */ H<T> b;

        public a(H<T> h10, int i10) {
            this.b = h10;
            this.f10151a = h10.f10150a.listIterator(q.G(h10, i10));
        }

        @Override // java.util.ListIterator
        public final void add(T t10) {
            ListIterator<T> listIterator = this.f10151a;
            listIterator.add(t10);
            listIterator.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f10151a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f10151a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f10151a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return m.z(this.b) - this.f10151a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f10151a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return m.z(this.b) - this.f10151a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f10151a.remove();
        }

        @Override // java.util.ListIterator
        public final void set(T t10) {
            this.f10151a.set(t10);
        }
    }

    public H(ArrayList arrayList) {
        this.f10150a = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, T t10) {
        this.f10150a.add(q.G(this, i10), t10);
    }

    @Override // Xe.AbstractC1125e
    public final int c() {
        return this.f10150a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f10150a.clear();
    }

    @Override // Xe.AbstractC1125e
    public final T d(int i10) {
        return (T) this.f10150a.remove(q.F(this, i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        return (T) this.f10150a.get(q.F(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final T set(int i10, T t10) {
        return (T) this.f10150a.set(q.F(this, i10), t10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
