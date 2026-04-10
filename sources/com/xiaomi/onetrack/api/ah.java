package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.xiaomi.onetrack.OneTrack;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19745a = "BroadcastManager";
    private static String b = "onetrack_broadcast_manager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ah f19746c = null;
    private static final int e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19747f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19748g = 101;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f19749h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile boolean f19750j = false;
    private Handler d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CopyOnWriteArrayList<ao> f19751i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AtomicBoolean f19752k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f19753l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19754m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BroadcastReceiver f19755n = new ai(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BroadcastReceiver f19756o = new aj(this);

    public class a extends Handler {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.xiaomi.onetrack.api.ah), (r2v0 android.os.Looper) A[MD:(com.xiaomi.onetrack.api.ah, android.os.Looper):void (m)] (LINE:1) call: com.xiaomi.onetrack.api.ah.a.<init>(com.xiaomi.onetrack.api.ah, android.os.Looper):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ a(ah ahVar, Looper looper, ai aiVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean zA;
            if (message == null) {
                return;
            }
            int i10 = message.what;
            if (i10 == 100 || i10 == 101) {
                try {
                    ah.this.a(i10);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.r.a(ah.f19745a, "screenReceiver exception: ", e);
                }
            }
            if (message.what == 10) {
                if (ah.this.f19752k.get()) {
                    try {
                        if (OneTrack.isRestrictGetNetworkInfo()) {
                            zA = com.xiaomi.onetrack.b.m.c();
                            com.xiaomi.onetrack.b.m.b(!zA);
                        } else {
                            zA = com.xiaomi.onetrack.g.c.a();
                            com.xiaomi.onetrack.b.m.b(zA);
                        }
                        com.xiaomi.onetrack.util.r.a(ah.f19745a, "Only one of allowed NetworkInfo :" + OneTrack.isRestrictGetNetworkInfo() + " ,network status changed, isNetworkConnected: " + com.xiaomi.onetrack.b.m.c());
                        if (zA) {
                            if (ah.this.f19753l) {
                                com.xiaomi.onetrack.a.c.b.a().a(com.xiaomi.onetrack.b.m.c());
                            }
                            if (ah.this.f19754m) {
                                com.xiaomi.onetrack.c.ah.a().a(com.xiaomi.onetrack.b.m.c());
                            }
                        }
                    } catch (Throwable th2) {
                        com.xiaomi.onetrack.util.r.b(ah.f19745a, "MESSAGE_BROADCAST_NET_RECEIVER throwable:" + th2.getMessage());
                    }
                }
                ah.this.f19752k.set(true);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private a(Looper looper) {
            super(looper);
        }
    }

    private ah() {
        try {
            HandlerThread handlerThread = new HandlerThread(b);
            handlerThread.start();
            this.d = new a(this, handlerThread.getLooper(), null);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.f19755n, intentFilter);
        Log.d(com.xiaomi.onetrack.util.r.a(f19745a), "register screen receiver");
    }

    private void h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.f19756o, intentFilter);
        Log.d(com.xiaomi.onetrack.util.r.a(f19745a), "register net receiver");
    }

    public void e() {
        if (f19749h) {
            return;
        }
        f19749h = true;
        try {
            g();
        } catch (Throwable unused) {
            f19749h = false;
        }
    }

    public void f() {
        if (f19750j) {
            return;
        }
        f19750j = true;
        boolean zB = com.xiaomi.onetrack.g.c.b();
        com.xiaomi.onetrack.util.r.a(f19745a, "Get network status for the first time, isNetworkConnected: " + zB);
        com.xiaomi.onetrack.b.m.b(zB);
        try {
            h();
        } catch (Throwable unused) {
            f19750j = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void b() {
        if (f19746c == null) {
            synchronized (ah.class) {
                try {
                    if (f19746c == null) {
                        f19746c = new ah();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c() {
        this.f19753l = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void d() {
        this.f19754m = true;
    }

    public static ah a() {
        if (f19746c == null) {
            b();
        }
        return f19746c;
    }

    public void a(ao aoVar) {
        if (this.f19751i.contains(aoVar)) {
            return;
        }
        this.f19751i.add(aoVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        for (ao aoVar : this.f19751i) {
            if (i10 == 100) {
                aoVar.a(true);
            } else if (i10 == 101) {
                aoVar.a(false);
            }
        }
    }
}
