package m9;

import A.M2;
import A.N;
import A.N2;
import A.X;
import J6.l;
import J6.t;
import Nf.j;
import W6.s;
import androidx.work.WorkRequest;
import com.xiaomi.ai.android.utils.NetworkUtils;
import com.xiaomi.onetrack.api.al;
import g9.C2639a;
import i9.AbstractC2763a;
import i9.C2764b;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import k9.C2841a;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: renamed from: m9.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2970d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2763a f24122a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24123c;
    public final String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OkHttpClient f24125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24126h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2764b f24127i;

    /* JADX INFO: renamed from: m9.d$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f24128a;

        public a(String str) {
            this.f24128a = str;
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            C2841a.d("HttpDns", C2841a.e(iOException));
        }

        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            s sVar;
            W6.a aVarA;
            String str = this.f24128a;
            if (response != null) {
                try {
                    if (response.isSuccessful()) {
                        String strString = response.body().string();
                        if (M2.b(strString) || (sVar = (s) C2639a.f22223a.l(strString)) == null) {
                            return;
                        }
                        l lVarA = sVar.A("R");
                        lVarA.getClass();
                        if (lVarA instanceof s) {
                            s sVar2 = (s) sVar.A("R");
                            boolean zEquals = "DATA".equals(str);
                            C2970d c2970d = C2970d.this;
                            W6.a aVarA2 = C2970d.a(c2970d, sVar2, zEquals ? "wap" : "wifi");
                            if (aVarA2 != null) {
                                if (c2970d.f24122a.c().equals("xmd")) {
                                    c2970d.c(aVarA2, true, str, "xmd_dns_cache");
                                } else {
                                    c2970d.c(aVarA2, true, str, "http_dns_cache");
                                    C2764b c2764b = c2970d.f24127i;
                                    if (c2764b != null) {
                                        c2764b.a(str);
                                    }
                                }
                            }
                            if (c2970d.f24122a.c().equals("ws") && c2970d.f24122a.f22721a.a("connection.enable_ipv6_http_dns", false)) {
                                l lVarA2 = sVar2.A("ipv6");
                                lVarA2.getClass();
                                if (!(lVarA2 instanceof s) || (aVarA = C2970d.a(c2970d, sVar2, "ipv6")) == null) {
                                    return;
                                }
                                c2970d.c(aVarA, true, str, "ipv6_http_dns_cache");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    C2841a.d("HttpDns", C2841a.e(e));
                    return;
                }
            }
            C2841a.d("HttpDns", "getOnlineIp: response=" + response);
        }
    }

    public C2970d(AbstractC2763a abstractC2763a, String str) {
        this.f24122a = abstractC2763a;
        this.d = str;
        this.f24123c = -1;
        StringBuilder sbI = N.i("init url:", str, ", channel type:");
        sbI.append(abstractC2763a.c());
        C2841a.b("HttpDns", sbI.toString());
        if (M2.b(str)) {
            throw new IllegalArgumentException(N2.g("url=", str));
        }
        try {
            URI uri = new URI(str);
            this.b = uri.getHost();
            if (uri.getPort() != -1) {
                this.f24123c = uri.getPort();
            }
            C2841a.b("HttpDns", "parse: host=" + this.b + ", port=" + this.f24123c);
            if (abstractC2763a.f22721a.a("connection.enable_http_dns", true)) {
                this.f24125g = new OkHttpClient.Builder().connectTimeout(abstractC2763a.f22721a.b("connection.connect_timeout", 0), TimeUnit.SECONDS).build();
                if (abstractC2763a.c().equals("ws") && abstractC2763a.f22721a.a("connection.enable_horse_race", true)) {
                    C2764b c2764b = new C2764b();
                    c2764b.f22727a = abstractC2763a;
                    c2764b.b = this;
                    c2764b.f22728c = abstractC2763a.f22721a.b("connection.tcp_horse_num", 3);
                    j jVar = abstractC2763a.f22721a;
                    c2764b.d = jVar.b("connection.horse_race_timeout", 5000);
                    c2764b.e = jVar.b("connection.horse_race_interval", 300);
                    this.f24127i = c2764b;
                }
            }
        } catch (URISyntaxException e) {
            C2841a.d("HttpDns", C2841a.e(e));
            throw new IllegalArgumentException(N2.g("url=", str));
        }
    }

    public static W6.a a(C2970d c2970d, s sVar, String str) {
        c2970d.getClass();
        l lVarA = sVar.A(str);
        lVarA.getClass();
        if (lVarA instanceof s) {
            s sVar2 = (s) sVar.A(str);
            l lVarA2 = sVar2.A(c2970d.b);
            lVarA2.getClass();
            if (lVarA2 instanceof W6.a) {
                W6.a aVar = (W6.a) sVar2.A(c2970d.b);
                if (aVar.b.size() > 0) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public final String b(String str) {
        C2841a.b("HttpDns", "getDnsUrl: networkType:" + str);
        if (!this.f24122a.f22721a.a("connection.enable_http_dns", true) || this.d.startsWith("wss://")) {
            C2841a.b("HttpDns", "getDnsUrl: httpdns is disabled");
            return this.d;
        }
        synchronized (C2970d.class) {
            try {
                String strH = h(str);
                if (strH == null) {
                    this.e = null;
                    g(str);
                    C2841a.b("HttpDns", "getDnsUrl:  local dns failed, use default dns");
                    return this.d;
                }
                C2841a.b("HttpDns", "getDnsUrl: localIp=".concat(strH));
                this.e = strH;
                if (this.f24123c == -1) {
                    return this.d.replaceFirst(this.b, strH);
                }
                return this.d.replaceFirst(this.b + ":" + this.f24123c, strH);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(W6.a aVar, boolean z4, String str, String str2) {
        t tVar = C2639a.f22223a;
        s sVarK = tVar.k();
        sVarK.I(al.f19778R, aVar);
        AbstractC2763a abstractC2763a = this.f24122a;
        if (z4) {
            long jB = (((long) abstractC2763a.f22721a.b("connection.http_dns_expire_in", 0)) * 1000) + System.currentTimeMillis();
            this.f24124f = jB;
            sVarK.E(jB, "expire_at");
        } else {
            sVarK.E(this.f24124f, "expire_at");
        }
        C2841a.b("HttpDns", "saveDns:" + sVarK.toString());
        String string = sVarK.toString();
        String strA = abstractC2763a.f22722c.a(str2);
        boolean zB = M2.b(strA);
        Wg.b bVar = abstractC2763a.f22722c;
        s sVarK2 = null;
        if (!zB) {
            try {
                s sVar = (s) tVar.l(strA);
                if (sVar != null) {
                    LinkedHashMap linkedHashMap = sVar.b;
                    try {
                        if (linkedHashMap.size() > 32) {
                            C2841a.c("HttpDns", "writeHttpDnsCache: dns cache size over limit, clear all");
                            linkedHashMap.clear();
                        }
                    } catch (IOException e) {
                        e = e;
                        sVarK2 = sVar;
                        C2841a.d("HttpDns", C2841a.e(e));
                        bVar.i(str2);
                    }
                }
                sVarK2 = sVar;
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (sVarK2 == null) {
            sVarK2 = C2639a.f22223a.k();
        }
        sVarK2.F(i(str), string);
        bVar.f(str2, sVarK2.toString());
    }

    public final void d(String str) {
        String str2;
        s sVar;
        l lVarA;
        if (this.e == null) {
            return;
        }
        C2841a.b("HttpDns", "discardDns: networkType:" + str);
        synchronized (C2970d.class) {
            try {
                if (this.f24122a.c().equals("xmd")) {
                    str2 = "xmd_dns_cache";
                } else if (this.f24122a.f22721a.a("connection.enable_ipv6_http_dns", false) && this.e.contains("[") && this.e.contains("]")) {
                    this.f24126h = true;
                    C2841a.d("HttpDns", "connect ipv6 address " + this.e + " failed!");
                    str2 = "ipv6_http_dns_cache";
                } else {
                    str2 = "http_dns_cache";
                }
                String strF = f(str, str2);
                if (M2.b(strF)) {
                    return;
                }
                try {
                    sVar = (s) C2639a.f22223a.l(strF);
                    lVarA = sVar.A(al.f19778R);
                    lVarA.getClass();
                } catch (IOException e) {
                    C2841a.d("HttpDns", C2841a.e(e));
                }
                if (!(lVarA instanceof W6.a)) {
                    e(str, str2);
                    return;
                }
                W6.a aVar = (W6.a) sVar.A(al.f19778R);
                int i10 = 0;
                while (true) {
                    if (i10 >= aVar.b.size()) {
                        break;
                    }
                    if (this.e.equals(aVar.F(i10).l())) {
                        C2841a.b("HttpDns", "discardDns: remove " + this.e);
                        if (i10 >= 0) {
                            ArrayList arrayList = aVar.b;
                            if (i10 < arrayList.size()) {
                            }
                        }
                        if (aVar.b.size() > 0) {
                            c(aVar, false, str, str2);
                        } else {
                            if (this.f24122a.c().equals("xmd")) {
                                this.f24122a.f22722c.f("xmd_ws_expire_at", String.valueOf((System.currentTimeMillis() / 1000) + ((long) DateUtil.SECONDS_PER_DAY)));
                                C2841a.b("HttpDns", "switch from xmd to ws next time");
                            }
                            e(str, str2);
                        }
                        this.e = null;
                    } else {
                        i10++;
                    }
                }
                C2764b c2764b = this.f24127i;
                if (c2764b != null) {
                    c2764b.a(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(String str, String str2) {
        AbstractC2763a abstractC2763a = this.f24122a;
        String strA = abstractC2763a.f22722c.a(str2);
        if (M2.b(strA)) {
            return;
        }
        try {
            s sVar = (s) C2639a.f22223a.l(strA);
            if (sVar != null) {
                abstractC2763a.f22722c.f(str2, sVar.toString());
            }
        } catch (IOException e) {
            C2841a.d("HttpDns", C2841a.e(e));
            abstractC2763a.f22722c.i(str2);
        }
    }

    public final String f(String str, String str2) {
        AbstractC2763a abstractC2763a = this.f24122a;
        String strA = abstractC2763a.f22722c.a(str2);
        if (M2.b(strA)) {
            return null;
        }
        try {
            s sVar = (s) C2639a.f22223a.l(strA);
            if (sVar.w(i(str))) {
                return sVar.t(i(str)).l();
            }
        } catch (IOException e) {
            C2841a.d("HttpDns", C2841a.e(e));
            abstractC2763a.f22722c.i(str2);
        }
        return null;
    }

    public final void g(String str) {
        C2841a.b("HttpDns", "getOnlineIp: networkType:" + str);
        OkHttpClient okHttpClient = this.f24125g;
        if (okHttpClient == null) {
            return;
        }
        AbstractC2763a abstractC2763a = this.f24122a;
        String strA = abstractC2763a.f22722c.a("last_refresh_http_dns_at");
        if (!M2.b(strA)) {
            long j10 = Long.parseLong(strA) + ((long) (abstractC2763a.f22721a.b("connection.refresh_http_dns_interval", 30) * 1000));
            if (System.currentTimeMillis() < j10) {
                C2841a.b("HttpDns", "frequency limited, wait until " + new Date(j10).toString());
                return;
            }
        }
        abstractC2763a.f22722c.f("last_refresh_http_dns_at", String.valueOf(System.currentTimeMillis()));
        okHttpClient.newCall(new Request.Builder().url("https://resolver.mi.xiaomi.com/gslb/?protocol=" + abstractC2763a.c() + "&list=" + this.b + "&did=" + abstractC2763a.e.f22129a.a()).get().build()).enqueue(new a(str));
    }

    public final String h(String str) {
        String str2;
        AbstractC2763a abstractC2763a = this.f24122a;
        if (abstractC2763a.c().equals("xmd")) {
            str2 = "xmd_dns_cache";
        } else if (abstractC2763a.f22721a.a("connection.enable_ipv6_http_dns", false)) {
            ((Z8.b) abstractC2763a.f22722c).getClass();
            boolean zIpv6Available = NetworkUtils.ipv6Available();
            String str3 = (this.f24126h || !zIpv6Available) ? "http_dns_cache" : "ipv6_http_dns_cache";
            C2841a.b("HttpDns", "getLocalIp: networkType:" + str + ", ipv6Available:" + zIpv6Available + ",mIpv6ConnectFailed:" + this.f24126h);
            str2 = str3;
        } else {
            str2 = "http_dns_cache";
        }
        String strF = f(str, str2);
        if (!M2.b(strF)) {
            try {
                s sVar = (s) C2639a.f22223a.l(strF);
                this.f24124f = sVar.A("expire_at").i();
                if (System.currentTimeMillis() > this.f24124f + WorkRequest.MIN_BACKOFF_MILLIS) {
                    C2841a.c("HttpDns", "getLocalIp: local dns expired, mExpireAt=" + this.f24124f);
                } else {
                    l lVarA = sVar.A(al.f19778R);
                    lVarA.getClass();
                    if (lVarA instanceof W6.a) {
                        W6.a aVar = (W6.a) sVar.A(al.f19778R);
                        if (aVar.b.size() > 0) {
                            String strL = aVar.F(0).l();
                            if (!M2.b(strL)) {
                                return strL;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C2841a.d("HttpDns", C2841a.e(e));
                C2841a.d("HttpDns", "getLocalIp:parse local ip failed: " + strF);
            }
        }
        e(str, str2);
        return null;
    }

    public final String i(String str) {
        String strC;
        StringBuilder sb2 = new StringBuilder();
        X.o(sb2, this.b, "-", str, "-");
        if ("WIFI".equals(str)) {
            Y8.c cVar = (Y8.c) ((Z8.b) this.f24122a.f22722c).f10496a.a(Y8.c.class);
            strC = cVar != null ? cVar.c() : null;
            if (M2.b(strC)) {
                strC = "unknown-wifi-ssid";
            }
        } else {
            strC = "not-wifi";
        }
        sb2.append(strC);
        return sb2.toString();
    }
}
