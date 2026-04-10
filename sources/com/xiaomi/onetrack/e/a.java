package com.xiaomi.onetrack.e;

import A.Q;
import com.xiaomi.onetrack.b.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.xiaomi.onetrack.f.b {
    private static final String d = "CustomEvent";

    public a(String str, String str2, String str3, String str4) {
        try {
            a(str);
            c(str3);
            b(str2);
            b(System.currentTimeMillis());
            b(new JSONObject(str4));
            a(h.a().a(str, str3, com.xiaomi.onetrack.b.a.d, 1));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("CustomEvent error:"), d);
        }
    }
}
