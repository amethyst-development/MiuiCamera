package me;

import A.C0589l2;
import Hg.g;
import android.os.SystemClock;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.l;
import me.AbstractC2977b;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: renamed from: me.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2976a extends EventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f24141a;
    public final C2979d b = new C2979d();

    public C2976a(g gVar) {
        this.f24141a = gVar;
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        l.f(call, "call");
        super.callEnd(call);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24150g = jElapsedRealtime - c2979d.f24147a;
        HttpUrl httpUrl = call.request().url();
        this.f24141a.getClass();
        l.f(httpUrl, "httpUrl");
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.callFailed(call, ioe);
        Objects.toString(call.request().url());
        this.f24141a.B(call.request().url(), this.b, new C2978c(ioe, AbstractC2977b.a.f24142a));
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        l.f(call, "call");
        super.callStart(call);
        Objects.toString(call.request().url());
        this.b.f24147a = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24152i = jElapsedRealtime - c2979d.f24148c;
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        l.f(ioe, "ioe");
        super.connectFailed(call, inetSocketAddress, proxy, protocol, ioe);
        Objects.toString(call.request().url());
        this.f24141a.B(call.request().url(), this.b, new C2978c(ioe, AbstractC2977b.C0340b.f24143a));
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        l.f(call, "call");
        l.f(inetSocketAddress, "inetSocketAddress");
        l.f(proxy, "proxy");
        super.connectStart(call, inetSocketAddress, proxy);
        Objects.toString(call.request().url());
        this.b.f24148c = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String domainName, List<? extends InetAddress> inetAddressList) {
        l.f(call, "call");
        l.f(domainName, "domainName");
        l.f(inetAddressList, "inetAddressList");
        super.dnsEnd(call, domainName, inetAddressList);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24151h = jElapsedRealtime - c2979d.b;
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String domainName) {
        l.f(call, "call");
        l.f(domainName, "domainName");
        super.dnsStart(call, domainName);
        Objects.toString(call.request().url());
        this.b.b = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j10) {
        l.f(call, "call");
        super.requestBodyEnd(call, j10);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24154k = jElapsedRealtime - c2979d.e;
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        l.f(call, "call");
        super.requestBodyStart(call);
        C0589l2.f(call);
    }

    @Override // okhttp3.EventListener
    public final void requestFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.requestFailed(call, ioe);
        Objects.toString(call.request().url());
        this.f24141a.B(call.request().url(), this.b, new C2978c(ioe, AbstractC2977b.c.f24144a));
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        l.f(call, "call");
        l.f(request, "request");
        super.requestHeadersEnd(call, request);
        C0589l2.f(call);
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        l.f(call, "call");
        super.requestHeadersStart(call);
        Objects.toString(call.request().url());
        this.b.e = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j10) {
        l.f(call, "call");
        super.responseBodyEnd(call, j10);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24155l = jElapsedRealtime - c2979d.f24149f;
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        l.f(call, "call");
        super.responseBodyStart(call);
        C0589l2.f(call);
    }

    @Override // okhttp3.EventListener
    public final void responseFailed(Call call, IOException ioe) {
        l.f(call, "call");
        l.f(ioe, "ioe");
        super.responseFailed(call, ioe);
        Objects.toString(call.request().url());
        this.f24141a.B(call.request().url(), this.b, new C2978c(ioe, AbstractC2977b.d.f24145a));
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        l.f(call, "call");
        l.f(response, "response");
        super.responseHeadersEnd(call, response);
        C0589l2.f(call);
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        l.f(call, "call");
        super.responseHeadersStart(call);
        Objects.toString(call.request().url());
        this.b.f24149f = SystemClock.elapsedRealtime();
    }

    @Override // okhttp3.EventListener
    public final void secureConnectEnd(Call call, Handshake handshake) {
        l.f(call, "call");
        super.secureConnectEnd(call, handshake);
        Objects.toString(call.request().url());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2979d c2979d = this.b;
        c2979d.f24153j = jElapsedRealtime - c2979d.d;
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        l.f(call, "call");
        super.secureConnectStart(call);
        Objects.toString(call.request().url());
        this.b.d = SystemClock.elapsedRealtime();
    }
}
