package com.xiaomi.onetrack.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.xiaomi.onetrack.api.al;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20427a = "e";
    private static final String b = "com.xiaomi.onetrack.DEBUG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20428c = "com.xiaomi.onetrack.permissions.DEBUG_MODE";
    private static final String d = "/api/open/device/writeBack";
    private static final String e = "http://";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20429f = "https://";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20430g = ".mi.com";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile e f20431h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f20432i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f20433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f20434k = new f(this, Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f20435l = new g(this);

    private e() {
        Context contextB = com.xiaomi.onetrack.f.a.b();
        this.f20433j = contextB;
        a(contextB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        Toast.makeText(this.f20433j, str, 1).show();
    }

    public static e a() {
        if (f20431h == null) {
            synchronized (e.class) {
                try {
                    if (f20431h == null) {
                        f20431h = new e();
                    }
                } finally {
                }
            }
        }
        return f20431h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(com.xiaomi.onetrack.g.a.d);
            String strOptString = jSONObject.optString(al.f19808o);
            String strOptString2 = jSONObject.optString(al.f19774N);
            boolean zOptBoolean = jSONObject.optBoolean("success");
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            if (iOptInt == 0 && zOptBoolean) {
                bundle.putString("hint", strOptString2);
            } else {
                bundle.putString("hint", strOptString);
            }
            messageObtain.setData(bundle);
            this.f20434k.sendMessage(messageObtain);
        } catch (JSONException e2) {
            r.b(f20427a, e2.getMessage());
        }
    }

    private void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(b);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.f20435l, intentFilter, f20428c, null, 2);
            } else {
                context.registerReceiver(this.f20435l, intentFilter, f20428c, null);
            }
        } catch (Exception e2) {
            r.a(f20427a, "registerDebugModeReceiver: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.endsWith(f20430g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        j.a(new h(this, str, str2, str3));
    }
}
