package com.xiaomi.onetrack.api;

import B7.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19873a = "com.miui.analytics";
    public static final String b = "com.miui.analytics.onetrack.OneTrackService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19874c = "ServiceConnectManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f19875h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f19876i = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile bd f19877k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f19878l = "onetrack_service_connect";
    private volatile B7.a d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f19881j;
    private AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f19879f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AtomicBoolean f19882m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ServiceConnection f19883n = new ServiceConnection() { // from class: com.xiaomi.onetrack.api.ServiceConnectionManager$1
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            try {
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onBindingDied");
                try {
                    this.f19719a.f19880g.unbindService(this.f19719a.f19883n);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onBindingDied: " + e.toString());
                }
                this.f19719a.c();
            } catch (Throwable th2) {
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onBindingDied throwable:" + th2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            try {
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onNullBinding");
                this.f19719a.c();
            } catch (Throwable th2) {
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onNullBinding throwable:" + th2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            B7.a aVar;
            try {
                bd bdVar = this.f19719a;
                int i10 = a.AbstractBinderC0008a.f1078a;
                if (iBinder == null) {
                    aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.miui.analytics.ITrack");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof B7.a)) {
                        a.AbstractBinderC0008a.C0009a c0009a = new a.AbstractBinderC0008a.C0009a();
                        c0009a.f1079a = iBinder;
                        aVar = c0009a;
                    } else {
                        aVar = (B7.a) iInterfaceQueryLocalInterface;
                    }
                }
                bdVar.d = aVar;
                this.f19719a.f19879f.set(true);
                this.f19719a.e.set(false);
                this.f19719a.g();
                StringBuilder sb2 = new StringBuilder("onServiceConnected  mConnecting ");
                sb2.append(this.f19719a.e);
                sb2.append(" mBindResult:");
                sb2.append(this.f19719a.f19879f);
                sb2.append(" mIOneTrackService ");
                sb2.append(this.f19719a.d == null ? 0 : 1);
                sb2.append(" pid:");
                sb2.append(Process.myPid());
                sb2.append(" tid:");
                sb2.append(Process.myTid());
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", sb2.toString());
            } catch (Throwable th2) {
                this.f19719a.c();
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onServiceConnected throwable:" + th2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                this.f19719a.c();
                StringBuilder sb2 = new StringBuilder("onServiceDisconnected:  mConnecting ");
                sb2.append(this.f19719a.e);
                sb2.append(" mIOneTrackService ");
                sb2.append(this.f19719a.d == null ? 0 : 1);
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", sb2.toString());
            } catch (Throwable th2) {
                com.xiaomi.onetrack.util.r.a("ServiceConnectManager", "onServiceDisconnected throwable:" + th2.getMessage());
            }
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f19884o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f19880g = com.xiaomi.onetrack.f.a.b();

    public interface a {
        void a();
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 1) {
                bd.this.f();
            } else if (i10 == 2) {
                bd.this.d();
            }
        }
    }

    private bd() {
        HandlerThread handlerThread = new HandlerThread(f19878l);
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper());
        this.f19881j = bVar;
        bVar.sendEmptyMessage(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void b() {
        if (f19877k == null) {
            synchronized (bd.class) {
                try {
                    if (f19877k == null) {
                        f19877k = new bd();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.d = null;
        this.f19879f.set(false);
        this.e.set(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.e.get() && !this.f19879f.get() && this.d == null) {
            e();
            return;
        }
        StringBuilder sb2 = new StringBuilder("ensureService mConnecting: ");
        sb2.append(this.e.get());
        sb2.append(" mIsBindSuccess:");
        sb2.append(this.f19879f.get());
        sb2.append(" mAnalytics: ");
        sb2.append(this.d == null ? 0 : 1);
        com.xiaomi.onetrack.util.r.a(f19874c, sb2.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void e() {
        this.e.set(true);
        try {
            Intent intent = new Intent();
            intent.setClassName(f19873a, b);
            boolean zBindService = this.f19880g.bindService(intent, this.f19883n, 1);
            if (zBindService) {
                this.f19879f.set(true);
            } else {
                this.f19879f.set(false);
                try {
                    this.f19880g.unbindService(this.f19883n);
                } catch (Throwable th2) {
                    Log.d(f19874c, "unbindService e1: " + th2.getMessage());
                }
            }
            com.xiaomi.onetrack.util.r.a(f19874c, "bindService:  mConnecting: " + this.e + " bindResult:" + zBindService);
        } catch (Throwable th3) {
            try {
                this.f19879f.set(false);
                this.e.set(false);
                this.f19880g.unbindService(this.f19883n);
            } catch (Throwable th4) {
                Log.d(f19874c, "bindService e1: " + th4.getMessage());
            }
            com.xiaomi.onetrack.util.r.b(f19874c, "bindService e: " + th3.getMessage());
        }
        this.e.set(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            if (this.f19879f.get()) {
                this.f19880g.unbindService(this.f19883n);
            }
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.a(f19874c, "unBindService Throwable: " + th2.getMessage());
        }
        c();
        com.xiaomi.onetrack.util.r.a(f19874c, "unBindService  mIsBindSuccess:" + this.f19879f.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Iterator<a> it = this.f19884o.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static bd a() {
        if (f19877k == null) {
            b();
        }
        return f19877k;
    }

    public boolean a(String str, String str2, String str3) {
        if (this.e.get()) {
            return false;
        }
        if (this.d != null) {
            try {
                this.d.V(str3, com.xiaomi.onetrack.f.a.e(), str, str2);
                return true;
            } catch (Throwable th2) {
                f();
                com.xiaomi.onetrack.util.r.a(f19874c, "track throwable: " + th2.getMessage());
                return false;
            }
        }
        this.f19881j.sendEmptyMessage(2);
        return false;
    }

    public boolean a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (this.e.get()) {
            return false;
        }
        if (this.d != null) {
            try {
                this.d.s(str, str2, str3, str4, com.xiaomi.onetrack.f.a.e(), str5, str6, str7);
                return true;
            } catch (Throwable th2) {
                f();
                com.xiaomi.onetrack.util.r.a(f19874c, "track throwable: " + th2.getMessage());
                return false;
            }
        }
        this.f19881j.sendEmptyMessage(2);
        return false;
    }

    public void a(a aVar) {
        if (this.f19884o.contains(aVar)) {
            return;
        }
        this.f19884o.add(aVar);
    }

    public void a(int i10) {
        if (i10 == 2) {
            this.f19881j.sendEmptyMessageDelayed(1, 5000L);
        } else if (this.f19881j.hasMessages(1)) {
            this.f19881j.removeMessages(1);
        }
    }
}
