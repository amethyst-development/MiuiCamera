package Lg;

import A.B2;
import A.W;
import Eg.J;
import Jg.s;
import V1.A;
import androidx.work.WorkRequest;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4989h = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4990i = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4991j = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Ja.a f4992k = new Ja.a("NOT_IN_STACK", 1);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4993a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4994c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f4995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s<C0070a> f4996g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: Lg.a$a, reason: collision with other inner class name */
    public final class C0070a extends Thread {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f4997i = AtomicIntegerFieldUpdater.newUpdater(C0070a.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f4998a;
        public final C<g> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f4999c;
        public long d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f5001g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public C0070a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0070a(int i10) {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f4998a = new k();
            this.b = new C<>();
            this.f4999c = b.d;
            this.nextParkedWorker = a.f4992k;
            int iNanoTime = (int) System.nanoTime();
            this.f5000f = iNanoTime == 0 ? 42 : iNanoTime;
            f(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        
            r13 = Lg.k.d.get(r3);
            r0 = Lg.k.f5015c.get(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        
            if (r13 == r0) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
        
            if (Lg.k.e.get(r3) != 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
        
            r0 = r0 - 1;
            r1 = r3.c(r0, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
        
            if (r1 == null) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
        
            r2 = r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final g a(boolean z4) {
            g gVarE;
            g gVarE2;
            a aVar;
            long j10;
            b bVar = this.f4999c;
            b bVar2 = b.f5003a;
            g gVar = null;
            k kVar = this.f4998a;
            a aVar2 = a.this;
            if (bVar != bVar2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = a.f4990i;
                do {
                    aVar = a.this;
                    j10 = atomicLongFieldUpdater.get(aVar);
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        kVar.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.b;
                            g gVar2 = (g) atomicReferenceFieldUpdater.get(kVar);
                            if (gVar2 == null || !gVar2.b) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, gVar2, null)) {
                                if (atomicReferenceFieldUpdater.get(kVar) != gVar2) {
                                    break;
                                }
                            }
                            gVar = gVar2;
                            break loop1;
                        }
                        if (gVar != null) {
                            return gVar;
                        }
                        g gVarD = aVar2.f4995f.d();
                        return gVarD == null ? i(1) : gVarD;
                    }
                } while (!a.f4990i.compareAndSet(aVar, j10, j10 - 4398046511104L));
                this.f4999c = b.f5003a;
            }
            if (z4) {
                boolean z7 = d(aVar2.f4993a * 2) == 0;
                if (z7 && (gVarE2 = e()) != null) {
                    return gVarE2;
                }
                kVar.getClass();
                g gVarB = (g) k.b.getAndSet(kVar, null);
                if (gVarB == null) {
                    gVarB = kVar.b();
                }
                if (gVarB != null) {
                    return gVarB;
                }
                if (!z7 && (gVarE = e()) != null) {
                    return gVarE;
                }
            } else {
                g gVarE3 = e();
                if (gVarE3 != null) {
                    return gVarE3;
                }
            }
            return i(3);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.f5000f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f5000f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i15 & i14 : (Integer.MAX_VALUE & i14) % i10;
        }

        public final g e() {
            int iD = d(2);
            a aVar = a.this;
            if (iD == 0) {
                g gVarD = aVar.e.d();
                return gVarD != null ? gVarD : aVar.f4995f.d();
            }
            g gVarD2 = aVar.f4995f.d();
            return gVarD2 != null ? gVarD2 : aVar.e.d();
        }

        public final void f(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(b bVar) {
            b bVar2 = this.f4999c;
            boolean z4 = bVar2 == b.f5003a;
            if (z4) {
                a.f4990i.addAndGet(a.this, 4398046511104L);
            }
            if (bVar2 != bVar) {
                this.f4999c = bVar;
            }
            return z4;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x006a */
        /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1, types: [Lg.g, T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [Lg.g] */
        /* JADX WARN: Type inference failed for: r7v9, types: [Lg.g] */
        public final g i(int i10) {
            T tC;
            long j10;
            long j11;
            AtomicLongFieldUpdater atomicLongFieldUpdater = a.f4990i;
            a aVar = a.this;
            int i11 = (int) (atomicLongFieldUpdater.get(aVar) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iD = d(i11);
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iD++;
                if (iD > i11) {
                    iD = 1;
                }
                C0070a c0070aB = aVar.f4996g.b(iD);
                if (c0070aB != null && c0070aB != this) {
                    k kVar = c0070aB.f4998a;
                    if (i10 == 3) {
                        tC = kVar.b();
                    } else {
                        kVar.getClass();
                        int i13 = k.d.get(kVar);
                        int i14 = k.f5015c.get(kVar);
                        boolean z4 = i10 == 1;
                        while (i13 != i14 && (!z4 || k.e.get(kVar) != 0)) {
                            int i15 = i13 + 1;
                            tC = kVar.c(i13, z4);
                            if (tC != 0) {
                                break;
                            }
                            i13 = i15;
                        }
                        tC = 0;
                    }
                    C<g> c6 = this.b;
                    if (tC != 0) {
                        c6.f23410a = tC;
                        j11 = -1;
                    } else {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.b;
                            ?? r13 = (g) atomicReferenceFieldUpdater.get(kVar);
                            j10 = -2;
                            if (r13 == 0) {
                                break;
                            }
                            if (((r13.b ? 1 : 2) & i10) != 0) {
                                i.f5013f.getClass();
                                long jNanoTime = System.nanoTime() - r13.f5009a;
                                long j12 = i.b;
                                if (jNanoTime >= j12) {
                                    while (!atomicReferenceFieldUpdater.compareAndSet(kVar, r13, null)) {
                                        if (atomicReferenceFieldUpdater.get(kVar) != r13) {
                                            break;
                                        }
                                    }
                                    c6.f23410a = r13;
                                    j10 = -1;
                                    break;
                                }
                                j10 = j12 - jNanoTime;
                                break;
                            }
                            break;
                        }
                        j11 = j10;
                    }
                    if (j11 == -1) {
                        g gVar = c6.f23410a;
                        c6.f23410a = null;
                        return gVar;
                    }
                    if (j11 > 0) {
                        jMin = Math.min(jMin, j11);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
            boolean z4;
            boolean z7 = false;
            loop0: while (true) {
                boolean z10 = z7;
                while (true) {
                    a aVar = a.this;
                    aVar.getClass();
                    if (a.f4991j.get(aVar) == 0) {
                        b bVar = this.f4999c;
                        b bVar2 = b.e;
                        if (bVar == bVar2) {
                            break loop0;
                        }
                        g gVarA = a(this.f5001g);
                        long j10 = -2097152;
                        if (gVarA != null) {
                            this.e = 0L;
                            this.d = 0L;
                            if (this.f4999c == b.f5004c) {
                                this.f4999c = b.b;
                            }
                            boolean z11 = gVarA.b;
                            a aVar2 = a.this;
                            if (z11) {
                                if (h(b.b) && !aVar2.f() && !aVar2.e(a.f4990i.get(aVar2))) {
                                    aVar2.f();
                                }
                                aVar2.getClass();
                                try {
                                    gVarA.run();
                                } catch (Throwable th2) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                                }
                                a.f4990i.addAndGet(aVar2, -2097152L);
                                if (this.f4999c != bVar2) {
                                    this.f4999c = b.d;
                                }
                            } else {
                                aVar2.getClass();
                                try {
                                    gVarA.run();
                                } catch (Throwable th3) {
                                    Thread threadCurrentThread2 = Thread.currentThread();
                                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th3);
                                }
                            }
                        } else {
                            this.f5001g = z7;
                            if (this.e == 0) {
                                Object obj = this.nextParkedWorker;
                                Ja.a aVar3 = a.f4992k;
                                if (obj != aVar3 ? true : z7) {
                                    f4997i.set(this, -1);
                                    while (this.nextParkedWorker != a.f4992k) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f4997i;
                                        if (atomicIntegerFieldUpdater2.get(this) != -1) {
                                            break;
                                        }
                                        a aVar4 = a.this;
                                        aVar4.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = a.f4991j;
                                        if (atomicIntegerFieldUpdater3.get(aVar4) != 0) {
                                            break;
                                        }
                                        b bVar3 = this.f4999c;
                                        b bVar4 = b.e;
                                        if (bVar3 == bVar4) {
                                            break;
                                        }
                                        h(b.f5004c);
                                        Thread.interrupted();
                                        if (this.d == 0) {
                                            atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                            this.d = System.nanoTime() + a.this.f4994c;
                                        } else {
                                            atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                        }
                                        LockSupport.parkNanos(a.this.f4994c);
                                        if (System.nanoTime() - this.d >= 0) {
                                            this.d = 0L;
                                            a aVar5 = a.this;
                                            synchronized (aVar5.f4996g) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater3.get(aVar5) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = a.f4990i;
                                                        if (((int) (atomicLongFieldUpdater.get(aVar5) & 2097151)) > aVar5.f4993a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i10 = this.indexInArray;
                                                            z4 = false;
                                                            f(0);
                                                            aVar5.d(this, i10, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(aVar5) & 2097151);
                                                            if (andDecrement != i10) {
                                                                C0070a c0070aB = aVar5.f4996g.b(andDecrement);
                                                                l.c(c0070aB);
                                                                C0070a c0070a = c0070aB;
                                                                aVar5.f4996g.c(i10, c0070a);
                                                                c0070a.f(i10);
                                                                aVar5.d(c0070a, andDecrement, i10);
                                                            }
                                                            aVar5.f4996g.c(andDecrement, null);
                                                            We.s sVar = We.s.f9920a;
                                                            this.f4999c = bVar4;
                                                        }
                                                    }
                                                    z4 = false;
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                        } else {
                                            z4 = false;
                                        }
                                        z7 = z4;
                                    }
                                } else {
                                    a aVar6 = a.this;
                                    aVar6.getClass();
                                    if (this.nextParkedWorker == aVar3) {
                                        while (true) {
                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = a.f4989h;
                                            long j11 = atomicLongFieldUpdater2.get(aVar6);
                                            int i11 = this.indexInArray;
                                            this.nextParkedWorker = aVar6.f4996g.b((int) (j11 & 2097151));
                                            if (atomicLongFieldUpdater2.compareAndSet(aVar6, j11, ((2097152 + j11) & j10) | ((long) i11))) {
                                                break;
                                            } else {
                                                j10 = -2097152;
                                            }
                                        }
                                    }
                                }
                                z7 = z7;
                            } else {
                                if (z10) {
                                    h(b.f5004c);
                                    Thread.interrupted();
                                    LockSupport.parkNanos(this.e);
                                    this.e = 0L;
                                    break;
                                }
                                z10 = true;
                            }
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(b.e);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5003a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f5004c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ b[] f5005f;

        static {
            b bVar = new b("CPU_ACQUIRED", 0);
            f5003a = bVar;
            b bVar2 = new b("BLOCKING", 1);
            b = bVar2;
            b bVar3 = new b("PARKING", 2);
            f5004c = bVar3;
            b bVar4 = new b("DORMANT", 3);
            d = bVar4;
            b bVar5 = new b("TERMINATED", 4);
            e = bVar5;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
            f5005f = bVarArr;
            Jg.i.l(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f5005f.clone();
        }
    }

    public a(int i10, int i11, String str, long j10) {
        this.f4993a = i10;
        this.b = i11;
        this.f4994c = j10;
        this.d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(K2.j.g(i10, "Core pool size ", " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(B2.e(i11, i10, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(K2.j.g(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(A.d(j10, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.e = new d();
        this.f4995f = new d();
        this.f4996g = new s<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void c(a aVar, Runnable runnable, boolean z4, int i10) {
        if ((i10 & 4) != 0) {
            z4 = false;
        }
        aVar.b(runnable, false, z4);
    }

    public final int a() {
        synchronized (this.f4996g) {
            try {
                if (f4991j.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4990i;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f4993a) {
                    return 0;
                }
                if (i10 >= this.b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f4996g.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C0070a c0070a = new C0070a(i12);
                this.f4996g.c(i12, c0070a);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                c0070a.start();
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(Runnable runnable, boolean z4, boolean z7) {
        g hVar;
        b bVar;
        i.f5013f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof g) {
            hVar = (g) runnable;
            hVar.f5009a = jNanoTime;
            hVar.b = z4;
        } else {
            hVar = new h(runnable, jNanoTime, z4);
        }
        boolean z10 = hVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4990i;
        long jAddAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C0070a c0070a = threadCurrentThread instanceof C0070a ? (C0070a) threadCurrentThread : null;
        if (c0070a == null || !l.a(a.this, this)) {
            c0070a = null;
        }
        if (c0070a != null && (bVar = c0070a.f4999c) != b.e && (hVar.b || bVar != b.b)) {
            c0070a.f5001g = true;
            k kVar = c0070a.f4998a;
            if (z7) {
                hVar = kVar.a(hVar);
            } else {
                kVar.getClass();
                g gVar = (g) k.b.getAndSet(kVar, hVar);
                hVar = gVar == null ? null : kVar.a(gVar);
            }
        }
        if (hVar != null) {
            if (!(hVar.b ? this.f4995f.a(hVar) : this.e.a(hVar))) {
                throw new RejectedExecutionException(W.h(new StringBuilder(), this.d, " was terminated"));
            }
        }
        boolean z11 = z7 && c0070a != null;
        if (z10) {
            if (z11 || f() || e(jAddAndGet)) {
                return;
            }
            f();
            return;
        }
        if (z11 || f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws InterruptedException {
        int i10;
        g gVarD;
        if (f4991j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C0070a c0070a = threadCurrentThread instanceof C0070a ? (C0070a) threadCurrentThread : null;
            if (c0070a == null || !l.a(a.this, this)) {
                c0070a = null;
            }
            synchronized (this.f4996g) {
                i10 = (int) (f4990i.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    C0070a c0070aB = this.f4996g.b(i11);
                    l.c(c0070aB);
                    C0070a c0070a2 = c0070aB;
                    if (c0070a2 != c0070a) {
                        while (c0070a2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c0070a2);
                            c0070a2.join(WorkRequest.MIN_BACKOFF_MILLIS);
                        }
                        k kVar = c0070a2.f4998a;
                        d dVar = this.f4995f;
                        kVar.getClass();
                        g gVar = (g) k.b.getAndSet(kVar, null);
                        if (gVar != null) {
                            dVar.a(gVar);
                        }
                        while (true) {
                            g gVarB = kVar.b();
                            if (gVarB == null) {
                                break;
                            } else {
                                dVar.a(gVarB);
                            }
                        }
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f4995f.b();
            this.e.b();
            while (true) {
                if (c0070a == null) {
                    gVarD = this.e.d();
                    if (gVarD == null && (gVarD = this.f4995f.d()) == null) {
                        break;
                    }
                } else {
                    gVarD = c0070a.a(true);
                    if (gVarD == null) {
                    }
                }
                try {
                    gVarD.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (c0070a != null) {
                c0070a.h(b.e);
            }
            f4989h.set(this, 0L);
            f4990i.set(this, 0L);
        }
    }

    public final void d(C0070a c0070a, int i10, int i11) {
        while (true) {
            long j10 = f4989h.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object objC = c0070a.c();
                    while (true) {
                        if (objC == f4992k) {
                            i12 = -1;
                            break;
                        }
                        if (objC == null) {
                            i12 = 0;
                            break;
                        }
                        C0070a c0070a2 = (C0070a) objC;
                        int iB = c0070a2.b();
                        if (iB != 0) {
                            i12 = iB;
                            break;
                        }
                        objC = c0070a2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                if (f4989h.compareAndSet(this, j10, ((long) i12) | j11)) {
                    return;
                }
            }
        }
    }

    public final boolean e(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f4993a;
        if (i10 < i11) {
            int iA = a();
            if (iA == 1 && i11 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, false, 6);
    }

    public final boolean f() {
        Ja.a aVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4989h;
            long j10 = atomicLongFieldUpdater.get(this);
            C0070a c0070aB = this.f4996g.b((int) (2097151 & j10));
            if (c0070aB == null) {
                c0070aB = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object objC = c0070aB.c();
                while (true) {
                    aVar = f4992k;
                    if (objC == aVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    C0070a c0070a = (C0070a) objC;
                    iB = c0070a.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = c0070a.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j10, j11 | ((long) iB))) {
                    c0070aB.g(aVar);
                }
            }
            if (c0070aB == null) {
                return false;
            }
            if (C0070a.f4997i.compareAndSet(c0070aB, -1, 0)) {
                LockSupport.unpark(c0070aB);
                return true;
            }
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v6, 100 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v6, 98 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v6, 99 */
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        s<C0070a> sVar = this.f4996g;
        int iA = sVar.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            C0070a c0070aB = sVar.b(i15);
            if (c0070aB != null) {
                k kVar = c0070aB.f4998a;
                kVar.getClass();
                int i16 = k.b.get(kVar) != null ? (k.f5015c.get(kVar) - k.d.get(kVar)) + 1 : k.f5015c.get(kVar) - k.d.get(kVar);
                int iOrdinal = c0070aB.f4999c.ordinal();
                if (iOrdinal == 0) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 1) {
                    i11++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('b');
                    arrayList.add(sb3.toString());
                } else if (iOrdinal == 2) {
                    i12++;
                } else if (iOrdinal == 3) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new We.h();
                    }
                    i14++;
                }
            }
        }
        long j10 = f4990i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.d);
        sb5.append('@');
        sb5.append(J.c(this));
        sb5.append("[Pool Size {core = ");
        int i17 = this.f4993a;
        sb5.append(i17);
        sb5.append(", max = ");
        androidx.concurrent.futures.a.h(sb5, this.b, "}, Worker States {CPU = ", i10, ", blocking = ");
        androidx.concurrent.futures.a.h(sb5, i11, ", parked = ", i12, ", dormant = ");
        androidx.concurrent.futures.a.h(sb5, i13, ", terminated = ", i14, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f4995f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i17 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
