package com.xiaomi.onetrack.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.b.o;

/* JADX INFO: loaded from: classes6.dex */
class g extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f20437a;

    public g(e eVar) {
        this.f20437a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(al.f19768G);
            String stringExtra2 = intent.getStringExtra("packagename");
            String stringExtra3 = intent.getStringExtra(o.a.e);
            String stringExtra4 = intent.getStringExtra("user");
            boolean booleanExtra = intent.getBooleanExtra("logon", false);
            boolean booleanExtra2 = intent.getBooleanExtra("quickuploadon", false);
            String strE = com.xiaomi.onetrack.f.a.e();
            if (!TextUtils.isEmpty(stringExtra2) && !"".equals(stringExtra2) && strE.equals(stringExtra2)) {
                r.f20519a = booleanExtra;
                r.b = booleanExtra2;
                if (booleanExtra2 && this.f20437a.a(stringExtra)) {
                    this.f20437a.a(stringExtra, stringExtra3, stringExtra4);
                }
            }
        } catch (Exception e) {
            r.b(e.f20427a, e.getMessage());
        }
    }
}
