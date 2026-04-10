package zc;

import Bc.a;
import android.graphics.Color;
import n9.C3015H;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vc.EnumC3505a;

/* JADX INFO: renamed from: zc.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3785n extends AbstractC3772a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f30737l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public We.j<Double, ? extends EnumC3505a> f30738m = new We.j<>(Double.valueOf(0.0d), EnumC3505a.f29369a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f30739n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f30740o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f30741p = 1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f30743r;

    /* JADX INFO: renamed from: zc.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30744a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30745c;
        public JSONArray d;
        public float[] e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f30746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f30747g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30748h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f30749i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public We.j<Double, ? extends EnumC3505a> f30750j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f30751k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public We.j<Double, ? extends EnumC3505a> f30752l;

        public final String a() {
            String str = this.f30746f;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.l.n("rectLineColorRef");
            throw null;
        }
    }

    @Override // zc.AbstractC3772a, Ac.a
    public void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        float[] fArr;
        super.d(jSONObject, c3015h);
        String string = jSONObject.getString("layout_gravity");
        kotlin.jvm.internal.l.e(string, "jsonObject.getString(WmK….KEY_VIEW_LAYOUT_GRAVITY)");
        this.f30737l = string;
        Cg.g gVar = Bc.a.f1095a;
        this.f30738m = a.C0011a.a(string);
        String string2 = jSONObject.getString("font_ref");
        kotlin.jvm.internal.l.e(string2, "jsonObject.getString(WmKey.KEY_VIEW_FONT_REF)");
        this.f30740o = string2;
        String string3 = jSONObject.getString("text");
        kotlin.jvm.internal.l.e(string3, "jsonObject.getString(WmKey.KEY_VIEW_TEXT)");
        this.f30739n = string3;
        this.f30742q = jSONObject.optBoolean("support_scale", false);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rect_params");
        a aVar = null;
        if (jSONObjectOptJSONObject != null) {
            a aVar2 = new a();
            aVar2.e = new float[8];
            Double dValueOf = Double.valueOf(0.0d);
            EnumC3505a enumC3505a = EnumC3505a.f29369a;
            aVar2.f30750j = new We.j<>(dValueOf, enumC3505a);
            aVar2.f30752l = new We.j<>(dValueOf, enumC3505a);
            aVar2.f30744a = (int) jSONObjectOptJSONObject.optDouble("rect_text_width_gap", 0.0d);
            aVar2.b = (int) jSONObjectOptJSONObject.optDouble("rect_text_height_gap", 0.0d);
            aVar2.f30745c = (int) jSONObjectOptJSONObject.optDouble("rect_line_width", 0.0d);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("rect_radius");
            kotlin.jvm.internal.l.c(jSONArrayOptJSONArray);
            aVar2.d = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray.length() == 8) {
                fArr = new float[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    JSONArray jSONArray = aVar2.d;
                    if (jSONArray == null) {
                        kotlin.jvm.internal.l.n("rectRadiusArray");
                        throw null;
                    }
                    fArr[i10] = (float) jSONArray.getDouble(i10);
                }
            } else {
                fArr = new float[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    fArr[i11] = 0.0f;
                }
            }
            aVar2.e = fArr;
            String strOptString = jSONObjectOptJSONObject.optString("rect_line_color");
            kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(WmK…KEY_VIEW_RECT_LINE_COLOR)");
            aVar2.f30746f = strOptString;
            String strOptString2 = jSONObjectOptJSONObject.optString("rect_fill_color");
            kotlin.jvm.internal.l.e(strOptString2, "jsonObject.optString(WmK…KEY_VIEW_RECT_FILL_COLOR)");
            aVar2.f30747g = strOptString2;
            aVar2.f30748h = Cg.m.P(strOptString2, "#", false) ? Color.parseColor(strOptString2) : 0;
            String strOptString3 = jSONObjectOptJSONObject.optString("rect_width");
            kotlin.jvm.internal.l.e(strOptString3, "jsonObject.optString(WmKey.KEY_VIEW_RECT_WIDTH)");
            aVar2.f30749i = strOptString3;
            Cg.g gVar2 = Bc.a.f1095a;
            aVar2.f30750j = a.C0011a.a(strOptString3);
            String strOptString4 = jSONObjectOptJSONObject.optString("rect_height");
            kotlin.jvm.internal.l.e(strOptString4, "jsonObject.optString(WmKey.KEY_VIEW_RECT_HEIGHT)");
            aVar2.f30751k = strOptString4;
            aVar2.f30752l = a.C0011a.a(strOptString4);
            aVar = aVar2;
        }
        this.f30743r = aVar;
    }

    @Override // zc.AbstractC3772a
    public void f(JSONObject jSONObject) throws JSONException {
        super.f(jSONObject);
        Object obj = this.f30737l;
        if (obj == null) {
            kotlin.jvm.internal.l.n("layoutGravityStr");
            throw null;
        }
        jSONObject.put("layout_gravity", obj);
        jSONObject.put("text", this.f30739n);
        jSONObject.put("font_ref", this.f30740o);
        jSONObject.put("scale", Float.valueOf(this.f30741p));
        a aVar = this.f30743r;
        if (aVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("rect_text_width_gap", aVar.f30744a);
            jSONObject2.put("rect_text_height_gap", aVar.b);
            jSONObject2.put("rect_line_width", aVar.f30745c);
            JSONArray jSONArray = aVar.d;
            if (jSONArray == null) {
                kotlin.jvm.internal.l.n("rectRadiusArray");
                throw null;
            }
            jSONObject2.put("rect_radius", jSONArray);
            jSONObject2.put("rect_line_color", aVar.a());
            String str = aVar.f30747g;
            if (str == null) {
                kotlin.jvm.internal.l.n("rectFillColorStr");
                throw null;
            }
            jSONObject2.put("rect_fill_color", str);
            String str2 = aVar.f30749i;
            if (str2 == null) {
                kotlin.jvm.internal.l.n("rectWidthStr");
                throw null;
            }
            jSONObject2.put("rect_width", str2);
            String str3 = aVar.f30751k;
            if (str3 == null) {
                kotlin.jvm.internal.l.n("rectHeightStr");
                throw null;
            }
            jSONObject2.put("rect_height", str3);
            jSONObject.put("rect_params", jSONObject2);
        }
    }

    public final void h(String str) {
        kotlin.jvm.internal.l.f(str, "<set-?>");
        this.f30739n = str;
    }
}
