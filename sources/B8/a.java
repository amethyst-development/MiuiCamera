package B8;

import A.C0589l2;
import E8.a;
import android.os.SystemClock;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends EventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f1080a;
    public final D8.a b;

    public a(LinkedHashSet eventListeners) {
        l.f(eventListeners, "eventListeners");
        this.f1080a = eventListeners;
        this.b = new D8.a();
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        l.f(call, "call");
        super.callEnd(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j10 = this.b.f1907a;
        for (b bVar : this.f1080a) {
            call.request().url();
            bVar.b();
        }
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.callFailed(call, ioe);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        for (b bVar : this.f1080a) {
            call.request().url();
            new E8.b(ioe, a.C0029a.f2207a);
            bVar.a();
        }
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        l.f(call, "call");
        super.callStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.f1907a = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j10 = this.b.f1908c;
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        l.f(ioe, "ioe");
        super.connectFailed(call, inetSocketAddress, proxy, protocol, ioe);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        for (b bVar : this.f1080a) {
            call.request().url();
            new E8.b(ioe, a.b.f2208a);
            bVar.a();
        }
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        super.connectStart(call, inetSocketAddress, proxy);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.f1908c = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String domainName, List<? extends InetAddress> inetAddressList) {
        l.f(call, "call");
        l.f(domainName, "domainName");
        l.f(inetAddressList, "inetAddressList");
        super.dnsEnd(call, domainName, inetAddressList);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j10 = this.b.b;
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String domainName) {
        l.f(call, "call");
        l.f(domainName, "domainName");
        super.dnsStart(call, domainName);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.b = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j10) {
        l.f(call, "call");
        super.requestBodyEnd(call, j10);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j11 = this.b.e;
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        l.f(call, "call");
        super.requestBodyStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
    }

    @Override // okhttp3.EventListener
    public final void requestFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.requestFailed(call, ioe);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        for (b bVar : this.f1080a) {
            call.request().url();
            new E8.b(ioe, a.c.f2209a);
            bVar.a();
        }
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        l.f(call, "call");
        l.f(request, "request");
        super.requestHeadersEnd(call, request);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        l.f(call, "call");
        super.requestHeadersStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.e = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j10) {
        l.f(call, "call");
        super.responseBodyEnd(call, j10);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j11 = this.b.f1909f;
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        l.f(call, "call");
        super.responseBodyStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
    }

    @Override // okhttp3.EventListener
    public final void responseFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.responseFailed(call, ioe);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        for (b bVar : this.f1080a) {
            call.request().url();
            new E8.b(ioe, a.d.f2210a);
            bVar.a();
        }
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        l.f(call, "call");
        l.f(response, "response");
        super.responseHeadersEnd(call, response);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        l.f(call, "call");
        super.responseHeadersStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.f1909f = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void secureConnectEnd(Call call, Handshake handshake) {
        l.f(call, "call");
        super.secureConnectEnd(call, handshake);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        SystemClock.elapsedRealtime();
        long j10 = this.b.d;
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        l.f(call, "call");
        super.secureConnectStart(call);
        C0589l2.f(call);
        HttpLoggingInterceptor.Logger logger = G8.a.f3082a;
        this.b.d = SystemClock.elapsedRealtime();
    }
}
