package bg;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: bg.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1386k extends C1387l {

    /* JADX INFO: renamed from: bg.k$a */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, C1386k> f11527a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f11527a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C1386k value = this.f11527a.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC1391p)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C1386k value = this.f11527a.getValue();
            InterfaceC1391p interfaceC1391p = value.f11529a;
            value.f11529a = (InterfaceC1391p) obj;
            return interfaceC1391p;
        }
    }

    /* JADX INFO: renamed from: bg.k$b */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<Map.Entry<K, Object>> f11528a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11528a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f11528a.next();
            if (!(next.getValue() instanceof C1386k)) {
                return next;
            }
            a aVar = new a();
            aVar.f11527a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f11528a.remove();
        }
    }

    public final InterfaceC1391p a() {
        if (this.f11529a == null) {
            synchronized (this) {
                if (this.f11529a == null) {
                    try {
                        this.f11529a = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.f11529a;
    }

    public final boolean equals(Object obj) {
        return a().equals(obj);
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
