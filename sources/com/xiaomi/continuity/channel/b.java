package com.xiaomi.continuity.channel;

import A.E2;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import jc.InterfaceC2815b;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ContinuityConnectionManager f18621f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NChannelManager f18622a;
    public final Handler b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f18623c = new CopyOnWriteArrayList();
    public final E2 d = new E2(this, 23);

    public class a implements InterfaceC2815b {
        public a() {
        }

        @Override // jc.InterfaceC2815b
        public final void onBinderDied() {
            C2974a.c("ContinuityChannel.Manager", "onBinderDied.", new Object[0]);
            b bVar = b.this;
            Handler handler = bVar.b;
            E2 e2 = bVar.d;
            handler.removeCallbacks(e2);
            bVar.b.postDelayed(e2, 100L);
        }
    }

    public b(Context context, ContinuityConnectionManager continuityConnectionManager) {
        Objects.requireNonNull(context);
        Objects.requireNonNull(continuityConnectionManager);
        f18621f = continuityConnectionManager;
        this.f18622a = new NChannelManager(context.getApplicationContext(), continuityConnectionManager);
        continuityConnectionManager.addServiceListener(new a());
    }

    public static String a() {
        return f18621f.getApiFeature();
    }

    public static synchronized b b(Context context) {
        try {
            if (e == null) {
                e = new b(context, ContinuityConnectionManager.getInstance(context));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return e;
    }
}
