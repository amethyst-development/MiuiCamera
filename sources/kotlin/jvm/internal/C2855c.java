package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2855c<T> implements Iterator<T>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f23416a;
    public int b;

    public C2855c(T[] array) {
        l.f(array, "array");
        this.f23416a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f23416a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f23416a;
            int i10 = this.b;
            this.b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
