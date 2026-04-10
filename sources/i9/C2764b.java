package i9;

import A.M2;
import J6.l;
import W6.s;
import androidx.work.WorkRequest;
import com.xiaomi.onetrack.api.al;
import g9.C2639a;
import h9.C2693b;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import k9.C2841a;
import m9.C2970d;

/* JADX INFO: renamed from: i9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2764b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2763a f22727a;
    public C2970d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22728c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: i9.b$a */
    public class a implements Callable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f22729a;
        public final CountDownLatch b;

        public a(c cVar, CountDownLatch countDownLatch) {
            this.f22729a = cVar;
            this.b = countDownLatch;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final c call() {
            StringBuilder sb2;
            c cVar = this.f22729a;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InetSocketAddress inetSocketAddress = new InetSocketAddress(cVar.f22732a, cVar.b);
                Socket socket = new Socket();
                socket.connect(inetSocketAddress, C2764b.this.d);
                socket.close();
                cVar.f22733c = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            } catch (IOException e) {
                e = e;
                cVar.f22733c = Integer.MAX_VALUE;
                sb2 = new StringBuilder("connect timeout at ");
                sb2.append(cVar);
                sb2.append(", ");
                sb2.append(C2841a.e(e));
                C2841a.d("HorseRace", sb2.toString());
            } catch (Exception e2) {
                e = e2;
                cVar.f22733c = Integer.MAX_VALUE;
                sb2 = new StringBuilder("connect failed at ");
                sb2.append(cVar);
                sb2.append(", ");
                sb2.append(C2841a.e(e));
                C2841a.d("HorseRace", sb2.toString());
            }
            this.b.countDown();
            return cVar;
        }
    }

    /* JADX INFO: renamed from: i9.b$b, reason: collision with other inner class name */
    public class RunnableC0311b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22731a;

        public RunnableC0311b(String str) {
            this.f22731a = str;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x001d */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.String */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
        
            if (r4 > 0) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            W6.a aVar;
            ArrayList arrayList = new ArrayList();
            C2764b c2764b = C2764b.this;
            C2970d c2970d = c2764b.b;
            String str = "HttpDns";
            String str2 = this.f22731a;
            String strF = c2970d.f(str2, "http_dns_cache");
            if (M2.b(strF)) {
                c2970d.e(str2, "http_dns_cache");
                aVar = null;
            } else {
                try {
                    s sVar = (s) C2639a.f22223a.l(strF);
                    c2970d.f24124f = sVar.A("expire_at").i();
                    if (System.currentTimeMillis() > c2970d.f24124f + WorkRequest.MIN_BACKOFF_MILLIS) {
                        C2841a.c("HttpDns", "getLocalIp: local dns expired, mExpireAt=" + c2970d.f24124f);
                        str = str;
                    } else {
                        l lVarA = sVar.A(al.f19778R);
                        lVarA.getClass();
                        str = str;
                        if (lVarA instanceof W6.a) {
                            aVar = (W6.a) sVar.A(al.f19778R);
                            int size = aVar.b.size();
                            str = size;
                        }
                    }
                } catch (Exception e) {
                    C2841a.d(str, C2841a.e(e));
                    C2841a.d(str, "getLocalIp:parse local ip failed: " + strF);
                }
                c2970d.e(str2, "http_dns_cache");
                aVar = null;
            }
            if (aVar != null) {
                ArrayList arrayList2 = aVar.b;
                if (arrayList2.size() != 0) {
                    if (c2764b.f22728c > arrayList2.size()) {
                        c2764b.f22728c = arrayList2.size();
                        C2841a.c("HorseRace", "add just horseNum to " + c2764b.f22728c);
                    }
                    aVar.toString();
                    CountDownLatch countDownLatch = new CountDownLatch(c2764b.f22728c);
                    int i10 = 0;
                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                        String strL = aVar.F(i11).l();
                        if (M2.b(strL)) {
                            c2764b.b.e(str2, "http_dns_cache");
                            C2841a.c("HorseRace", "empty item in http dns cache! stop horse race");
                            return;
                        }
                        String[] strArrSplit = strL.split(":");
                        if (strArrSplit.length != 2) {
                            c2764b.b.e(str2, "http_dns_cache");
                            C2841a.c("HorseRace", "invalid item in http dns cache! stop horse race");
                            return;
                        }
                        String str3 = strArrSplit[0];
                        int i12 = Integer.parseInt(strArrSplit[1]);
                        c cVar = new c();
                        cVar.f22732a = str3;
                        cVar.b = i12;
                        arrayList.add(C2693b.f22387a.submit(c2764b.new a(cVar, countDownLatch)));
                        i10++;
                        if (i10 < c2764b.f22728c) {
                        }
                    }
                    try {
                        countDownLatch.await(c2764b.d, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                        C2841a.c("HorseRace", "latch interrupted");
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add((c) ((Future) it.next()).get());
                        } catch (InterruptedException | ExecutionException | Exception e2) {
                            C2841a.d("HorseRace", C2841a.e(e2));
                        }
                    }
                    Collections.sort(arrayList3, new C2765c());
                    W6.a aVarJ = C2639a.f22223a.j();
                    for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                        if (i13 < arrayList3.size()) {
                            c cVar2 = (c) arrayList3.get(i13);
                            if (cVar2.f22733c == Integer.MAX_VALUE) {
                                cVar2.toString();
                            } else {
                                aVarJ.E(cVar2.f22732a + ":" + cVar2.b);
                            }
                        } else {
                            aVarJ.E(aVar.F(i13).l());
                            aVar.F(i13).l();
                        }
                    }
                    C2841a.b("HorseRace", "newDnsList: " + aVarJ);
                    if (aVarJ.b.size() > 0) {
                        c2764b.b.c(aVarJ, true, str2, "http_dns_cache");
                        return;
                    } else {
                        c2764b.b.e(str2, "http_dns_cache");
                        return;
                    }
                }
            }
            C2841a.b("HorseRace", "local dns is empty!");
        }
    }

    /* JADX INFO: renamed from: i9.b$c */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22732a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22733c;

        public final String toString() {
            return this.f22732a + ":" + this.b;
        }
    }

    public final void a(String str) {
        synchronized (C2764b.class) {
            try {
                String strA = this.f22727a.f22722c.a("last_horse_race_at");
                if (!M2.b(strA)) {
                    long j10 = Long.parseLong(strA) + ((long) (this.e * 1000));
                    if (System.currentTimeMillis() < j10) {
                        C2841a.b("HorseRace", "frequency limited, wait until " + j10);
                        return;
                    }
                }
                this.f22727a.f22722c.f("last_horse_race_at", String.valueOf(System.currentTimeMillis()));
                C2693b.f22387a.execute(new RunnableC0311b(str));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
