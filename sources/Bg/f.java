package Bg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class f<T, R, E> implements h<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f1254a;
    public final lf.l<T, R> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lf.l<R, Iterator<E>> f1255c;

    public static final class a implements Iterator<E>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f1256a;
        public Iterator<? extends E> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1257c;
        public final /* synthetic */ f<T, R, E> d;

        public a(f<T, R, E> fVar) {
            this.d = fVar;
            this.f1256a = fVar.f1254a.iterator();
        }

        public final boolean c() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.b;
            if (it2 != null && it2.hasNext()) {
                this.f1257c = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.f1256a;
                if (!it3.hasNext()) {
                    this.f1257c = 2;
                    this.b = null;
                    return false;
                }
                T next = it3.next();
                f<T, R, E> fVar = this.d;
                it = (Iterator) fVar.f1255c.invoke(fVar.b.invoke(next));
            } while (!it.hasNext());
            this.b = it;
            this.f1257c = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f1257c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return c();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i10 = this.f1257c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !c()) {
                throw new NoSuchElementException();
            }
            this.f1257c = 0;
            Iterator<? extends E> it = this.b;
            kotlin.jvm.internal.l.c(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Bg.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super T, ? extends R> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.l<? super R, ? extends java.util.Iterator<? extends E>> */
    /* JADX WARN: Multi-variable type inference failed */
    public f(h<? extends T> sequence, lf.l<? super T, ? extends R> transformer, lf.l<? super R, ? extends Iterator<? extends E>> iterator) {
        kotlin.jvm.internal.l.f(sequence, "sequence");
        kotlin.jvm.internal.l.f(transformer, "transformer");
        kotlin.jvm.internal.l.f(iterator, "iterator");
        this.f1254a = sequence;
        this.b = transformer;
        this.f1255c = iterator;
    }

    @Override // Bg.h
    public final Iterator<E> iterator() {
        return new a(this);
    }
}
