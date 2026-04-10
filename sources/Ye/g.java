package Ye;

import Xe.AbstractC1126f;
import Ye.c;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class g<E> extends AbstractC1126f<E> implements Serializable {
    public static final g b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<E, ?> f10329a;

    static {
        c cVar = c.f10311n;
        b = new g(c.f10311n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(c<E, ?> backing) {
        l.f(backing, "backing");
        this.f10329a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        return this.f10329a.c(e) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        l.f(elements, "elements");
        this.f10329a.f();
        return super.addAll(elements);
    }

    @Override // Xe.AbstractC1126f
    public final int c() {
        return this.f10329a.f10317i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f10329a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f10329a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f10329a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        c<E, ?> cVar = this.f10329a;
        cVar.getClass();
        return new c.e(cVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        c<E, ?> cVar = this.f10329a;
        cVar.f();
        int iK = cVar.k(obj);
        if (iK < 0) {
            return false;
        }
        cVar.o(iK);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> elements) {
        l.f(elements, "elements");
        this.f10329a.f();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> elements) {
        l.f(elements, "elements");
        this.f10329a.f();
        return super.retainAll(elements);
    }

    public g() {
        this(new c());
    }
}
