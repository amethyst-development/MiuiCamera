package com.xiaomi.continuity.netbus;

import A.O;
import A.S;
import A.X;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.onetrack.api.al;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import lc.C2901c;
import lc.f;
import lc.i;
import lc.l;
import lc.x;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public final class NetBusManager {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static NetBusManager f18633h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<c> f18634a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Binder f18635c;
    public final String d;
    public HashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f18637g = new ArrayList();

    public static class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f18641a;

        public a(i iVar) {
            attachInterface(this, "com.xiaomi.continuity.netbus.IDiscoveryListener");
            this.f18641a = iVar;
        }
    }

    public NetBusManager(Context context) {
        this.f18636f = false;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        Intent intent = new Intent();
        boolean z4 = x.f23872a;
        intent.setClassName("com.xiaomi.mi_connect_service", "com.xiaomi.continuity.netbus.service.NetBusService");
        d<c> dVar = new d<>(context, intent, "NetBusManager", new X(16), new f() { // from class: lc.w
            @Override // lc.f
            public final void binderDied() {
                f fVar;
                NetBusManager netBusManager = this.f23871a;
                synchronized (netBusManager) {
                    for (WeakReference weakReference : new ArrayList(netBusManager.f18637g)) {
                        if (weakReference != null && (fVar = (f) weakReference.get()) != null) {
                            fVar.binderDied();
                        }
                    }
                }
            }
        });
        this.f18634a = dVar;
        this.f18635c = new Binder();
        this.d = applicationContext.getPackageName();
        String packageName = context.getPackageName();
        C2974a.c("NetBusManager", O.b("sdk versionCode:4000280, versionName:4.0.280.10.0305162, isTestEnv:", x.f23872a && (packageName.equals("com.xiaomi.continuity.sample") || packageName.equals("com.lyra.l1manual") || packageName.equals("com.lyra.l1automatic"))), new Object[0]);
        synchronized (this) {
            try {
                if (this.e == null && !this.f18636f) {
                    this.f18636f = true;
                    dVar.c(new com.google.android.material.search.d(new ResultReceiver() { // from class: com.xiaomi.continuity.netbus.NetBusManager.2
                        @Override // android.os.ResultReceiver
                        public final void onReceiveResult(int i10, Bundle bundle) {
                            if (i10 != 0) {
                                synchronized (NetBusManager.this) {
                                    NetBusManager.this.f18636f = false;
                                }
                                return;
                            }
                            synchronized (NetBusManager.this) {
                                try {
                                    NetBusManager netBusManager = NetBusManager.this;
                                    netBusManager.f18636f = false;
                                    netBusManager.e = new HashMap(bundle.size());
                                    for (String str : bundle.keySet()) {
                                        NetBusManager.this.e.put(Integer.valueOf(str), bundle.getString(str));
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }), new S(15));
                }
            } finally {
            }
        }
    }

    public static void b(Exception exc, C2901c c2901c) {
        C2974a.b("NetBusManager", exc, exc.getMessage(), new Object[0]);
        c2901c.b(-1, exc.getMessage());
    }

    public final <T> ResultReceiver a(final C2901c<T> c2901c) {
        final String methodName = new Throwable().getStackTrace()[1].getMethodName();
        return new ResultReceiver() { // from class: com.xiaomi.continuity.netbus.NetBusManager.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i10, Bundle bundle) {
                bundle.setClassLoader(getClass().getClassLoader());
                C2974a.c("NetBusManager", "%s result code:%s, message:%s, data:%s", methodName, Integer.valueOf(i10), bundle.getString(al.f19808o), bundle.getParcelable("data"));
                C2901c c2901c2 = c2901c;
                if (i10 == 0) {
                    c2901c2.e(bundle.getParcelable("data"));
                } else {
                    c2901c2.b(i10, bundle.getString(al.f19808o));
                    NetBusManager.this.getClass();
                }
            }
        };
    }
}
