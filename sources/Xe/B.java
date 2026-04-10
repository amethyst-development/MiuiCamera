package Xe;

import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class B<T> implements Iterator<z<? extends T>>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<T> f10149a;
    public int b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Iterator<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public B(Iterator<? extends T> iterator) {
        kotlin.jvm.internal.l.f(iterator, "iterator");
        this.f10149a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10149a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.b;
        this.b = i10 + 1;
        if (i10 >= 0) {
            return new z(i10, this.f10149a.next());
        }
        m.E();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
