package zc;

import android.graphics.Color;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3772a implements Ac.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30675a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30676c;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f30677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30680i;
    public boolean d = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f30681j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f30682k = "";

    @Override // Ac.a
    public final boolean a() {
        return this.f30676c;
    }

    @Override // Ac.a
    public final String b() {
        return this.f30682k;
    }

    @Override // Ac.a
    public final void c(boolean z4) {
        this.d = z4;
    }

    @Override // Ac.a
    public void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        Object objA;
        String string = jSONObject.getString("type");
        kotlin.jvm.internal.l.e(string, "jsonObject.getString(KEY_VIEW_TYPE)");
        this.f30675a = string;
        String string2 = jSONObject.getString(TtmlNode.ATTR_ID);
        kotlin.jvm.internal.l.e(string2, "jsonObject.getString(KEY_VIEW_ID)");
        this.b = string2;
        String strOptString = jSONObject.optString("margin_left");
        float f10 = 0.0f;
        this.e = (strOptString == null || strOptString.length() == 0) ? 0.0f : Float.parseFloat(Cg.m.N(strOptString, "dp", ""));
        String strOptString2 = jSONObject.optString("margin_top");
        if (strOptString2 != null && strOptString2.length() != 0) {
            f10 = Float.parseFloat(Cg.m.N(strOptString2, "dp", ""));
        }
        this.f30677f = f10;
        this.f30676c = jSONObject.optBoolean("optional", false);
        this.d = jSONObject.optBoolean("enable", true);
        String strOptString3 = jSONObject.optString("background");
        kotlin.jvm.internal.l.e(strOptString3, "jsonObject.optString(WmKey.KEY_VIEW_BACKGROUND)");
        this.f30678g = strOptString3;
        try {
            objA = Integer.valueOf(Color.parseColor(strOptString3));
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (We.k.a(objA) != null) {
            objA = 0;
        }
        this.f30679h = ((Number) objA).intValue();
        this.f30680i = jSONObject.optBoolean("support_alpha", false);
        String strOptString4 = jSONObject.optString("setting_optional_type", "");
        kotlin.jvm.internal.l.e(strOptString4, "jsonObject.optString(WmK…ETTING_OPTIONAL_TYPE, \"\")");
        this.f30682k = strOptString4;
    }

    @Override // Ac.a
    public final boolean e() {
        return this.d;
    }

    public void f(JSONObject jSONObject) throws JSONException {
        String str = this.f30675a;
        if (str == null) {
            kotlin.jvm.internal.l.n("viewType");
            throw null;
        }
        jSONObject.put("type", str);
        jSONObject.put(TtmlNode.ATTR_ID, g());
        String str2 = this.f30678g;
        if (str2 == null) {
            kotlin.jvm.internal.l.n("backgroundStr");
            throw null;
        }
        jSONObject.put("background", str2);
        jSONObject.put("margin_left", this.e + "dp");
        jSONObject.put("margin_top", this.f30677f + "dp");
        jSONObject.put("alpha_ratio", Float.valueOf(this.f30681j));
        jSONObject.put("setting_optional_type", this.f30682k);
    }

    public final String g() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.l.n("viewId");
        throw null;
    }

    @Override // Ac.a
    public final String getId() {
        return g();
    }
}
