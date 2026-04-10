package m9;

import A.C0535a3;
import A.M2;
import A.X;
import Af.m;
import Bg.l;
import Eg.V;
import Nf.j;
import W6.s;
import c9.C1431a;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.util.ab;
import f9.C1;
import f9.F4;
import f9.G4;
import f9.H4;
import f9.O4;
import fc.C2588a;
import g9.C2639a;
import g9.f;
import g9.g;
import g9.i;
import h9.C2692a;
import i9.C2766d;
import j9.C2807a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import k9.C2841a;
import l9.C2895a;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import z6.C3749j;

/* JADX INFO: renamed from: m9.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2971e extends WebSocketListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2766d f24129a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WebSocket f24130c;
    public C2967a d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2807a f24134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f24135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f24136k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f24137l;

    public C2971e(C2766d c2766d) {
        this.f24129a = c2766d;
        this.b = c2766d.f22721a;
    }

    public final void a(f<?> fVar) {
        String str;
        if (this.f24130c == null || !"Settings.ConnectionChallenge".equals(((g) ((i) fVar.b)).a())) {
            return;
        }
        this.f24137l = ((g) ((i) fVar.b)).f22225c;
        C2841a.b("LiteCryptWsClient", "handShake: challenge id:" + this.f24137l);
        this.f24129a.p(System.currentTimeMillis(), "sdk.connect.ws.recv.challenge");
        F4 f42 = (F4) fVar.f22227c;
        f42.getClass();
        C2588a<String> c2588a = f42.f22132a;
        C2588a<Integer> c2588a2 = f42.b;
        if (c2588a.b() && c2588a2.b()) {
            this.d.m(System.currentTimeMillis() + (((long) c2588a2.a().intValue()) * 1000), c2588a.a());
        }
        G4 g42 = new G4();
        String str2 = null;
        if (!M2.b(null)) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str2.getBytes("UTF-8"));
                StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
                for (byte b : bArrDigest) {
                    int i10 = b & 255;
                    if (i10 < 16) {
                        sb2.append(SessionDescription.SUPPORTED_SDP_VERSION);
                    }
                    sb2.append(Integer.toHexString(i10));
                }
            } catch (UnsupportedEncodingException unused) {
                str = "UnsupportedEncodingException";
                C2841a.d("DigestUtils", str);
            } catch (NoSuchAlgorithmException unused2) {
                str = "NoSuchAlgorithmException";
                C2841a.d("DigestUtils", str);
            }
        }
        String strB = C2639a.b();
        g9.j jVar = (g9.j) G4.class.getAnnotation(g9.j.class);
        if (jVar == null) {
            throw new UnsupportedOperationException("Cannot find NamespaceName");
        }
        g9.e eVar = new g9.e(jVar.namespace(), jVar.name());
        eVar.f22224c = strB;
        g9.d dVar = new g9.d(eVar, g42);
        dVar.d = null;
        String string = dVar.toString();
        this.f24129a.p(System.currentTimeMillis(), "sdk.connect.ws.send.challengeack");
        C2841a.b("LiteCryptWsClient", "handShake:send ackString, ackEvent:" + dVar.d());
        c(string);
        f();
        this.f24129a.p(System.currentTimeMillis(), "sdk.connect.finish");
        this.e = true;
        this.f24129a.f22722c.n();
        synchronized (this) {
            notify();
        }
    }

    public final boolean b(g9.d<?> dVar) {
        C2841a.b("LiteCryptWsClient", "send: " + ((i) dVar.b).a() + ab.b + dVar.d());
        try {
            return c(C2639a.d(dVar));
        } catch (C3749j e) {
            C2841a.d("LiteCryptWsClient", "send: event failed, required field not set");
            C2841a.d("LiteCryptWsClient", C2841a.e(e));
            this.f24129a.f22722c.c(new C2807a(40010002, "required field not set"));
            return false;
        }
    }

    public final boolean c(String str) {
        C2841a.b("LiteCryptWsClient", "send: text");
        WebSocket webSocket = this.f24130c;
        if (webSocket == null) {
            C2841a.d("LiteCryptWsClient", "send: already closed");
            this.e = false;
            return false;
        }
        try {
            C2967a c2967a = this.d;
            boolean zSend = c2967a != null ? webSocket.send(C2692a.b(10, c2967a.f(1, str.getBytes()))) : webSocket.send(str);
            C2841a.b("LiteCryptWsClient", "send: text, success=" + zSend);
            return zSend;
        } catch (Exception e) {
            C2841a.d("LiteCryptWsClient", C2841a.e(e));
            return false;
        }
    }

    public final boolean d(String str, HashMap map, OkHttpClient okHttpClient) {
        C2841a.b("LiteCryptWsClient", "connectBlocking: " + str);
        this.f24129a.p(System.currentTimeMillis(), "sdk.connect.ws.start");
        if (this.b.a("track.enable", false)) {
            s sVarK = C2639a.f22223a.k();
            this.f24135j = sVarK;
            sVarK.F("type", "connect");
            this.f24135j.F("url", str);
        }
        this.f24134i = null;
        this.e = false;
        this.f24132g = 0;
        this.f24133h = 0;
        this.f24131f = str;
        int iB = this.b.b("connection.connect_timeout", 5);
        int iB2 = this.b.b("connection.ping_interval", 90);
        C2841a.b("LiteCryptWsClient", "ws pingInterval:" + iB2);
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        long j10 = (long) iB;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderPingInterval = builderNewBuilder.connectTimeout(j10, timeUnit).pingInterval(iB2, timeUnit);
        if (this.f24131f.startsWith("ws:")) {
            C2967a c2967a = new C2967a(this.f24129a);
            this.d = c2967a;
            builderPingInterval.addInterceptor(c2967a);
        } else {
            this.d = null;
        }
        OkHttpClient okHttpClientBuild = builderPingInterval.build();
        Request.Builder builderUrl = new Request.Builder().url(this.f24131f);
        for (Map.Entry entry : map.entrySet()) {
            builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        WebSocket webSocketNewWebSocket = okHttpClientBuild.newWebSocket(builderUrl.build(), this);
        this.f24130c = webSocketNewWebSocket;
        Objects.toString(webSocketNewWebSocket);
        synchronized (this) {
            try {
                wait(j10 * 1000);
            } catch (InterruptedException e) {
                C2841a.d("LiteCryptWsClient", C2841a.e(e));
            }
        }
        if (this.e) {
            synchronized (this.f24136k) {
                try {
                    s sVar = this.f24135j;
                    if (sVar != null) {
                        sVar.D(0, al.f19774N);
                        this.f24135j.E(System.currentTimeMillis(), "timestamp");
                        this.f24129a.a(this.f24135j);
                        this.f24135j = null;
                    }
                } finally {
                }
            }
        } else if (this.f24130c != null) {
            C2841a.c("LiteCryptWsClient", "connectBlocking: cancel connection");
            this.f24130c.cancel();
            this.f24130c = null;
            this.e = false;
            synchronized (this.f24136k) {
                try {
                    s sVar2 = this.f24135j;
                    if (sVar2 != null) {
                        sVar2.D(-1, al.f19774N);
                        this.f24135j.E(System.currentTimeMillis(), "timestamp");
                        if (!this.f24135j.w("msg")) {
                            this.f24135j.F("msg", "connection time out at " + this.f24131f);
                        }
                        C2895a c2895a = this.f24129a.f22724g;
                        if (c2895a != null && !c2895a.f23836a.w("sdk.connect.error.msg")) {
                            this.f24129a.o("sdk.connect.error.msg", "connection time out at " + this.f24131f);
                        }
                        this.f24129a.a(this.f24135j);
                        this.f24135j = null;
                    }
                } finally {
                }
            }
        }
        return this.e;
    }

    public final boolean e(byte[] bArr) {
        C2841a.b("LiteCryptWsClient", "send: " + bArr.length);
        WebSocket webSocket = this.f24130c;
        if (webSocket == null) {
            C2841a.d("LiteCryptWsClient", "send: already closed");
            this.e = false;
            return false;
        }
        try {
            C2967a c2967a = this.d;
            boolean zSend = webSocket.send(c2967a != null ? ByteString.of(c2967a.f(1, bArr)) : ByteString.of(bArr));
            C2841a.b("LiteCryptWsClient", "send: data, success=" + zSend);
            return zSend;
        } catch (GeneralSecurityException e) {
            C2841a.d("LiteCryptWsClient", "send byte exception:" + C2841a.e(e));
            return false;
        } catch (Exception e2) {
            C2841a.d("LiteCryptWsClient", C2841a.e(e2));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        boolean z4;
        boolean z7;
        Ag.a aVar;
        List listEmptyList;
        C1 c12;
        C2766d c2766d = this.f24129a;
        c2766d.getClass();
        H4 h42 = new H4();
        l lVar = new l();
        C2588a<?> c2588a = C2588a.b;
        j jVar = c2766d.f22721a;
        if (((HashMap) jVar.f5872a).containsKey("tts.vendor")) {
            C2588a.c(jVar.c("tts.vendor"));
            z4 = true;
        } else {
            z4 = false;
        }
        if (((HashMap) jVar.f5872a).containsKey("tts.speed")) {
            C2588a.c(Integer.valueOf(jVar.b("tts.speed", 0)));
            z4 = true;
        }
        if (((HashMap) jVar.f5872a).containsKey("tts.tone")) {
            C2588a.c(Integer.valueOf(jVar.b("tts.tone", 0)));
            z4 = true;
        }
        if (((HashMap) jVar.f5872a).containsKey("tts.rate")) {
            C2588a.c(Integer.valueOf(jVar.b("tts.rate", 0)));
            z4 = true;
        }
        Ag.d dVar = new Ag.d();
        C2588a.c(jVar.d("tts.codec", "MP3"));
        C2588a.c(jVar.d("tts.lang", "zh-CN"));
        if (((HashMap) jVar.f5872a).containsKey("tts.volume")) {
            C2588a.c(Integer.valueOf(jVar.b("tts.volume", 0)));
        }
        if (((HashMap) jVar.f5872a).containsKey("tts.audio_vendor")) {
            C2588a.c(jVar.c("tts.audio_vendor"));
        }
        if (((HashMap) jVar.f5872a).containsKey("tts.audio_speaker")) {
            C2588a.c(jVar.c("tts.audio_speaker"));
        }
        C2588a.c(jVar.c("tts.audio_type").equals("stream") ? O4.f22134a : O4.b);
        if (z4) {
            C2588a.c(lVar);
        }
        C2588a.c(dVar);
        M2 m22 = new M2();
        C2588a.c(jVar.d("asr.codec", "PCM"));
        C2588a.c(Integer.valueOf(jVar.b("asr.bits", 16)));
        C2588a.c(Integer.valueOf(jVar.b("asr.bitrate", AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND)));
        C2588a.c(Integer.valueOf(jVar.b("asr.channel", 1)));
        V v2 = new V();
        if (((HashMap) jVar.f5872a).containsKey("asr.vendor")) {
            C2588a.c(jVar.c("asr.vendor"));
            z7 = true;
        } else {
            z7 = false;
        }
        if (((HashMap) jVar.f5872a).containsKey("asr.max_audio_seconds")) {
            C2588a.c(Integer.valueOf(jVar.b("asr.max_audio_seconds", 30)));
            z7 = true;
        }
        if (((HashMap) jVar.f5872a).containsKey("asr.enable_timeout")) {
            C2588a.c(Boolean.valueOf(jVar.a("asr.enable_timeout", true)));
            z7 = true;
        }
        Eh.a aVar2 = new Eh.a();
        C2588a.c(Boolean.valueOf(jVar.b("asr.vad_type", 0) == 0));
        C2588a.c(m22);
        C2588a.c(jVar.d("asr.lang", "zh-CN"));
        C2588a.c(Boolean.valueOf(jVar.a("asr.enable_partial_result", true)));
        if (z7) {
            C2588a.c(v2);
        }
        C2588a.c(Boolean.valueOf(jVar.a("asr.enable_smart_volume", false)));
        C2588a.c(aVar2);
        Ag.c cVar = new Ag.c();
        ((Z8.b) c2766d.f22722c).getClass();
        try {
            String[] strArrSplit = "1.39.1".split(ab.f20373a);
            Integer.parseInt(strArrSplit[0]);
            Integer.parseInt(strArrSplit[1]);
            Integer.parseInt(strArrSplit[2]);
        } catch (Exception e) {
            C2841a.d("ChannelManager", C2841a.e(e));
        }
        C2588a.c(cVar);
        h42.f22133a = C2588a.c(c2766d.e);
        if (jVar.d("asr.codec", "PCM").equals("PCM_SOUNDAI")) {
            Jg.i iVar = new Jg.i();
            C2588a.c(Integer.valueOf(jVar.b("pre.asr.track", 0)));
            C2588a.c(iVar);
        }
        String strD = null;
        if (((HashMap) jVar.f5872a).containsKey("push.umeng_push_device_token")) {
            C0535a3 c0535a3 = new C0535a3();
            jVar.c("push.umeng_push_device_token");
            aVar = new Ag.a();
            C2588a.c(c0535a3);
        } else {
            aVar = null;
        }
        if (((HashMap) jVar.f5872a).containsKey("push.mi_push_regid")) {
            Ti.b bVar = new Ti.b();
            jVar.c("push.mi_push_regid");
            if (aVar == null) {
                aVar = new Ag.a();
            }
            C2588a.c(bVar);
        }
        if (aVar != null) {
            C2588a.c(aVar);
        }
        if (((HashMap) jVar.f5872a).containsKey("locale.langs") && ((HashMap) jVar.f5872a).containsKey("locale.location")) {
            m mVar = new m(3);
            jVar.c("locale.location");
            HashMap map = (HashMap) jVar.f5872a;
            Object obj = map.get("locale.langs");
            if (obj == null) {
                listEmptyList = Collections.emptyList();
                mVar.b = listEmptyList;
                if (((HashMap) jVar.f5872a).containsKey("locale.region")) {
                    Object obj2 = map.get("locale.region");
                    if (obj2 == null) {
                        c12 = null;
                        C2588a.c(c12);
                    } else {
                        try {
                            c12 = (C1) obj2;
                        } catch (ClassCastException unused) {
                            c12 = null;
                        }
                        C2588a.c(c12);
                    }
                }
                C2588a.c(mVar);
            } else {
                try {
                    listEmptyList = (List) obj;
                } catch (ClassCastException unused2) {
                    listEmptyList = Collections.emptyList();
                }
                mVar.b = listEmptyList;
                if (((HashMap) jVar.f5872a).containsKey("locale.region")) {
                }
                C2588a.c(mVar);
            }
        }
        String strB = C2639a.b();
        g9.j jVar2 = (g9.j) H4.class.getAnnotation(g9.j.class);
        if (jVar2 == null) {
            throw new UnsupportedOperationException("Cannot find NamespaceName");
        }
        g9.e eVar = new g9.e(jVar2.namespace(), jVar2.name());
        eVar.f22224c = strB;
        g9.d dVar2 = new g9.d(eVar, h42);
        dVar2.d = null;
        try {
            strD = C2639a.d(dVar2);
        } catch (C3749j e2) {
            C2841a.d("LiteCryptWsClient", C2841a.e(e2));
            c2766d.f22722c.c(new C2807a(40010002, "required field not set"));
        }
        if (strD == null) {
            C2841a.d("LiteCryptWsClient", "eventString: GlobalConfig Event is null");
            return;
        }
        C2841a.b("LiteCryptWsClient", "sendInitEvent:" + dVar2.d());
        c(strD);
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i10, String str) {
        C2841a.d("LiteCryptWsClient", "onClosed: code=" + i10 + "reason=" + str + ", webSocket:" + webSocket + ",mWebSocket:" + this.f24130c);
        if (webSocket != this.f24130c) {
            C2841a.c("LiteCryptWsClient", "onClosed: not same websocket, do nothing");
            return;
        }
        this.f24132g = i10;
        if (this.e) {
            this.f24129a.f22722c.q();
        }
        synchronized (this) {
            try {
                if (!this.e) {
                    notify();
                }
                this.e = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i10, String str) {
        C2841a.c("LiteCryptWsClient", "onClosing: code=" + i10 + ", reason=" + str + ", webSocket:" + webSocket + ",mWebSocket:" + this.f24130c);
        if (webSocket != null) {
            webSocket.cancel();
        }
        if (webSocket != this.f24130c) {
            C2841a.c("LiteCryptWsClient", "onClosing: not same websocket, do nothing");
            return;
        }
        if (this.e) {
            this.f24129a.f22722c.q();
        }
        synchronized (this) {
            try {
                if (!this.e) {
                    notify();
                }
                this.e = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c4  */
    @Override // okhttp3.WebSocketListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFailure(WebSocket webSocket, Throwable th2, Response response) {
        boolean z4;
        C1431a c1431a;
        C2807a c2807a;
        C2967a c2967a;
        J6.l lVarL;
        int iG;
        String str;
        C2841a.d("LiteCryptWsClient", "onFailure: " + th2 + ", " + response + " , webSocket:" + webSocket + ",mWebSocket:" + this.f24130c);
        if (webSocket != this.f24130c) {
            C2841a.c("LiteCryptWsClient", "onFailure: not same websocket, do nothing");
            return;
        }
        C2766d c2766d = this.f24129a;
        C2895a c2895a = c2766d.f22724g;
        boolean zContains = true;
        if (c2895a == null || c2895a.f23837c) {
            c2895a = (!c2766d.f22721a.a("track.enable", false) || (c1431a = c2766d.f22725h) == null) ? null : new C2895a(c1431a);
            z4 = true;
        } else {
            z4 = false;
        }
        String strString = "";
        String string = "";
        if (response != null) {
            try {
                strString = response.body().string();
                string = response.headers().toString();
                if (strString != null && strString.contains("device scope data validate error")) {
                    C2841a.c("LiteCryptWsClient", "onFailure: clear cached token");
                    this.f24129a.b();
                }
            } catch (IOException e) {
                C2841a.d("LiteCryptWsClient", C2841a.e(e));
            }
        }
        if (c2895a != null) {
            StringBuilder sb2 = new StringBuilder("onFailure: ");
            sb2.append(th2);
            sb2.append(", ");
            sb2.append(response);
            sb2.append(", body=");
            X.o(sb2, strString, ", header=", string, ", challengeId=");
            sb2.append(this.f24137l);
            c2895a.d("sdk.connect.error.msg", sb2.toString());
        }
        String strE = C2841a.e(th2);
        C2841a.d("LiteCryptWsClient", "onFailure: " + strE + ", " + response + ", body=" + strString + ", header=" + string);
        if (strE != null && strE.contains("SocketTimeoutException")) {
            C2766d c2766d2 = this.f24129a;
            c2766d2.f22722c.w(c2766d2);
        }
        if (response != null) {
            int iCode = response.code();
            this.f24132g = iCode;
            if (c2895a != null) {
                c2895a.c("sdk.connect.error.code", iCode);
            }
            int i10 = this.f24132g;
            if (i10 == 401) {
                c2807a = new C2807a(401, strString);
            } else {
                if (i10 == 500) {
                    c2807a = new C2807a(LongExposureModule.NEXT_UPDATE_DELAY, strString);
                }
                C2766d c2766d3 = this.f24129a;
                c2967a = this.d;
                c2766d3.getClass();
                if (c2967a == null) {
                    try {
                        lVarL = C2639a.f22223a.l(strString);
                    } catch (IOException unused) {
                        C2841a.d("Channel", "parse json failed: " + strString);
                    }
                    if (lVarL == null || !lVarL.v("status")) {
                        C2841a.d("Channel", "onFailure: unknown error, clean all cache");
                    } else {
                        J6.l lVarT = lVarL.t("status");
                        if (lVarT == null || !(lVarT instanceof s) || lVarT.A(com.xiaomi.onetrack.g.a.d) == null) {
                            C2841a.d("Channel", "onFailure: no error code, clean all cache");
                        } else {
                            iG = lVarT.A(com.xiaomi.onetrack.g.a.d).g();
                            if (iG == 40110018) {
                                c2967a.h();
                                str = "onFailure: aes key expired";
                            } else if (iG == 40110020 || iG == 40110021) {
                                c2967a.i();
                                str = "onFailure: rsa key expired";
                            } else {
                                if (iG == 40110022) {
                                    C2841a.d("Channel", "onFailure: miss key, switch to wss mode");
                                    c2766d3.r();
                                } else if (iG == 500) {
                                    c2967a.h();
                                    str = "onFailure: 500 Internal Server Error, clear aes cache";
                                } else {
                                    C2841a.d("Channel", "onFailure: unexpected code, clean all cache");
                                    c2967a.h();
                                    c2967a.i();
                                }
                                this.f24133h = iG;
                            }
                            C2841a.d("Channel", str);
                            this.f24133h = iG;
                        }
                    }
                    c2967a.h();
                    c2967a.i();
                    iG = 0;
                    this.f24133h = iG;
                } else {
                    iG = 0;
                    this.f24133h = iG;
                }
            }
            this.f24134i = c2807a;
            C2766d c2766d32 = this.f24129a;
            c2967a = this.d;
            c2766d32.getClass();
            if (c2967a == null) {
            }
        }
        String strE2 = C2841a.e(th2);
        if (response == null || response.code() != 426) {
            if (M2.b(strE2)) {
                zContains = false;
            } else if (!strE2.contains("Too many follow-up requests") && !strE2.contains("Expected 'Connection' header value 'Upgrade' but")) {
                zContains = strE2.contains("Control frames must be final.");
            }
        }
        if (zContains) {
            this.f24129a.r();
        }
        if (c2895a != null) {
            c2895a.e(System.currentTimeMillis(), "sdk.disconnect");
            if (z4) {
                c2895a.a();
            }
        }
        if (this.e) {
            this.f24129a.f22722c.q();
        }
        synchronized (this) {
            try {
                if (!this.e) {
                    notify();
                }
                this.e = false;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        String strE;
        Objects.toString(webSocket);
        Objects.toString(this.f24130c);
        try {
            try {
                C2967a c2967a = this.d;
                if (c2967a != null) {
                    str = new String(c2967a.f(2, C2692a.a(0, str.getBytes())));
                }
                f<?> fVarC = C2639a.c(str);
                if (fVarC.f22227c instanceof J6.l) {
                    C2841a.d("LiteCryptWsClient", "onMessage: failed to readInstruction from, " + ((i) fVarC.b).a() + ab.b + (fVarC.d().b() ? fVarC.d().a() : ""));
                    return;
                }
                C2841a.b("LiteCryptWsClient", "onMessage:" + ((i) fVarC.b).a() + ab.b + (fVarC.d().b() ? fVarC.d().a() : ""));
                if (this.e) {
                    this.f24129a.f22722c.b(fVarC);
                } else {
                    a(fVarC);
                }
            } catch (IOException | GeneralSecurityException e) {
                strE = "onMessage: Exception: " + C2841a.e(e);
                C2841a.d("LiteCryptWsClient", strE);
            }
        } catch (Exception e2) {
            strE = C2841a.e(e2);
            C2841a.d("LiteCryptWsClient", strE);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        String str;
        this.f24129a.p(System.currentTimeMillis(), "sdk.connect.ws.finish");
        C2841a.b("LiteCryptWsClient", "onOpen webSocket:" + webSocket + ",mWebSocket:" + this.f24130c);
        if (this.f24130c == null || (str = this.f24131f) == null || !str.startsWith("wss:")) {
            return;
        }
        synchronized (this) {
            try {
                f();
                this.f24129a.p(System.currentTimeMillis(), "sdk.connect.finish");
                this.e = true;
                this.f24129a.f22722c.n();
                if (webSocket == this.f24130c) {
                    notify();
                }
            } finally {
            }
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString byteString) {
        String strE;
        C2841a.b("LiteCryptWsClient", "onMessage: size=" + byteString.size() + ", webSocket:" + webSocket + ",mWebSocket:" + this.f24130c);
        try {
            byte[] byteArray = byteString.toByteArray();
            C2967a c2967a = this.d;
            if (c2967a != null) {
                byteArray = c2967a.f(2, byteString.toByteArray());
            }
            if (byteArray != null) {
                this.f24129a.f22722c.e(byteArray);
                return;
            }
            C2841a.d("LiteCryptWsClient", "onMessage: failed to decode bytes=" + byteString);
        } catch (GeneralSecurityException e) {
            strE = "onMessage1: Exception: " + C2841a.e(e);
            C2841a.d("LiteCryptWsClient", strE);
        } catch (Exception e2) {
            strE = C2841a.e(e2);
            C2841a.d("LiteCryptWsClient", strE);
        }
    }
}
