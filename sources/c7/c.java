package c7;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class c<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f11691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f11692p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f11693a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c7.b<h<K, V>> f11694c;
    public final AtomicLong d;
    public final AtomicLong e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f11695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedQueue f11696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLongArray f11697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLongArray f11698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReferenceArray<h<K, V>> f11699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference<EnumC0194c> f11700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient g f11701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient l f11702m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient e f11703n;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h<K, V> f11704a;

        public a(h hVar) {
            this.f11704a = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            AtomicLong atomicLong = cVar.d;
            atomicLong.lazySet(atomicLong.get() + ((long) 1));
            h<K, V> hVar = this.f11704a;
            if (((m) hVar.get()).a()) {
                cVar.f11694c.offerLast(hVar);
                cVar.e();
            }
        }
    }

    public static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11705a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f11706c;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: c7.c$c, reason: collision with other inner class name */
    public static abstract class EnumC0194c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11707a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0195c f11708c;
        public static final /* synthetic */ EnumC0194c[] d;

        /* JADX INFO: renamed from: c7.c$c$a */
        public enum a extends EnumC0194c {
            public a() {
                super("IDLE", 0);
            }

            @Override // c7.c.EnumC0194c
            public final boolean a(boolean z4) {
                return !z4;
            }
        }

        /* JADX INFO: renamed from: c7.c$c$b */
        public enum b extends EnumC0194c {
            public b() {
                super("REQUIRED", 1);
            }

            @Override // c7.c.EnumC0194c
            public final boolean a(boolean z4) {
                return true;
            }
        }

        /* JADX INFO: renamed from: c7.c$c$c, reason: collision with other inner class name */
        public enum C0195c extends EnumC0194c {
            public C0195c() {
                super("PROCESSING", 2);
            }

            @Override // c7.c.EnumC0194c
            public final boolean a(boolean z4) {
                return false;
            }
        }

        static {
            a aVar = new a();
            f11707a = aVar;
            b bVar = new b();
            b = bVar;
            C0195c c0195c = new C0195c();
            f11708c = c0195c;
            d = new EnumC0194c[]{aVar, bVar, c0195c};
        }

        public EnumC0194c() {
            throw null;
        }

        public static EnumC0194c valueOf(String str) {
            return (EnumC0194c) Enum.valueOf(EnumC0194c.class, str);
        }

        public static EnumC0194c[] values() {
            return (EnumC0194c[]) d.clone();
        }

        public abstract boolean a(boolean z4);
    }

    public final class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<h<K, V>> f11709a;
        public h<K, V> b;

        public d() {
            this.f11709a = c.this.f11693a.values().iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11709a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.b = this.f11709a.next();
            return new n(this.b);
        }

        @Override // java.util.Iterator
        public final void remove() {
            h<K, V> hVar = this.b;
            boolean z4 = hVar != null;
            int i10 = c.f11691o;
            if (!z4) {
                throw new IllegalStateException();
            }
            c.this.remove(hVar.f11715a);
            this.b = null;
        }
    }

    public final class e extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f11711a;

        public e() {
            this.f11711a = c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException("ConcurrentLinkedHashMap does not allow add to be called on entrySet()");
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.f11711a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            h hVar = (h) this.f11711a.f11693a.get(entry.getKey());
            return hVar != null && hVar.d().equals(entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f11711a.remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f11711a.f11693a.size();
        }
    }

    public final class f implements Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<K> f11712a;
        public K b;

        public f() {
            this.f11712a = c.this.f11693a.keySet().iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11712a.hasNext();
        }

        @Override // java.util.Iterator
        public final K next() {
            K next = this.f11712a.next();
            this.b = next;
            return next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            K k10 = this.b;
            boolean z4 = k10 != null;
            int i10 = c.f11691o;
            if (!z4) {
                throw new IllegalStateException();
            }
            c.this.remove(k10);
            this.b = null;
        }
    }

    public final class g extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f11714a;

        public g() {
            this.f11714a = c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.f11714a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return c.this.f11693a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return this.f11714a.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f11714a.f11693a.size();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return this.f11714a.f11693a.keySet().toArray();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) this.f11714a.f11693a.keySet().toArray(tArr);
        }
    }

    public static final class h<K, V> extends AtomicReference<m<V>> implements InterfaceC1428a<h<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f11715a;
        public h<K, V> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h<K, V> f11716c;

        public h(K k10, m<V> mVar) {
            super(mVar);
            this.f11715a = k10;
        }

        @Override // c7.InterfaceC1428a
        public final void a(InterfaceC1428a interfaceC1428a) {
            this.f11716c = (h) interfaceC1428a;
        }

        @Override // c7.InterfaceC1428a
        public final h b() {
            return this.b;
        }

        @Override // c7.InterfaceC1428a
        public final void c(InterfaceC1428a interfaceC1428a) {
            this.b = (h) interfaceC1428a;
        }

        public final V d() {
            return ((m) get()).b;
        }

        @Override // c7.InterfaceC1428a
        public final h getNext() {
            return this.f11716c;
        }
    }

    public final class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h<K, V> f11717a;

        public i(h<K, V> hVar) {
            this.f11717a = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            c7.b<h<K, V>> bVar = cVar.f11694c;
            h<K, V> hVar = this.f11717a;
            if (bVar.c(hVar)) {
                h<K, V> hVarB = hVar.b();
                h<K, V> next = hVar.getNext();
                if (hVarB == null) {
                    bVar.f11689a = next;
                } else {
                    hVarB.f11716c = next;
                    hVar.c(null);
                }
                if (next == null) {
                    bVar.b = hVarB;
                } else {
                    next.b = hVarB;
                    hVar.a(null);
                }
            }
            cVar.f(hVar);
        }
    }

    public final class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11718a;
        public final h<K, V> b;

        public j(h<K, V> hVar, int i10) {
            this.f11718a = i10;
            this.b = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            AtomicLong atomicLong = cVar.d;
            atomicLong.lazySet(atomicLong.get() + ((long) this.f11718a));
            h<K, V> hVar = this.b;
            c7.b<h<K, V>> bVar = cVar.f11694c;
            if (bVar.c(hVar) && hVar != bVar.b) {
                h<K, V> hVarB = hVar.b();
                h<K, V> next = hVar.getNext();
                if (hVarB == null) {
                    bVar.f11689a = next;
                } else {
                    hVarB.f11716c = next;
                    hVar.c(null);
                }
                if (next == null) {
                    bVar.b = hVarB;
                } else {
                    next.b = hVarB;
                    hVar.a(null);
                }
                E e = bVar.b;
                bVar.b = hVar;
                if (e == 0) {
                    bVar.f11689a = hVar;
                } else {
                    e.a(hVar);
                    hVar.c(e);
                }
            }
            cVar.e();
        }
    }

    public final class k implements Iterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<h<K, V>> f11720a;
        public h<K, V> b;

        public k() {
            this.f11720a = c.this.f11693a.values().iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11720a.hasNext();
        }

        @Override // java.util.Iterator
        public final V next() {
            h<K, V> next = this.f11720a.next();
            this.b = next;
            return next.d();
        }

        @Override // java.util.Iterator
        public final void remove() {
            h<K, V> hVar = this.b;
            boolean z4 = hVar != null;
            int i10 = c.f11691o;
            if (!z4) {
                throw new IllegalStateException();
            }
            c.this.remove(hVar.f11715a);
            this.b = null;
        }
    }

    public final class l extends AbstractCollection<V> {
        public l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return c.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return c.this.f11693a.size();
        }
    }

    public static final class m<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11723a;
        public final V b;

        public m(V v2, int i10) {
            this.f11723a = i10;
            this.b = v2;
        }

        public final boolean a() {
            return this.f11723a > 0;
        }
    }

    public final class n extends AbstractMap.SimpleEntry<K, V> {
        public n(h<K, V> hVar) {
            super(hVar.f11715a, hVar.d());
        }

        @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
        public final V setValue(V v2) {
            c.this.g(getKey(), v2, false);
            return (V) super.setValue(v2);
        }
    }

    static {
        int iMin = Math.min(4, 1 << (32 - Integer.numberOfLeadingZeros(Runtime.getRuntime().availableProcessors() - 1)));
        f11691o = iMin;
        f11692p = iMin - 1;
    }

    public c(b bVar) {
        int i10 = bVar.f11705a;
        this.e = new AtomicLong(Math.min(bVar.f11706c, 9223372034707292160L));
        this.f11693a = new ConcurrentHashMap(bVar.b, 0.75f, i10);
        this.f11695f = new ReentrantLock();
        this.d = new AtomicLong();
        this.f11694c = new c7.b<>();
        this.f11696g = new ConcurrentLinkedQueue();
        this.f11700k = new AtomicReference<>(EnumC0194c.f11707a);
        int i11 = f11691o;
        this.b = new long[i11];
        this.f11697h = new AtomicLongArray(i11);
        this.f11698i = new AtomicLongArray(i11);
        this.f11699j = new AtomicReferenceArray<>(i11 * 16);
    }

    public final void a(h<K, V> hVar) {
        int id2 = ((int) Thread.currentThread().getId()) & f11692p;
        AtomicLongArray atomicLongArray = this.f11697h;
        long j10 = atomicLongArray.get(id2);
        atomicLongArray.lazySet(id2, 1 + j10);
        this.f11699j.lazySet((id2 * 16) + ((int) (15 & j10)), hVar);
        if (this.f11700k.get().a(j10 - this.f11698i.get(id2) < 4)) {
            h();
        }
    }

    public final void c(Runnable runnable) {
        this.f11696g.add(runnable);
        this.f11700k.lazySet(EnumC0194c.b);
        h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        ReentrantLock reentrantLock = this.f11695f;
        reentrantLock.lock();
        while (true) {
            try {
                h<K, V> hVar = (h) this.f11694c.pollFirst();
                if (hVar == null) {
                    break;
                }
                this.f11693a.remove(hVar.f11715a, hVar);
                f(hVar);
            } finally {
                reentrantLock.unlock();
            }
        }
        int i10 = 0;
        while (true) {
            AtomicReferenceArray<h<K, V>> atomicReferenceArray = this.f11699j;
            if (i10 >= atomicReferenceArray.length()) {
                break;
            }
            atomicReferenceArray.lazySet(i10, null);
            i10++;
        }
        while (true) {
            Runnable runnable = (Runnable) this.f11696g.poll();
            if (runnable == null) {
                return;
            } else {
                runnable.run();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11693a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        obj.getClass();
        Iterator<V> it = this.f11693a.values().iterator();
        while (it.hasNext()) {
            if (((h) it.next()).d().equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        int i10;
        Runnable runnable;
        int id2 = (int) Thread.currentThread().getId();
        int i11 = f11691o + id2;
        while (true) {
            i10 = 0;
            if (id2 >= i11) {
                break;
            }
            int i12 = f11692p & id2;
            long j10 = this.f11697h.get(i12);
            while (i10 < 8) {
                long[] jArr = this.b;
                int i13 = (i12 * 16) + ((int) (jArr[i12] & 15));
                AtomicReferenceArray<h<K, V>> atomicReferenceArray = this.f11699j;
                h<K, V> hVar = atomicReferenceArray.get(i13);
                if (hVar == null) {
                    break;
                }
                atomicReferenceArray.lazySet(i13, null);
                c7.b<h<K, V>> bVar = this.f11694c;
                if (bVar.c(hVar) && hVar != bVar.b) {
                    h<K, V> hVarB = hVar.b();
                    h<K, V> next = hVar.getNext();
                    if (hVarB == null) {
                        bVar.f11689a = next;
                    } else {
                        hVarB.f11716c = next;
                        hVar.c(null);
                    }
                    if (next == null) {
                        bVar.b = hVarB;
                    } else {
                        next.b = hVarB;
                        hVar.a(null);
                    }
                    E e2 = bVar.b;
                    bVar.b = hVar;
                    if (e2 == 0) {
                        bVar.f11689a = hVar;
                    } else {
                        e2.a(hVar);
                        hVar.c(e2);
                    }
                }
                jArr[i12] = jArr[i12] + 1;
                i10++;
            }
            this.f11698i.lazySet(i12, j10);
            id2++;
        }
        while (i10 < 16 && (runnable = (Runnable) this.f11696g.poll()) != null) {
            runnable.run();
            i10++;
        }
    }

    public final void e() {
        h<K, V> hVar;
        while (this.d.get() > this.e.get() && (hVar = (h) this.f11694c.pollFirst()) != null) {
            this.f11693a.remove(hVar.f11715a, hVar);
            f(hVar);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        e eVar = this.f11703n;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f11703n = eVar2;
        return eVar2;
    }

    public final void f(h<K, V> hVar) {
        m mVar;
        do {
            mVar = (m) hVar.get();
        } while (!hVar.compareAndSet(mVar, new m(mVar.b, 0)));
        AtomicLong atomicLong = this.d;
        atomicLong.lazySet(atomicLong.get() - ((long) Math.abs(mVar.f11723a)));
    }

    public final V g(K k10, V v2, boolean z4) {
        m mVar;
        k10.getClass();
        v2.getClass();
        m mVar2 = new m(v2, 1);
        h hVar = new h(k10, mVar2);
        while (true) {
            h<K, V> hVar2 = (h) this.f11693a.putIfAbsent(hVar.f11715a, hVar);
            if (hVar2 == null) {
                c(new a(hVar));
                return null;
            }
            if (z4) {
                a(hVar2);
                return hVar2.d();
            }
            do {
                mVar = (m) hVar2.get();
                if (!mVar.a()) {
                    break;
                }
            } while (!hVar2.compareAndSet(mVar, mVar2));
            int i10 = 1 - mVar.f11723a;
            if (i10 == 0) {
                a(hVar2);
            } else {
                c(new j(hVar2, i10));
            }
            return mVar.b;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        h<K, V> hVar = (h) this.f11693a.get(obj);
        if (hVar == null) {
            return null;
        }
        a(hVar);
        return hVar.d();
    }

    public final void h() {
        EnumC0194c.a aVar = EnumC0194c.f11707a;
        EnumC0194c.C0195c c0195c = EnumC0194c.f11708c;
        AtomicReference<EnumC0194c> atomicReference = this.f11700k;
        ReentrantLock reentrantLock = this.f11695f;
        if (reentrantLock.tryLock()) {
            try {
                atomicReference.lazySet(c0195c);
                d();
                while (!atomicReference.compareAndSet(c0195c, aVar) && atomicReference.get() == c0195c) {
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                while (!atomicReference.compareAndSet(c0195c, aVar) && atomicReference.get() == c0195c) {
                }
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f11693a.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        g gVar = this.f11701l;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g();
        this.f11701l = gVar2;
        return gVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v2) {
        return g(k10, v2, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V putIfAbsent(K k10, V v2) {
        return g(k10, v2, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m mVar;
        h hVar = (h) this.f11693a.remove(obj);
        if (hVar == null) {
            return null;
        }
        do {
            mVar = (m) hVar.get();
            if (!mVar.a()) {
                break;
            }
        } while (!hVar.compareAndSet(mVar, new m(mVar.b, -mVar.f11723a)));
        c(new i(hVar));
        return (V) hVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V replace(K k10, V v2) {
        m mVar;
        k10.getClass();
        v2.getClass();
        m mVar2 = new m(v2, 1);
        h<K, V> hVar = (h) this.f11693a.get(k10);
        if (hVar == null) {
            return null;
        }
        do {
            mVar = (m) hVar.get();
            if (!mVar.a()) {
                return null;
            }
        } while (!hVar.compareAndSet(mVar, mVar2));
        int i10 = 1 - mVar.f11723a;
        if (i10 == 0) {
            a(hVar);
        } else {
            c(new j(hVar, i10));
        }
        return mVar.b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f11693a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        l lVar = this.f11702m;
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l();
        this.f11702m = lVar2;
        return lVar2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        boolean zCompareAndSet;
        ConcurrentHashMap concurrentHashMap = this.f11693a;
        h hVar = (h) concurrentHashMap.get(obj);
        if (hVar != null && obj2 != null) {
            m mVar = (m) hVar.get();
            while (true) {
                V v2 = mVar.b;
                if (obj2 != v2 && !v2.equals(obj2)) {
                    break;
                }
                if (mVar.a()) {
                    zCompareAndSet = hVar.compareAndSet(mVar, new m(mVar.b, -mVar.f11723a));
                } else {
                    zCompareAndSet = false;
                }
                if (zCompareAndSet) {
                    if (concurrentHashMap.remove(obj, hVar)) {
                        c(new i(hVar));
                        return true;
                    }
                } else {
                    mVar = (m) hVar.get();
                    if (!mVar.a()) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k10, V v2, V v10) {
        m mVar;
        V v11;
        k10.getClass();
        v2.getClass();
        v10.getClass();
        m mVar2 = new m(v10, 1);
        h<K, V> hVar = (h) this.f11693a.get(k10);
        if (hVar == null) {
            return false;
        }
        do {
            mVar = (m) hVar.get();
            if (!mVar.a() || (v2 != (v11 = mVar.b) && !v11.equals(v2))) {
                return false;
            }
        } while (!hVar.compareAndSet(mVar, mVar2));
        int i10 = 1 - mVar.f11723a;
        if (i10 == 0) {
            a(hVar);
        } else {
            c(new j(hVar, i10));
        }
        return true;
    }
}
