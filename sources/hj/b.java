package hj;

import ij.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public final class b<T> implements a<Long, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<Reference<T>> f22513a;
    public final ReentrantLock b;

    public b() {
        c<Reference<T>> cVar = new c<>();
        cVar.b = 16;
        cVar.f22814c = 21;
        cVar.f22813a = new c.a[16];
        this.f22513a = cVar;
        this.b = new ReentrantLock();
    }

    @Override // hj.a
    public final void a(int i10) {
        this.f22513a.c((i10 * 5) / 3);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // hj.a
    public final void b(Long l8, Object obj) {
        this.f22513a.b(l8.longValue(), new WeakReference(obj));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // hj.a
    public final Object c(Long l8) {
        Reference<T> referenceA = this.f22513a.a(l8.longValue());
        if (referenceA != null) {
            return referenceA.get();
        }
        return null;
    }

    @Override // hj.a
    public final void clear() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            c<Reference<T>> cVar = this.f22513a;
            cVar.d = 0;
            Arrays.fill(cVar.f22813a, (Object) null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final T d(long j10) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Reference<T> referenceA = this.f22513a.a(j10);
            if (referenceA != null) {
                return referenceA.get();
            }
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(long j10, T t10) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.f22513a.b(j10, new WeakReference(t10));
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // hj.a
    public final Object get(Long l8) {
        return d(l8.longValue());
    }

    @Override // hj.a
    public final void lock() {
        this.b.lock();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // hj.a
    public final void put(Long l8, Object obj) {
        e(l8.longValue(), obj);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r8.d--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        r8.f22813a[r9] = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r4.f22816c = r5;
     */
    @Override // hj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void remove(Long l8) {
        Long l10 = l8;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            c<Reference<T>> cVar = this.f22513a;
            long jLongValue = l10.longValue();
            int i10 = ((((int) (jLongValue >>> 32)) ^ ((int) jLongValue)) & Integer.MAX_VALUE) % cVar.b;
            c.a aVar = cVar.f22813a[i10];
            c.a aVar2 = null;
            while (true) {
                if (aVar == null) {
                    break;
                }
                c.a<T> aVar3 = aVar.f22816c;
                if (aVar.f22815a == jLongValue) {
                    break;
                }
                aVar2 = aVar;
                aVar = aVar3;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hj.a
    public final void unlock() {
        this.b.unlock();
    }
}
