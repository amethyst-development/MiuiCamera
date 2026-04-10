package Bg;

import java.util.Iterator;
import mf.InterfaceC2980a;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class b<T> implements h<T>, c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<T> f1247a;
    public final int b;

    public static final class a implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f1248a;
        public int b;

        public a(b<T> bVar) {
            this.f1248a = bVar.f1247a.iterator();
            this.b = bVar.b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i10 = this.b;
                it = this.f1248a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.b--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i10 = this.b;
                it = this.f1248a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.b--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Bg.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(h<? extends T> hVar, int i10) {
        this.f1247a = hVar;
        this.b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + NameUtil.PERIOD).toString());
    }

    @Override // Bg.c
    public final h<T> a(int i10) {
        int i11 = this.b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f1247a, i11);
    }

    @Override // Bg.h
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
