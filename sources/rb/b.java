package rb;

import A.B2;
import A.C0580j3;
import A.C0600n3;
import A.C0642w1;
import A.P;
import A3.s2;
import Eg.E0;
import L2.i;
import Wb.e;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.analytics.r;
import com.xiaomi.continuity.netbus.DeviceInfo;
import com.xiaomi.continuity.netbus.DiscoveryResultData;
import com.xiaomi.continuity.netbus.IpLinkAddress;
import com.xiaomi.continuity.netbus.LinkAddress;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.RegisterServiceResultData;
import com.xiaomi.continuity.netbus.StartDiscoveryOptions;
import com.xiaomi.continuity.netbus.StartDiscoveryOptionsV2;
import com.xiaomi.continuity.netbus.StopDiscoveryOptions;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.mi_connect_sdk.api.AppConfig;
import com.xiaomi.mi_connect_sdk.api.DefaultMiApp;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import com.xiaomi.mi_connect_sdk.api.MiConnect;
import com.xiaomi.mi_connect_sdk.api.ResultCode;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Objects;
import lc.C2901c;
import lc.InterfaceC2902d;
import lc.m;
import lc.n;
import lc.o;
import lc.p;
import lc.q;
import lc.x;
import lc.z;
import mc.C2974a;
import pb.C3154a;
import rb.b;
import rb.e;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends rb.e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f27907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f27908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f f27909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C3234a f27910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final g f27911y;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10;
            int i11;
            int i12 = message.what;
            if (i12 == 57005 || i12 == 57006) {
                b bVar = b.this;
                int i13 = bVar.f27907u;
                if (i13 >= 10) {
                    Log.println(3, rb.e.f27921t, "discovery times > 10");
                    return;
                }
                e.c cVar = bVar.b;
                E0 e02 = null;
                if (((cVar != null && (i10 = cVar.f9874f) >= 0) ? cVar.e[i10].f9886a : null) != bVar.f27926j) {
                    if (cVar != null && (i11 = cVar.f9874f) >= 0) {
                        e02 = cVar.e[i11].f9886a;
                    }
                    if (e02 != bVar.f27927k) {
                        return;
                    }
                }
                bVar.f27907u = i13 + 1;
                bVar.y();
                bVar.w();
                bVar.f27908v.sendEmptyMessageDelayed(57006, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
    }

    /* JADX INFO: renamed from: rb.b$b, reason: collision with other inner class name */
    public class C0394b implements InterfaceC2902d<RegisterServiceResultData> {
        public C0394b() {
        }

        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(3, rb.e.f27921t, B2.e(i10, i10, "LyraIDM registerService onError code = ", ",msg = "));
            b.this.f27928l.onServiceError(i10, str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(RegisterServiceResultData registerServiceResultData) {
            d.InterfaceC0269d cVar;
            d.e eVar;
            Log.println(3, rb.e.f27921t, "LyraIDM registerService Lyra onSuccess  = " + registerServiceResultData);
            b bVar = b.this;
            lc.e eVar2 = bVar.f27930n;
            rb.c cVar2 = new rb.c(this);
            eVar2.getClass();
            final f fVar = bVar.f27909w;
            Objects.requireNonNull(fVar);
            final NetBusManager netBusManager = eVar2.f23847a;
            netBusManager.getClass();
            C2901c c2901cA = s2.a("registerDiscoveryListener serviceId:%s, listener:%s", new Object[]{"00070B2B", fVar});
            final ResultReceiver resultReceiverA = netBusManager.a(c2901cA);
            boolean zB = jc.d.a(netBusManager.b).b("device.DEVICE_INFO_V2");
            com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar = netBusManager.f18634a;
            if (zB) {
                d.e eVar3 = new d.e() { // from class: lc.u
                    @Override // com.xiaomi.continuity.netbus.d.e
                    public final void a(IInterface iInterface) {
                        ((com.xiaomi.continuity.netbus.c) iInterface).Y(netBusManager.f18635c, new NetBusManager.a(fVar), resultReceiverA);
                    }
                };
                cVar = new Lc.b(9, netBusManager, c2901cA);
                eVar = eVar3;
            } else {
                d.e eVar4 = new d.e() { // from class: lc.v
                    @Override // com.xiaomi.continuity.netbus.d.e
                    public final void a(IInterface iInterface) {
                        ((com.xiaomi.continuity.netbus.c) iInterface).s0(netBusManager.f18635c, new NetBusManager.a(fVar), resultReceiverA);
                    }
                };
                cVar = new c2.c(4, netBusManager, c2901cA);
                eVar = eVar4;
            }
            dVar.c(eVar, cVar);
            c2901cA.d(new i(cVar2));
            c2901cA.c(new androidx.constraintlayout.core.state.a(cVar2));
        }
    }

    public class c implements InterfaceC2902d<Void> {
        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(3, rb.e.f27921t, "unregisterDiscoveryListener: onError msg = " + str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(Void r22) {
            Log.println(3, rb.e.f27921t, "unregisterDiscoveryListener: onSuccess");
        }
    }

    public class d implements InterfaceC2902d<DiscoveryResultData> {
        public d() {
        }

        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(5, rb.e.f27921t, P.e(i10, "LyraIDM startDiscovery Lyra onError code = ", ",msg = ", str));
            b.this.f27928l.onDiscoveryResult(false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(DiscoveryResultData discoveryResultData) {
            Log.println(3, rb.e.f27921t, "LyraIDM startDiscovery Lyra onSuccess " + discoveryResultData);
            b.this.f27928l.onDiscoveryResult(true);
        }
    }

    public class e implements InterfaceC2902d<DiscoveryResultData> {
        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(5, rb.e.f27921t, "stopDiscovery: onError msg = " + str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(DiscoveryResultData discoveryResultData) {
            Log.println(3, rb.e.f27921t, "stopDiscovery: onSuccess ");
        }
    }

    public class f implements lc.i {
        public f() {
        }

        public final void a(final DeviceInfo deviceInfo) {
            final String deviceId = deviceInfo.getDeviceId();
            Log.println(3, rb.e.f27921t, "LyraIDM Lyra onDeviceFound: deviceId = " + deviceId);
            C2901c c2901cA = b.this.f27931o.a(new int[]{128}[0], deviceId);
            c2901cA.d(new C2901c.b() { // from class: rb.d
                @Override // lc.C2901c.b
                public final void e(Parcelable parcelable) {
                    LinkAddress linkAddress = (LinkAddress) parcelable;
                    b.f fVar = this.f27919a;
                    fVar.getClass();
                    if (linkAddress instanceof IpLinkAddress) {
                        C3154a c3154a = new C3154a(deviceId, ((IpLinkAddress) linkAddress).getIp().getIp(), deviceInfo.getDeviceName());
                        b bVar = b.this;
                        if (!bVar.f27908v.hasMessages(57005)) {
                            bVar.f27928l.onEndpointFound(c3154a, 1);
                        } else {
                            bVar.f27908v.postDelayed(new G2.d(7, fVar, c3154a), 5000L);
                        }
                    }
                }
            });
            c2901cA.c(new androidx.concurrent.futures.a(15));
        }

        public final void b(DeviceInfo deviceInfo) {
            Log.println(3, rb.e.f27921t, "onDeviceLost: deviceInfo " + deviceInfo);
            String deviceId = deviceInfo.getDeviceId();
            b.this.f27931o.a(new int[]{128}[0], deviceId).d(new r(this, deviceId, deviceInfo));
        }
    }

    public class g extends qb.b {
        public g() {
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onDiscoveryResult(int i10, int i11) {
            int i12 = h.f27917a[ResultCode.fromInt(i11).ordinal()];
            if (i12 == 1 || i12 == 2) {
                return;
            }
            if (i12 == 3 || i12 == 4) {
                Log.println(3, rb.e.f27921t, "LyraIDM startDiscovery IDM onSuccess");
            } else {
                Log.println(3, rb.e.f27921t, "LyraIDM startDiscovery IDM onError");
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onEndpointFound(int i10, int i11, String str, byte[] bArr) {
            String str2 = rb.e.f27921t;
            StringBuilder sbG = Mf.f.g(i11, "LyraIDM IDM onDeviceFound: endpointId = ", ",flag = ");
            sbG.append(Arrays.toString(bArr));
            Log.println(3, str2, sbG.toString());
            if (bArr != null && bArr.length > 1 && bArr[0] == 1) {
                Log.println(3, str2, "LyraIDM onEndpointFound ignore ++");
                return;
            }
            b bVar = b.this;
            bVar.f27908v.removeMessages(57006);
            String strA = C3154a.a(str);
            String strB = C3154a.b(str);
            String strC = C3154a.c(str);
            if (strB == null || strB.isEmpty()) {
                return;
            }
            bVar.f27928l.onEndpointFound(new C3154a(strA, strB, strC, 0), 2);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onEndpointLost(int i10, int i11, String str) {
            int i12;
            Log.println(3, rb.e.f27921t, "LyraIDM IDM onEndpointLost endpointId = " + i11);
            String strA = C3154a.a(str);
            String strB = C3154a.b(str);
            String strC = C3154a.c(str);
            if (strB == null || strB.isEmpty()) {
                return;
            }
            C3154a c3154a = new C3154a(strA, strB, strC);
            b bVar = b.this;
            bVar.f27928l.onEndpointLost(c3154a);
            e.c cVar = bVar.b;
            E0 e02 = null;
            if (cVar != null && (i12 = cVar.f9874f) >= 0) {
                e02 = cVar.e[i12].f9886a;
            }
            if (e02 == bVar.f27927k) {
                bVar.y();
                bVar.w();
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceBind() {
            Log.println(3, rb.e.f27921t, "LyraIDM registerService IDM onSuccess");
            b bVar = b.this;
            bVar.f27907u = 0;
            a aVar = bVar.f27908v;
            aVar.removeMessages(57006);
            aVar.sendEmptyMessageDelayed(57005, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceError(int i10) {
            Log.println(3, rb.e.f27921t, "LyraIDM registerService IDM onError errorCode = " + i10);
            b.this.f27908v.removeMessages(57006);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceUnbind() {
            Log.println(3, rb.e.f27921t, "IDM onServiceUnbind");
            b bVar = b.this;
            bVar.f27908v.removeMessages(57005);
            bVar.f27908v.removeMessages(57006);
        }
    }

    public static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27917a;

        static {
            int[] iArr = new int[ResultCode.values().length];
            f27917a = iArr;
            try {
                iArr[ResultCode.STOP_DISCOVERY_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27917a[ResultCode.STOP_DISCOVERY_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27917a[ResultCode.START_DISCOVERY_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27917a[ResultCode.ALREADY_DISCOVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [rb.a] */
    public b(Application application) {
        super(application);
        this.f27907u = 0;
        this.f27908v = new a(Looper.getMainLooper());
        this.f27909w = new f();
        this.f27910x = new lc.f() { // from class: rb.a
            @Override // lc.f
            public final void binderDied() {
                b bVar = this.f27906a;
                bVar.getClass();
                Log.println(5, e.f27921t, "client binderDied");
                bVar.f27928l.onServiceUnbind();
            }
        };
        this.f27911y = new g();
        Log.println(3, rb.e.f27921t, "Client create");
    }

    @Override // pb.c
    public final int k() {
        return 2;
    }

    @Override // pb.c
    public final void m() {
        this.f27922f = new e.g();
        this.f27923g = new e.c();
        this.f27924h = new e.b();
        this.f27926j = new e.d(this);
        this.f27927k = new e.C0395e(this);
        e.g gVar = this.f27922f;
        e.c cVar = this.b;
        Object obj = e.c.f9871q;
        cVar.a(gVar, null);
        a(this.f27923g, this.f27922f);
        a(this.f27924h, this.f27922f);
        a(this.f27926j, this.f27924h);
        a(this.f27927k, this.f27926j);
    }

    @Override // rb.e
    public final void p() {
        this.f27907u = 0;
        a aVar = this.f27908v;
        aVar.removeMessages(57005);
        aVar.removeMessages(57006);
        aVar.sendEmptyMessageDelayed(57005, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // rb.e
    public final void s() {
        d.e pVar;
        d.InterfaceC0269d qVar;
        String str = rb.e.f27921t;
        Log.println(3, str, "startDiscovery: E");
        lc.e eVar = this.f27930n;
        if (eVar == null) {
            Log.println(3, str, "startDiscovery: lyra not started yet");
            return;
        }
        StartDiscoveryOptions startDiscoveryOptions = new StartDiscoveryOptions();
        int i10 = startDiscoveryOptions.f18647a | 4;
        startDiscoveryOptions.f18647a = i10;
        startDiscoveryOptions.b = 1;
        startDiscoveryOptions.f18648c = 4;
        StartDiscoveryOptionsV2 startDiscoveryOptionsV2 = new StartDiscoveryOptionsV2();
        startDiscoveryOptionsV2.f18651a = i10;
        startDiscoveryOptionsV2.b = 1;
        startDiscoveryOptionsV2.f18652c = 4;
        startDiscoveryOptionsV2.d = startDiscoveryOptions.d;
        startDiscoveryOptionsV2.e = startDiscoveryOptions.e;
        startDiscoveryOptionsV2.f18653f = startDiscoveryOptions.f18649f;
        startDiscoveryOptionsV2.f18654g = startDiscoveryOptions.f18650g;
        startDiscoveryOptionsV2.f18655h = true;
        startDiscoveryOptionsV2.f18656i = true;
        d dVar = new d();
        NetBusManager netBusManager = eVar.f23847a;
        netBusManager.getClass();
        boolean z4 = x.f23872a;
        C2901c c2901cA = s2.a("startDiscovery V2 serviceId:%s, options:%s, version:%s", new Object[]{"00070B2B", startDiscoveryOptionsV2, "4.0.280.10.0305162"});
        ResultReceiver resultReceiverA = netBusManager.a(c2901cA);
        boolean zB = jc.d.a(netBusManager.b).b("netbus.DISC_ADV_OPTION_V2");
        com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar2 = netBusManager.f18634a;
        if (zB) {
            pVar = new n(netBusManager, startDiscoveryOptionsV2, resultReceiverA, 0);
            qVar = new o(netBusManager, c2901cA, 0);
        } else {
            pVar = new p(netBusManager, startDiscoveryOptionsV2, resultReceiverA, 0);
            qVar = new q(netBusManager, c2901cA, 0);
        }
        dVar2.c(pVar, qVar);
        c2901cA.d(new C0642w1(dVar));
        c2901cA.c(new C0580j3(dVar, 10));
        w();
        Log.println(3, str, "startDiscovery: X");
    }

    @Override // rb.e
    public final void t() {
        String str = rb.e.f27921t;
        Log.println(3, str, "startService: E");
        if (this.f27930n != null) {
            Log.println(3, str, "Lyra startService: already started");
            return;
        }
        Context context = this.d;
        this.f27931o = com.xiaomi.continuity.netbus.a.b(context);
        lc.e eVarA = lc.e.a(context);
        this.f27930n = eVarA;
        eVarA.b(new C0394b());
        lc.e eVar = this.f27930n;
        C3234a c3234a = this.f27910x;
        synchronized (eVar) {
            Objects.requireNonNull(c3234a);
            NetBusManager netBusManager = eVar.f23847a;
            synchronized (netBusManager) {
                WeakReference weakReference = new WeakReference(c3234a);
                netBusManager.f18637g.removeIf(new m(c3234a, 1));
                netBusManager.f18637g.add(weakReference);
            }
        }
        if (this.f27932p != null) {
            Log.println(3, str, "IDM startService: already started");
            return;
        }
        this.f27907u = 0;
        MiApp miAppNewApp = MiConnect.newApp(context, this.f27911y, this.f27933q);
        this.f27932p = miAppNewApp;
        ((DefaultMiApp) miAppNewApp).init();
        Log.println(3, str, "startService: X");
    }

    @Override // rb.e
    public final void v() {
        d.e pVar;
        d.InterfaceC0269d qVar;
        String str = rb.e.f27921t;
        Log.println(3, str, "stopService: E");
        lc.e eVar = this.f27930n;
        if (eVar == null) {
            Log.println(3, str, "stopService: lyra not started yet");
            return;
        }
        c cVar = new c();
        f fVar = this.f27909w;
        Objects.requireNonNull(fVar);
        NetBusManager netBusManager = eVar.f23847a;
        netBusManager.getClass();
        C2901c c2901cA = s2.a("unregisterDiscoveryListener serviceId:%s, listener:%s", new Object[]{"00070B2B", fVar});
        ResultReceiver resultReceiverA = netBusManager.a(c2901cA);
        boolean zB = jc.d.a(netBusManager.b).b("device.DEVICE_INFO_V2");
        com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar = netBusManager.f18634a;
        if (zB) {
            pVar = new n(netBusManager, fVar, resultReceiverA, 1);
            qVar = new o(netBusManager, c2901cA, 1);
        } else {
            pVar = new p(netBusManager, fVar, resultReceiverA, 1);
            qVar = new q(netBusManager, c2901cA, 1);
        }
        dVar.c(pVar, qVar);
        c2901cA.d(new I2.q(cVar));
        c2901cA.c(new C0600n3(cVar));
        this.f27930n.c(this.f27910x);
        com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar2 = this.f27930n.f23847a.f18634a;
        C2974a.c(dVar2.f18668c, "unbindService()", new Object[0]);
        com.xiaomi.continuity.netbus.d.f18665j.execute(new z(dVar2));
        this.f27930n = null;
        if (this.f27932p == null) {
            Log.println(3, str, "stopService: IDM not started yet");
            return;
        }
        this.f27907u = 0;
        a aVar = this.f27908v;
        aVar.removeMessages(57006);
        aVar.removeMessages(57005);
        MiConnect.delApp(this.f27932p, 2);
        this.f27932p = null;
        Log.println(3, str, "stopService: X");
    }

    public final void w() {
        if (this.f27932p == null) {
            Log.println(3, rb.e.f27921t, "startDiscovery: IDM not started yet");
        } else {
            this.f27932p.startDiscovery(new AppConfig.Builder().discType(this.f27934r).commType(this.f27935s).commDataType(0).build());
        }
    }

    public final void x() {
        String str = rb.e.f27921t;
        Log.println(3, str, "stopDiscovery: E");
        lc.e eVar = this.f27930n;
        if (eVar == null) {
            Log.println(3, str, "stopDiscovery: not started yet");
            return;
        }
        final StopDiscoveryOptions stopDiscoveryOptions = new StopDiscoveryOptions();
        stopDiscoveryOptions.f18658a |= 6;
        stopDiscoveryOptions.b = 1;
        e eVar2 = new e();
        eVar.getClass();
        final NetBusManager netBusManager = eVar.f23847a;
        netBusManager.getClass();
        C2901c c2901cA = s2.a("stopDiscovery serviceId:%s, options:%s", new Object[]{"00070B2B", stopDiscoveryOptions});
        final ResultReceiver resultReceiverA = netBusManager.a(c2901cA);
        netBusManager.f18634a.c(new d.e() { // from class: lc.t
            @Override // com.xiaomi.continuity.netbus.d.e
            public final void a(IInterface iInterface) {
                ((com.xiaomi.continuity.netbus.c) iInterface).c0(netBusManager.f18635c, stopDiscoveryOptions, resultReceiverA);
            }
        }, new Qc.e(netBusManager, c2901cA));
        c2901cA.d(new H1.d(eVar2, 15));
        c2901cA.c(new W1.f(eVar2));
        y();
        Log.println(3, str, "stopDiscovery: X");
    }

    public final void y() {
        MiApp miApp = this.f27932p;
        if (miApp == null) {
            Log.println(3, rb.e.f27921t, "stopDiscovery: not started yet");
        } else {
            miApp.stopDiscovery();
        }
    }
}
