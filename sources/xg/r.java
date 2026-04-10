package xg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;
import rg.W;

/* JADX INFO: loaded from: classes6.dex */
public final class r<T> extends AbstractC3640c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f30170a;
    public final int b;

    public static final class a implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30171a = true;
        public final /* synthetic */ r<T> b;

        public a(r<T> rVar) {
            this.b = rVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f30171a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f30171a) {
                throw new NoSuchElementException();
            }
            this.f30171a = false;
            return (T) this.b.f30170a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(int i10, W w5) {
        this.f30170a = w5;
        this.b = i10;
    }

    @Override // xg.AbstractC3640c
    public final int c() {
        return 1;
    }

    @Override // xg.AbstractC3640c
    public final void d(int i10, W w5) {
        throw new IllegalStateException();
    }

    @Override // xg.AbstractC3640c
    public final T get(int i10) {
        if (i10 == this.b) {
            return (T) this.f30170a;
        }
        return null;
    }

    @Override // xg.AbstractC3640c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
