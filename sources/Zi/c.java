package Zi;

import A3.C0671c2;
import aj.ThreadFactoryC1206a;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes7.dex */
public final class c<K, V> implements ConcurrentMap<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile ScheduledExecutorService f10642h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f10643a;
    public final AtomicLong b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10644c;
    public final AtomicReference<Zi.b> d;
    public final Lock e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lock f10645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f10646g;

    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                return c.this.containsKey(((Map.Entry) obj).getKey());
            }
            return false;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: Zi.c$f */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            f fVar = c.this.f10646g;
            if (fVar != 0) {
                fVar.getClass();
                return new f.b(fVar);
            }
            g gVar = (g) fVar;
            gVar.getClass();
            return new g.b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return (obj instanceof Map.Entry) && c.this.remove(((Map.Entry) obj).getKey()) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return c.this.size();
        }
    }

    public class b extends AbstractSet<K> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return c.this.containsKey(obj);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: Zi.c$f */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            f fVar = c.this.f10646g;
            if (fVar != 0) {
                fVar.getClass();
                return new f.C0159c(fVar);
            }
            g gVar = (g) fVar;
            gVar.getClass();
            return new g.C0160c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return c.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return c.this.size();
        }
    }

    /* JADX INFO: renamed from: Zi.c$c, reason: collision with other inner class name */
    public class C0158c extends AbstractCollection<V> {
        public C0158c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return c.this.containsValue(obj);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: Zi.c$f */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            f fVar = c.this.f10646g;
            if (fVar != 0) {
                fVar.getClass();
                return new f.d(fVar);
            }
            g gVar = (g) fVar;
            gVar.getClass();
            return new g.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return c.this.size();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WeakReference f10650a;

        public d(WeakReference weakReference) {
            this.f10650a = weakReference;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h<K, V> hVar = (h) this.f10650a.get();
            c.this.f10645f.lock();
            if (hVar != null) {
                try {
                    if (hVar.f10660g) {
                        c.this.f10646g.remove(hVar.d);
                        c.this.c(hVar);
                    }
                } finally {
                    c.this.f10645f.unlock();
                }
            }
            try {
                Iterator<h<K, V>> it = c.this.f10646g.values().iterator();
                boolean z4 = true;
                while (it.hasNext() && z4) {
                    h<K, V> next = it.next();
                    if (next.b.get() <= System.nanoTime()) {
                        it.remove();
                        c.this.c(next);
                    } else {
                        c.this.f(next);
                        z4 = false;
                    }
                }
            } catch (NoSuchElementException unused) {
            }
        }
    }

    public static final class e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zi.b f10651a;
        public ArrayList b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TimeUnit f10652c;
        public long d;
        public int e;

        public final void a(Zi.a aVar) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            this.b.add(aVar);
        }
    }

    public static class f<K, V> extends LinkedHashMap<K, h<K, V>> implements Map {

        public abstract class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<K, h<K, V>>> f10653a;

            public a(f fVar) {
                this.f10653a = fVar.entrySet().iterator();
            }

            public final boolean hasNext() {
                return this.f10653a.hasNext();
            }

            public final void remove() {
                this.f10653a.remove();
            }
        }

        public final class b extends f<K, V>.a implements Iterator<Map.Entry<K, V>> {
            @Override // java.util.Iterator
            public final Object next() {
                return new Zi.d(this.f10653a.next().getValue());
            }
        }

        /* JADX INFO: renamed from: Zi.c$f$c, reason: collision with other inner class name */
        public final class C0159c extends f<K, V>.a implements Iterator<K> {
            @Override // java.util.Iterator
            public final K next() {
                return this.f10653a.next().getValue().d;
            }
        }

        public final class d extends f<K, V>.a implements Iterator<V> {
            @Override // java.util.Iterator
            public final V next() {
                return this.f10653a.next().getValue().f10659f;
            }
        }

        public final h<K, V> a() {
            if (isEmpty()) {
                return null;
            }
            return (h) values().iterator().next();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsValue(Object obj) {
            Iterator<V> it = values().iterator();
            while (it.hasNext()) {
                V v2 = ((h) it.next()).f10659f;
                if (v2 == obj) {
                    return true;
                }
                if (obj != null && obj.equals(v2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class g<K, V> extends HashMap<K, h<K, V>> implements Map {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentSkipListSet f10654a = new ConcurrentSkipListSet();

        public abstract class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<h<K, V>> f10655a;
            public h<K, V> b;

            public a() {
                this.f10655a = g.this.f10654a.iterator();
            }

            public final boolean hasNext() {
                return this.f10655a.hasNext();
            }

            public final void remove() {
                g.super.remove(this.b.d);
                this.f10655a.remove();
            }
        }

        public final class b extends g<K, V>.a implements Iterator<Map.Entry<K, V>> {
            @Override // java.util.Iterator
            public final Object next() {
                h<K, V> next = this.f10655a.next();
                this.b = next;
                return new Zi.d(next);
            }
        }

        /* JADX INFO: renamed from: Zi.c$g$c, reason: collision with other inner class name */
        public final class C0160c extends g<K, V>.a implements Iterator<K> {
            @Override // java.util.Iterator
            public final K next() {
                h<K, V> next = this.f10655a.next();
                this.b = next;
                return next.d;
            }
        }

        public final class d extends g<K, V>.a implements Iterator<V> {
            @Override // java.util.Iterator
            public final V next() {
                h<K, V> next = this.f10655a.next();
                this.b = next;
                return next.f10659f;
            }
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final void clear() {
            super.clear();
            this.f10654a.clear();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsValue(Object obj) {
            Iterator<V> it = values().iterator();
            while (it.hasNext()) {
                V v2 = ((h) it.next()).f10659f;
                if (v2 == obj) {
                    return true;
                }
                if (obj != null && obj.equals(v2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            h hVar = (h) obj2;
            this.f10654a.add(hVar);
            return (h) super.put(obj, hVar);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            h hVar = (h) super.remove(obj);
            if (hVar != null) {
                this.f10654a.remove(hVar);
            }
            return hVar;
        }
    }

    public static class h<K, V> implements Comparable<h<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicLong f10657a;
        public final AtomicLong b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<Zi.b> f10658c;
        public final K d;
        public volatile ScheduledFuture e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public V f10659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f10660g;

        public h(K k10, V v2, AtomicReference<Zi.b> atomicReference, AtomicLong atomicLong) {
            this.d = k10;
            this.f10659f = v2;
            this.f10658c = atomicReference;
            this.f10657a = atomicLong;
            AtomicLong atomicLong2 = new AtomicLong();
            this.b = atomicLong2;
            atomicLong2.set(System.nanoTime() + atomicLong.get());
        }

        public final synchronized boolean a() {
            boolean z4;
            try {
                z4 = this.f10660g;
                if (this.e != null) {
                    this.e.cancel(false);
                }
                this.e = null;
                this.f10660g = false;
            } catch (Throwable th2) {
                throw th2;
            }
            return z4;
        }

        public final synchronized V b() {
            return this.f10659f;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            h hVar = (h) obj;
            if (this.d.equals(hVar.d)) {
                return 0;
            }
            return this.b.get() < hVar.b.get() ? -1 : 1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || h.class != obj.getClass()) {
                return false;
            }
            h hVar = (h) obj;
            if (!this.d.equals(hVar.d)) {
                return false;
            }
            V v2 = this.f10659f;
            if (v2 == null) {
                if (hVar.f10659f != null) {
                    return false;
                }
            } else if (!v2.equals(hVar.f10659f)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            K k10 = this.d;
            int iHashCode = ((k10 == null ? 0 : k10.hashCode()) + 31) * 31;
            V v2 = this.f10659f;
            return iHashCode + (v2 != null ? v2.hashCode() : 0);
        }

        public final String toString() {
            return this.f10659f.toString();
        }
    }

    public c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(e eVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.e = reentrantReadWriteLock.readLock();
        this.f10645f = reentrantReadWriteLock.writeLock();
        if (f10642h == null) {
            synchronized (c.class) {
                try {
                    if (f10642h == null) {
                        f10642h = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1206a("ExpiringMap-Expirer"));
                    }
                } finally {
                }
            }
        }
        eVar.getClass();
        this.f10646g = new f();
        if (eVar.b != null) {
            this.f10643a = new CopyOnWriteArrayList(eVar.b);
        }
        this.d = new AtomicReference<>(eVar.f10651a);
        this.b = new AtomicLong(TimeUnit.NANOSECONDS.convert(eVar.d, eVar.f10652c));
        this.f10644c = eVar.e;
    }

    public static e<Object, Object> a() {
        e<Object, Object> eVar = new e<>();
        eVar.f10651a = Zi.b.b;
        eVar.f10652c = TimeUnit.SECONDS;
        eVar.d = 60L;
        eVar.e = Integer.MAX_VALUE;
        return eVar;
    }

    public final void c(h<K, V> hVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10643a;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((Zi.a) it.next()).a(hVar.d, hVar.b());
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        Lock lock = this.f10645f;
        lock.lock();
        f fVar = this.f10646g;
        try {
            Iterator<h<K, V>> it = fVar.values().iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            fVar.clear();
            lock.unlock();
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.containsKey(obj);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.containsValue(obj);
        } finally {
            lock.unlock();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object obj, Object obj2, Zi.b bVar) {
        V vB;
        this.f10645f.lock();
        try {
            h<K, V> hVar = this.f10646g.get(obj);
            if (hVar == null) {
                h<K, V> hVar2 = new h<>(obj, obj2, this.d, this.b);
                if (this.f10646g.size() >= this.f10644c) {
                    h<K, V> hVarA = this.f10646g.a();
                    this.f10646g.remove(hVarA.d);
                    c(hVarA);
                }
                this.f10646g.put(obj, hVar2);
                if (this.f10646g.size() == 1 || this.f10646g.a().equals(hVar2)) {
                    f(hVar2);
                }
                vB = null;
            } else {
                vB = hVar.b();
                if (!Zi.b.f10640a.equals(bVar) && ((vB == null && obj2 == 0) || (vB != null && vB.equals(obj2)))) {
                    this.f10645f.unlock();
                    return obj2;
                }
                synchronized (hVar) {
                    hVar.f10659f = obj2;
                }
                e(hVar);
            }
            return vB;
        } finally {
            this.f10645f.unlock();
        }
    }

    public final void e(h hVar) {
        Lock lock = this.f10645f;
        lock.lock();
        try {
            boolean zA = hVar.a();
            K k10 = hVar.d;
            f fVar = this.f10646g;
            fVar.getClass();
            fVar.remove(k10);
            hVar.b.set(System.nanoTime() + hVar.f10657a.get());
            fVar.put(k10, hVar);
            if (zA) {
                f(fVar.a());
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return new a();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.equals(obj);
        } finally {
            lock.unlock();
        }
    }

    public final void f(h<K, V> hVar) {
        if (hVar == null || hVar.f10660g) {
            return;
        }
        synchronized (hVar) {
            try {
                if (hVar.f10660g) {
                    return;
                }
                ScheduledFuture<?> scheduledFutureSchedule = f10642h.schedule(new d(new WeakReference(hVar)), hVar.b.get() - System.nanoTime(), TimeUnit.NANOSECONDS);
                synchronized (hVar) {
                    hVar.e = scheduledFutureSchedule;
                    hVar.f10660g = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        Lock lock = this.e;
        lock.lock();
        try {
            h<K, V> hVar = this.f10646g.get(obj);
            if (hVar == null) {
                return null;
            }
            if (Zi.b.f10640a.equals(hVar.f10658c.get())) {
                e(hVar);
            }
            return hVar.b();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.hashCode();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.isEmpty();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return new b();
    }

    @Override // java.util.Map
    public final V put(K k10, V v2) {
        C0671c2.s(k10, "key");
        Zi.b bVar = this.d.get();
        this.b.get();
        return (V) d(k10, v2, bVar);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        C0671c2.s(map, "map");
        this.b.get();
        Zi.b bVar = this.d.get();
        Lock lock = this.f10645f;
        lock.lock();
        try {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                d(entry.getKey(), entry.getValue(), bVar);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final V putIfAbsent(K k10, V v2) {
        C0671c2.s(k10, "key");
        Lock lock = this.f10645f;
        lock.lock();
        f fVar = this.f10646g;
        try {
            if (fVar.containsKey(k10)) {
                return fVar.get(k10).b();
            }
            Zi.b bVar = this.d.get();
            this.b.get();
            return (V) d(k10, v2, bVar);
        } finally {
            lock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final V remove(Object obj) {
        C0671c2.s(obj, "key");
        Lock lock = this.f10645f;
        lock.lock();
        f fVar = this.f10646g;
        try {
            h<K, V> hVarRemove = fVar.remove(obj);
            if (hVarRemove == null) {
                lock.unlock();
                return null;
            }
            if (hVarRemove.a()) {
                f(fVar.a());
            }
            V vB = hVarRemove.b();
            lock.unlock();
            return vB;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final V replace(K k10, V v2) {
        C0671c2.s(k10, "key");
        Lock lock = this.f10645f;
        lock.lock();
        try {
            if (!this.f10646g.containsKey(k10)) {
                lock.unlock();
                return null;
            }
            Zi.b bVar = this.d.get();
            this.b.get();
            return (V) d(k10, v2, bVar);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final int size() {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.size();
        } finally {
            lock.unlock();
        }
    }

    public final String toString() {
        Lock lock = this.e;
        lock.lock();
        try {
            return this.f10646g.toString();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return new C0158c();
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final boolean replace(K k10, V v2, V v10) {
        C0671c2.s(k10, "key");
        Lock lock = this.f10645f;
        lock.lock();
        try {
            h<K, V> hVar = this.f10646g.get(k10);
            if (hVar == null || !hVar.b().equals(v2)) {
                lock.unlock();
                return false;
            }
            Zi.b bVar = this.d.get();
            this.b.get();
            d(k10, v10, bVar);
            lock.unlock();
            return true;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        C0671c2.s(obj, "key");
        Lock lock = this.f10645f;
        lock.lock();
        f fVar = this.f10646g;
        try {
            h<K, V> hVar = fVar.get(obj);
            if (hVar == null || !hVar.b().equals(obj2)) {
                lock.unlock();
                return false;
            }
            fVar.remove(obj);
            if (hVar.a()) {
                f(fVar.a());
            }
            lock.unlock();
            return true;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
