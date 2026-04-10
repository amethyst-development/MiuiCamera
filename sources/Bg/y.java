package Bg;

import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class y<T, R> implements h<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f1277a;
    public final lf.l<T, R> b;

    public static final class a implements Iterator<R>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f1278a;
        public final /* synthetic */ y<T, R> b;

        public a(y<T, R> yVar) {
            this.b = yVar;
            this.f1278a = yVar.f1277a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f1278a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.b.b.invoke(this.f1278a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Bg.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super T, ? extends R> */
    /* JADX WARN: Multi-variable type inference failed */
    public y(h<? extends T> sequence, lf.l<? super T, ? extends R> transformer) {
        kotlin.jvm.internal.l.f(sequence, "sequence");
        kotlin.jvm.internal.l.f(transformer, "transformer");
        this.f1277a = sequence;
        this.b = transformer;
    }

    @Override // Bg.h
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
