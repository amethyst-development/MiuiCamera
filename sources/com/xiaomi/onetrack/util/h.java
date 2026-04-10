package com.xiaomi.onetrack.util;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.xiaomi.onetrack.b.o;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20438a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20439c;
    final /* synthetic */ e d;

    public h(e eVar, String str, String str2, String str3) {
        this.d = eVar;
        this.f20438a = str;
        this.b = str2;
        this.f20439c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            if (TextUtils.isEmpty(this.f20438a)) {
                return;
            }
            if (this.f20438a.contains("http://") || this.f20438a.contains("https://")) {
                str = this.f20438a + "/api/open/device/writeBack";
            } else {
                str = "https://" + this.f20438a + "/api/open/device/writeBack";
            }
            HashMap map = new HashMap();
            map.put("instanceId", q.a().b());
            map.put("imei", DeviceUtil.a(this.d.f20433j));
            map.put("oaid", com.xiaomi.onetrack.util.oaid.a.a().a(this.d.f20433j));
            map.put(o.a.e, this.b);
            map.put("user", this.f20439c);
            String strB = com.xiaomi.onetrack.g.b.b(str, map, false);
            if (!TextUtils.isEmpty(strB) && !"".equals(strB)) {
                this.d.b(strB);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("hint", "注册信息失败，请检查是网络环境是否在内网");
            messageObtain.setData(bundle);
            this.d.f20434k.sendMessage(messageObtain);
        } catch (Exception e) {
            r.b(e.f20427a, e.getMessage());
        }
    }
}
