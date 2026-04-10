package b7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: b7.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1359e<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f11430a;
    public int b = 0;

    public C1359e(T[] tArr) {
        this.f11430a = tArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f11430a.length;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.b;
        T[] tArr = this.f11430a;
        if (i10 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this.b = i10 + 1;
        return tArr[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
