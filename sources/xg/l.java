package xg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;
import rg.W;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends AbstractC3640c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f30165a = new l();

    public static final class a implements Iterator, InterfaceC2980a {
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
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // xg.AbstractC3640c
    public final int c() {
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: rg.W */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // xg.AbstractC3640c
    public final void d(int i10, W w5) {
        throw new IllegalStateException();
    }

    @Override // xg.AbstractC3640c
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return null;
    }

    @Override // xg.AbstractC3640c, java.lang.Iterable
    public final Iterator iterator() {
        return new a();
    }
}
