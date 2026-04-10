package qe;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import ie.C2772a;
import ie.C2773b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;
import ke.C2849a;
import ke.g;
import ne.RunnableC3037a;
import qe.b;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ThreadPoolExecutor f27727y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new je.c("OkDownload file io"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ke.c f27733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2772a f27734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f27735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f27736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f27737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Future f27738n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile Thread f27739o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RunnableC3037a f27741q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f27742r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public IOException f27743s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final ArrayList<Integer> f27744t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f27745u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<InterfaceC3193a> f27728a = new SparseArray<>();
    public final SparseArray<AtomicLong> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f27729c = new AtomicLong();
    public final AtomicLong d = new AtomicLong();
    public boolean e = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SparseArray<Thread> f27740p = new SparseArray<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f27746v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f27747w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f27748x = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27749a;
        public final ArrayList b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f27750c = new ArrayList();
    }

    public e(@NonNull C2772a c2772a, @NonNull ke.c cVar, @NonNull g gVar) {
        this.f27734j = c2772a;
        this.f27730f = c2772a.f22743g;
        this.f27731g = c2772a.f22744h;
        this.f27732h = c2772a.f22745i;
        this.f27733i = cVar;
        this.f27735k = gVar;
        C2773b.a().e.getClass();
        this.f27736l = true;
        C2773b.a().f22770f.getClass();
        C2773b.a().e.getClass();
        this.f27737m = true;
        this.f27744t = new ArrayList<>();
        this.f27741q = new RunnableC3037a(this, 1);
        File fileJ = c2772a.j();
        if (fileJ != null) {
            this.f27742r = fileJ.getAbsolutePath();
        }
    }

    public final synchronized void a(int i10) throws IOException {
        InterfaceC3193a interfaceC3193a = this.f27728a.get(i10);
        if (interfaceC3193a != null) {
            interfaceC3193a.close();
            this.f27728a.remove(i10);
            int i11 = this.f27734j.b;
        }
    }

    public final void b(int i10) throws IOException {
        this.f27744t.add(Integer.valueOf(i10));
        IOException iOException = this.f27743s;
        if (iOException != null) {
            throw iOException;
        }
        if (this.f27738n == null || this.f27738n.isDone()) {
            if (this.f27738n == null) {
                int i11 = this.f27734j.b;
                return;
            } else {
                this.f27738n.isDone();
                int i12 = this.f27734j.b;
                return;
            }
        }
        AtomicLong atomicLong = this.b.get(i10);
        if (atomicLong == null || atomicLong.get() <= 0) {
            return;
        }
        e(this.f27746v);
        c(i10, this.f27746v.f27749a);
    }

    public final void c(int i10, boolean z4) {
        if (this.f27738n == null || this.f27738n.isDone()) {
            return;
        }
        if (!z4) {
            this.f27740p.put(i10, Thread.currentThread());
        }
        if (this.f27739o != null) {
            LockSupport.unpark(this.f27739o);
        } else {
            while (this.f27739o == null) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(25L));
            }
            LockSupport.unpark(this.f27739o);
        }
        if (!z4) {
            LockSupport.park();
            return;
        }
        LockSupport.unpark(this.f27739o);
        try {
            this.f27738n.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public final void d() throws IOException {
        int size;
        long j10;
        synchronized (this.b) {
            size = this.b.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i10 = 0;
        while (true) {
            j10 = 0;
            if (i10 >= size) {
                break;
            }
            try {
                int iKeyAt = this.f27728a.keyAt(i10);
                long j11 = this.b.get(iKeyAt).get();
                if (j11 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j11));
                    this.f27728a.get(iKeyAt).b();
                }
                i10++;
            } catch (IOException e) {
                e.toString();
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i11 = 0; i11 < size2; i11++) {
            int iKeyAt2 = sparseArray.keyAt(i11);
            long jLongValue = ((Long) sparseArray.valueAt(i11)).longValue();
            this.f27735k.e(this.f27733i, iKeyAt2, jLongValue);
            j10 += jLongValue;
            this.b.get(iKeyAt2).addAndGet(-jLongValue);
            int i12 = this.f27734j.b;
            this.f27733i.b(iKeyAt2).f23321c.get();
        }
        this.f27729c.addAndGet(-j10);
        this.d.set(SystemClock.uptimeMillis());
    }

    public final void e(a aVar) {
        aVar.f27750c.clear();
        ArrayList<Integer> arrayList = this.f27744t;
        int size = new HashSet((List) arrayList.clone()).size();
        int size2 = this.f27745u.size();
        C2772a c2772a = this.f27734j;
        if (size != size2) {
            int i10 = c2772a.b;
            this.f27745u.size();
            aVar.f27749a = false;
        } else {
            int i11 = c2772a.b;
            this.f27745u.size();
            aVar.f27749a = true;
        }
        SparseArray<InterfaceC3193a> sparseArrayClone = this.f27728a.clone();
        int size3 = sparseArrayClone.size();
        for (int i12 = 0; i12 < size3; i12++) {
            int iKeyAt = sparseArrayClone.keyAt(i12);
            if (arrayList.contains(Integer.valueOf(iKeyAt))) {
                ArrayList arrayList2 = aVar.b;
                if (!arrayList2.contains(Integer.valueOf(iKeyAt))) {
                    arrayList2.add(Integer.valueOf(iKeyAt));
                    aVar.f27750c.add(Integer.valueOf(iKeyAt));
                }
            }
        }
    }

    public final synchronized InterfaceC3193a f(int i10) throws IOException {
        InterfaceC3193a interfaceC3193a;
        Uri uriFromFile;
        try {
            interfaceC3193a = this.f27728a.get(i10);
            if (interfaceC3193a == null) {
                boolean zEquals = this.f27734j.d.getScheme().equals("file");
                if (zEquals) {
                    File fileJ = this.f27734j.j();
                    if (fileJ == null) {
                        throw new FileNotFoundException("Filename is not ready!");
                    }
                    File file = this.f27734j.f22754r;
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (fileJ.createNewFile()) {
                        fileJ.getName();
                    }
                    uriFromFile = Uri.fromFile(fileJ);
                } else {
                    uriFromFile = this.f27734j.d;
                }
                b.a aVar = C2773b.a().e;
                Context context = C2773b.a().f22772h;
                int i11 = this.f27730f;
                aVar.getClass();
                b bVar = new b(context, uriFromFile, i11);
                if (this.f27736l) {
                    C2849a c2849aB = this.f27733i.b(i10);
                    long j10 = c2849aB.f23321c.get() + c2849aB.f23320a;
                    if (j10 > 0) {
                        bVar.f27722a.position(j10);
                        int i12 = this.f27734j.b;
                    }
                }
                if (this.f27748x) {
                    this.f27735k.b(this.f27734j.b);
                }
                if (!this.f27733i.f23329i && this.f27748x && this.f27737m) {
                    long jD = this.f27733i.d();
                    if (zEquals) {
                        File fileJ2 = this.f27734j.j();
                        long length = jD - fileJ2.length();
                        if (length > 0) {
                            long availableBytes = new StatFs(fileJ2.getAbsolutePath()).getAvailableBytes();
                            if (availableBytes < length) {
                                throw new pe.d("There is Free space less than Require space: " + availableBytes + " < " + length);
                            }
                            bVar.c(jD);
                        }
                    } else {
                        bVar.c(jD);
                    }
                }
                synchronized (this.b) {
                    this.f27728a.put(i10, bVar);
                    this.b.put(i10, new AtomicLong());
                }
                this.f27748x = false;
                interfaceC3193a = bVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC3193a;
    }

    public final void g() throws IOException {
        int i10;
        int i11 = this.f27734j.b;
        this.f27739o = Thread.currentThread();
        long jUptimeMillis = this.f27732h;
        d();
        while (true) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(jUptimeMillis));
            e(this.f27747w);
            a aVar = this.f27747w;
            if (aVar.f27749a || aVar.f27750c.size() > 0) {
                a aVar2 = this.f27747w;
                boolean z4 = aVar2.f27749a;
                Objects.toString(aVar2.f27750c);
                if (this.f27729c.get() > 0) {
                    d();
                }
                for (Integer num : this.f27747w.f27750c) {
                    Thread thread = this.f27740p.get(num.intValue());
                    this.f27740p.remove(num.intValue());
                    if (thread != null) {
                        LockSupport.unpark(thread);
                    }
                }
                if (this.f27747w.f27749a) {
                    break;
                }
            } else {
                if (this.f27729c.get() < this.f27731g) {
                    i10 = this.f27732h;
                } else {
                    jUptimeMillis = ((long) this.f27732h) - (SystemClock.uptimeMillis() - this.d.get());
                    if (jUptimeMillis <= 0) {
                        d();
                        i10 = this.f27732h;
                    }
                }
                jUptimeMillis = i10;
            }
        }
        int size = this.f27740p.size();
        for (int i12 = 0; i12 < size; i12++) {
            Thread threadValueAt = this.f27740p.valueAt(i12);
            if (threadValueAt != null) {
                LockSupport.unpark(threadValueAt);
            }
        }
        this.f27740p.clear();
        int i13 = this.f27734j.b;
    }
}
