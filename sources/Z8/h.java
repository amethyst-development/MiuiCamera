package Z8;

import A3.H2;
import P5.Y;
import f9.C2390e2;
import i9.AbstractC2763a;
import j9.C2807a;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ScheduledThreadPoolExecutor f10523a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10524c;
    public int d;
    public ConcurrentHashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f10525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ScheduledFuture<?> f10526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10527h;

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10528a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10529c;
        public final boolean d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10530f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f10531g;

        public a(g9.d dVar) {
            this.f10528a = dVar.d();
            g9.i iVar = (g9.i) dVar.b;
            this.b = iVar.a();
            System.currentTimeMillis();
            this.f10529c = true;
            this.d = true;
            if (dVar.d == null) {
                dVar.d = new ArrayList();
            }
            ArrayList<g9.c> arrayList = dVar.d;
            if ("SpeechSynthesizer.Synthesize".equals(iVar.a())) {
                this.e = 5;
            } else {
                this.e = 1;
            }
            for (g9.c cVar : arrayList) {
                if (((g9.i) cVar.b).a().equals("Execution.RequestControl")) {
                    ((C2390e2) cVar.f22227c).getClass();
                    C2841a.d("TimeoutManager", "Execution.RequestControl:disable option not set");
                    return;
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h hVar = h.this;
            AbstractC2763a abstractC2763a = hVar.b.f10509f;
            if (abstractC2763a == null || !abstractC2763a.g()) {
                return;
            }
            C2841a.c("TimeoutManager", "KeepAliveCheckRunnable: stop channel");
            abstractC2763a.m();
            hVar.b.f10518o.b(false);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10533a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f10534c;
        public final int d;

        public c(a aVar) {
            this.f10534c = aVar.f10528a;
            this.d = aVar.e;
            this.f10533a = aVar.f10530f;
            this.b = aVar.f10531g;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h hVar = h.this;
            ConcurrentHashMap concurrentHashMap = hVar.e;
            String str = this.f10534c;
            a aVar = (a) concurrentHashMap.get(str);
            if (aVar == null) {
                C2841a.b("TimeoutManager", "TimeoutCheckRunnable:dialogStatus is null, eventId:" + str);
                return;
            }
            int i10 = aVar.e;
            int i11 = this.d;
            if (i11 == 0) {
                throw null;
            }
            if ((i11 == i10) && this.f10533a == aVar.f10530f && this.b == aVar.f10531g) {
                int i12 = (aVar.d || aVar.f10529c) ? ("Nlp.Request".equals(aVar.b) || t.i.a(i11) >= 4) ? 50010005 : 50010004 : 50010007;
                Y y10 = hVar.b.f10511h;
                String strConcat = "timeout at stage:".concat(H2.n(i11));
                String str2 = aVar.f10528a;
                y10.obtainMessage(3, new C2807a(i12, strConcat, str2)).sendToTarget();
                C2841a.d("TimeoutManager", "timeout detected:" + str2 + ", stage:" + H2.n(aVar.e));
            }
        }
    }

    public final void a(a aVar) {
        ConcurrentHashMap concurrentHashMap = this.f10525f;
        ScheduledFuture scheduledFuture = (ScheduledFuture) concurrentHashMap.get(aVar.f10528a);
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            concurrentHashMap.remove(aVar.f10528a);
        }
    }

    public final void b(a aVar) {
        a(aVar);
        this.f10525f.put(aVar.f10528a, this.f10523a.schedule(new c(aVar), ("Nlp.Request".equals(aVar.b) || t.i.a(aVar.e) >= 4) ? this.d : this.f10524c, TimeUnit.SECONDS));
    }

    public final void c() {
        int iB = this.b.b.b("connection.max_keep_alive_time", 0);
        synchronized (this) {
            try {
                ScheduledFuture<?> scheduledFuture = this.f10526g;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    this.f10526g = this.f10523a.schedule(new b(), iB, TimeUnit.SECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
