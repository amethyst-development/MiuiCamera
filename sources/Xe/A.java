package Xe;

import java.util.Iterator;
import lf.InterfaceC2906a;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class A<T> implements Iterable<z<? extends T>>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2906a<Iterator<T>> f10148a;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends java.util.Iterator<? extends T>> */
    /* JADX WARN: Multi-variable type inference failed */
    public A(InterfaceC2906a<? extends Iterator<? extends T>> interfaceC2906a) {
        this.f10148a = interfaceC2906a;
    }

    @Override // java.lang.Iterable
    public final Iterator<z<T>> iterator() {
        return new B(this.f10148a.invoke());
    }
}
