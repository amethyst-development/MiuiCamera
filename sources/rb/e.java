package rb;

import A.C0644w3;
import A.P;
import A.RunnableC0578j1;
import A.Z;
import Bg.l;
import Eg.E0;
import Wb.e;
import android.app.Application;
import android.content.Context;
import android.os.Message;
import android.util.Log;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.material.internal.ViewUtils;
import com.xiaomi.mi_connect_sdk.api.AppIds;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.LinkedList;
import org.apache.poi.hssf.record.BOFRecord;
import pb.C3154a;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends pb.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f27921t = C3377a.a("LyraManager");
    public final Context d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f27922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f27923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f27924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f27925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f27926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0395e f27927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f27928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedList<rb.f> f27929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public lc.e f27930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.xiaomi.continuity.netbus.a f27931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MiApp f27932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f27933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f27934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f27935s;

    public class a extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f27936a;

        public a(h hVar) {
            this.f27936a = hVar;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27936a.c("entering advertising state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            h hVar = this.f27936a;
            if (i10 == 259 || i10 == 768) {
                hVar.w();
                hVar.j(hVar.f27924h);
                return true;
            }
            if (i10 != 1281 && i10 != 1283) {
                if (i10 != 1538) {
                    if (i10 == 47806) {
                        return true;
                    }
                    if (i10 != 57005) {
                        return false;
                    }
                }
                hVar.w();
                hVar.v();
                hVar.j(hVar.f27922f);
            }
            return true;
        }
    }

    public class b extends E0 {
        public b() {
        }

        @Override // Eg.E0
        public final void g() {
            e.this.c("entering binding completed state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            e eVar = e.this;
            if (i10 == 256) {
                eVar.s();
                eVar.j(eVar.f27926j);
                return true;
            }
            if (i10 == 258) {
                eVar.r();
                eVar.j(eVar.f27925i);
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
                eVar.v();
                eVar.j(eVar.f27922f);
            }
            return true;
        }
    }

    public class c extends E0 {
        public c() {
        }

        @Override // Eg.E0
        public final void g() {
            e.this.c("entering binding initiate state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            e eVar = e.this;
            if (i10 == 256 || i10 == 258) {
                eVar.b(message);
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
                    eVar.v();
                    eVar.j(eVar.f27922f);
                    return true;
                }
                if (eVar.k() == 2) {
                    eVar.c("send CMD_START_DISCOVERING");
                    eVar.e(256);
                } else {
                    eVar.c("send CMD_START_ADVERTISING");
                    eVar.e(258);
                }
                eVar.j(eVar.f27924h);
            }
            return true;
        }
    }

    public class d extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ rb.b f27939a;

        public d(rb.b bVar) {
            this.f27939a = bVar;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27939a.c("entering discovering state");
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x002d  */
        @Override // Eg.E0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean n(Message message) {
            int i10 = message.what;
            rb.b bVar = this.f27939a;
            if (i10 != 257) {
                if (i10 == 260) {
                    bVar.c("onStartConnecting: " + message.arg1);
                    bVar.j(bVar.f27927k);
                    bVar.b(message);
                    return true;
                }
                if (i10 == 1024) {
                    bVar.j(bVar.f27927k);
                    bVar.b(message);
                    return true;
                }
                if (i10 != 1283) {
                    if (i10 == 1538) {
                        bVar.x();
                        bVar.v();
                        bVar.j(bVar.f27922f);
                    } else if (i10 != 47806) {
                        if (i10 != 57005) {
                            if (i10 != 512) {
                                if (i10 != 513) {
                                    return false;
                                }
                            }
                        }
                    }
                }
                return true;
            }
            bVar.x();
            bVar.j(bVar.f27924h);
            return true;
        }
    }

    /* JADX INFO: renamed from: rb.e$e, reason: collision with other inner class name */
    public class C0395e extends E0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ rb.b f27940a;

        public C0395e(rb.b bVar) {
            this.f27940a = bVar;
        }

        @Override // Eg.E0
        public final void g() {
            this.f27940a.c("entering endpoint found state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            if (i10 != 260) {
                rb.b bVar = this.f27940a;
                if (i10 != 1024) {
                    if (i10 != 1283) {
                        if (i10 != 1538) {
                            if (i10 == 47806) {
                                return true;
                            }
                            if (i10 != 57005) {
                                return false;
                            }
                        }
                        bVar.x();
                        bVar.v();
                        bVar.j(bVar.f27922f);
                    }
                    return true;
                }
                bVar.c("onEndpointFound: " + message.arg1);
            }
            return true;
        }
    }

    public class f implements rb.f {
        public f() {
        }

        public static void a(Runnable runnable) {
            l.u(AndroidSchedulers.mainThread(), runnable);
        }

        @Override // rb.f
        public final void onAdvertingResult(boolean z4) {
            Log.println(3, e.f27921t, "onAdvertisingResult: " + z4);
            e eVar = e.this;
            if (eVar.e) {
                if (z4) {
                    eVar.e(769);
                } else {
                    eVar.e(ViewUtils.EDGE_TO_EDGE_FLAGS);
                }
                a(new com.google.firebase.installations.c(this, z4, 2));
            }
        }

        @Override // rb.f
        public final void onDiscoveryResult(boolean z4) {
            Log.println(3, e.f27921t, "onDiscoveryResult: " + z4);
            e eVar = e.this;
            if (eVar.e) {
                if (z4) {
                    eVar.e(513);
                } else {
                    eVar.e(512);
                }
                a(new gd.f(this, z4, 1));
            }
        }

        @Override // rb.f
        public final void onEndpointFound(C3154a c3154a, int i10) {
            Log.println(3, e.f27921t, "onEndpointFound: " + c3154a);
            e eVar = e.this;
            if (eVar.e) {
                e.c cVar = eVar.b;
                if (cVar != null) {
                    cVar.sendMessage(Message.obtain(cVar, 1024, c3154a));
                }
                a(new Sc.h(this, c3154a, i10));
            }
        }

        @Override // rb.f
        public final void onEndpointLost(C3154a c3154a) {
            Log.println(3, e.f27921t, "onEndpointLost: " + c3154a);
            e eVar = e.this;
            if (eVar.e) {
                eVar.e(1025);
                a(new RunnableC0578j1(11, this, c3154a));
            }
        }

        @Override // rb.f
        public final void onServiceBind() {
            Log.println(3, e.f27921t, "onServiceBind");
            e eVar = e.this;
            if (eVar.e) {
                eVar.e(BOFRecord.VERSION);
                a(new Z(this, 24));
            }
        }

        @Override // rb.f
        public final void onServiceError(int i10, String str) {
            Log.println(3, e.f27921t, P.e(i10, "onServiceError:code = ", ",msg = ", str));
            e eVar = e.this;
            if (eVar.e) {
                eVar.e(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I422V);
                a(new com.google.android.exoplayer2.util.a(this, i10, 3, str));
            }
        }

        @Override // rb.f
        public final void onServiceUnbind() {
            Log.println(3, e.f27921t, "onServiceUnbind");
            e eVar = e.this;
            if (eVar.e) {
                eVar.e(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_I420);
                a(new i1.f(this, 5));
            }
        }
    }

    public class g extends E0 {
        public g() {
        }

        @Override // Eg.E0
        public final void g() {
            e.this.c("entering standby state");
        }

        @Override // Eg.E0
        public final boolean n(Message message) {
            int i10 = message.what;
            if (i10 == 512 || i10 == 513 || i10 == 768 || i10 == 769 || i10 == 1024 || i10 == 1025) {
                return true;
            }
            if (i10 == 47806) {
                e eVar = e.this;
                eVar.t();
                eVar.j(eVar.f27923g);
                return true;
            }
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
    }

    public e(Application application) {
        super(f27921t);
        this.e = false;
        this.f27929m = new LinkedList<>();
        this.f27933q = AppIds.MC_MI_APP_REMOTE_CAMERA_ID;
        this.f27934r = 2;
        this.f27935s = 2;
        this.d = application.getApplicationContext();
        this.f27928l = new f();
        m();
        e.c cVar = this.b;
        if (cVar != null) {
            cVar.b = false;
        }
        h();
        synchronized (this.b.f9873c) {
        }
    }

    public static e o(Application application, int i10, byte b4) {
        if (i10 == 1) {
            return new h(application, b4);
        }
        if (i10 == 2) {
            return new rb.b(application);
        }
        throw new UnsupportedOperationException(C0644w3.i("Unsupported role type: ", i10));
    }

    @Override // Wb.e
    public final void d() {
        String str = f27921t;
        Log.println(3, str, "onQuitting: E");
        Log.println(3, str, "onQuitting: X");
    }

    @Override // Wb.e
    public final synchronized void i() {
        String str = f27921t;
        Log.println(3, str, "start: E");
        this.e = true;
        g(this.f27922f);
        super.i();
        Log.println(3, str, "start: X");
    }

    public final void n(rb.f fVar) {
        synchronized (this.f27929m) {
            try {
                if (!this.f27929m.isEmpty()) {
                    Iterator<rb.f> it = this.f27929m.iterator();
                    while (it.hasNext()) {
                        if (it.next() == fVar) {
                            return;
                        }
                    }
                }
                this.f27929m.add(fVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p() {
    }

    public final void q(rb.f fVar) {
        synchronized (this.f27929m) {
            this.f27929m.remove(fVar);
        }
    }

    public void r() {
    }

    public void s() {
    }

    public abstract void t();

    public final synchronized void u() {
        String str = f27921t;
        Log.println(3, str, "stop: E");
        this.e = false;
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

    public abstract void v();
}
