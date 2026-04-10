package zc;

import Bc.a;
import Cg.p;
import com.xiaomi.onetrack.api.al;
import n9.C3015H;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vc.EnumC3505a;

/* JADX INFO: renamed from: zc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3777f extends AbstractC3772a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f30688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f30689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f30690n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f30692p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f30694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30695s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30696t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f30697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f30698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f30699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f30700x;

    public C3777f() {
        Double dValueOf = Double.valueOf(0.0d);
        EnumC3505a enumC3505a = EnumC3505a.f29369a;
        this.f30691o = new We.j<>(dValueOf, enumC3505a);
        this.f30693q = new We.j<>(dValueOf, enumC3505a);
        this.f30695s = new We.j<>(dValueOf, enumC3505a);
        this.f30697u = 1.0f;
        this.f30698v = "Thambar";
        this.f30699w = "summilux";
        this.f30700x = "standard";
    }

    @Override // zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        super.d(jSONObject, c3015h);
        String string = jSONObject.getString(al.f19770I);
        kotlin.jvm.internal.l.e(string, "jsonObject.getString(WmKey.KEY_VIEW_PATH)");
        this.f30688l = string;
        this.f30689m = h();
        String string2 = jSONObject.getString("layout_gravity");
        kotlin.jvm.internal.l.e(string2, "jsonObject.getString(WmK….KEY_VIEW_LAYOUT_GRAVITY)");
        this.f30690n = string2;
        Cg.g gVar = Bc.a.f1095a;
        this.f30691o = a.C0011a.a(string2);
        String strOptString = jSONObject.optString("display_height", "wrap_content");
        kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(WmK…Y_HEIGHT, IMAGE_SIZE_DEF)");
        this.f30692p = strOptString;
        this.f30693q = a.C0011a.a(strOptString);
        String strOptString2 = jSONObject.optString("display_width", "wrap_content");
        kotlin.jvm.internal.l.e(strOptString2, "jsonObject.optString(WmK…AY_WIDTH, IMAGE_SIZE_DEF)");
        this.f30694r = strOptString2;
        this.f30695s = a.C0011a.a(strOptString2);
        this.f30696t = jSONObject.optBoolean("support_scale", false);
        String cvLens = this.f30698v;
        kotlin.jvm.internal.l.f(cvLens, "cvLens");
        String str = this.f30689m;
        if (str == null) {
            kotlin.jvm.internal.l.n("imagePathDefault");
            throw null;
        }
        if (p.Q(str, "@{cvLens}", false)) {
            this.f30698v = cvLens;
            String str2 = this.f30689m;
            if (str2 == null) {
                kotlin.jvm.internal.l.n("imagePathDefault");
                throw null;
            }
            this.f30688l = str2;
            this.f30688l = Cg.m.N(h(), "@{cvLens}", cvLens);
        }
        String leicaLens = this.f30699w;
        kotlin.jvm.internal.l.f(leicaLens, "leicaLens");
        String str3 = this.f30689m;
        if (str3 == null) {
            kotlin.jvm.internal.l.n("imagePathDefault");
            throw null;
        }
        if (p.Q(str3, "@{leicaLens}", false)) {
            this.f30699w = leicaLens;
            String str4 = this.f30689m;
            if (str4 == null) {
                kotlin.jvm.internal.l.n("imagePathDefault");
                throw null;
            }
            this.f30688l = str4;
            this.f30688l = Cg.m.N(h(), "@{leicaLens}", leicaLens);
        }
        String leicaLooks = this.f30700x;
        kotlin.jvm.internal.l.f(leicaLooks, "leicaLooks");
        if (p.Q(h(), "@{leicaLooks}", false)) {
            this.f30700x = leicaLooks;
            String str5 = this.f30689m;
            if (str5 == null) {
                kotlin.jvm.internal.l.n("imagePathDefault");
                throw null;
            }
            this.f30688l = str5;
            this.f30688l = Cg.m.N(h(), "@{leicaLooks}", leicaLooks);
        }
    }

    public final String h() {
        String str = this.f30688l;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.l.n("imagePath");
        throw null;
    }

    public final void i(JSONArray jSONArray) throws JSONException {
        if (this.d) {
            JSONObject jSONObject = new JSONObject();
            super.f(jSONObject);
            String str = this.f30690n;
            if (str == null) {
                kotlin.jvm.internal.l.n("layoutGravityStr");
                throw null;
            }
            jSONObject.put("layout_gravity", str);
            String str2 = this.f30694r;
            if (str2 == null) {
                kotlin.jvm.internal.l.n("displayWidthStr");
                throw null;
            }
            jSONObject.put("display_width", str2);
            String str3 = this.f30692p;
            if (str3 == null) {
                kotlin.jvm.internal.l.n("displayHeightStr");
                throw null;
            }
            jSONObject.put("display_height", str3);
            jSONObject.put(al.f19770I, h());
            jSONObject.put("scale", Float.valueOf(this.f30697u));
            jSONArray.put(jSONObject);
        }
    }

    public final void j() {
        String str = this.f30689m;
        if (str == null) {
            kotlin.jvm.internal.l.n("imagePathDefault");
            throw null;
        }
        kotlin.jvm.internal.l.f(str, "<set-?>");
        this.f30688l = str;
    }
}
