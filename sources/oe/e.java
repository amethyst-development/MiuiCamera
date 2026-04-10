package oe;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import ie.C2772a;
import ie.C2773b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;
import ke.C2849a;
import le.EnumC2904a;
import le.EnumC2905b;
import ne.C3038b;
import oe.d;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends je.b implements Comparable<e> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadPoolExecutor f27234j = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new je.c("OkDownload Block"));
    public final C2772a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27235c;

    @NonNull
    public final ArrayList<f> d;

    @Nullable
    public volatile d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f27236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f27237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Thread f27238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ke.g f27239i;

    public e() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(C2772a c2772a, @NonNull ke.g gVar) {
        ArrayList<f> arrayList = new ArrayList<>();
        super("download call: " + c2772a.b);
        this.b = c2772a;
        this.f27235c = true;
        this.d = arrayList;
        this.f27239i = gVar;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0068 A[EDGE_INSN: B:235:0x0068->B:10:0x0068 BREAK  A[LOOP:0: B:7:0x0040->B:238:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[LOOP:0: B:7:0x0040->B:238:?, LOOP_END, SYNTHETIC] */
    @Override // je.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() throws InterruptedException {
        EnumC2904a enumC2904a;
        IOException iOException;
        AtomicInteger atomicInteger;
        boolean z4;
        int i10;
        ArrayList arrayList;
        ke.g gVar;
        ke.c cVarF;
        String str;
        this.f27238h = Thread.currentThread();
        C2773b c2773bA = C2773b.a();
        Ja.a aVar = c2773bA.f22770f;
        C2772a c2772a = this.b;
        this.f27239i.h(c2772a.b);
        C3038b.a aVar2 = C2773b.a().b.f26779a;
        aVar2.getClass();
        int i11 = c2772a.b;
        C2773b.a().getClass();
        if (c2772a.f22747k) {
            aVar2.f26780a.post(new ne.d(c2772a));
        } else {
            c2772a.f22749m.k(c2772a);
        }
        int i12 = 0;
        while (true) {
            if (this.b.f22741c.length() <= 0) {
                this.e = new d.a(new IOException("unexpected url: " + this.b.f22741c));
                break;
            }
            if (this.f27236f) {
                break;
            }
            try {
                ke.c cVarI = this.f27239i.get(this.b.b);
                if (cVarI == null) {
                    cVarI = this.f27239i.i(this.b);
                }
                this.b.e = cVarI;
                if (this.f27236f) {
                    break;
                }
                C2773b.a().f22770f.getClass();
                d dVar = new d(new qe.e(this.b, cVarI, this.f27239i));
                this.e = dVar;
                C3109b c3109b = new C3109b(this.b, cVarI);
                try {
                    c3109b.a();
                    C2772a c2772a2 = this.b;
                    dVar.f27228a = c2772a2.f22756t;
                    qe.c cVar = (qe.c) aVar.b;
                    String absolutePath = c2772a2.j().getAbsolutePath();
                    synchronized (cVar.f27725a) {
                        atomicInteger = (AtomicInteger) cVar.f27725a.get(absolutePath);
                    }
                    if (atomicInteger != null && atomicInteger.get() > 0) {
                        synchronized (cVar.b) {
                            cVar.b.put(absolutePath, Thread.currentThread());
                        }
                        while (atomicInteger.get() > 0) {
                            LockSupport.park(Long.valueOf(qe.c.f27724c));
                        }
                    }
                    g gVar2 = C2773b.a().f22771g;
                    C2772a c2772a3 = this.b;
                    long j10 = c3109b.d;
                    gVar2.getClass();
                    if (c2772a3.f22751o && (cVarF = (gVar = C2773b.a().f22769c).f(c2772a3, cVarI)) != null) {
                        gVar.remove(cVarF.f23324a);
                        long jE = cVarF.e();
                        C2773b.a().f22771g.getClass();
                        if (jE > 10240 && (((str = cVarF.f23325c) == null || str.equals(cVarI.f23325c)) && cVarF.d() == j10 && cVarF.c() != null && cVarF.c().exists())) {
                            ArrayList arrayList2 = cVarI.f23327g;
                            arrayList2.clear();
                            arrayList2.addAll(cVarF.f23327g);
                            cVarI.toString();
                        }
                    }
                    try {
                        if (c3109b.b) {
                            C3108a c3108a = new C3108a(this.b, cVarI, c3109b.d);
                            c3108a.a();
                            if (c3108a.f27217a) {
                                int i13 = this.b.b;
                                c3108a.toString();
                                File fileJ = this.b.j();
                                if (fileJ != null && fileJ.exists() && !fileJ.delete()) {
                                    throw new IOException("Delete file failed!");
                                }
                                c(cVarI, c3109b, c3108a.b());
                            } else {
                                C3038b.a aVar3 = c2773bA.b.f26779a;
                                C2772a c2772a4 = this.b;
                                aVar3.getClass();
                                int i14 = c2772a4.b;
                                C2773b.a().getClass();
                                if (c2772a4.f22747k) {
                                    aVar3.f26780a.post(new C3038b.a.e(c2772a4, cVarI));
                                } else {
                                    c2772a4.f22749m.h(c2772a4, cVarI);
                                }
                            }
                        } else {
                            int i15 = this.b.b;
                            c3109b.toString();
                            File fileJ2 = this.b.j();
                            if (fileJ2 != null && fileJ2.exists() && !fileJ2.delete()) {
                                throw new IOException("Delete file failed!");
                            }
                            EnumC2905b enumC2905b = c3109b.f27222c;
                            if (enumC2905b == null) {
                                throw new IllegalStateException("No cause find with resumable: " + c3109b.b);
                            }
                            c(cVarI, c3109b, enumC2905b);
                        }
                        int size = cVarI.f23327g.size();
                        ArrayList arrayList3 = new ArrayList(cVarI.f23327g.size());
                        ArrayList arrayList4 = new ArrayList();
                        int i16 = 0;
                        while (i16 < size) {
                            C2849a c2849aB = cVarI.b(i16);
                            int i17 = i12;
                            if (c2849aB.f23321c.get() == c2849aB.b) {
                                i10 = i16;
                                arrayList = arrayList4;
                            } else {
                                long j11 = c2849aB.f23321c.get();
                                AtomicLong atomicLong = c2849aB.f23321c;
                                if (j11 < 0 || atomicLong.get() > c2849aB.b) {
                                    c2849aB.toString();
                                    atomicLong.set(0L);
                                }
                                i10 = i16;
                                arrayList = arrayList4;
                                f fVar = new f(i16, this.b, cVarI, dVar, this.f27239i);
                                arrayList3.add(fVar);
                                arrayList.add(Integer.valueOf(fVar.f27241a));
                            }
                            i16 = i10 + 1;
                            arrayList4 = arrayList;
                            i12 = i17;
                        }
                        int i18 = i12;
                        ArrayList arrayList5 = arrayList4;
                        if (!this.f27236f) {
                            dVar.b().f27745u = arrayList5;
                            ArrayList<f> arrayList6 = this.d;
                            ArrayList<Future> arrayList7 = new ArrayList(arrayList3.size());
                            try {
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    arrayList7.add(f27234j.submit((f) it.next()));
                                }
                                arrayList6.addAll(arrayList3);
                                for (Future future : arrayList7) {
                                    if (!future.isDone()) {
                                        try {
                                            future.get();
                                        } catch (CancellationException | ExecutionException unused) {
                                        }
                                    }
                                }
                                arrayList6.removeAll(arrayList3);
                            } finally {
                                try {
                                    Iterator it2 = arrayList7.iterator();
                                    while (it2.hasNext()) {
                                        ((Future) it2.next()).cancel(true);
                                    }
                                    throw th;
                                } finally {
                                    arrayList6.removeAll(arrayList3);
                                }
                            }
                        }
                        if (this.f27236f) {
                            break;
                        }
                        if (dVar.f27229c) {
                            i12 = i18 + 1;
                            if (i18 < 1) {
                                this.f27239i.remove(this.b.b);
                                z4 = true;
                            }
                            if (z4) {
                                break;
                            }
                        } else {
                            i12 = i18;
                        }
                        z4 = false;
                        if (z4) {
                        }
                    } catch (IOException e) {
                        dVar.f27230f = true;
                        dVar.f27233i = e;
                    }
                } catch (IOException e2) {
                    dVar.a(e2);
                }
            } catch (IOException e4) {
                this.e = new d.a(e4);
            }
        }
        this.f27237g = true;
        this.d.clear();
        d dVar2 = this.e;
        if (this.f27236f || dVar2 == null) {
            return;
        }
        if (dVar2.e || dVar2.f27230f || dVar2.f27229c) {
            enumC2904a = EnumC2904a.b;
            iOException = dVar2.f27233i;
        } else {
            iOException = null;
            if (dVar2.f27231g) {
                enumC2904a = EnumC2904a.d;
            } else if (dVar2.f27232h) {
                enumC2904a = EnumC2904a.f23877f;
                iOException = dVar2.f27233i;
            } else {
                enumC2904a = EnumC2904a.f23875a;
            }
        }
        if (enumC2904a == EnumC2904a.f23876c) {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
        synchronized (this) {
            try {
                if (this.f27236f) {
                    return;
                }
                this.f27237g = true;
                this.f27239i.c(this.b.b, enumC2904a, iOException);
                if (enumC2904a == EnumC2904a.f23875a) {
                    this.f27239i.l(this.b.b);
                    Ja.a aVar4 = C2773b.a().f22770f;
                    qe.e eVarB = dVar2.b();
                    aVar4.getClass();
                    Iterator it3 = eVarB.f27745u.iterator();
                    while (it3.hasNext()) {
                        try {
                            eVarB.a(((Integer) it3.next()).intValue());
                        } catch (IOException e7) {
                            int i19 = eVarB.f27734j.b;
                            e7.toString();
                        }
                    }
                }
                C2773b.a().b.f26779a.d(this.b, enumC2904a, iOException);
            } finally {
            }
        }
    }

    @Override // je.b
    public final void b() {
        ne.e eVar = C2773b.a().f22768a;
        synchronized (eVar) {
            try {
                boolean z4 = this.f27235c;
                if (!(eVar.e.contains(this) ? eVar.e : z4 ? eVar.f26797c : eVar.d).remove(this)) {
                    throw new AssertionError("Call wasn't in-flight!");
                }
                if (z4 && this.f27236f) {
                    eVar.f26798f.decrementAndGet();
                }
                if (z4) {
                    eVar.h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i10 = this.b.b;
    }

    public final void c(@NonNull ke.c cVar, @NonNull C3109b c3109b, @NonNull EnumC2905b enumC2905b) {
        long j10 = c3109b.d;
        boolean z4 = c3109b.f27221a;
        C2773b.a().f22771g.getClass();
        C2773b.a().e.getClass();
        int i10 = 1;
        C2772a c2772a = this.b;
        if (z4) {
            C2773b.a().f22771g.getClass();
            c2772a.getClass();
            if (j10 >= 1048576) {
                i10 = j10 < CacheDataSink.DEFAULT_FRAGMENT_SIZE ? 2 : j10 < 52428800 ? 3 : j10 < 104857600 ? 4 : 5;
            }
        }
        cVar.f23327g.clear();
        long j11 = i10;
        long j12 = j10 / j11;
        long j13 = 0;
        int i11 = 0;
        long j14 = 0;
        while (i11 < i10) {
            j13 += j14;
            j14 = i11 == 0 ? (j10 % j11) + j12 : j12;
            cVar.f23327g.add(new C2849a(j13, j14));
            i11++;
        }
        C2773b.a().b.f26779a.c(c2772a, cVar, enumC2905b);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull e eVar) {
        eVar.b.getClass();
        this.b.getClass();
        return 0;
    }

    public final boolean e() {
        synchronized (this) {
            try {
                if (this.f27236f) {
                    return false;
                }
                if (this.f27237g) {
                    return false;
                }
                this.f27236f = true;
                SystemClock.uptimeMillis();
                ne.e eVar = C2773b.a().f22768a;
                synchronized (eVar) {
                    int i10 = this.b.b;
                    if (this.f27235c) {
                        eVar.f26798f.incrementAndGet();
                    }
                }
                d dVar = this.e;
                if (dVar != null) {
                    dVar.d = true;
                }
                Object[] array = this.d.toArray();
                if (array != null && array.length != 0) {
                    for (Object obj : array) {
                        if (obj instanceof f) {
                            f fVar = (f) obj;
                            if (!fVar.f27252o.get() && fVar.f27249l != null) {
                                fVar.f27249l.interrupt();
                            }
                        }
                    }
                } else if (this.f27238h != null) {
                    int i11 = this.b.b;
                    this.f27238h.interrupt();
                }
                if (dVar != null) {
                    qe.e eVarB = dVar.b();
                    eVarB.getClass();
                    qe.e.f27727y.execute(new qe.d(eVarB));
                }
                int i12 = this.b.b;
                SystemClock.uptimeMillis();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
