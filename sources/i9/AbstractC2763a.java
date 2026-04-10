package i9;

import J6.l;
import Nf.j;
import V1.A;
import W6.s;
import c9.C1431a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.ai.core.XMDChannel;
import f9.E4;
import f9.H4;
import fc.C2588a;
import g9.C2639a;
import g9.i;
import j9.C2807a;
import k9.C2841a;
import l9.C2895a;
import m9.C2970d;

/* JADX INFO: renamed from: i9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2763a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f22721a;
    public final U8.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Wg.b f22722c;
    public final E4 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2970d f22723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2895a f22724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1431a f22725h;
    public C2807a d = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22726i = false;

    public AbstractC2763a(j jVar, E4 e4, W8.a aVar, Wg.b bVar) {
        this.f22721a = jVar;
        this.e = e4;
        this.b = aVar;
        this.f22722c = bVar;
    }

    public final void a(s sVar) {
        C2895a c2895a;
        W6.a aVarJ;
        if (!this.f22721a.a("track.enable", false) || (c2895a = this.f22724g) == null) {
            return;
        }
        synchronized (c2895a) {
            try {
                l lVarA = c2895a.f23836a.A("sdk.connect.process");
                lVarA.getClass();
                if (lVarA instanceof W6.a) {
                    aVarJ = (W6.a) c2895a.f23836a.A("sdk.connect.process");
                } else {
                    aVarJ = C2639a.f22223a.j();
                    c2895a.f23836a.I("sdk.connect.process", aVarJ);
                }
                aVarJ.D(sVar);
            } finally {
            }
        }
    }

    public final void b() {
        C2841a.c("Channel", "clearAuthToken");
        Wg.b bVar = this.f22722c;
        bVar.i("access_token");
        bVar.i("refresh_token");
        bVar.i("expire_at");
    }

    public abstract String c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract boolean g();

    public abstract boolean h(int i10, byte[] bArr);

    public abstract boolean i(byte[] bArr);

    public abstract boolean j(g9.d dVar);

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:11:0x0033, B:12:0x0036, B:14:0x003f, B:16:0x0048, B:18:0x0051, B:24:0x0060, B:26:0x0066, B:27:0x0086, B:29:0x0088, B:31:0x00a9, B:33:0x00af, B:35:0x00bc, B:51:0x00ed, B:36:0x00c4, B:40:0x00d0, B:45:0x00db, B:47:0x00e1, B:49:0x00e8), top: B:77:0x0033 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k() {
        C2895a c2895a;
        C2895a c2895a2;
        C2841a.b("Channel", TtmlNode.START);
        if (this.f22725h == null && this.f22721a.a("track.enable", false)) {
            C2841a.d("Channel", "start: trackInfo is empty, should disable track");
            return false;
        }
        long jB = ((long) this.f22721a.b("connection.connect_timeout", 5)) * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f22726i = false;
        synchronized (this) {
            try {
                this.d = null;
                int i10 = 0;
                while (true) {
                    boolean z4 = (d() != 401 || e() == 40110018 || e() == 40110020 || e() == 40110021) ? false : true;
                    if (l(z4)) {
                        C2841a.b("Channel", "start: connect ok, time=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        return true;
                    }
                    i10++;
                    C2841a.b("Channel", "start: count=" + i10 + ",forceRefresh=" + z4);
                    if (z4 && d() == 401) {
                        b();
                        if (this.f22721a.a("connection.quit_if_new_token_invalid", false)) {
                            C2841a.c("Channel", "new token auth failed too, quit");
                            break;
                        }
                    } else {
                        boolean z7 = System.currentTimeMillis() - jCurrentTimeMillis < jB && i10 <= 2 && d() == 401;
                        if (z7 && f() == 1 && (c2895a = ((XMDChannel) this).f22724g) != null) {
                            c2895a.a();
                        }
                        if (!z7) {
                            break;
                        }
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C2841a.d("Channel", "start: failed to connect, time=" + jCurrentTimeMillis2 + "ms");
                if (f() == 0 && jCurrentTimeMillis2 > jB) {
                    this.f22722c.w(this);
                }
                int iB = this.f22721a.b("connection.try_again_threshold", 0);
                if (f() == 1 && jCurrentTimeMillis2 <= iB) {
                    this.f22726i = true;
                }
                if (this.f22726i) {
                    return false;
                }
                if (f() == 1 && (c2895a2 = ((XMDChannel) this).f22724g) != null) {
                    c2895a2.a();
                }
                C2807a c2807a = this.d;
                if (c2807a != null) {
                    this.f22722c.c(c2807a);
                    this.d = null;
                } else {
                    this.f22722c.c(new C2807a(40010006, A.d(jCurrentTimeMillis2, "Channel connection failed, time=", "ms")));
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract boolean l(boolean z4);

    public abstract void m();

    public final void n(g9.d dVar) {
        if ("Settings.GlobalConfig".equals(((i) dVar.b).a())) {
            Object obj = dVar.f22227c;
            if (!(obj instanceof H4)) {
                C2841a.d("Channel", "updateGlobalConfig: Payload is not GlobalConfig");
                return;
            }
            C2588a<E4> c2588a = ((H4) obj).f22133a;
            if (c2588a.b()) {
                C2588a<Double> c2588a2 = c2588a.a().f22130c;
                C2588a<Double> c2588a3 = c2588a.a().b;
                boolean zB = c2588a2.b();
                E4 e4 = this.e;
                if (zB && c2588a3.b()) {
                    Double dA = c2588a2.a();
                    dA.getClass();
                    e4.getClass();
                    e4.f22130c = C2588a.c(dA);
                    Double dA2 = c2588a3.a();
                    dA2.getClass();
                    e4.b = C2588a.c(dA2);
                }
                C2588a<String> c2588a4 = c2588a.a().d;
                if (c2588a4.b()) {
                    String strA = c2588a4.a();
                    e4.getClass();
                    e4.d = C2588a.c(strA);
                }
                C2841a.b("Channel", "updateGlobalConfig update success");
            }
        }
    }

    public final void o(String str, String str2) {
        C2895a c2895a;
        if (!this.f22721a.a("track.enable", false) || (c2895a = this.f22724g) == null) {
            return;
        }
        c2895a.d(str, str2);
    }

    public final void p(long j10, String str) {
        C2895a c2895a;
        if (!this.f22721a.a("track.enable", false) || (c2895a = this.f22724g) == null) {
            return;
        }
        c2895a.e(j10, str);
    }
}
