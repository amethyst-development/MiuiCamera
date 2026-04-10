package i9;

import A.M2;
import Nf.j;
import com.google.common.net.HttpHeaders;
import f9.E4;
import g9.C2639a;
import j9.C2807a;
import java.util.HashMap;
import java.util.Objects;
import k9.C2841a;
import l9.C2895a;
import m9.C2970d;
import m9.C2971e;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: renamed from: i9.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2766d extends AbstractC2763a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f22734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OkHttpClient f22735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C2971e f22736l;

    @Override // i9.AbstractC2763a
    public final String c() {
        return "ws";
    }

    @Override // i9.AbstractC2763a
    public final int d() {
        C2971e c2971e = this.f22736l;
        if (c2971e != null) {
            return c2971e.f24132g;
        }
        return 0;
    }

    @Override // i9.AbstractC2763a
    public final int e() {
        C2971e c2971e = this.f22736l;
        if (c2971e != null) {
            return c2971e.f24133h;
        }
        return 0;
    }

    @Override // i9.AbstractC2763a
    public final int f() {
        return 0;
    }

    @Override // i9.AbstractC2763a
    public final boolean g() {
        C2971e c2971e = this.f22736l;
        return c2971e != null && c2971e.e;
    }

    @Override // i9.AbstractC2763a
    public final boolean h(int i10, byte[] bArr) {
        synchronized (this) {
            try {
                C2971e c2971e = this.f22736l;
                if (c2971e == null || !c2971e.e) {
                    C2841a.d("WSChannel", "postData: channel was not started");
                    return false;
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, i10);
                return this.f22736l.e(bArr2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i9.AbstractC2763a
    public final boolean i(byte[] bArr) {
        boolean z4;
        synchronized (this) {
            try {
                C2971e c2971e = this.f22736l;
                z4 = c2971e != null && c2971e.e && this.f22736l.e(bArr);
            } finally {
            }
        }
        return z4;
    }

    @Override // i9.AbstractC2763a
    public final boolean j(g9.d dVar) {
        boolean z4;
        synchronized (this) {
            try {
                n(dVar);
                C2971e c2971e = this.f22736l;
                z4 = c2971e != null && c2971e.e && this.f22736l.b(dVar);
            } finally {
            }
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    @Override // i9.AbstractC2763a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(boolean z4) {
        C2895a c2895a;
        HashMap mapQ;
        String str;
        boolean z7 = false;
        if (this.f22721a.a("track.enable", false)) {
            C2895a c2895a2 = new C2895a(this.f22725h);
            this.f22724g = c2895a2;
            this.f22722c.d(c2895a2);
            p(System.currentTimeMillis(), "sdk.connect.start");
        }
        E4 e4 = this.e;
        String strName = e4.e.b() ? e4.e.a().name() : "UNKNOWN";
        try {
            mapQ = q(z4);
        } catch (Exception e) {
            C2841a.d("WSChannel", C2841a.e(e));
            this.f22723f.d(strName);
            this.f22736l = null;
            o("sdk.connect.error.msg", e.getMessage());
            o("sdk.connect.error.step", "exception");
        }
        if (mapQ != null) {
            if (this.f22736l != null) {
                C2841a.c("WSChannel", "close mWsClient " + this.f22736l);
                C2971e c2971e = this.f22736l;
                c2971e.e = false;
                WebSocket webSocket = c2971e.f24130c;
                if (webSocket != null) {
                    webSocket.cancel();
                    c2971e.f24130c = null;
                }
            } else {
                C2841a.c("WSChannel", "reset mWsClient");
            }
            C2971e c2971e2 = new C2971e(this);
            this.f22736l = c2971e2;
            if (c2971e2.d(this.f22723f.b(strName), mapQ, this.f22735k)) {
                this.d = null;
                z7 = true;
                Objects.toString(this.f22736l);
                o("sdk.connect.result", !z7 ? "success" : "failed");
                c2895a = this.f22724g;
                if (c2895a != null) {
                    c2895a.a();
                }
                return z7;
            }
            C2971e c2971e3 = this.f22736l;
            this.d = c2971e3.f24134i;
            if (c2971e3.f24132g != 401) {
                this.f22723f.d(strName);
            }
            C2841a.d("WSChannel", "start: connection failed " + this.f22736l);
            str = "connect";
        } else {
            C2841a.d("WSChannel", "startConnect: headers is null");
            str = "gettoken";
        }
        o("sdk.connect.error.step", str);
        o("sdk.connect.result", !z7 ? "success" : "failed");
        c2895a = this.f22724g;
        if (c2895a != null) {
        }
        return z7;
    }

    @Override // i9.AbstractC2763a
    public final void m() {
        C2841a.b("WSChannel", "stop");
        synchronized (this) {
            C2971e c2971e = this.f22736l;
            if (c2971e != null) {
                c2971e.e = false;
                WebSocket webSocket = c2971e.f24130c;
                if (webSocket != null) {
                    webSocket.cancel();
                    c2971e.f24130c = null;
                }
            }
        }
    }

    public final HashMap q(boolean z4) {
        HashMap map = new HashMap();
        U8.a aVar = this.b;
        String strB = aVar.b(z4, true, map);
        if (strB == null) {
            C2841a.d("WSChannel", "getHeaders: failed to getAuthHeader");
            C2807a c2807a = aVar.f8780c;
            aVar.f8780c = null;
            this.d = c2807a;
            return null;
        }
        map.put("Authorization", strB);
        j jVar = this.f22721a;
        String strC = jVar.c("connection.user_agent");
        if (!M2.b(strC)) {
            map.put("User-Agent", strC);
        }
        map.put("Heartbeat-Client", String.valueOf(jVar.b("connection.ping_interval", 90)));
        map.put(HttpHeaders.HOST, this.f22723f.b);
        String strB2 = C2639a.b();
        map.put("Client-Connection-Id", strB2);
        C2841a.b("WSChannel", "request Headers: clientConnectionId = " + strB2);
        return map;
    }

    public final void r() {
        String strC;
        if (this.f22734j) {
            C2841a.c("WSChannel", "switchToWss: already in wss mode");
            return;
        }
        this.f22722c.f("wss_expire_at", String.valueOf((System.currentTimeMillis() / 1000) + 259200));
        this.f22734j = true;
        j jVar = this.f22721a;
        if (((HashMap) jVar.f5872a).containsKey("connection.external_connect_url")) {
            strC = jVar.c("connection.external_connect_url");
        } else {
            int iB = jVar.b("aivs.env", 0);
            strC = iB == 2 ? "ws://speech-staging.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 1 ? "wss://speech-preview.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 3 ? "wss://preview4test-access-speech.ai.xiaomi.com/speech/v1.0/longaccess" : jVar.a("connection.enable_abroad_url", false) ? "wss://tw.speech.ai.xiaomi.com/speech/v1.0/longaccess" : "wss://speech.ai.xiaomi.com/speech/v1.0/longaccess";
        }
        this.f22723f = new C2970d(this, strC);
        C2841a.c("WSChannel", "switchToWss: done");
    }
}
