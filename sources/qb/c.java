package qb;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.P;
import A.X3;
import Eg.E0;
import Wb.e;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Message;
import android.util.Log;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.p0;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.material.internal.ViewUtils;
import com.xiaomi.mi_connect_sdk.api.AppIds;
import com.xiaomi.mi_connect_sdk.api.ConnectionConfig;
import com.xiaomi.mi_connect_sdk.api.DefaultMiApp;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import com.xiaomi.mi_connect_sdk.api.MiConnect;
import com.xiaomi.mi_connect_sdk.api.PayloadConfig;
import com.xiaomi.mi_connect_sdk.api.ResultCode;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedList;
import org.apache.poi.hssf.record.BOFRecord;
import qb.c;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends pb.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f27677u = C3377a.a("NetworkStateManager");
    public j d;
    public d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0388c f27678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f27679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f27680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f27681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f27682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f27683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedList<qb.b> f27684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f27685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f27686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f27687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f27688p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MiApp f27689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f27690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f27691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f27692t;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27693a;

        static {
            int[] iArr = new int[ResultCode.values().length];
            f27693a = iArr;
            try {
                iArr[ResultCode.STOP_ADVERTISING_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27693a[ResultCode.STOP_ADVERTISING_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27693a[ResultCode.START_ADVERTISING_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27693a[ResultCode.ALREADY_ADVERTISING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27693a[ResultCode.STOP_DISCOVERY_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27693a[ResultCode.STOP_DISCOVERY_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27693a[ResultCode.START_DISCOVERY_SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27693a[ResultCode.ALREADY_DISCOVERY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27693a[ResultCode.GENERAL_SUCCESS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public class b extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f27694a;

        public b(l lVar) {
            this.f27694a = lVar;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27694a.c("entering advertising state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            l lVar = this.f27694a;
            if (i10 == 259 || i10 == 768) {
                lVar.v();
                lVar.j(lVar.f27678f);
                return true;
            }
            if (i10 == 1281) {
                lVar.j(lVar.f27682j);
                lVar.b(message);
                return true;
            }
            if (i10 != 1283) {
                if (i10 != 1538) {
                    if (i10 == 47806) {
                        return true;
                    }
                    if (i10 != 57005) {
                        return false;
                    }
                }
                lVar.v();
                lVar.x();
                lVar.j(lVar.d);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: qb.c$c, reason: collision with other inner class name */
    public class C0388c extends E0 {
        public C0388c() {
        }

        @Override // Eg.E0
        public final void g() {
            c.this.c("entering binding completed state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            c cVar = c.this;
            if (i10 == 256) {
                cVar.t();
                cVar.j(cVar.f27680h);
                return true;
            }
            if (i10 == 258) {
                cVar.s();
                cVar.j(cVar.f27679g);
                return true;
            }
            if (i10 != 1283) {
                if (i10 != 1538) {
                    if (i10 == 47806) {
                        return true;
                    }
                    if (i10 != 57005) {
                        return false;
                    }
                }
                cVar.x();
                cVar.j(cVar.d);
            }
            return true;
        }
    }

    public class d extends E0 {
        public d() {
        }

        @Override // Eg.E0
        public final void g() {
            c.this.c("entering binding initiate state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            c cVar = c.this;
            if (i10 == 256 || i10 == 258) {
                cVar.b(message);
                return true;
            }
            if (i10 != 1283) {
                if (i10 != 1536) {
                    if (i10 != 1538) {
                        if (i10 == 47806) {
                            return true;
                        }
                        if (i10 != 57005) {
                            return false;
                        }
                    }
                    cVar.x();
                    cVar.j(cVar.d);
                    return true;
                }
                if (cVar.k() == 2) {
                    cVar.c("send CMD_START_DISCOVERING");
                    cVar.e(256);
                } else {
                    cVar.c("send CMD_START_ADVERTISING");
                    cVar.e(258);
                }
                cVar.j(cVar.f27678f);
            }
            return true;
        }
    }

    public class e extends E0 {
        public e() {
        }

        @Override // Eg.E0
        public final void g() {
            c.this.c("entering connecting complete state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            c cVar = c.this;
            if (i10 == 261) {
                cVar.r(message.arg1);
                return true;
            }
            if (i10 == 262) {
                String str = (String) message.obj;
                int i11 = message.arg1;
                String strE = P.e(i11, "sendPayload(", "):\n\t", str);
                String str2 = c.f27677u;
                Log.println(3, str2, strE);
                if (cVar.f27689q == null) {
                    Log.println(3, str2, "sendPayload: not started yet");
                } else if (str == null || str.length() == 0) {
                    Log.println(3, str2, "sendPayload: payload is empty");
                } else {
                    PayloadConfig payloadConfig = new PayloadConfig();
                    payloadConfig.setEndPointId(i11);
                    payloadConfig.setPayload(str.getBytes(StandardCharsets.UTF_8));
                    payloadConfig.setRoleType(cVar.k());
                    cVar.f27689q.sendPayload(payloadConfig);
                }
                return true;
            }
            if (i10 != 1024) {
                if (i10 != 1280 && i10 != 1283) {
                    if (i10 != 1538) {
                        if (i10 == 47806) {
                            return true;
                        }
                        if (i10 != 57005) {
                            return false;
                        }
                    }
                    if (cVar.k() == 1) {
                        cVar.v();
                    } else {
                        cVar.w();
                    }
                    cVar.x();
                    cVar.j(cVar.d);
                    return true;
                }
                if (cVar.k() == 1) {
                    cVar.j(cVar.f27679g);
                } else {
                    cVar.w();
                    cVar.x();
                    cVar.j(cVar.d);
                }
            }
            return true;
        }
    }

    public class f extends E0 {
        public f() {
        }

        @Override // Eg.E0
        public final void g() {
            c.this.c("entering connecting initiate state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            c cVar = c.this;
            if (i10 == 260) {
                if (cVar.k() == 2) {
                    cVar.c("onStartConnecting: " + message.arg1);
                    cVar.p(message.arg1);
                }
                return true;
            }
            if (i10 == 261) {
                cVar.r(message.arg1);
                cVar.j(cVar.f27681i);
                return true;
            }
            if (i10 == 263) {
                if (cVar.k() == 1) {
                    cVar.n(message.arg1);
                }
                return true;
            }
            if (i10 == 264) {
                if (cVar.k() == 1) {
                    int i11 = message.arg1;
                    String strG = K2.j.g(i11, "rejectConnection(", "): E");
                    String str = c.f27677u;
                    Log.println(3, str, strG);
                    if (cVar.f27689q == null) {
                        Log.println(3, str, "rejectConnection: not started yet");
                    } else {
                        ConnectionConfig connectionConfig = new ConnectionConfig();
                        connectionConfig.setEndPointId(i11);
                        connectionConfig.setRoleType(cVar.k());
                        cVar.f27689q.rejectConnection(connectionConfig);
                        Log.println(3, str, "rejectConnection(" + i11 + "): X");
                    }
                }
                return true;
            }
            if (i10 != 1024) {
                if (i10 != 1538) {
                    if (i10 != 47806) {
                        if (i10 != 57005) {
                            switch (i10) {
                                case 1280:
                                    if (cVar.k() != 2) {
                                        cVar.j(cVar.f27679g);
                                    }
                                    break;
                                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YUYV /* 1281 */:
                                    if (cVar.k() == 2) {
                                        cVar.n(message.arg1);
                                    }
                                    return true;
                                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YVYU /* 1282 */:
                                    cVar.j(cVar.f27683k);
                                    return true;
                                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_UYVY /* 1283 */:
                                    if (cVar.k() == 2) {
                                        cVar.w();
                                        cVar.x();
                                        cVar.j(cVar.d);
                                    } else {
                                        cVar.j(cVar.f27679g);
                                    }
                                    return true;
                                default:
                                    return false;
                            }
                        }
                    }
                    return true;
                }
                if (cVar.k() == 1) {
                    cVar.v();
                } else {
                    cVar.w();
                }
                cVar.x();
                cVar.j(cVar.d);
            }
            return true;
        }
    }

    public class g extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3190a f27699a;

        public g(C3190a c3190a) {
            this.f27699a = c3190a;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27699a.c("entering discovering state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            C3190a c3190a = this.f27699a;
            if (i10 != 257) {
                if (i10 == 260) {
                    c3190a.c("onStartConnecting: " + message.arg1);
                    c3190a.j(c3190a.f27681i);
                    c3190a.b(message);
                    return true;
                }
                if (i10 == 1024) {
                    c3190a.j(c3190a.f27681i);
                    c3190a.b(message);
                    return true;
                }
                if (i10 != 1283) {
                    if (i10 != 1538) {
                        if (i10 != 47806) {
                            if (i10 != 57005) {
                                if (i10 != 512) {
                                    if (i10 != 513) {
                                        return false;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    c3190a.w();
                    c3190a.x();
                    c3190a.j(c3190a.d);
                }
                return true;
            }
            c3190a.w();
            c3190a.j(c3190a.f27678f);
            return true;
        }
    }

    public class h extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3190a f27700a;

        public h(C3190a c3190a) {
            this.f27700a = c3190a;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27700a.c("entering endpoint found state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            C3190a c3190a = this.f27700a;
            if (i10 == 260) {
                c3190a.c("onStartConnecting: " + message.arg1);
                c3190a.j(c3190a.f27682j);
                c3190a.b(message);
                return true;
            }
            if (i10 == 1024) {
                c3190a.c("onEndpointFound: " + message.arg1);
                return true;
            }
            if (i10 != 1283) {
                if (i10 != 1538) {
                    if (i10 == 47806) {
                        return true;
                    }
                    if (i10 != 57005) {
                        return false;
                    }
                }
                c3190a.w();
                c3190a.x();
                c3190a.j(c3190a.d);
            }
            return true;
        }
    }

    public class i extends qb.b {
        public i() {
        }

        public static void m(Runnable runnable) {
            Bg.l.u(AndroidSchedulers.mainThread(), runnable);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onAdvertingResult(final int i10, final int i11) {
            ResultCode resultCodeFromInt = ResultCode.fromInt(i11);
            String str = c.f27677u;
            StringBuilder sbG = Mf.f.g(i10, "onAdvertingResult:\n\tAppId = ", "\n\tResult = ");
            sbG.append(resultCodeFromInt.name());
            Log.println(3, str, sbG.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                int i12 = a.f27693a[ResultCode.fromInt(i11).ordinal()];
                if (i12 != 1 && i12 != 2) {
                    if (i12 == 3 || i12 == 4) {
                        cVar.e(769);
                    } else {
                        cVar.e(ViewUtils.EDGE_TO_EDGE_FLAGS);
                    }
                }
                m(new Runnable() { // from class: qb.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27713a;
                        int i13 = i10;
                        int i14 = i11;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onAdvertingResult(i13, i14);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onConnectionInitiated(final int i10, final int i11, final String str, final byte[] bArr, final byte[] bArr2) {
            String str2 = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onConnectionInitiated:\n\tAppId = ", "\n\tEndpointId = ", "\n\tEndpointInfo = ");
            sbB.append(str);
            Log.println(3, str2, sbB.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.f(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YUYV, i11);
                m(new Runnable() { // from class: qb.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27710a;
                        int i12 = i10;
                        int i13 = i11;
                        String str3 = str;
                        byte[] bArr3 = bArr;
                        byte[] bArr4 = bArr2;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onConnectionInitiated(i12, i13, str3, bArr3, bArr4);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onConnectionResult(final int i10, final int i11, final String str, final int i12) {
            ResultCode resultCodeFromInt = ResultCode.fromInt(i12);
            String str2 = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onConnectionResult:\n\tAppId = ", "\n\tEndpointId = ", "\n\tEndpointInfo = ");
            sbB.append(str);
            sbB.append("\n\tResult = ");
            sbB.append(resultCodeFromInt.name());
            Log.println(3, str2, sbB.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                if (a.f27693a[ResultCode.fromInt(i12).ordinal()] != 9) {
                    cVar.e(1280);
                } else {
                    cVar.f(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YVYU, i11);
                }
                m(new Runnable() { // from class: qb.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27705a;
                        int i13 = i10;
                        int i14 = i11;
                        String str3 = str;
                        int i15 = i12;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onConnectionResult(i13, i14, str3, i15);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onDisconnection(int i10, int i11) {
            Log.println(3, c.f27677u, B2.e(i10, i11, "onDisconnection:\n\tAppId = ", " \n\tEndpointId = "));
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.e(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_UYVY);
                m(new p0(this, i10, i11, 1));
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onDiscoveryResult(int i10, int i11) {
            ResultCode resultCodeFromInt = ResultCode.fromInt(i11);
            String str = c.f27677u;
            StringBuilder sbG = Mf.f.g(i10, "onDiscoveryResult:\n\tAppId = ", "\n\tResult = ");
            sbG.append(resultCodeFromInt.name());
            Log.println(3, str, sbG.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                int i12 = a.f27693a[ResultCode.fromInt(i11).ordinal()];
                if (i12 != 5 && i12 != 6) {
                    if (i12 == 7 || i12 == 8) {
                        cVar.e(513);
                    } else {
                        cVar.e(512);
                    }
                }
                m(new N9.a(this, i10, i11, 1));
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onEndpointFound(final int i10, final int i11, final String str, final byte[] bArr) {
            String str2 = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onEndpointFound:\n\tAppId = ", "\n\tEndpointId = ", "\n\tEndpointInfo = ");
            sbB.append(C3377a.f28533a ? str : "****");
            sbB.append("\n\tEndpointData = ");
            sbB.append(new String(bArr));
            Log.println(3, str2, sbB.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.f(1024, i11);
                m(new Runnable() { // from class: qb.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27717a;
                        int i12 = i10;
                        int i13 = i11;
                        String str3 = str;
                        byte[] bArr2 = bArr;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onEndpointFound(i12, i13, str3, bArr2);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onEndpointLost(final int i10, final int i11, final String str) {
            String str2 = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onEndpointLost:\n\tAppId = ", "\n\tEndpointId = ", "\n\tEndpointInfo = ");
            sbB.append(C3377a.f28533a ? str : "****");
            Log.println(3, str2, sbB.toString());
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.e(1025);
                m(new Runnable() { // from class: qb.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27707a;
                        int i12 = i10;
                        int i13 = i11;
                        String str3 = str;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onEndpointLost(i12, i13, str3);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        @JacocoForceIgnore
        public final void onPayloadReceived(final int i10, final int i11, final byte[] bArr) {
            String str = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onPayloadReceived:\n\tAppId = ", "\n\tEndpointId = ", "\n\tPayload = ");
            sbB.append(bArr == null ? "null" : Integer.valueOf(bArr.length));
            Log.println(3, str, sbB.toString());
            if (c.this.f27692t) {
                m(new Runnable() { // from class: qb.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27703a;
                        int i12 = i10;
                        int i13 = i11;
                        byte[] bArr2 = bArr;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onPayloadReceived(i12, i13, bArr2);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onPayloadSentResult(final int i10, final int i11, final int i12) {
            ResultCode resultCodeFromInt = ResultCode.fromInt(i12);
            String str = c.f27677u;
            StringBuilder sbB = C0589l2.b(i10, i11, "onPayloadSentResult:\n\tAppId = ", "\n\tEndpointId = ", "\n\tResult = ");
            sbB.append(resultCodeFromInt.name());
            Log.println(3, str, sbB.toString());
            if (c.this.f27692t) {
                m(new Runnable() { // from class: qb.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27715a;
                        int i13 = i10;
                        int i14 = i11;
                        int i15 = i12;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onPayloadSentResult(i13, i14, i15);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceBind() {
            Log.println(3, c.f27677u, "onServiceBind");
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.e(BOFRecord.VERSION);
                m(new miuix.appcompat.internal.app.widget.a(this, 1));
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceError(final int i10) {
            ResultCode resultCodeFromInt = ResultCode.fromInt(i10);
            Log.println(3, c.f27677u, "onServiceError: " + resultCodeFromInt);
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.e(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I422V);
                m(new Runnable() { // from class: qb.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.i iVar = this.f27709a;
                        int i11 = i10;
                        synchronized (c.this.f27684l) {
                            try {
                                for (b bVar : c.this.f27684l) {
                                    if (bVar != null) {
                                        bVar.onServiceError(i11);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                });
            }
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceUnbind() {
            Log.println(3, c.f27677u, "onServiceUnbind");
            c cVar = c.this;
            if (cVar.f27692t) {
                cVar.e(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I420);
                m(new X3(this, 27));
            }
        }
    }

    public class j extends E0 {
        public j() {
        }

        @Override // Eg.E0
        public final void g() {
            c.this.c("entering standby state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            if (i10 == 512 || i10 == 513 || i10 == 768 || i10 == 769 || i10 == 1024 || i10 == 1025) {
                return true;
            }
            if (i10 != 47806) {
                if (i10 == 57005) {
                    return true;
                }
                switch (i10) {
                    case 256:
                    case 257:
                    case 258:
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5 /* 261 */:
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5 /* 262 */:
                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4 /* 263 */:
                    case 264:
                        return true;
                    default:
                        switch (i10) {
                            case 1280:
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YUYV /* 1281 */:
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_YVYU /* 1282 */:
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_UYVY /* 1283 */:
                                return true;
                            default:
                                switch (i10) {
                                    case BOFRecord.VERSION /* 1536 */:
                                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I420 /* 1537 */:
                                    case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I422V /* 1538 */:
                                        return true;
                                    default:
                                        throw new IllegalArgumentException("Unknown command or event received: " + message.what);
                                }
                        }
                }
            }
            c cVar = c.this;
            String str = c.f27677u;
            Log.println(3, str, "startService: E");
            if (cVar.f27689q != null) {
                Log.println(3, str, "startService: already started");
            } else {
                MiApp miAppNewApp = MiConnect.newApp(cVar.f27690r, cVar.f27691s, cVar.f27685m);
                cVar.f27689q = miAppNewApp;
                ((DefaultMiApp) miAppNewApp).init();
                Log.println(3, str, "startService: X");
            }
            cVar.j(cVar.e);
            return true;
        }
    }

    public c(ContextWrapper contextWrapper) {
        super(f27677u);
        this.f27684l = new LinkedList<>();
        this.f27692t = false;
        this.f27685m = AppIds.MC_MI_APP_REMOTE_CAMERA_ID;
        this.f27686n = 1;
        this.f27687o = 8;
        this.f27688p = 4;
        this.f27690r = contextWrapper.getApplicationContext();
        this.f27691s = new i();
        m();
        e.c cVar = this.b;
        if (cVar != null) {
            cVar.b = true;
        }
        h();
        synchronized (this.b.f9873c) {
        }
    }

    public static c q(ContextWrapper contextWrapper, int i10) {
        if (i10 == 1) {
            return new l(contextWrapper);
        }
        if (i10 == 2) {
            return new C3190a(contextWrapper);
        }
        throw new UnsupportedOperationException(C0644w3.i("Unsupported role type: ", i10));
    }

    @Override // Wb.e
    public final void d() {
        String str = f27677u;
        Log.println(3, str, "onQuitting: E");
        Log.println(3, str, "onQuitting: X");
    }

    @Override // Wb.e
    public final synchronized void i() {
        String str = f27677u;
        Log.println(3, str, "start: E");
        this.f27692t = true;
        g(this.d);
        super.i();
        Log.println(3, str, "start: X");
    }

    public final void n(int i10) {
        String strG = K2.j.g(i10, "acceptConnection(", "): E");
        String str = f27677u;
        Log.println(3, str, strG);
        if (this.f27689q == null) {
            Log.println(3, str, "acceptConnection: not started yet");
            return;
        }
        ConnectionConfig connectionConfig = new ConnectionConfig();
        connectionConfig.setEndPointId(i10);
        connectionConfig.setEndPointTrusted(true);
        connectionConfig.setRoleType(k());
        this.f27689q.acceptConnection(connectionConfig);
        Log.println(3, str, "acceptConnection(" + i10 + "): X");
    }

    public final void o(qb.b bVar) {
        synchronized (this.f27684l) {
            try {
                if (!this.f27684l.isEmpty()) {
                    Iterator<qb.b> it = this.f27684l.iterator();
                    while (it.hasNext()) {
                        if (it.next() == bVar) {
                            return;
                        }
                    }
                }
                this.f27684l.add(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p(int i10) {
        String strG = K2.j.g(i10, "connectTo(", "): E");
        String str = f27677u;
        Log.println(3, str, strG);
        if (k() == 1) {
            Log.println(3, str, "connectTo: only allowed for client");
            return;
        }
        Log.println(3, str, "connectTo(" + i10 + "): X");
    }

    public final void r(int i10) {
        String strG = K2.j.g(i10, "disconnectFrom(", "): E");
        String str = f27677u;
        Log.println(3, str, strG);
        if (this.f27689q == null) {
            Log.println(3, str, "disconnectFrom: not started yet");
            return;
        }
        ConnectionConfig connectionConfig = new ConnectionConfig();
        connectionConfig.setEndPointId(i10);
        connectionConfig.setRoleType(k());
        this.f27689q.disconnectFromEndPoint(connectionConfig);
        Log.println(3, str, "disconnectFrom(" + i10 + "): X");
    }

    public void s() {
        String str = f27677u;
        Log.println(3, str, "startAdvertising: E");
        if (k() == 2) {
            Log.println(3, str, "startAdvertising: only allowed for server");
        } else {
            Log.println(3, str, "startAdvertising: X");
        }
    }

    public void t() {
        String str = f27677u;
        Log.println(3, str, "startDiscovery: E");
        if (k() == 1) {
            Log.println(3, str, "startDiscovery: only allowed for client");
        } else {
            Log.println(3, str, "startDiscovery: X");
        }
    }

    public final synchronized void u() {
        String str = f27677u;
        Log.println(3, str, "stop: E");
        this.f27692t = false;
        e(57005);
        e.c cVar = this.b;
        if (cVar != null) {
            if (cVar.b) {
                cVar.f9879k.c("quit:");
            }
            cVar.sendMessage(cVar.obtainMessage(-1, e.c.f9871q));
        }
        Log.println(3, str, "stop: X");
    }

    public void v() {
        String str = f27677u;
        Log.println(3, str, "stopAdvertising: E");
        if (k() == 2) {
            Log.println(3, str, "stopAdvertising: only allowed for server");
        } else {
            Log.println(3, str, "stopAdvertising: X");
        }
    }

    public void w() {
        String str = f27677u;
        Log.println(3, str, "stopDiscovery: E");
        if (k() == 1) {
            Log.println(3, str, "stopDiscovery: only allowed for client");
        } else {
            Log.println(3, str, "stopDiscovery: X");
        }
    }

    public final void x() {
        String str = f27677u;
        Log.println(3, str, "stopService: E");
        MiApp miApp = this.f27689q;
        if (miApp == null) {
            Log.println(3, str, "stopService: not started yet");
            return;
        }
        MiConnect.delApp(miApp, k());
        this.f27689q = null;
        Log.println(3, str, "stopService: X");
    }
}
