package be;

import A.X;
import A3.H2;
import Cc.b;
import E2.w;
import Xb.C1113c;
import Xb.t;
import ae.C1181a;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: be.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1370a {
    public static String a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            b.b(4, "JsonUtils", "readJsonToJsonArray jsonPath isEmpty");
            return null;
        }
        String strK = C1113c.k(C1181a.b(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("JsonUtils", X.h(e, new StringBuilder("readJson: ")), new Object[0]);
            }
        }
        if (!TextUtils.isEmpty(strK)) {
            return strK;
        }
        b.b(4, "JsonUtils", "readJsonToJsonArray jsonStr isEmpty");
        return null;
    }

    public static String b(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            b.b(3, "JsonUtils", "readJsonToJsonArrayNothrow jsonPath isEmpty");
            return null;
        }
        String strK = C1113c.k(C1181a.b(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("JsonUtils", X.h(e, new StringBuilder("readJsonNothrow: ")), new Object[0]);
            }
        }
        if (!TextUtils.isEmpty(strK)) {
            return strK;
        }
        b.b(3, "JsonUtils", "readJsonToJsonArrayNothrow jsonStr isEmpty");
        return null;
    }

    public static JSONObject c(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            b.b(4, "JsonUtils", "readJsonToJsonObject jsonPath isEmpty");
            return null;
        }
        String strK = C1113c.k(Global.getApplication(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("JsonUtils", X.h(e, new StringBuilder("readJsonToJsonObject: ")), new Object[0]);
            }
        }
        if (!TextUtils.isEmpty(strK)) {
            return new JSONObject(strK);
        }
        b.b(4, "JsonUtils", "readJsonToJsonObject jsonStr isEmpty");
        return null;
    }

    public static void d(String str, w wVar) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            b.b(4, "JsonUtils", "readJsonToJsonObject jsonModel jsonPath isEmpty");
            return;
        }
        String strK = C1113c.k(C1181a.b(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("JsonUtils", X.h(e, new StringBuilder("readJsonToJsonObject: ")), new Object[0]);
            }
        }
        if (TextUtils.isEmpty(strK)) {
            b.b(4, "JsonUtils", "readJsonToJsonObject jsonModel jsonStr isEmpty");
        } else {
            wVar.b = new JSONObject(strK);
            wVar.f2127a = strK;
        }
    }

    public static JSONObject e(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            b.b(3, "JsonUtils", "readJsonToJsonObject jsonPath isEmpty");
            return null;
        }
        String strK = C1113c.k(C1181a.b(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("JsonUtils", X.h(e, new StringBuilder("readJsonToJsonObjectNoThrow: ")), new Object[0]);
            }
        }
        if (!TextUtils.isEmpty(strK)) {
            return new JSONObject(strK);
        }
        b.b(3, "JsonUtils", "readJsonToJsonObject jsonStr isEmpty");
        return null;
    }
}
