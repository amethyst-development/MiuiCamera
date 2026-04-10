package Bg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class e<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f1250a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lf.l<T, Boolean> f1251c;

    public static final class a implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f1252a;
        public int b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f1253c;
        public final /* synthetic */ e<T> d;

        public a(e<T> eVar) {
            this.d = eVar;
            this.f1252a = eVar.f1250a.iterator();
        }

        public final void c() {
            T next;
            e<T> eVar;
            do {
                Iterator<T> it = this.f1252a;
                if (!it.hasNext()) {
                    this.b = 0;
                    return;
                } else {
                    next = it.next();
                    eVar = this.d;
                }
            } while (eVar.f1251c.invoke(next).booleanValue() != eVar.b);
            this.f1253c = next;
            this.b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b == -1) {
                c();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b == -1) {
                c();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = this.f1253c;
            this.f1253c = null;
            this.b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Bg.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.l<? super T, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(h<? extends T> hVar, boolean z4, lf.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        this.f1250a = hVar;
        this.b = z4;
        this.f1251c = predicate;
    }

    @Override // Bg.h
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
