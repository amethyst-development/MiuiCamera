package com.xiaomi.onetrack.d;

import A.Q;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.z;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JSONObject f20169a = new JSONObject();
    private static final String b = "SecretKeyManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20170c = "secretKey";
    private static final String d = "sid";
    private static final String e = "key";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f20171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f20172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f20173h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f20174a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f20174a;
    }

    private void d() {
        if (r.f20519a) {
            if (TextUtils.isEmpty(this.f20173h[0]) || TextUtils.isEmpty(this.f20173h[1])) {
                r.a(b, "key or sid is invalid!");
            } else {
                r.a(b, "key  and sid is valid! ");
            }
        }
    }

    private JSONObject e() {
        JSONObject jSONObjectF = this.f20172g;
        if (jSONObjectF == null && (jSONObjectF = f()) != null) {
            this.f20172g = jSONObjectF;
        }
        return jSONObjectF == null ? c() : jSONObjectF;
    }

    private JSONObject f() {
        try {
            String strD = ac.d();
            if (TextUtils.isEmpty(strD)) {
                return null;
            }
            return new JSONObject(b.b(this.f20171f, strD));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public synchronized String[] b() {
        try {
            JSONObject jSONObjectE = e();
            this.f20173h[0] = jSONObjectE != null ? jSONObjectE.optString(e) : "";
            this.f20173h[1] = jSONObjectE != null ? jSONObjectE.optString(d) : "";
            d();
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f20173h;
    }

    public JSONObject c() {
        try {
        } catch (Exception e2) {
            Q.h(e2, new StringBuilder("requestSecretData: "), b);
        }
        if (s.a(b)) {
            return f20169a;
        }
        byte[] bArrA = com.xiaomi.onetrack.d.a.a();
        String strA = c.a(e.a(bArrA));
        HashMap map = new HashMap();
        map.put(f20170c, strA);
        String strB = com.xiaomi.onetrack.g.b.b(z.a().e(), map, true);
        if (!TextUtils.isEmpty(strB)) {
            JSONObject jSONObject = new JSONObject(strB);
            int iOptInt = jSONObject.optInt(com.xiaomi.onetrack.g.a.d);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt == 0 && jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(e);
                String strOptString2 = jSONObjectOptJSONObject.optString(d);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    String strA2 = c.a(com.xiaomi.onetrack.d.a.b(c.a(strOptString), bArrA));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(e, strA2);
                    jSONObject2.put(d, strOptString2);
                    this.f20172g = jSONObject2;
                    ac.a(b.a(this.f20171f, jSONObject2.toString()));
                    ac.d(System.currentTimeMillis());
                }
            }
        }
        return this.f20172g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private f() {
        this.f20172g = null;
        this.f20173h = new String[2];
        this.f20171f = com.xiaomi.onetrack.f.a.a();
    }
}
