package Na;

import Ma.b;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static d f5739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f5740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f5741h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f5742a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.C0075b f5743c;
    public long d;
    public long e;

    public final void a() {
        if (this.b) {
            throw new IllegalStateException("Already recycled.");
        }
        synchronized (f5741h) {
            try {
                this.f5743c = null;
                this.d = 0L;
                this.e = 0L;
                int i10 = f5740g;
                if (i10 < 10) {
                    this.f5742a = f5739f;
                    this.b = true;
                    f5739f = this;
                    f5740g = i10 + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
