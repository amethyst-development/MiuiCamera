package zc;

import Bc.a;
import Cg.p;
import Eg.J;
import Xe.u;
import android.content.Context;
import android.text.TextPaint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.TimeZone;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;
import wc.C3599a;
import yc.C3719a;

/* JADX INFO: renamed from: zc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3782k extends C3785n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f30727s = "off";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30728t = "location_latlng";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f30729u = "40°2′43″N 116°18′42″E";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f30730v = "广东省深圳市南山区东滨路";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f30731w = "yyyy.MM.dd HH:mm";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f30732x = "@{focal}mm  f/@{aperture}  @{speed}s  ISO@{iso}";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f30733y = 0.4f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f30734z = 0.8f;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f30726A = 1;

    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        String str;
        super.d(jSONObject, c3015h);
        for (String str2 : p.g0(this.f30739n, new char[]{';'})) {
            if (Cg.m.P(str2, "@mix=", false)) {
                String str3 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str3 != null) {
                    this.f30727s = str3;
                }
            } else if (Cg.m.P(str2, "@time=", false)) {
                String str4 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str4 != null) {
                    this.f30731w = c3015h.a(str4);
                }
            } else if (Cg.m.P(str2, "@exif=", false)) {
                String str5 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str5 != null) {
                    this.f30732x = str5;
                }
            } else if (Cg.m.P(str2, "@custom=", false)) {
                String str6 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str6 != null) {
                    this.f30733y = Float.parseFloat(str6);
                }
            } else if (Cg.m.P(str2, "@locationLimit=", false)) {
                String str7 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str7 != null) {
                    this.f30734z = Float.parseFloat(str7);
                }
            } else if (Cg.m.P(str2, "@locationMaxLines=", false)) {
                String str8 = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6));
                if (str8 != null) {
                    this.f30726A = Integer.parseInt(str8);
                }
            } else if (Cg.m.P(str2, "@customMaxLines=", false) && (str = (String) u.X(1, p.h0(str2, new String[]{"="}, 0, 6))) != null) {
                Integer.parseInt(str);
            }
        }
        i(System.currentTimeMillis(), true);
    }

    @Override // zc.C3785n, zc.AbstractC3772a
    public final void f(JSONObject jSONObject) throws JSONException {
        super.f(jSONObject);
        String str = this.f30727s;
        int iHashCode = str.hashCode();
        if (iHashCode == -1777536709) {
            if (str.equals("custom_text")) {
                jSONObject.put("text", J.h(this.f30739n));
                return;
            }
            return;
        }
        if (iHashCode == 3127568) {
            if (str.equals("exif")) {
                jSONObject.put("text", "@exif=" + this.f30732x);
                return;
            }
            return;
        }
        if (iHashCode == 3560141 && str.equals("time")) {
            jSONObject.put("text", "@time=" + this.f30731w);
        }
    }

    public final void i(long j10, boolean z4) {
        String str;
        if (kotlin.jvm.internal.l.a(this.f30727s, "time")) {
            if (z4) {
                str = new SimpleDateFormat(this.f30731w, Locale.CHINA).format(new Date(j10));
                kotlin.jvm.internal.l.e(str, "{\n            SimpleDate…ate(timestamp))\n        }");
            } else {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f30731w, Locale.CHINA);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                str = simpleDateFormat.format(new Date(j10));
                kotlin.jvm.internal.l.e(str, "{\n            SimpleDate…ate(timestamp))\n        }");
            }
            this.f30739n = str;
        }
    }

    public final void j() {
        if (kotlin.jvm.internal.l.a(this.f30727s, "location_latlng") || kotlin.jvm.internal.l.a(this.f30727s, "location_address")) {
            Ag.a.l("WmMixTextView", "updateLocationString mLocationType：" + this.f30728t);
            if (kotlin.jvm.internal.l.a(this.f30728t, "location_latlng")) {
                h(this.f30729u);
            } else if (kotlin.jvm.internal.l.a(this.f30728t, "location_address")) {
                h(this.f30730v);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Iterator, java.util.PrimitiveIterator$OfInt] */
    public final String k(Context context, String str, LinkedHashMap linkedHashMap, C3719a.C0452a c0452a, String str2) {
        C3599a c3599a;
        if (this.f30734z <= 0.0f || str.length() == 0 || (c3599a = (C3599a) linkedHashMap.get(this.f30740o)) == null) {
            return str;
        }
        Cg.g gVar = Bc.a.f1095a;
        TextPaint textPaintC = a.C0011a.c(context, c3599a, c0452a, str2);
        float f10 = this.f30734z * 1080;
        int i10 = this.f30726A;
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            arrayList.add(new StringBuilder());
        }
        float fMeasureText = textPaintC.measureText("...");
        ?? it = str.codePoints().iterator();
        float f11 = 0.0f;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            char[] chars = Character.toChars(it.nextInt());
            kotlin.jvm.internal.l.e(chars, "toChars(codePoint)");
            String str3 = new String(chars);
            float fMeasureText2 = textPaintC.measureText(str3);
            if (f11 + fMeasureText2 > f10) {
                if (i11 < this.f30726A - 1) {
                    i11++;
                    f11 = 0.0f;
                } else {
                    while (textPaintC.measureText(((StringBuilder) arrayList.get(i11)).toString()) + fMeasureText > f10 && ((CharSequence) arrayList.get(i11)).length() > 0) {
                        ((StringBuilder) arrayList.get(i11)).delete(((StringBuilder) arrayList.get(i11)).length() - Character.charCount(((StringBuilder) arrayList.get(i11)).codePointBefore(((StringBuilder) arrayList.get(i11)).length())), ((StringBuilder) arrayList.get(i11)).length());
                    }
                    ((StringBuilder) arrayList.get(i11)).append("...");
                }
            }
            ((StringBuilder) arrayList.get(i11)).append(str3);
            f11 += fMeasureText2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((StringBuilder) obj).length() <= 0) {
                break;
            }
            arrayList2.add(obj);
        }
        return u.a0(arrayList2, "\n", null, null, C3781j.f30725a, 30);
    }
}
