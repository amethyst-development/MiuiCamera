package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.xiaomi.onetrack.util.oaid.a;
import com.xiaomi.onetrack.util.q;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class OneTrackDebugger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile OneTrackDebugger f19649a = null;
    private static String b = "com.xiaomi.onetrack.otdebugger.FloatWindowService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<Long, Configuration> f19650c = new ConcurrentHashMap<>();

    private OneTrackDebugger() {
    }

    public static OneTrackDebugger getInstance() {
        if (f19649a == null) {
            synchronized (OneTrackDebugger.class) {
                try {
                    if (f19649a == null) {
                        f19649a = new OneTrackDebugger();
                    }
                } finally {
                }
            }
        }
        return f19649a;
    }

    public String getInstanceId() {
        return q.a().b();
    }

    public String getOaid(Context context) {
        return a.a().a(context.getApplicationContext());
    }

    public ConcurrentHashMap<Long, Configuration> getSdkConfig() {
        return this.f19650c;
    }

    public void setSdkConfig(Configuration configuration) {
        this.f19650c.put(Long.valueOf(System.currentTimeMillis()), configuration);
    }

    public void startDebugger() {
        try {
            com.xiaomi.onetrack.f.a.b().startService(new Intent(com.xiaomi.onetrack.f.a.b(), Class.forName(b)));
        } catch (Throwable th2) {
            Log.d("startDebugger", th2.getMessage());
        }
    }
}
