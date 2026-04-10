package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2854b implements Iterator, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f23415a;
    public int b;

    public C2854b(float[] array) {
        l.f(array, "array");
        this.f23415a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f23415a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            float[] fArr = this.f23415a;
            int i10 = this.b;
            this.b = i10 + 1;
            return Float.valueOf(fArr[i10]);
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
