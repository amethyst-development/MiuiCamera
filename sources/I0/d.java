package I0;

import L0.d0;
import S3.g;
import V3.Q0;
import Xb.G;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.SystemClock;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mi_connect_sdk.api.ResultCode;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import nb.C3029a;
import org.json.JSONObject;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class d extends qb.b implements Q0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f3639m = C3377a.a("RemoteOnlineController");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DualVideoModuleBase f3640a;
    public DualVideoModuleBase b;
    public final qb.c d;
    public final C3029a e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IjkMediaPlayer f3644h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J0.a f3648l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3645i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3646j = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f3641c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f3642f = (ConnectivityManager) Global.getApplication().getSystemService("connectivity");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f3643g = new b();

    public class a extends C3029a.b.C0361a {
        public a() {
        }

        @Override // nb.C3029a.b
        public final void a() {
            Log.println(3, d.f3639m, "Bluetooth is turned OFF");
            qb.c cVar = d.this.d;
            if (cVar != null) {
                cVar.e(57005);
            }
        }
    }

    public static class b extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NonNull Network network) {
            qb.c cVar;
            Log.println(3, d.f3639m, "WiFi connection lost: " + network);
            d dVar = (d) Q0.a();
            if (dVar == null || (cVar = dVar.d) == null) {
                return;
            }
            cVar.e(57005);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            Log.println(3, d.f3639m, "WiFi connection unavailable");
        }
    }

    public d(@NonNull ActivityBase activityBase) {
        this.f3648l = new J0.a(activityBase);
        this.e = new C3029a(activityBase, new a());
        this.d = qb.c.q(activityBase, 2);
    }

    public final synchronized int B(@NonNull HashSet hashSet) {
        int i10;
        try {
            G.a();
            Log.println(3, f3639m, "available list: E");
            i10 = 0;
            for (c cVar : this.f3641c.values()) {
                if (cVar != null && cVar.f3637h == 1) {
                    Log.println(3, f3639m, cVar.toString());
                    hashSet.add(cVar);
                    i10++;
                }
            }
            Log.println(3, f3639m, "available list: X");
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }

    public final synchronized void G(@Nullable c cVar, boolean z4) {
        DualVideoModuleBase dualVideoModuleBase;
        if (this.f3646j != z4) {
            this.f3646j = z4;
            if (!z4 && cVar != null && (dualVideoModuleBase = this.b) != null) {
                dualVideoModuleBase.onConnectivityStateChanged(cVar);
            }
        }
    }

    public final synchronized void S() {
        if (this.d != null) {
            Log.println(3, f3639m, "sending CMD_START_SERVICE");
            this.d.e(47806);
        }
    }

    public final synchronized void T(String str, Surface surface) {
        if (this.f3645i) {
            return;
        }
        Locale locale = Locale.US;
        Size size = d0.e;
        String str2 = str + "?h264=2000-30-" + size.getWidth() + "-" + size.getHeight();
        Log.println(3, f3639m, "startStreaming: ".concat(str2));
        try {
            IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
            this.f3644h = ijkMediaPlayer;
            ijkMediaPlayer.setOption(2, "skip_loop_filter", 0L);
            this.f3644h.setOption(2, "skip_frame", 0L);
            this.f3644h.setOption(1, "fflags", "nobuffer");
            this.f3644h.setOption(1, "flush_packets", 1L);
            this.f3644h.setOption(1, "reorder_queue_size", 1048576L);
            this.f3644h.setOption(1, "buffer_size", CacheDataSink.DEFAULT_FRAGMENT_SIZE);
            this.f3644h.setOption(1, "max_delay", 1000000L);
            this.f3644h.setOption(1, "analyzeduration", 5000L);
            this.f3644h.setOption(1, "probesize", 51200L);
            this.f3644h.setOption(1, "formatprobesize", 1024L);
            this.f3644h.setOption(1, "fpsprobesize", 5L);
            this.f3644h.setOption(4, "infbuf", 1L);
            this.f3644h.setOption(4, "packet-buffering", 0L);
            this.f3644h.setOption(4, "start-on-prepared", 1L);
            this.f3644h.setOption(4, "max-fps", 30L);
            this.f3644h.setOption(4, "mediacodec", 1L);
            this.f3644h.setOption(4, "mediacodec-avc", 1L);
            this.f3644h.setOption(4, "mediacodec-hevc", 1L);
            this.f3644h.setOption(4, "max_cached_duration", C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            this.f3644h.setOption(4, "low_latency_mode", 1L);
            this.f3644h.setSurface(surface);
            this.f3644h.setDataSource(str2);
            this.f3644h.prepareAsync();
            this.f3644h.start();
            this.f3647k = 0;
            this.f3645i = true;
        } catch (IOException e) {
            C3377a.e(3, f3639m, "startStreaming failed: ", e);
        }
    }

    public final synchronized void Z() {
        this.f3641c.clear();
        if (this.d != null) {
            Log.println(3, f3639m, "sending CMD_STOP_SERVICE");
            this.d.e(57005);
        }
    }

    public final synchronized void h0() {
        Log.println(3, f3639m, "stopStreaming");
        this.f3645i = false;
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f3644h;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.stop();
                this.f3644h.release();
                this.f3644h = null;
            }
        } catch (RuntimeException e) {
            C3377a.e(3, f3639m, "stopStreaming failed: ", e);
        }
    }

    @Override // V3.Q0
    public final synchronized boolean isStreaming() {
        return this.f3645i;
    }

    public final synchronized void m(int i10) {
        try {
            c cVarS = s(i10);
            if (cVarS != null) {
                cVarS.f3638i = 1;
                DualVideoModuleBase dualVideoModuleBase = this.b;
                if (dualVideoModuleBase != null) {
                    dualVideoModuleBase.onConnectivityStateChanged(cVarS);
                }
                if (this.d != null) {
                    Log.println(3, f3639m, "sending CMD_START_CONNECTING: " + i10);
                    this.d.f(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T, i10);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void n(int i10) {
        try {
            c cVarS = s(i10);
            if (cVarS != null) {
                cVarS.f3638i = 6;
                DualVideoModuleBase dualVideoModuleBase = this.b;
                if (dualVideoModuleBase != null) {
                    dualVideoModuleBase.onConnectivityStateChanged(cVarS);
                }
                if (this.d != null) {
                    Log.println(3, f3639m, "sending CMD_START_DISCONNECTING");
                    this.d.f(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5, i10);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
    public final synchronized void onConnectionResult(int i10, int i11, String str, int i12) {
        try {
            String str2 = f3639m;
            Log.println(3, str2, "onConnectionResult: id = " + i11 + ", info = " + str);
            String strA = c.a(str);
            c cVarS = (strA == null || strA.isEmpty()) ? s(i11) : (c) this.f3641c.get(strA);
            if (cVarS == null) {
                return;
            }
            String string = null;
            if (ResultCode.fromInt(i12) == ResultCode.GENERAL_SUCCESS) {
                Log.println(3, str2, "connection: succeed (ip received)");
                try {
                    Objects.requireNonNull(str);
                    string = new JSONObject(str).getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                } catch (Exception unused) {
                    Log.println(3, c.f3632j, "Failed to extract 'ip' form '" + str + "'");
                }
                cVarS.e = string;
                cVarS.f3635f = -1;
            } else if (ResultCode.fromInt(i12) == ResultCode.REJECTED) {
                Log.println(3, str2, "connection: rejected");
                cVarS.f3638i = 4;
                cVarS.e = null;
                cVarS.f3635f = -1;
                DualVideoModuleBase dualVideoModuleBase = this.b;
                if (dualVideoModuleBase != null) {
                    dualVideoModuleBase.onConnectivityStateChanged(cVarS);
                }
            } else {
                Log.println(3, str2, "connection: failure");
                cVarS.f3638i = 3;
                cVarS.e = null;
                cVarS.f3635f = -1;
                DualVideoModuleBase dualVideoModuleBase2 = this.b;
                if (dualVideoModuleBase2 != null) {
                    dualVideoModuleBase2.onConnectivityStateChanged(cVarS);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
    public final synchronized void onDisconnection(int i10, int i11) {
        c cVarS = s(i11);
        if (cVarS != null) {
            cVarS.f3638i = 7;
            cVarS.e = null;
            cVarS.f3635f = -1;
            DualVideoModuleBase dualVideoModuleBase = this.b;
            if (dualVideoModuleBase != null) {
                dualVideoModuleBase.onConnectivityStateChanged(cVarS);
            }
        }
    }

    @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
    public final synchronized void onEndpointFound(int i10, int i11, String str, byte[] bArr) {
        try {
            G.a();
            String strA = c.a(str);
            if (strA != null && !strA.isEmpty()) {
                c cVar = (c) this.f3641c.get(strA);
                if (cVar == null) {
                    cVar = new c(i11, str);
                    this.f3641c.put(strA, cVar);
                } else {
                    cVar.d = c.b(str);
                }
                cVar.f3636g = SystemClock.elapsedRealtime();
                cVar.f3637h = 1;
                DualVideoModuleBase dualVideoModuleBase = this.f3640a;
                if (dualVideoModuleBase != null) {
                    dualVideoModuleBase.onAvailabilityStateChanged(cVar);
                }
            }
        } finally {
        }
    }

    @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
    public final synchronized void onEndpointLost(int i10, int i11, String str) {
        try {
            G.a();
            String strA = c.a(str);
            if (strA != null && !strA.isEmpty()) {
                c cVar = (c) this.f3641c.get(strA);
                if (cVar == null) {
                    cVar = new c(i11, str);
                    this.f3641c.put(strA, cVar);
                }
                cVar.f3636g = SystemClock.elapsedRealtime();
                cVar.f3637h = 2;
                DualVideoModuleBase dualVideoModuleBase = this.f3640a;
                if (dualVideoModuleBase != null) {
                    dualVideoModuleBase.onAvailabilityStateChanged(cVar);
                }
            }
        } finally {
        }
    }

    @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
    public final synchronized void onPayloadReceived(int i10, int i11, byte[] bArr) {
        int i12;
        DualVideoModuleBase dualVideoModuleBase;
        if (bArr == null) {
            Log.println(3, f3639m, "onPayloadReceived: empty payload");
            return;
        }
        String str = new String(bArr);
        String str2 = c.f3632j;
        try {
            i12 = new JSONObject(str).getInt("rtsp_port");
        } catch (Exception unused) {
            Log.println(3, c.f3632j, "Failed to extract 'rtsp_port' form '" + str + "'");
            i12 = -1;
        }
        if (i12 == -1) {
            Log.println(3, f3639m, "onPayloadReceived: illegal port: " + i12);
            return;
        }
        c cVarS = s(i11);
        if (cVarS == null) {
            Log.println(3, f3639m, "onPayloadReceived: device not found");
            return;
        }
        cVarS.f3638i = 2;
        cVarS.f3635f = i12;
        Log.println(3, f3639m, "connection: succeed (port received)");
        if (cVarS.c() != null && (dualVideoModuleBase = this.b) != null) {
            dualVideoModuleBase.onConnectivityStateChanged(cVarS);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        Log.println(3, f3639m, "registerProtocol");
        g.a.f8386a.a(Q0.class, this);
        synchronized (this) {
            try {
                this.f3641c.clear();
                this.e.a();
                ConnectivityManager connectivityManager = this.f3642f;
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.f3643g);
                }
                this.d.o(this);
                this.d.i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Nullable
    public final synchronized c s(int i10) {
        for (c cVar : this.f3641c.values()) {
            if (cVar != null && cVar.f3633a == i10) {
                return cVar;
            }
        }
        return null;
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        Log.println(3, f3639m, "unRegisterProtocol");
        g.a.f8386a.b(Q0.class, this);
        h0();
        Z();
        synchronized (this) {
            try {
                this.f3641c.clear();
                C3029a c3029a = this.e;
                C3029a.C0360a c0360a = c3029a.f26740c;
                if (c0360a != null) {
                    c3029a.f26739a.unregisterReceiver(c0360a);
                    c3029a.f26740c = null;
                }
                ConnectivityManager connectivityManager = this.f3642f;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(this.f3643g);
                }
                qb.c cVar = this.d;
                if (cVar != null) {
                    synchronized (cVar.f27684l) {
                        cVar.f27684l.remove(this);
                    }
                    this.d.u();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
