package Bg;

import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1444a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class i<T> extends j<T> implements Iterator<T>, InterfaceC1188e<We.s>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1261a;
    public T b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator<? extends T> f1262c;
    public InterfaceC1188e<? super We.s> d;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Bg.j
    public final void c(Object obj, AbstractC1444a abstractC1444a) {
        this.b = obj;
        this.f1261a = 3;
        this.d = abstractC1444a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
    }

    @Override // Bg.j
    public final Object f(Iterator<? extends T> it, InterfaceC1188e<? super We.s> interfaceC1188e) {
        if (!it.hasNext()) {
            return We.s.f9920a;
        }
        this.f1262c = it;
        this.f1261a = 2;
        this.d = interfaceC1188e;
        return EnumC1371a.f11494a;
    }

    public final RuntimeException g() {
        int i10 = this.f1261a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f1261a);
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return C1192i.f10857a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i10 = this.f1261a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw g();
                }
                Iterator<? extends T> it = this.f1262c;
                kotlin.jvm.internal.l.c(it);
                if (it.hasNext()) {
                    this.f1261a = 2;
                    return true;
                }
                this.f1262c = null;
            }
            this.f1261a = 5;
            InterfaceC1188e<? super We.s> interfaceC1188e = this.d;
            kotlin.jvm.internal.l.c(interfaceC1188e);
            this.d = null;
            interfaceC1188e.resumeWith(We.s.f9920a);
        }
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f1261a;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f1261a = 1;
            Iterator<? extends T> it = this.f1262c;
            kotlin.jvm.internal.l.c(it);
            return it.next();
        }
        if (i10 != 3) {
            throw g();
        }
        this.f1261a = 0;
        T t10 = this.b;
        this.b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        We.l.b(obj);
        this.f1261a = 4;
    }
}
