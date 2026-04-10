package Bg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements Iterator<Object>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1270a = true;
    public final /* synthetic */ Object b;

    public s(Object obj) {
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1270a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f1270a) {
            throw new NoSuchElementException();
        }
        this.f1270a = false;
        return this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
