package U8;

import W6.s;
import com.xiaomi.onetrack.api.al;
import g9.C2639a;
import h9.C2693b;
import i9.AbstractC2763a;
import j9.C2807a;
import java.util.HashMap;
import java.util.Random;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8779a;
    public AbstractC2763a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2807a f8780c;
    public s d;

    /* JADX INFO: renamed from: U8.a$a, reason: collision with other inner class name */
    public class RunnableC0110a implements Runnable {
        public RunnableC0110a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2841a.b("AuthProvider", "RefreshTokenRunnable run");
            a.this.b(true, false, null);
        }
    }

    public abstract String a(boolean z4, boolean z7);

    public abstract String b(boolean z4, boolean z7, HashMap map);

    public final void c(int i10, int i11, String str, boolean z4) {
        if (this.b.f22721a.a("track.enable", false) && z4) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        s sVarK = C2639a.f22223a.k();
                        this.d = sVarK;
                        sVarK.F("type", "gettoken");
                    }
                    this.d.D(i10, "status");
                    this.d.D(i11, al.f19774N);
                    if (str != null) {
                        this.d.F("msg", str);
                    }
                    this.d.E(System.currentTimeMillis(), "timestamp");
                    this.b.a(this.d);
                    this.d = null;
                } finally {
                }
            }
        }
    }

    public final void d(long j10) {
        long j11;
        if (!this.b.f22721a.a("connection.enable_refresh_token_ahead", false)) {
            C2841a.b("AuthProvider", "refreshTokenIfNeed return ,not enable");
            return;
        }
        if (this instanceof V8.a) {
            try {
                j11 = Long.parseLong(this.b.f22722c.a("refresh_at"));
            } catch (Exception e) {
                C2841a.c("AuthProvider", "startRefreshTaskIfNeed get refreshAt error: " + e.toString());
                j11 = 0L;
            }
            if (j11 <= 0) {
                C2841a.b("AuthProvider", "startRefreshTaskIfNeed fail ,refreshAt time error");
            } else if ((j11 + ((long) ((((double) (new Random().nextInt(17) + 50)) / 100.0d) * (j10 - j11)))) - (System.currentTimeMillis() / 1000) > 0) {
                C2841a.b("AuthProvider", "refreshTokenIfNeed ,refresh next time ");
            } else {
                C2693b.f22387a.execute(new RunnableC0110a());
            }
        }
    }

    public final void e(String str, int i10, boolean z4, boolean z7) {
        if (this.b.f22721a.a("track.enable", false) && z7) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        s sVarK = C2639a.f22223a.k();
                        this.d = sVarK;
                        sVarK.F("type", "gettoken");
                    }
                    this.d.D(i10, str);
                    if (z4) {
                        this.d.E(System.currentTimeMillis(), "timestamp");
                        this.b.a(this.d);
                        this.d = null;
                    }
                } finally {
                }
            }
        }
    }

    public final void f(String str, String str2, boolean z4) {
        if (z4) {
            this.b.o(str, str2);
        }
    }

    public final void g(String str, boolean z4, boolean z7) {
        if (this.b.f22721a.a("track.enable", false) && z7) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        s sVarK = C2639a.f22223a.k();
                        this.d = sVarK;
                        sVarK.F("type", "gettoken");
                    }
                    this.d.F("msg", str);
                    if (z4) {
                        this.d.E(System.currentTimeMillis(), "timestamp");
                        this.b.a(this.d);
                        this.d = null;
                    }
                } finally {
                }
            }
        }
    }
}
