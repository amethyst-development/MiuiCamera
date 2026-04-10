package n9;

import A.C0644w3;
import A.P;
import hf.C2712j;
import java.io.File;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f26708a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26709c;

    public final String a() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("custom_icon")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("custom_icon");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String b() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("custom_signature")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("custom_signature");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String c() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("custom_text")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("custom_text");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final Boolean d() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("custom_icon_enable")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return Boolean.valueOf(jSONObject2.getBoolean("custom_icon_enable"));
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final Boolean e() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("custom_signature_enable")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return Boolean.valueOf(jSONObject2.getBoolean("custom_signature_enable"));
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final Boolean f() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("exif_switch")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return Boolean.valueOf(jSONObject2.getBoolean("exif_switch"));
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final float g() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject != null) {
            return (float) jSONObject.optDouble("font_scale", 1.0d);
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String h() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("frame_background")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("frame_background");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String i() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("key_layout")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("key_layout");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final int j() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject != null) {
            return jSONObject.optInt("location_address_type", 2);
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String k() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        String strOptString = jSONObject.optString("location_data_address", "");
        kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(KEY…OCATION_DATA_ADDRESS, \"\")");
        return strOptString;
    }

    public final String l() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        String strOptString = jSONObject.optString("location_data_latlng", "");
        kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(KEY.LOCATION_DATA_LATLNG, \"\")");
        return strOptString;
    }

    public final String m() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("location_option")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return jSONObject2.getString("location_option");
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final String n(String mixId) {
        kotlin.jvm.internal.l.f(mixId, "mixId");
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        String strOptString = jSONObject.optString("custom_text_".concat(mixId), "");
        kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(KEY…M_TEXT + \"_\" + mixId, \"\")");
        return strOptString;
    }

    public final LinkedHashMap o() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 1; i10 < 4; i10++) {
            String strI = C0644w3.i("mix_text_type_option_", i10);
            JSONObject jSONObject = this.f26708a;
            if (jSONObject == null) {
                kotlin.jvm.internal.l.n("jsonObject");
                throw null;
            }
            if (jSONObject.has(strI)) {
                JSONObject jSONObject2 = this.f26708a;
                if (jSONObject2 == null) {
                    kotlin.jvm.internal.l.n("jsonObject");
                    throw null;
                }
                linkedHashMap.put(strI, jSONObject2.getString(strI));
            } else {
                linkedHashMap.put(strI, null);
            }
        }
        return linkedHashMap;
    }

    public final Boolean p() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("model_switch")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return Boolean.valueOf(jSONObject2.getBoolean("model_switch"));
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final Boolean q() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject == null) {
            kotlin.jvm.internal.l.n("jsonObject");
            throw null;
        }
        if (!jSONObject.has("time_switch")) {
            return null;
        }
        JSONObject jSONObject2 = this.f26708a;
        if (jSONObject2 != null) {
            return Boolean.valueOf(jSONObject2.getBoolean("time_switch"));
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final float r() {
        JSONObject jSONObject = this.f26708a;
        if (jSONObject != null) {
            return (float) jSONObject.optDouble("view_alpha_ratio", 1.0d);
        }
        kotlin.jvm.internal.l.n("jsonObject");
        throw null;
    }

    public final synchronized void s(Object obj, String key) {
        try {
            kotlin.jvm.internal.l.f(key, "key");
            JSONObject jSONObject = this.f26708a;
            if (jSONObject == null) {
                kotlin.jvm.internal.l.n("jsonObject");
                throw null;
            }
            jSONObject.put(key, obj);
            String str = this.f26709c;
            if (str == null) {
                kotlin.jvm.internal.l.n("configPath");
                throw null;
            }
            JSONObject jSONObject2 = this.f26708a;
            if (jSONObject2 == null) {
                kotlin.jvm.internal.l.n("jsonObject");
                throw null;
            }
            String string = jSONObject2.toString();
            kotlin.jvm.internal.l.e(string, "jsonObject.toString()");
            try {
                C2712j.Q(new File(str), string, Cg.a.b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void t(String str) {
        String str2 = this.b;
        if (str2 == null) {
            kotlin.jvm.internal.l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveFrameBackground: " + str2 + " " + str);
        s(str, "frame_background");
    }

    public final void u(String mixId, String mixTextOption) {
        kotlin.jvm.internal.l.f(mixId, "mixId");
        kotlin.jvm.internal.l.f(mixTextOption, "mixTextOption");
        String str = this.b;
        if (str == null) {
            kotlin.jvm.internal.l.n("watermarkId");
            throw null;
        }
        StringBuilder sbG = P.g("saveMixTextOption: ", str, " ", mixId, " ");
        sbG.append(mixTextOption);
        Ag.a.l("WmUserConfig", sbG.toString());
        s(mixTextOption, "mix_text_type_option_".concat(mixId));
    }
}
