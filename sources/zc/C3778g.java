package zc;

import A.N2;
import Bc.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import n9.C3015H;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vc.EnumC3505a;

/* JADX INFO: renamed from: zc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3778g implements Ac.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30701a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30702c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f30706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f30708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f30709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f30710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f30711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30713p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f30714q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30715r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f30716s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30717t;

    public C3778g() {
        Double dValueOf = Double.valueOf(0.0d);
        EnumC3505a enumC3505a = EnumC3505a.f29369a;
        this.f30703f = new We.j<>(dValueOf, enumC3505a);
        this.f30705h = new We.j<>(dValueOf, enumC3505a);
        this.f30707j = new We.j<>(dValueOf, enumC3505a);
        this.f30708k = new ArrayList();
        this.f30713p = true;
        this.f30716s = 1.0f;
        this.f30717t = "";
    }

    @Override // Ac.a
    public final boolean a() {
        return this.f30711n;
    }

    @Override // Ac.a
    public final String b() {
        return this.f30717t;
    }

    @Override // Ac.a
    public final void c(boolean z4) {
        this.f30713p = z4;
    }

    @Override // Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        Ac.a c3778g;
        String strOptString = jSONObject.optString("type");
        kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(KEY_VIEW_TYPE)");
        this.f30701a = strOptString;
        String strOptString2 = jSONObject.optString(TtmlNode.ATTR_ID);
        kotlin.jvm.internal.l.e(strOptString2, "jsonObject.optString(KEY_VIEW_ID)");
        this.b = strOptString2;
        this.f30711n = jSONObject.optBoolean("optional", false);
        this.f30713p = jSONObject.optBoolean("enable", true);
        this.f30712o = jSONObject.optBoolean("background_optional", false);
        String strOptString3 = jSONObject.optString("orientation");
        kotlin.jvm.internal.l.e(strOptString3, "jsonObject.optString(WmKey.KEY_VIEW_ORIENTATION)");
        this.d = strOptString3;
        String strOptString4 = jSONObject.optString("gravity");
        kotlin.jvm.internal.l.e(strOptString4, "jsonObject.optString(WmKey.KEY_VIEW_GRAVITY)");
        this.e = strOptString4;
        Cg.g gVar = Bc.a.f1095a;
        this.f30703f = a.C0011a.a(strOptString4);
        String strOptString5 = jSONObject.optString("layout_width");
        kotlin.jvm.internal.l.e(strOptString5, "jsonObject.optString(WmKey.KEY_VIEW_LAYOUT_WIDTH)");
        this.f30704g = strOptString5;
        this.f30705h = a.C0011a.a(strOptString5);
        String strOptString6 = jSONObject.optString("layout_height");
        kotlin.jvm.internal.l.e(strOptString6, "jsonObject.optString(WmKey.KEY_VIEW_LAYOUT_HEIGHT)");
        this.f30706i = strOptString6;
        this.f30707j = a.C0011a.a(strOptString6);
        String strOptString7 = jSONObject.optString("background");
        kotlin.jvm.internal.l.e(strOptString7, "jsonObject.optString(WmKey.KEY_VIEW_BACKGROUND)");
        this.f30714q = strOptString7;
        this.f30702c = jSONObject.optInt("degree");
        JSONArray jSONArray = jSONObject.getJSONArray("childViews");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string = jSONObject2.getString(TtmlNode.ATTR_ID);
            String string2 = jSONObject2.getString("type");
            Ag.a.l("WatermarkLayout", "id =" + string + "  type =" + string2);
            if (string2 != null) {
                int iHashCode = string2.hashCode();
                if (iHashCode != -2025855158) {
                    if (iHashCode != -938935918) {
                        if (iHashCode == 1125864064 && string2.equals("ImageView")) {
                            c3778g = new C3777f();
                            c3778g.d(jSONObject2, c3015h);
                            this.f30708k.add(c3778g);
                        }
                    } else if (string2.equals("TextView")) {
                        String text = jSONObject2.getString("text");
                        kotlin.jvm.internal.l.e(text, "text");
                        c3778g = Cg.m.P(text, "@time", false) ? new o() : Cg.m.P(text, "@filter", false) ? new C3775d() : Cg.m.P(text, "@model", false) ? new C3783l() : Cg.m.P(text, "@exif", false) ? new C3774c() : Cg.m.P(text, "@location", false) ? new C3780i() : Cg.m.P(text, "@custom", false) ? new C3773b() : Cg.m.P(text, "@greeting", false) ? new C3776e() : Cg.m.P(text, "@mix", false) ? new C3782k() : Cg.m.P(text, "@simple", false) ? new C3784m() : new C3785n();
                        c3778g.d(jSONObject2, c3015h);
                        this.f30708k.add(c3778g);
                    }
                } else if (string2.equals("Layout")) {
                    c3778g = new C3778g();
                    c3778g.d(jSONObject2, c3015h);
                    this.f30708k.add(c3778g);
                }
            }
            throw new IllegalArgumentException(N2.g("Unknown view type: ", string2));
        }
        String strOptString8 = jSONObject.optString("margin_left");
        float f10 = 0.0f;
        this.f30709l = (strOptString8 == null || strOptString8.length() == 0) ? 0.0f : Float.parseFloat(Cg.m.N(strOptString8, "dp", ""));
        String strOptString9 = jSONObject.optString("margin_top");
        if (strOptString9 != null && strOptString9.length() != 0) {
            f10 = Float.parseFloat(Cg.m.N(strOptString9, "dp", ""));
        }
        this.f30710m = f10;
        this.f30715r = jSONObject.optBoolean("support_alpha", false);
        String strOptString10 = jSONObject.optString("setting_optional_type", "");
        kotlin.jvm.internal.l.e(strOptString10, "jsonObject.optString(WmK…ETTING_OPTIONAL_TYPE, \"\")");
        this.f30717t = strOptString10;
    }

    @Override // Ac.a
    public final boolean e() {
        return this.f30713p;
    }

    public final String f() {
        String str = this.f30714q;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.l.n("backgroundRef");
        throw null;
    }

    public final void g(ArrayList<Ac.a> arrayList, lf.l<? super Ac.a, Boolean> predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        if (predicate.invoke(this).booleanValue()) {
            arrayList.add(this);
        }
        for (Ac.a aVar : this.f30708k) {
            if (aVar instanceof C3778g) {
                C3778g c3778g = (C3778g) aVar;
                if (c3778g.f30713p) {
                    if (((C3778g) aVar).f30717t.length() <= 0) {
                        c3778g.g(arrayList, predicate);
                    } else if (predicate.invoke(aVar).booleanValue()) {
                        arrayList.add(aVar);
                    }
                }
            }
            if (predicate.invoke(aVar).booleanValue()) {
                arrayList.add(aVar);
            }
        }
    }

    @Override // Ac.a
    public final String getId() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.l.n(TtmlNode.ATTR_ID);
        throw null;
    }

    public final void h(ArrayList<Ac.a> arrayList, lf.l<? super Ac.a, Boolean> predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        if (predicate.invoke(this).booleanValue()) {
            arrayList.add(this);
        }
        for (Ac.a aVar : this.f30708k) {
            if (aVar instanceof C3778g) {
                ((C3778g) aVar).h(arrayList, predicate);
            } else if (predicate.invoke(aVar).booleanValue()) {
                arrayList.add(aVar);
            }
        }
    }

    public final void i(JSONArray jSONArray) throws JSONException {
        if (this.f30713p) {
            JSONObject jSONObject = new JSONObject();
            Object obj = this.f30701a;
            if (obj == null) {
                kotlin.jvm.internal.l.n("type");
                throw null;
            }
            jSONObject.put("type", obj);
            Object obj2 = this.b;
            if (obj2 == null) {
                kotlin.jvm.internal.l.n(TtmlNode.ATTR_ID);
                throw null;
            }
            jSONObject.put(TtmlNode.ATTR_ID, obj2);
            Object obj3 = this.d;
            if (obj3 == null) {
                kotlin.jvm.internal.l.n("orientation");
                throw null;
            }
            jSONObject.put("orientation", obj3);
            Object obj4 = this.e;
            if (obj4 == null) {
                kotlin.jvm.internal.l.n("gravityStr");
                throw null;
            }
            jSONObject.put("gravity", obj4);
            Object obj5 = this.f30704g;
            if (obj5 == null) {
                kotlin.jvm.internal.l.n("widthStr");
                throw null;
            }
            jSONObject.put("layout_width", obj5);
            Object obj6 = this.f30706i;
            if (obj6 == null) {
                kotlin.jvm.internal.l.n("heightStr");
                throw null;
            }
            jSONObject.put("layout_height", obj6);
            jSONObject.put("background", f());
            jSONObject.put("margin_left", this.f30709l + "dp");
            jSONObject.put("margin_top", this.f30710m + "dp");
            jSONObject.put("degree", this.f30702c);
            jSONObject.put("alpha_ratio", Float.valueOf(this.f30716s));
            jSONObject.put("setting_optional_type", this.f30717t);
            JSONArray jSONArray2 = new JSONArray();
            for (Ac.a aVar : this.f30708k) {
                if (aVar instanceof C3778g) {
                    ((C3778g) aVar).i(jSONArray2);
                } else if (aVar instanceof C3777f) {
                    ((C3777f) aVar).i(jSONArray2);
                } else if (aVar instanceof C3785n) {
                    C3785n c3785n = (C3785n) aVar;
                    if (c3785n.d) {
                        JSONObject jSONObject2 = new JSONObject();
                        c3785n.f(jSONObject2);
                        jSONArray2.put(jSONObject2);
                    }
                } else {
                    Ag.a.l("WatermarkLayout", "saveMiviLayout: unknown ".concat(aVar.getClass().getSimpleName()));
                }
            }
            jSONObject.put("childViews", jSONArray2);
            jSONArray.put(jSONObject);
        }
    }
}
