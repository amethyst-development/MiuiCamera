package Bg;

import Bf.a0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class x<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f1274a;
    public final a0.a b;

    public static final class a implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f1275a;
        public int b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f1276c;
        public final /* synthetic */ x<T> d;

        public a(x<T> xVar) {
            this.d = xVar;
            this.f1275a = xVar.f1274a.iterator();
        }

        public final void c() {
            Iterator<T> it = this.f1275a;
            if (it.hasNext()) {
                T next = it.next();
                if (((Boolean) this.d.b.invoke(next)).booleanValue()) {
                    this.b = 1;
                    this.f1276c = next;
                    return;
                }
            }
            this.b = 0;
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
            T t10 = this.f1276c;
            this.f1276c = null;
            this.b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public x(h hVar, a0.a predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        this.f1274a = hVar;
        this.b = predicate;
    }

    @Override // Bg.h
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
