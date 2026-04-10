package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.xiaomi.onetrack.util.oaid.a.c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    private static final String d = "HonorDeviceIDHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f20491a = new LinkedBlockingQueue<>(1);
    public final LinkedBlockingQueue<String> b = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f20492c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.HonorDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder == null) {
                return;
            }
            try {
                this.f20463a.f20491a.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                Log.d("HonorDeviceIDHelper", "onServiceConnected get exception: " + e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private a e;

    public class a extends c.a.AbstractBinderC0287a {
        public a() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.xiaomi.onetrack.util.oaid.a.c.a
        public void a(int i10, long j10, boolean z4, float f10, double d, String str) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // com.xiaomi.onetrack.util.oaid.a.c.a
        public void a(int i10, Bundle bundle) {
            if (bundle == null || !bundle.containsKey("oa_id_flag")) {
                return;
            }
            try {
                e.this.b.offer(bundle.getString("oa_id_flag"), 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                Log.d(e.d, "callback exception: " + e.getMessage());
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0004 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.xiaomi.onetrack.util.oaid.helpers.e */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: com.xiaomi.onetrack.util.oaid.helpers.e */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: android.content.Context */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.ServiceConnection] */
    public String a(Context context) throws InterruptedException {
        String strPoll = "";
        try {
            try {
                Intent intent = new Intent("com.hihonor.id.HnOaIdService");
                intent.setPackage("com.hihonor.id");
                if (context.bindService(intent, this.f20492c, 1)) {
                    LinkedBlockingQueue<IBinder> linkedBlockingQueue = this.f20491a;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    IBinder iBinderPoll = linkedBlockingQueue.poll(1L, timeUnit);
                    if (iBinderPoll == null) {
                        return "";
                    }
                    c.b bVar = new c.b(iBinderPoll);
                    a aVar = new a();
                    this.e = aVar;
                    bVar.a(aVar);
                    strPoll = this.b.poll(1L, timeUnit);
                }
            } catch (Exception e) {
                Log.e(d, "aidl getOaid error: " + e.getMessage());
            }
            return strPoll;
        } finally {
            context.unbindService(this.f20492c);
        }
    }
}
