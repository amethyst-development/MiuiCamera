package Z8;

import A.M2;
import Z8.h;
import Z8.h.b;
import a9.C1169a;
import android.util.Log;
import com.xiaomi.ai.android.utils.NetworkUtils;
import com.xiaomi.onetrack.util.ab;
import d9.C2230b;
import f9.C2366b5;
import f9.E3;
import f9.E4;
import fc.C2588a;
import i9.AbstractC2763a;
import j9.C2807a;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k9.C2841a;
import l9.C2895a;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Wg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10496a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10497c;
    public a d;
    public HashSet e;

    public class a extends Thread {
        public static final /* synthetic */ int d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10498a = false;
        public boolean b = false;

        public a() {
        }

        public final int a(int i10) {
            if (i10 <= 0) {
                return 0;
            }
            if (i10 > 10) {
                i10 = 10;
            }
            int iB = b.this.f10496a.b.b("connection.max_reconnect_interval", 0);
            if (iB < 1800) {
                iB = 1800;
            }
            int iPow = ((int) Math.pow(2.0d, i10)) - 1;
            int iPow2 = ((int) Math.pow(2.0d, i10 + 1.0f)) - 1;
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.setSeed(UUID.randomUUID().toString().getBytes());
            int iNextInt = secureRandom.nextInt(iPow2 - iPow) + iPow;
            return iNextInt > iB ? iB : iNextInt;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX WARN: Removed duplicated region for block: B:99:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            String str;
            String str2;
            b bVar;
            String str3;
            String str4;
            C2841a.b("ChannelManager", "ReconnectRunnable begin");
            e eVar = b.this.f10496a;
            AbstractC2763a abstractC2763a = eVar.f10509f;
            if (abstractC2763a == null) {
                C2841a.d("ChannelManager", "ReconnectThread: reconnect failed, channel is null");
                b.this.d = null;
                return;
            }
            int iC = eVar.c();
            int iF = abstractC2763a.f();
            C2841a.b("ChannelManager", "currentChannelType =" + iF + ", nextChannelType=" + iC);
            if (iC != iF) {
                b.this.f10496a.b(iC, true);
            }
            if (this.b) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e) {
                    C2841a.d("ChannelManager", Log.getStackTraceString(e));
                }
            }
            while (b.this.f10497c) {
                try {
                    try {
                        synchronized (this) {
                            this.f10498a = true;
                        }
                        try {
                            b bVar2 = b.this;
                            int i10 = bVar2.b;
                            bVar2.b = i10 + 1;
                            int iA = a(i10);
                            C2841a.c("ChannelManager", "ReconnectThread: getSleepTime:" + iA);
                            if (iA > 0) {
                                Thread.sleep(((long) iA) * 1000);
                            }
                        } catch (InterruptedException unused) {
                            C2841a.d("ChannelManager", " interrupt from sleep , start connect");
                        }
                        synchronized (this) {
                            this.f10498a = false;
                        }
                        if (NetworkUtils.a(b.this.f10496a.f10515l)) {
                            e eVar2 = b.this.f10496a;
                            AbstractC2763a abstractC2763a2 = eVar2.f10509f;
                            if (abstractC2763a2 != null) {
                                E4 e4 = abstractC2763a2.e;
                                E3 e3B = NetworkUtils.b(eVar2.f10515l);
                                e4.getClass();
                                e4.e = C2588a.c(e3B);
                                if (abstractC2763a2.k()) {
                                    break;
                                }
                                if (abstractC2763a2.f22726i) {
                                    C2841a.c("ChannelManager", "ReconnectThread: reconnect failed, try wss");
                                    b.this.f10496a.b.e("connection.enable_lite_crypt", false);
                                    b.this.f10496a.b(0, true);
                                    AbstractC2763a abstractC2763a3 = b.this.f10496a.f10509f;
                                    if (abstractC2763a3 == null) {
                                        str3 = "ChannelManager";
                                        str4 = "ReconnectThread: use ws channel, channel is null";
                                    } else {
                                        abstractC2763a3.k();
                                        bVar = b.this;
                                        if (!bVar.f10497c && bVar.f10496a.b.b("connection.keep_alive_type", 0) == 0) {
                                            synchronized (this) {
                                                this.b = true;
                                            }
                                        }
                                    }
                                } else {
                                    str = "ChannelManager";
                                    str2 = "ReconnectThread: reconnect failed, times=" + b.this.b;
                                }
                            } else {
                                str3 = "ChannelManager";
                                str4 = "ReconnectThread: reconnect failed, channel is null";
                            }
                            C2841a.d(str3, str4);
                            break;
                        }
                        str = "ChannelManager";
                        str2 = "ReconnectThread: network is not available";
                        C2841a.c(str, str2);
                        bVar = b.this;
                        if (!bVar.f10497c) {
                            break;
                        }
                    } catch (Throwable th2) {
                        synchronized (b.this) {
                            b.this.d = null;
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    C2841a.d("ChannelManager", Log.getStackTraceString(e2));
                    synchronized (b.this) {
                        b.this.d = null;
                    }
                }
            }
            synchronized (b.this) {
                b.this.d = null;
            }
            C2841a.b("ChannelManager", "ReconnectRunnable end");
        }
    }

    public final void B(boolean z4) {
        boolean z7;
        String str;
        String str2;
        C2841a.b("ChannelManager", " asyncConnect : is reconnect = " + z4);
        synchronized (this) {
            try {
                AbstractC2763a abstractC2763a = this.f10496a.f10509f;
                if (abstractC2763a == null) {
                    C2841a.c("ChannelManager", "reconnect: already released");
                    return;
                }
                if (abstractC2763a.g()) {
                    C2841a.b("ChannelManager", "reconnect: already connected");
                    return;
                }
                a aVar = this.d;
                if (aVar == null) {
                    this.b = 0;
                    this.f10497c = true;
                    a aVar2 = new a();
                    this.d = aVar2;
                    synchronized (aVar2) {
                        aVar2.b = z4;
                    }
                    this.d.start();
                    str = "ChannelManager";
                    str2 = "reconnect: start new reconnect thread";
                } else {
                    int i10 = a.d;
                    synchronized (aVar) {
                        z7 = aVar.f10498a;
                    }
                    if (z7) {
                        this.b = 0;
                        if (!z4) {
                            a aVar3 = this.d;
                            synchronized (aVar3) {
                                aVar3.b = false;
                            }
                        }
                        this.d.interrupt();
                        str = "ChannelManager";
                        str2 = "reconnect: interrupt reconnect thread";
                    } else {
                        str = "ChannelManager";
                        str2 = "reconnect: is already connecting";
                    }
                }
                C2841a.b(str, str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Wg.b
    public final String a(String str) {
        Y8.g gVar = (Y8.g) this.f10496a.a(Y8.g.class);
        if (gVar != null) {
            return gVar.a(str);
        }
        return null;
    }

    @Override // Wg.b
    public final void b(g9.f fVar) {
        String str;
        this.b = 0;
        this.f10496a.f10518o.d(fVar);
        if (this.e.contains(((g9.i) fVar.b).a())) {
            g gVar = this.f10496a.f10508c;
            gVar.getClass();
            C2841a.b("InstructionManager", "handleSpeakInstruction:" + ((g9.i) fVar.b).a() + ab.b + (fVar.d().b() ? fVar.d().a() : ""));
            if (gVar.b.d.a(fVar)) {
                synchronized (gVar) {
                    gVar.a(fVar);
                }
            } else {
                C2841a.c("InstructionManager", "handleSpeakInstruction: discard " + ((g9.i) fVar.b).a() + ab.b + (fVar.d().b() ? fVar.d().a() : ""));
            }
        }
        this.f10496a.f10511h.obtainMessage(1, fVar).sendToTarget();
        h hVar = this.f10496a.f10516m;
        hVar.c();
        C2588a<String> c2588aD = fVar.d();
        g9.i iVar = (g9.i) fVar.b;
        if (c2588aD == null) {
            C2841a.d("TimeoutManager", "updateStat:dialogId is null," + iVar.a());
            return;
        }
        if (c2588aD.b()) {
            String strA = c2588aD.a();
            ConcurrentHashMap concurrentHashMap = hVar.e;
            h.a aVar = (h.a) concurrentHashMap.get(strA);
            if (aVar == null) {
                C2841a.b("TimeoutManager", "updateStat(Instruction instruction):dialogStatus is null, eventId=" + strA);
                return;
            }
            String strA2 = iVar.a();
            strA2.getClass();
            str = aVar.f10528a;
            switch (strA2) {
                case "SpeechSynthesizer.Speak":
                    hVar.a(aVar);
                    aVar.e = 5;
                    hVar.f10527h = str;
                    break;
                case "System.Heartbeat":
                    break;
                case "Dialog.Finish":
                    aVar.e = 8;
                    hVar.a(aVar);
                    concurrentHashMap.remove(str);
                    return;
                case "SpeechSynthesizer.FinishSpeakStream":
                    hVar.a(aVar);
                    aVar.e = 7;
                    return;
                case "SpeechRecognizer.RecognizeResult":
                    hVar.a(aVar);
                    ((C2366b5) fVar.f22227c).getClass();
                    aVar.e = 2;
                    aVar.f10530f++;
                    break;
                default:
                    return;
            }
            hVar.b(aVar);
        }
    }

    @Override // Wg.b
    public final void c(C2807a c2807a) {
        int size;
        boolean z4;
        C2841a.d("ChannelManager", "onError:" + c2807a.f23025a + ab.b + c2807a.b);
        this.f10496a.f10518o.b(false);
        a aVar = this.d;
        if (aVar != null) {
            synchronized (aVar) {
                z4 = aVar.b;
            }
            if (z4) {
                C2841a.b("ChannelManager", " not callback error on backoff reconnect ");
                return;
            }
        }
        Y8.d dVar = (Y8.d) this.f10496a.a(Y8.d.class);
        if (dVar != null) {
            C2841a.b("ChannelManager", "capability.onError");
            dVar.a();
        }
        k kVar = this.f10496a.f10512i;
        synchronized (kVar) {
            size = kVar.f10547f.size();
        }
        if (size > 0) {
            this.f10496a.f10512i.b();
        }
    }

    @Override // Wg.b
    public final void d(C2895a c2895a) {
        e eVar = this.f10496a;
        String strC = NetworkUtils.c(eVar.f10515l);
        c2895a.d("network", strC);
        if ("WIFI".equals(strC)) {
            c2895a.c("network.wifi.signal.level", NetworkUtils.d(eVar.f10515l));
        } else {
            c2895a.d("network.data.carrier.type", NetworkUtils.e(eVar.f10515l));
        }
    }

    @Override // Wg.b
    public final void e(byte[] bArr) {
        h.a aVar;
        C2895a c2895a;
        C2895a c2895a2;
        j jVar = this.f10496a.f10518o;
        e eVar = jVar.f10537c;
        if (eVar.b.a("track.enable", false)) {
            String str = eVar.d.b;
            if (!M2.b(str) && !M2.b(str) && (c2895a2 = (C2895a) jVar.f10538f.get(str)) != null && c2895a2.b("v5.sdk.tts.recv.first.binary.in") == 0) {
                C2841a.b("TrackManager", "handleTtsStream: " + str);
                c2895a2.e(System.currentTimeMillis(), "v5.sdk.tts.recv.first.binary.in");
            }
        }
        g gVar = this.f10496a.f10508c;
        j jVar2 = gVar.b.f10518o;
        e eVar2 = jVar2.f10537c;
        if (eVar2.b.a("track.enable", false)) {
            String str2 = eVar2.d.b;
            if (!M2.b(str2) && !M2.b(str2) && (c2895a = (C2895a) jVar2.f10538f.get(str2)) != null && c2895a.b("v5.sdk.tts.recv.first.binary.out") == 0) {
                C2841a.b("TrackManager", "handleTtsStreamInQueue: " + str2);
                c2895a.e(System.currentTimeMillis(), "v5.sdk.tts.recv.first.binary.out");
            }
        }
        synchronized (gVar) {
            try {
                C1169a c1169a = gVar.f10522c;
                if (c1169a != null) {
                    c1169a.a(bArr, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h hVar = this.f10496a.f10516m;
        hVar.c();
        String str3 = hVar.f10527h;
        if (str3 == null || (aVar = (h.a) hVar.e.get(str3)) == null) {
            return;
        }
        hVar.a(aVar);
        aVar.e = 6;
        aVar.f10531g++;
        hVar.b(aVar);
    }

    @Override // Wg.b
    public final boolean f(String str, String str2) {
        Y8.g gVar = (Y8.g) this.f10496a.a(Y8.g.class);
        if (gVar == null) {
            return false;
        }
        gVar.c(str, str2);
        return true;
    }

    @Override // Wg.b
    public final void g() {
        C2841a.b("ChannelManager", "onGetToken");
        if (((Y8.a) this.f10496a.a(Y8.a.class)) != null) {
            throw new IllegalStateException("onGetToken not Override");
        }
        C2841a.d("ChannelManager", "onGetToken: AuthCapability was not registered");
    }

    @Override // Wg.b
    public final void i(String str) {
        Y8.g gVar = (Y8.g) this.f10496a.a(Y8.g.class);
        if (gVar != null) {
            gVar.b(str);
        }
    }

    @Override // Wg.b
    public final void m(AbstractC2763a abstractC2763a) {
        C2841a.b("ChannelManager", "onGetAuthorizationToken");
        if (((Y8.a) this.f10496a.a(Y8.a.class)) != null) {
            throw new IllegalStateException("onGetAuthorizationTokens not Override");
        }
        abstractC2763a.o("sdk.connect.error.msg", "onGetAuthorizationToken error : capability is null");
        C2841a.d("ChannelManager", "onGetAuthorizationToken: AuthCapability was not registered");
    }

    @Override // Wg.b
    public final void n() {
        C2841a.b("ChannelManager", "onConnected");
        this.f10496a.f10511h.removeCallbacksAndMessages(null);
        g gVar = this.f10496a.f10508c;
        synchronized (gVar) {
            try {
                C1169a c1169a = gVar.f10522c;
                if (c1169a != null) {
                    c1169a.b();
                }
            } finally {
            }
        }
        k kVar = this.f10496a.f10512i;
        synchronized (kVar) {
            kVar.c();
            kVar.removeMessages(3);
        }
        if (this.f10496a.b.b("connection.keep_alive_type", 0) != 0) {
            h hVar = this.f10496a.f10516m;
            int iB = hVar.b.b.b("connection.max_keep_alive_time", 0);
            synchronized (hVar) {
                try {
                    ScheduledFuture<?> scheduledFuture = hVar.f10526g;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                    }
                    hVar.f10526g = hVar.f10523a.schedule(hVar.new b(), iB, TimeUnit.SECONDS);
                } finally {
                }
            }
        }
        Y8.c cVar = (Y8.c) this.f10496a.a(Y8.c.class);
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // Wg.b
    public final void q() {
        C2841a.d("ChannelManager", "onDisconnected");
        boolean z4 = false;
        this.f10496a.f10518o.b(false);
        synchronized (this) {
            if (this.d == null) {
                if (this.f10496a.b.b("connection.keep_alive_type", 0) == 0) {
                    this.f10497c = true;
                    a aVar = new a();
                    this.d = aVar;
                    synchronized (aVar) {
                        aVar.b = true;
                    }
                    this.d.start();
                } else {
                    C2841a.c("ChannelManager", "onDisconnected: will not reconnect");
                }
                z4 = true;
            } else {
                C2841a.c("ChannelManager", "onDisconnected: is already reconnecting or do not need reconnect");
            }
        }
        if (z4) {
            Y8.c cVar = (Y8.c) this.f10496a.a(Y8.c.class);
            if (cVar != null) {
                cVar.b();
            }
            Y8.d dVar = (Y8.d) this.f10496a.a(Y8.d.class);
            if (dVar != null) {
                dVar.a();
            }
        }
        this.f10496a.f10512i.b();
        h hVar = this.f10496a.f10516m;
        synchronized (hVar) {
            try {
                ScheduledFuture<?> scheduledFuture = hVar.f10526g;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    hVar.f10526g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Wg.b
    public final void w(AbstractC2763a abstractC2763a) {
        if (!"xmd".equals(C2230b.a(this.f10496a.f10515l, "aivs_cloud_control", "link_mode")) || M2.b(a("xmd_ws_expire_at"))) {
            return;
        }
        C2841a.b("ChannelManager", "detectWeakNetwork: clear wss expire time in xmd mode");
        i("xmd_ws_expire_at");
    }
}
