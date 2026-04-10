package oe;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import ne.C3038b;
import re.C3242a;
import se.C3327a;
import se.C3328b;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ThreadPoolExecutor f27240q = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new je.c("OkDownload Cancel Block"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27241a;

    @NonNull
    public final C2772a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ke.c f27242c;

    @NonNull
    public final d d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f27246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.xiaomi.okdownload.core.connection.a f27247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f27248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile Thread f27249l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final ke.g f27251n;
    public final ArrayList e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f27243f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27244g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27245h = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f27252o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f27253p = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3038b f27250m = C2773b.a().b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.this.e();
        }
    }

    public f(int i10, @NonNull C2772a c2772a, @NonNull ke.c cVar, @NonNull d dVar, @NonNull ke.g gVar) {
        this.f27241a = i10;
        this.b = c2772a;
        this.d = dVar;
        this.f27242c = cVar;
        this.f27251n = gVar;
    }

    public final void a() {
        long j10 = this.f27248k;
        if (j10 == 0) {
            return;
        }
        C3038b.a aVar = this.f27250m.f26779a;
        int i10 = this.f27241a;
        C2772a c2772a = this.b;
        aVar.getClass();
        if (c2772a.f22748l > 0) {
            c2772a.f22750n.set(SystemClock.uptimeMillis());
        }
        if (c2772a.f22747k) {
            aVar.f26780a.post(new C3038b.a.i(c2772a, i10, j10));
        } else {
            c2772a.f22749m.i(c2772a, i10, j10);
        }
        this.f27248k = 0L;
    }

    @NonNull
    public final synchronized com.xiaomi.okdownload.core.connection.a b() throws IOException {
        try {
            if (this.d.c()) {
                throw pe.c.f27480a;
            }
            if (this.f27247j == null) {
                String str = this.d.f27228a;
                if (str == null) {
                    str = this.f27242c.b;
                }
                this.f27247j = C2773b.a().d.a(str);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f27247j;
    }

    public final a.InterfaceC0280a c() throws IOException {
        if (this.d.c()) {
            throw pe.c.f27480a;
        }
        ArrayList arrayList = this.e;
        int i10 = this.f27244g;
        this.f27244g = i10 + 1;
        return ((re.c) arrayList.get(i10)).b(this);
    }

    public final long d() throws IOException {
        if (this.d.c()) {
            throw pe.c.f27480a;
        }
        ArrayList arrayList = this.f27243f;
        int i10 = this.f27245h;
        this.f27245h = i10 + 1;
        return ((re.d) arrayList.get(i10)).a(this);
    }

    public final synchronized void e() {
        try {
            if (this.f27247j != null) {
                this.f27247j.release();
                Objects.toString(this.f27247j);
                int i10 = this.b.b;
            }
            this.f27247j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void f() throws IOException {
        C3038b c3038b = C2773b.a().b;
        re.e eVar = new re.e();
        C3242a c3242a = new C3242a();
        ArrayList arrayList = this.e;
        arrayList.add(eVar);
        arrayList.add(c3242a);
        arrayList.add(new C3328b());
        arrayList.add(new C3327a());
        this.f27244g = 0;
        a.InterfaceC0280a interfaceC0280aC = c();
        d dVar = this.d;
        if (dVar.c()) {
            throw pe.c.f27480a;
        }
        C3038b.a aVar = c3038b.f26779a;
        long j10 = this.f27246i;
        C2772a c2772a = this.b;
        int i10 = this.f27241a;
        aVar.getClass();
        int i11 = c2772a.b;
        if (c2772a.f22747k) {
            aVar.f26780a.post(new C3038b.a.h(c2772a, i10, j10));
        } else {
            c2772a.f22749m.getClass();
        }
        re.b bVar = new re.b(i10, interfaceC0280aC.g(), dVar.b(), c2772a);
        ArrayList arrayList2 = this.f27243f;
        arrayList2.add(eVar);
        arrayList2.add(c3242a);
        arrayList2.add(bVar);
        this.f27245h = 0;
        long jD = d();
        C3038b.a aVar2 = c3038b.f26779a;
        aVar2.getClass();
        int i12 = c2772a.b;
        if (c2772a.f22747k) {
            aVar2.f26780a.post(new C3038b.a.RunnableC0365a(c2772a, i10, jD));
        } else {
            c2772a.f22749m.getClass();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f27252o.get()) {
            throw new IllegalAccessError("The chain has been finished!");
        }
        this.f27249l = Thread.currentThread();
        try {
            f();
        } catch (IOException unused) {
        } catch (Throwable th2) {
            this.f27252o.set(true);
            f27240q.execute(this.f27253p);
            throw th2;
        }
        this.f27252o.set(true);
        f27240q.execute(this.f27253p);
    }
}
