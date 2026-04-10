package Xe;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: Xe.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1122b<T> implements Iterator<T>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10152a;
    public T b;

    public abstract void c();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f10152a;
        if (i10 == 0) {
            this.f10152a = 3;
            c();
            if (this.f10152a != 1) {
                return false;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f10152a;
        if (i10 == 1) {
            this.f10152a = 0;
            return this.b;
        }
        if (i10 != 2) {
            this.f10152a = 3;
            c();
            if (this.f10152a == 1) {
                this.f10152a = 0;
                return this.b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
