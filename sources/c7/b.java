package c7;

import c7.InterfaceC1428a;
import c7.c;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b<E extends InterfaceC1428a<E>> extends AbstractCollection<E> implements Deque<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f11689a;
    public E b;

    public class a extends b<E>.c {
        @Override // c7.b.c
        public final E a() {
            return this.f11690a.getNext();
        }
    }

    /* JADX INFO: renamed from: c7.b$b, reason: collision with other inner class name */
    public class C0193b extends b<E>.c {
        @Override // c7.b.c
        public final E a() {
            return this.f11690a.b();
        }
    }

    public abstract class c implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E f11690a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: c7.a */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC1428a interfaceC1428a) {
            this.f11690a = interfaceC1428a;
        }

        public abstract E a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11690a != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E e = this.f11690a;
            this.f11690a = (E) a();
            return e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    public final boolean add(Object obj) {
        return offerLast((InterfaceC1428a) obj);
    }

    @Override // java.util.Deque
    public final void addFirst(Object obj) {
        E e = (E) obj;
        if (c(e)) {
            throw new IllegalArgumentException();
        }
        E e2 = this.f11689a;
        this.f11689a = e;
        if (e2 == null) {
            this.b = e;
        } else {
            e2.c(e);
            e.a(e2);
        }
    }

    @Override // java.util.Deque
    public final void addLast(Object obj) {
        if (!offerLast((InterfaceC1428a) obj)) {
            throw new IllegalArgumentException();
        }
    }

    public final void b() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
    }

    public final boolean c(InterfaceC1428a<?> interfaceC1428a) {
        return (interfaceC1428a.b() == null && interfaceC1428a.getNext() == null && interfaceC1428a != this.f11689a) ? false : true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        E e = this.f11689a;
        while (e != null) {
            c.h next = e.getNext();
            e.c(null);
            e.a(null);
            e = next;
        }
        this.b = null;
        this.f11689a = null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final boolean contains(Object obj) {
        return (obj instanceof InterfaceC1428a) && c((InterfaceC1428a) obj);
    }

    /* JADX DEBUG: Method merged with bridge method: offerLast(Ljava/lang/Object;)Z */
    @Override // java.util.Deque
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final boolean offerLast(E e) {
        if (c(e)) {
            return false;
        }
        E e2 = this.b;
        this.b = e;
        if (e2 == null) {
            this.f11689a = e;
            return true;
        }
        e2.a(e);
        e.c(e2);
        return true;
    }

    @Override // java.util.Deque
    public final Iterator<E> descendingIterator() {
        return new C0193b(this.b);
    }

    @Override // java.util.Deque, java.util.Queue
    public final Object element() {
        b();
        return this.f11689a;
    }

    /* JADX DEBUG: Method merged with bridge method: pollFirst()Ljava/lang/Object; */
    @Override // java.util.Deque
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final E pollFirst() {
        if (isEmpty()) {
            return null;
        }
        E e = this.f11689a;
        c.h next = e.getNext();
        e.a(null);
        this.f11689a = next;
        if (next == null) {
            this.b = null;
        } else {
            next.b = null;
        }
        return e;
    }

    @Override // java.util.Deque
    public final Object getFirst() {
        b();
        return this.f11689a;
    }

    @Override // java.util.Deque
    public final Object getLast() {
        b();
        return this.b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f11689a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Deque
    public final Iterator<E> iterator() {
        return new a(this.f11689a);
    }

    @Override // java.util.Deque, java.util.Queue
    public final boolean offer(Object obj) {
        return offerLast((InterfaceC1428a) obj);
    }

    @Override // java.util.Deque
    public final boolean offerFirst(Object obj) {
        E e = (E) obj;
        if (c(e)) {
            return false;
        }
        E e2 = this.f11689a;
        this.f11689a = e;
        if (e2 == null) {
            this.b = e;
        } else {
            e2.c(e);
            e.a(e2);
        }
        return true;
    }

    @Override // java.util.Deque, java.util.Queue
    public final Object peek() {
        return this.f11689a;
    }

    @Override // java.util.Deque
    public final Object peekFirst() {
        return this.f11689a;
    }

    @Override // java.util.Deque
    public final Object peekLast() {
        return this.b;
    }

    @Override // java.util.Deque, java.util.Queue
    public final Object poll() {
        return pollFirst();
    }

    @Override // java.util.Deque
    public final Object pollLast() {
        if (isEmpty()) {
            return null;
        }
        E e = this.b;
        c.h hVarB = e.b();
        e.c(null);
        this.b = hVarB;
        if (hVarB == null) {
            this.f11689a = null;
        } else {
            hVarB.f11716c = null;
        }
        return e;
    }

    @Override // java.util.Deque
    public final Object pop() {
        b();
        return pollFirst();
    }

    @Override // java.util.Deque
    public final void push(Object obj) {
        E e = (E) obj;
        if (c(e)) {
            throw new IllegalArgumentException();
        }
        E e2 = this.f11689a;
        this.f11689a = e;
        if (e2 == null) {
            this.b = e;
        } else {
            e2.c(e);
            e.a(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final boolean remove(Object obj) {
        if (obj instanceof InterfaceC1428a) {
            InterfaceC1428a<?> interfaceC1428a = (InterfaceC1428a) obj;
            if (c(interfaceC1428a)) {
                c.h hVarB = interfaceC1428a.b();
                c.h next = interfaceC1428a.getNext();
                if (hVarB == 0) {
                    this.f11689a = next;
                } else {
                    hVarB.f11716c = next;
                    interfaceC1428a.c(null);
                }
                if (next == 0) {
                    this.b = hVarB;
                } else {
                    next.b = hVarB;
                    interfaceC1428a.a(null);
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Deque
    public final Object removeFirst() {
        b();
        return pollFirst();
    }

    @Override // java.util.Deque
    public final boolean removeFirstOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.Deque
    public final Object removeLast() {
        b();
        if (isEmpty()) {
            return null;
        }
        E e = this.b;
        c.h hVarB = e.b();
        e.c(null);
        this.b = hVarB;
        if (hVarB == null) {
            this.f11689a = null;
        } else {
            hVarB.f11716c = null;
        }
        return e;
    }

    @Override // java.util.Deque
    public final boolean removeLastOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final int size() {
        int i10 = 0;
        for (InterfaceC1428a next = this.f11689a; next != null; next = next.getNext()) {
            i10++;
        }
        return i10;
    }

    @Override // java.util.Deque, java.util.Queue
    public final Object remove() {
        b();
        return pollFirst();
    }
}
