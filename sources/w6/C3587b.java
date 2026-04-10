package w6;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: w6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3587b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f29832k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3588c f29833a;
    public final String b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f29835f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3590e f29839j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f29834c = new a();
    public final a d = new a();
    public final a e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29836g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet<InterfaceC3589d> f29837h = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f29838i = 0.0d;

    /* JADX INFO: renamed from: w6.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f29840a;
        public double b;
    }

    public C3587b(C3590e c3590e) {
        if (c3590e == null) {
            throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
        }
        this.f29839j = c3590e;
        StringBuilder sb2 = new StringBuilder("spring:");
        int i10 = f29832k;
        f29832k = i10 + 1;
        sb2.append(i10);
        this.b = sb2.toString();
        C3588c c3588c = C3588c.f29841c;
        if (c3588c == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.f29833a = c3588c;
    }

    public final boolean a() {
        a aVar = this.f29834c;
        return Math.abs(aVar.b) <= 0.005d && (Math.abs(this.f29835f - aVar.f29840a) <= 0.005d || this.f29833a.b == 0.0d);
    }

    public final void b(double d) {
        if (this.f29835f == d && a()) {
            return;
        }
        this.f29835f = d;
        this.f29839j.a(this.b);
        Iterator<InterfaceC3589d> it = this.f29837h.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }
}
