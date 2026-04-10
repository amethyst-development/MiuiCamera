package Xe;

import java.util.Enumeration;
import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements Iterator<Object>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Enumeration<Object> f10163a;

    public n(Enumeration<Object> enumeration) {
        this.f10163a = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10163a.hasMoreElements();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f10163a.nextElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
