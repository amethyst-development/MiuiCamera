package rb;

import A.N1;
import A.P;
import A3.s2;
import I2.p;
import P5.X;
import Qc.o;
import Wb.e;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.camera.module.video.k;
import com.xiaomi.continuity.netbus.AdvertisingResultData;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.RegisterServiceResultData;
import com.xiaomi.continuity.netbus.StartAdvertisingOptions;
import com.xiaomi.continuity.netbus.StartAdvertisingOptionsV2;
import com.xiaomi.continuity.netbus.StopAdvertisingOptions;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.mi_connect_sdk.api.AppConfig;
import com.xiaomi.mi_connect_sdk.api.DefaultMiApp;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import com.xiaomi.mi_connect_sdk.api.MiConnect;
import com.xiaomi.mi_connect_sdk.api.ResultCode;
import java.lang.ref.WeakReference;
import java.util.Objects;
import lc.C2901c;
import lc.InterfaceC2902d;
import lc.m;
import lc.x;
import lc.z;
import mc.C2974a;
import rb.e;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends rb.e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final byte[] f27944u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final g f27945v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f27946w;

    public class a implements InterfaceC2902d<RegisterServiceResultData> {
        public a() {
        }

        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(3, rb.e.f27921t, P.e(i10, "LyraIDM registerService Lyra onError code = ", ",msg = ", str));
            h.this.f27928l.onServiceError(i10, str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(RegisterServiceResultData registerServiceResultData) {
            Log.println(3, rb.e.f27921t, "LyraIDM registerService Lyra onSuccess " + registerServiceResultData);
            h.this.f27928l.onServiceBind();
        }
    }

    public class b implements InterfaceC2902d<AdvertisingResultData> {
        public b() {
        }

        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(5, rb.e.f27921t, P.e(i10, "LyraIDM startAdvertising Lyra onError code = ", ",msg = ", str));
            h.this.f27928l.onAdvertingResult(false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(AdvertisingResultData advertisingResultData) {
            Log.println(3, rb.e.f27921t, "LyraIDM startAdvertising Lyra onSuccess " + advertisingResultData.f18628a);
            h.this.f27928l.onAdvertingResult(true);
        }
    }

    public class c implements InterfaceC2902d<AdvertisingResultData> {
        public c() {
        }

        @Override // lc.InterfaceC2902d
        public final void b(int i10, String str) {
            Log.println(5, rb.e.f27921t, P.e(i10, "LyraIDM stopAdvertising Lyra onError code = ", ",msg = ", str));
            h.this.f27928l.onAdvertingResult(false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lc.InterfaceC2902d
        public final void onSuccess(AdvertisingResultData advertisingResultData) {
            Log.println(3, rb.e.f27921t, "LyraIDM stopAdvertising Lyra onSuccess " + advertisingResultData.f18628a);
            h.this.f27928l.onAdvertingResult(true);
        }
    }

    public class d extends qb.b {
        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onAdvertingResult(int i10, int i11) {
            String str = rb.e.f27921t;
            Log.println(3, str, "onAdvertingResult result = " + i11);
            int i12 = e.f27950a[ResultCode.fromInt(i11).ordinal()];
            if (i12 == 1 || i12 == 2) {
                return;
            }
            if (i12 == 3 || i12 == 4) {
                Log.println(3, str, "LyraIDM startAdvertising IDM onSuccess");
            } else {
                Log.println(3, str, "LyraIDM startAdvertising IDM onError");
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceBind() {
            Log.println(3, rb.e.f27921t, "LyraIDM registerService IDM onSuccess");
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceError(int i10) {
            Log.println(3, rb.e.f27921t, "LyraIDM registerService IDM onError errorCode = " + i10);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceUnbind() {
            Log.println(3, rb.e.f27921t, "miconnect onServiceUnbind");
        }
    }

    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27950a;

        static {
            int[] iArr = new int[ResultCode.values().length];
            f27950a = iArr;
            try {
                iArr[ResultCode.STOP_ADVERTISING_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27950a[ResultCode.STOP_ADVERTISING_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27950a[ResultCode.START_ADVERTISING_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27950a[ResultCode.ALREADY_ADVERTISING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [rb.g] */
    public h(Application application, byte b4) {
        super(application);
        this.f27945v = new lc.f() { // from class: rb.g
            @Override // lc.f
            public final void binderDied() {
                h hVar = this.f27943a;
                hVar.getClass();
                Log.println(5, e.f27921t, "server binderDied");
                hVar.f27928l.onServiceUnbind();
            }
        };
        this.f27946w = new d();
        this.f27944u = new byte[]{1, b4};
    }

    @Override // pb.c
    public final int k() {
        return 1;
    }

    @Override // pb.c
    public final void m() {
        this.f27922f = new e.g();
        this.f27923g = new e.c();
        this.f27924h = new e.b();
        this.f27925i = new e.a(this);
        e.g gVar = this.f27922f;
        e.c cVar = this.b;
        Object obj = e.c.f9871q;
        cVar.a(gVar, null);
        a(this.f27923g, this.f27922f);
        a(this.f27924h, this.f27922f);
        a(this.f27925i, this.f27924h);
    }

    @Override // rb.e
    public final void r() {
        d.InterfaceC0269d x2;
        d.e eVar;
        String str = rb.e.f27921t;
        Log.println(3, str, "startAdvertising: E");
        lc.e eVar2 = this.f27930n;
        if (eVar2 == null) {
            Log.println(3, str, "startAdvertising: lyra not started yet");
            return;
        }
        byte[] bArr = this.f27944u;
        final byte[] bArr2 = bArr != null ? bArr : null;
        StartAdvertisingOptions startAdvertisingOptions = new StartAdvertisingOptions();
        int i10 = startAdvertisingOptions.f18643a | 4;
        startAdvertisingOptions.f18643a = i10;
        startAdvertisingOptions.b = 1;
        startAdvertisingOptions.f18644c = 4;
        final StartAdvertisingOptionsV2 startAdvertisingOptionsV2 = new StartAdvertisingOptionsV2();
        startAdvertisingOptionsV2.f18645a = i10;
        startAdvertisingOptionsV2.b = 1;
        startAdvertisingOptionsV2.f18646c = 4;
        startAdvertisingOptionsV2.d = true;
        startAdvertisingOptionsV2.e = true;
        b bVar = new b();
        final NetBusManager netBusManager = eVar2.f23847a;
        netBusManager.getClass();
        Integer numValueOf = Integer.valueOf(bArr2 != null ? bArr2.length : 0);
        boolean z4 = x.f23872a;
        C2901c c2901cA = s2.a("startAdvertising V2 serviceId:%s, options:%s, data.len:%s, extend.len:%s, version:%s", new Object[]{"00070B2B", startAdvertisingOptionsV2, numValueOf, 0, "4.0.280.10.0305162"});
        final ResultReceiver resultReceiverA = netBusManager.a(c2901cA);
        boolean zB = jc.d.a(netBusManager.b).b("netbus.DISC_ADV_OPTION_V2");
        com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar = netBusManager.f18634a;
        if (zB) {
            d.e eVar3 = new d.e() { // from class: lc.r
                @Override // com.xiaomi.continuity.netbus.d.e
                public final void a(IInterface iInterface) {
                    com.xiaomi.continuity.netbus.c cVar = (com.xiaomi.continuity.netbus.c) iInterface;
                    NetBusManager netBusManager2 = netBusManager;
                    cVar.T(netBusManager2.f18635c, netBusManager2.d, startAdvertisingOptionsV2, bArr2, resultReceiverA);
                }
            };
            x2 = new k(5, netBusManager, c2901cA);
            eVar = eVar3;
        } else {
            d.e eVar4 = new d.e() { // from class: lc.s
                @Override // com.xiaomi.continuity.netbus.d.e
                public final void a(IInterface iInterface) {
                    com.xiaomi.continuity.netbus.c cVar = (com.xiaomi.continuity.netbus.c) iInterface;
                    NetBusManager netBusManager2 = netBusManager;
                    Binder binder = netBusManager2.f18635c;
                    StartAdvertisingOptionsV2 startAdvertisingOptionsV22 = startAdvertisingOptionsV2;
                    StartAdvertisingOptions startAdvertisingOptions2 = new StartAdvertisingOptions();
                    startAdvertisingOptions2.b = 1;
                    startAdvertisingOptions2.f18643a = startAdvertisingOptionsV22.f18645a | startAdvertisingOptions2.f18643a;
                    EnumC2899a enumC2899a = EnumC2899a.values()[startAdvertisingOptionsV22.b];
                    Objects.requireNonNull(enumC2899a);
                    startAdvertisingOptions2.b = enumC2899a.ordinal();
                    EnumC2900b enumC2900b = EnumC2900b.values()[startAdvertisingOptionsV22.f18646c];
                    Objects.requireNonNull(enumC2900b);
                    startAdvertisingOptions2.f18644c = enumC2900b.ordinal();
                    cVar.C(binder, netBusManager2.d, startAdvertisingOptions2, bArr2, resultReceiverA);
                }
            };
            x2 = new X(netBusManager, c2901cA);
            eVar = eVar4;
        }
        dVar.c(eVar, x2);
        c2901cA.d(new L2.k(bVar, 12));
        c2901cA.c(new G3.a(bVar, 7));
        if (this.f27932p == null) {
            Log.println(3, str, "startAdvertising: miconnect not started yet");
            return;
        }
        AppConfig.Builder builderCommDataType = new AppConfig.Builder().discType(this.f27934r).commType(this.f27935s).commDataType(0);
        if (bArr != null) {
            builderCommDataType.advData(bArr);
        }
        this.f27932p.startAdvertising(builderCommDataType.build());
        Log.println(3, str, "startAdvertising: X");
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
        eVarA.b(new a());
        lc.e eVar = this.f27930n;
        g gVar = this.f27945v;
        synchronized (eVar) {
            Objects.requireNonNull(gVar);
            NetBusManager netBusManager = eVar.f23847a;
            synchronized (netBusManager) {
                WeakReference weakReference = new WeakReference(gVar);
                netBusManager.f18637g.removeIf(new m(gVar, 1));
                netBusManager.f18637g.add(weakReference);
            }
        }
        if (this.f27932p != null) {
            Log.println(3, str, "miconnect startService: already started");
            return;
        }
        MiApp miAppNewApp = MiConnect.newApp(context, this.f27946w, this.f27933q);
        this.f27932p = miAppNewApp;
        ((DefaultMiApp) miAppNewApp).init();
        Log.println(3, str, "startService: X");
    }

    @Override // rb.e
    public final void v() {
        String str = rb.e.f27921t;
        Log.println(3, str, "stopService: E");
        lc.e eVar = this.f27930n;
        if (eVar == null) {
            Log.println(3, str, "stopService: lyra not started yet");
            return;
        }
        eVar.c(this.f27945v);
        com.xiaomi.continuity.netbus.d<com.xiaomi.continuity.netbus.c> dVar = this.f27930n.f23847a.f18634a;
        C2974a.c(dVar.f18668c, "unbindService()", new Object[0]);
        com.xiaomi.continuity.netbus.d.f18665j.execute(new z(dVar));
        this.f27930n = null;
        MiApp miApp = this.f27932p;
        if (miApp == null) {
            Log.println(3, str, "stopService: miconnect not started yet");
            return;
        }
        MiConnect.delApp(miApp, 1);
        this.f27932p = null;
        Log.println(3, str, "stopService: X");
    }

    public final void w() {
        String str = rb.e.f27921t;
        Log.println(3, str, "stopAdvertising: E");
        lc.e eVar = this.f27930n;
        if (eVar == null) {
            Log.println(3, str, "startDiscovery: not started yet");
            return;
        }
        StopAdvertisingOptions stopAdvertisingOptions = new StopAdvertisingOptions();
        stopAdvertisingOptions.f18657a |= 6;
        stopAdvertisingOptions.b = 1;
        c cVar = new c();
        eVar.getClass();
        NetBusManager netBusManager = eVar.f23847a;
        netBusManager.getClass();
        boolean z4 = x.f23872a;
        C2901c c2901cA = s2.a("stopAdvertising serviceId:%s, options:%s, version:%s", new Object[]{"00070B2B", stopAdvertisingOptions, "4.0.280.10.0305162"});
        netBusManager.f18634a.c(new o(netBusManager, stopAdvertisingOptions, netBusManager.a(c2901cA)), new com.google.android.exoplayer2.analytics.z(netBusManager, c2901cA));
        c2901cA.d(new p(cVar, 8));
        c2901cA.c(new N1(cVar));
        MiApp miApp = this.f27932p;
        if (miApp == null) {
            Log.println(3, str, "stopAdvertising: not started yet");
        } else {
            miApp.stopAdvertising();
            Log.println(3, str, "stopAdvertising: X");
        }
    }
}
