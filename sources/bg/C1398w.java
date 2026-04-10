package bg;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: bg.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1398w extends AbstractList<String> implements RandomAccess, InterfaceC1389n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1388m f11551a;

    /* JADX INFO: renamed from: bg.w$a */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListIterator<String> f11552a;

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f11552a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f11552a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f11552a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f11552a.nextIndex();
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.ListIterator
        public final String previous() {
            return this.f11552a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f11552a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: bg.w$b */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<String> f11553a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11553a.hasNext();
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final String next() {
            return this.f11553a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C1398w(C1388m c1388m) {
        this.f11551a = c1388m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f11551a.get(i10);
    }

    @Override // bg.InterfaceC1389n
    public final AbstractC1378c getByteString(int i10) {
        return this.f11551a.getByteString(i10);
    }

    @Override // bg.InterfaceC1389n
    public final List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f11551a.f11530a);
    }

    @Override // bg.InterfaceC1389n
    public final C1398w getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f11553a = this.f11551a.iterator();
        return bVar;
    }

    @Override // bg.InterfaceC1389n
    public final void k(C1390o c1390o) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f11552a = this.f11551a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11551a.size();
    }
}
