package Bg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import lf.InterfaceC2906a;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class g<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2906a<T> f1258a;
    public final lf.l<T, T> b;

    public static final class a implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f1259a;
        public int b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g<T> f1260c;

        public a(g<T> gVar) {
            this.f1260c = gVar;
        }

        public final void c() {
            T tInvoke;
            int i10 = this.b;
            g<T> gVar = this.f1260c;
            if (i10 == -2) {
                tInvoke = gVar.f1258a.invoke();
            } else {
                lf.l<T, T> lVar = gVar.b;
                T t10 = this.f1259a;
                kotlin.jvm.internal.l.c(t10);
                tInvoke = lVar.invoke(t10);
            }
            this.f1259a = tInvoke;
            this.b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b < 0) {
                c();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b < 0) {
                c();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = this.f1259a;
            kotlin.jvm.internal.l.d(t10, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.a<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super T, ? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(InterfaceC2906a<? extends T> getInitialValue, lf.l<? super T, ? extends T> getNextValue) {
        kotlin.jvm.internal.l.f(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.l.f(getNextValue, "getNextValue");
        this.f1258a = getInitialValue;
        this.b = getNextValue;
    }

    @Override // Bg.h
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
