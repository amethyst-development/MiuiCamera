package com.xiaomi.ai.core;

import A.N;
import Nf.j;
import W6.s;
import com.google.android.gms.common.util.GmsVersion;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.util.ab;
import g9.C2639a;
import g9.d;
import g9.i;
import h9.C2692a;
import h9.C2693b;
import h9.CallableC2694c;
import i9.AbstractC2763a;
import j9.C2807a;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k9.C2841a;
import l9.C2895a;
import m9.C2967a;
import m9.C2970d;
import z6.C3749j;

/* JADX INFO: loaded from: classes4.dex */
public class XMDChannel extends AbstractC2763a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile boolean f18219u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f18220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2967a f18221k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f18222l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18223m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f18224n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f18225o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f18226p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f18227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f18228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f18229s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ConcurrentHashMap f18230t;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f18231a;

        public a(long j10) {
            this.f18231a = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j10 = this.f18231a;
            if (j10 != 0) {
                C2841a.b("XMDChannel", "ReleaseXmdRunnable: release xmdInstance=" + j10);
                XMDChannel.this.release_xmd_instance(j10);
            }
        }
    }

    private native long connect_xmd(long j10, String str, int i10, String[] strArr);

    private native long create_xmd_instance();

    private native boolean post_data(long j10, byte[] bArr, int i10, int i11);

    private native boolean post_event(long j10, String str, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean release_xmd_instance(long j10);

    private native void set_log_level(int i10);

    @Override // i9.AbstractC2763a
    public final String c() {
        return "xmd";
    }

    @Override // i9.AbstractC2763a
    public final int d() {
        return 0;
    }

    @Override // i9.AbstractC2763a
    public final int e() {
        return 0;
    }

    @Override // i9.AbstractC2763a
    public final int f() {
        return 1;
    }

    @Override // i9.AbstractC2763a
    public final synchronized boolean g() {
        if (this.f18220j != 0) {
            return false;
        }
        C2841a.b("XMDChannel", "isConnected: not available");
        return false;
    }

    @Override // i9.AbstractC2763a
    public final synchronized boolean h(int i10, byte[] bArr) {
        if (this.f18220j == 0) {
            C2841a.d("XMDChannel", "postData2: not available");
            return false;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return i(bArr2);
    }

    @Override // i9.AbstractC2763a
    public final synchronized boolean i(byte[] bArr) {
        String str;
        String strE;
        if (this.f18220j == 0) {
            C2841a.d("XMDChannel", "postData: not available");
            return false;
        }
        int i10 = this.f18226p;
        if (i10 >= 9000000) {
            this.f18226p = GmsVersion.VERSION_ORLA;
        } else {
            this.f18226p = i10 + 1;
        }
        this.f18230t.put(Long.valueOf(i10), Long.valueOf(System.currentTimeMillis()));
        C2841a.b("XMDChannel", "postData: length=" + bArr.length + ab.b + i10);
        try {
            try {
                byte[] bArrF = this.f18221k.f(1, bArr);
                return post_data(this.f18220j, bArrF, bArrF.length, i10);
            } catch (Exception e) {
                str = "XMDChannel";
                strE = C2841a.e(e);
                C2841a.d(str, strE);
                return false;
            }
        } catch (GeneralSecurityException e2) {
            str = "XMDChannel";
            strE = C2841a.e(e2);
            C2841a.d(str, strE);
            return false;
        }
    }

    @Override // i9.AbstractC2763a
    public final synchronized boolean j(d dVar) {
        int i10;
        String str;
        String strE;
        if (this.f18220j == 0) {
            C2841a.d("XMDChannel", "postEvent: not available");
            return false;
        }
        n(dVar);
        if ("System.Ack".equals(((i) dVar.b).a()) || "General.ContextUpdate".equals(((i) dVar.b).a())) {
            i10 = this.f18224n;
            if (i10 >= 4000000) {
                this.f18224n = 3000000;
            } else {
                this.f18224n = i10 + 1;
            }
        } else if ("Settings.ConnectionChallengeAck".equals(((i) dVar.b).a())) {
            i10 = this.f18225o;
            if (i10 >= 6000000) {
                this.f18225o = GmsVersion.VERSION_LONGHORN;
            } else {
                this.f18225o = i10 + 1;
            }
        } else {
            i10 = this.f18223m;
            if (i10 >= 2000000) {
                this.f18223m = 1000000;
            } else {
                this.f18223m = i10 + 1;
            }
        }
        try {
            try {
                String strD = C2639a.d(dVar);
                C2841a.b("XMDChannel", "postEvent: " + ((i) dVar.b).a() + ab.b + dVar.d() + ab.b + i10);
                return post_event(this.f18220j, C2692a.b(10, this.f18221k.f(1, strD.getBytes())), i10);
            } catch (C3749j e) {
                C2841a.d("XMDChannel", "postEvent: post event failed, required field not set");
                C2841a.d("XMDChannel", C2841a.e(e));
                this.f22722c.c(new C2807a(40010002, "required field not set"));
                return false;
            }
        } catch (GeneralSecurityException e2) {
            str = "XMDChannel";
            strE = C2841a.e(e2);
            C2841a.d(str, strE);
            return false;
        } catch (Exception e4) {
            str = "XMDChannel";
            strE = C2841a.e(e4);
            C2841a.d(str, strE);
            return false;
        }
    }

    @Override // i9.AbstractC2763a
    public final boolean l(boolean z4) {
        String str;
        String str2;
        String host;
        int i10;
        byte[] bArrDigest;
        String str3;
        long jConnect_xmd;
        String string;
        StringBuilder sb2;
        C2841a.b("XMDChannel", "startConnect");
        if (this.f18220j != 0) {
            C2841a.c("XMDChannel", "start: already start");
            return true;
        }
        if (this.f22721a.a("track.enable", false)) {
            C2895a c2895a = new C2895a(this.f22725h);
            this.f22724g = c2895a;
            this.f22722c.d(c2895a);
            p(System.currentTimeMillis(), "sdk.connect.start");
        }
        String strName = this.e.e.b() ? this.e.e.a().name() : "UNKNOWN";
        String strB = this.f22723f.b(strName);
        try {
            URI uri = new URI(strB);
            host = uri.getHost();
            int port = uri.getPort();
            if (port == -1) {
                port = 9200;
            }
            i10 = port;
        } catch (URISyntaxException e) {
            C2841a.d("XMDChannel", C2841a.e(e));
            this.f22723f.e(strName, "xmd_dns_cache");
            o("sdk.connect.error.msg", e.getMessage());
        }
        if (!host.matches("^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$")) {
            C2841a.b("XMDChannel", "resolve dns by url. " + host + ":" + i10);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i11 = 0; System.currentTimeMillis() - jCurrentTimeMillis <= this.f18229s && i11 < this.f18228r; i11++) {
                Future futureSubmit = C2693b.f22387a.submit(new CallableC2694c(host));
                try {
                    host = (String) futureSubmit.get(5, TimeUnit.SECONDS);
                } catch (InterruptedException e2) {
                    e = e2;
                    sb2 = new StringBuilder("interrupted:");
                    sb2.append(C2841a.e(e));
                    string = sb2.toString();
                    C2841a.d("NetworkUtils", string);
                    host = null;
                } catch (ExecutionException e4) {
                    e = e4;
                    sb2 = new StringBuilder("execution:");
                    sb2.append(C2841a.e(e));
                    string = sb2.toString();
                    C2841a.d("NetworkUtils", string);
                    host = null;
                } catch (TimeoutException e7) {
                    futureSubmit.cancel(true);
                    string = "timeout:" + C2841a.e(e7);
                    C2841a.d("NetworkUtils", string);
                    host = null;
                }
                if (host != null) {
                    break;
                }
            }
            if (host == null) {
                C2841a.d("XMDChannel", "resolve dns failed");
                o("sdk.connect.error.msg", "resolve dns failed");
                str2 = "sdk.connect.error.step";
                str = "exception";
                o(str2, str);
                o("sdk.connect.result", "failed");
                return false;
            }
        }
        C2967a c2967a = this.f18221k;
        c2967a.getClass();
        HashMap map = new HashMap();
        String strB2 = c2967a.f24117a.b.b(z4, true, map);
        if (strB2 == null) {
            map = null;
        } else {
            try {
                c2967a.b = c2967a.c();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                String str4 = simpleDateFormat.format(new Date());
                map.put("Date", str4);
                try {
                    bArrDigest = MessageDigest.getInstance("MD5").digest(str4.getBytes("UTF-8"));
                } catch (NoSuchAlgorithmException e10) {
                    C2841a.d("LiteCryptInterceptor", C2841a.e(e10));
                    bArrDigest = null;
                }
                c2967a.f24118c = bArrDigest;
                C2967a.b bVar = c2967a.b;
                byte[] bArr = bVar.f24120a;
                String strA = bVar.b;
                if (strA == null) {
                    strA = C2967a.a(bArr);
                    map.put("AIVS-Encryption-Key", c2967a.j());
                    str3 = "AIVS-Encryption-CRC";
                } else {
                    str3 = "AIVS-Encryption-Token";
                }
                map.put(str3, strA);
                map.put("Authorization", c2967a.g(strB2));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (map == null) {
            C2841a.d("XMDChannel", "startConnect: headers is null");
            U8.a aVar = this.b;
            C2807a c2807a = aVar.f8780c;
            aVar.f8780c = null;
            this.d = c2807a;
            str2 = "sdk.connect.error.step";
            str = "gettoken";
            o(str2, str);
            o("sdk.connect.result", "failed");
            return false;
        }
        if (this.f22721a.a("track.enable", false)) {
            s sVarK = C2639a.f22223a.k();
            this.f18222l = sVarK;
            sVarK.F("type", "connect");
            this.f18222l.F("url", strB);
        }
        this.f18220j = create_xmd_instance();
        String[] strArr = new String[16];
        strArr[1] = (String) map.get("Authorization");
        strArr[2] = (String) map.get("AIVS-Encryption-CRC");
        strArr[3] = (String) map.get("AIVS-Encryption-Key");
        strArr[4] = (String) map.get("AIVS-Encryption-Token");
        strArr[5] = (String) map.get("Date");
        j jVar = this.f22721a;
        strArr[6] = jVar.d("connection.user_agent", "");
        strArr[7] = String.valueOf(jVar.b("connection.xmd_ping_interval", 0));
        strArr[8] = String.valueOf(jVar.b("connection.xmd_event_resend_count", 0));
        strArr[9] = String.valueOf(jVar.b("connection.xmd_binary_resend_count", 0));
        strArr[10] = String.valueOf(jVar.b("connection.xmd_resend_delay", 0));
        strArr[11] = String.valueOf(jVar.b("connection.xmd_stream_wait_time", 0));
        strArr[12] = String.valueOf(jVar.b("connection.xmd_conn_resend_count", 0));
        strArr[13] = String.valueOf(jVar.b("connection.xmd_conn_resend_delay", 0));
        strArr[14] = String.valueOf(jVar.a("connection.xmd_enable_mtu_detect", false) ? 1 : 0);
        strArr[15] = String.valueOf(jVar.b("connection.xmd_slice_size", 0));
        long j10 = this.f18220j;
        if (j10 == 0) {
            C2841a.c("XMDChannel", "connectXMD: not available");
            jConnect_xmd = -1;
        } else {
            jConnect_xmd = connect_xmd(j10, host, i10, strArr);
        }
        this.f18227q = jConnect_xmd;
        C2841a.b("XMDChannel", "connId=" + this.f18227q);
        p(System.currentTimeMillis(), "sdk.connect.ws.start");
        int iB = this.f22721a.b("connection.connect_timeout", 5);
        synchronized (this) {
            try {
                wait(((long) iB) * 1000);
            } catch (InterruptedException e12) {
                C2841a.d("XMDChannel", C2841a.e(e12));
            }
        }
        C2841a.d("XMDChannel", "start failed");
        m();
        this.f22723f.d(strName);
        s sVar = this.f18222l;
        if (sVar != null) {
            sVar.D(-1, al.f19774N);
            this.f18222l.E(System.currentTimeMillis(), "timestamp");
            if (!this.f18222l.w("msg")) {
                s sVar2 = this.f18222l;
                StringBuilder sbI = N.i("connection time out at ", strB, ", connId=");
                sbI.append(this.f18227q);
                sVar2.F("msg", sbI.toString());
            }
            C2895a c2895a2 = this.f22724g;
            if (c2895a2 != null && !c2895a2.f23836a.w("sdk.connect.error.msg")) {
                StringBuilder sbI2 = N.i("connection time out at ", strB, ", connId=");
                sbI2.append(this.f18227q);
                o("sdk.connect.error.msg", sbI2.toString());
            }
            a(this.f18222l);
            o("sdk.connect.error.step", "connect");
            p(System.currentTimeMillis(), "sdk.disconnect");
            this.f18222l = null;
        }
        o("sdk.connect.result", "failed");
        return false;
    }

    @Override // i9.AbstractC2763a
    public final synchronized void m() {
        C2841a.b("XMDChannel", "stop");
        long j10 = this.f18220j;
        if (j10 == 0) {
            C2841a.c("XMDChannel", "stop：not available");
            return;
        }
        C2693b.f22387a.execute(new a(j10));
        this.f18220j = 0L;
        this.f18230t.clear();
        synchronized (this) {
            notify();
        }
    }

    public final void r() {
        String strC;
        synchronized (XMDChannel.class) {
            try {
                if (!f18219u) {
                    System.loadLibrary("xmd");
                    f18219u = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        set_log_level(2);
        this.f18221k = new C2967a(this);
        j jVar = this.f22721a;
        if (((HashMap) jVar.f5872a).containsKey("connection.external_connect_url")) {
            strC = jVar.c("connection.external_connect_url");
        } else {
            int iB = jVar.b("aivs.env", 0);
            strC = iB == 2 ? "xmd://staging.accessxmd.speech.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 1 ? "xmd://preview.accessxmd.speech.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 3 ? "xmd://preview4test.accessxmd.speech.ai.xiaomi.com/speech/v1.0/longaccess" : jVar.a("connection.enable_abroad_url", false) ? "xmd://tw.accessxmd.speech.ai.xiaomi.com/speech/v1.0/longaccess" : "xmd://accessxmd.speech.ai.xiaomi.com/speech/v1.0/longaccess";
        }
        this.f22723f = new C2970d(this, strC);
        this.f18230t = new ConcurrentHashMap();
        this.f18228r = this.f22721a.b("connection.dns_fail_count", 4);
        this.f18229s = this.f22721a.b("connection.dns_fail_time", 2000);
    }
}
