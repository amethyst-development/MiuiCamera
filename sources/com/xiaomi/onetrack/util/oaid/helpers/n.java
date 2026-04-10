package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.xiaomi.onetrack.util.oaid.a.h;
import com.xiaomi.onetrack.util.r;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class n {
    private static final String d = "ZTEDeviceIDHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f20507a = "com.mdid.msa";
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f20508c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.ZTEDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f20468a.b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                r.a("ZTEDeviceIDHelper", e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void a(String str, Context context) {
        Intent intent = new Intent();
        intent.setClassName(this.f20507a, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception e) {
            r.a(d, e.getMessage());
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, INVOKE, MOVE_EXCEPTION, IGET, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x003b */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX DEBUG: Multi-variable search result rejected for r6v13, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX DEBUG: Multi-variable search result rejected for r6v14, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX DEBUG: Multi-variable search result rejected for r6v15, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: com.xiaomi.onetrack.util.oaid.helpers.n */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006a -> B:33:0x0091). Please report as a decompilation issue!!! */
    public String a(Context context) {
        try {
            context.getPackageManager().getPackageInfo(this.f20507a, 0);
        } catch (Exception e) {
            r.a(d, e.getMessage());
        }
        String packageName = context.getPackageName();
        a(packageName, context);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        boolean zBindService = context.bindService(intent, this.f20508c, 1);
        String strB = "";
        try {
            try {
            } finally {
                try {
                    context.unbindService(this.f20508c);
                } catch (Exception e2) {
                    r.a(d, e2.getMessage());
                }
            }
        } catch (Exception e4) {
            String message = e4.getMessage();
            r.a(d, message);
            this = message;
        }
        if (zBindService) {
            try {
                IBinder iBinderPoll = this.b.poll(1L, TimeUnit.SECONDS);
                if (iBinderPoll == null) {
                    return "";
                }
                strB = new h.a.C0291a(iBinderPoll).b();
                ServiceConnection serviceConnection = this.f20508c;
                context.unbindService(serviceConnection);
                this = serviceConnection;
            } catch (Exception e7) {
                r.a(d, e7.getMessage());
                ServiceConnection serviceConnection2 = this.f20508c;
                context.unbindService(serviceConnection2);
                this = serviceConnection2;
            }
        }
        return strB;
    }
}
