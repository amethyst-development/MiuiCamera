package xg;

import java.util.Iterator;
import mf.InterfaceC2980a;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: xg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3638a<K, V> implements Iterable<V>, InterfaceC2980a {

    /* JADX INFO: renamed from: xg.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0449a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC3332d<? extends K> f30155a;
        public final int b;

        public AbstractC0449a(InterfaceC3332d<? extends K> interfaceC3332d, int i10) {
            this.f30155a = interfaceC3332d;
            this.b = i10;
        }
    }

    public abstract AbstractC3640c<V> c();

    public final boolean isEmpty() {
        return ((AbstractC3642e) this).f30158a.c() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return c().iterator();
    }
}
