package zc;

import A.X;
import Bc.a;
import Cg.p;
import Xe.u;
import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;
import wc.C3599a;
import yc.C3719a;

/* JADX INFO: renamed from: zc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3780i extends C3785n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f30719s = "location_latlng";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30720t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f30721u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f30722v = -1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f30723w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f30724x;

    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        Object obj;
        Object next;
        Object next2;
        String str;
        Object next3;
        String str2;
        String str3;
        super.d(jSONObject, c3015h);
        List listG0 = p.g0(this.f30739n, new char[]{';'});
        Iterator it = listG0.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Cg.m.P((String) next, "@locationLimit=", false)) {
                    break;
                }
            }
        }
        String str4 = (String) next;
        float f10 = (str4 == null || (str3 = (String) p.h0(str4, new String[]{"="}, 0, 6).get(1)) == null) ? 0.8f : Float.parseFloat(str3);
        Iterator it2 = listG0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (Cg.m.P((String) next2, "@location=", false)) {
                    break;
                }
            }
        }
        String str5 = (String) next2;
        if (str5 == null || (str = (String) p.h0(str5, new String[]{"="}, 0, 6).get(1)) == null) {
            str = "location_latlng";
        }
        Iterator it3 = listG0.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            } else {
                next3 = it3.next();
                if (Cg.m.P((String) next3, "@locationMaxLines=", false)) {
                    break;
                }
            }
        }
        String str6 = (String) next3;
        int i10 = (str6 == null || (str2 = (String) p.h0(str6, new String[]{"="}, 0, 6).get(1)) == null) ? 1 : Integer.parseInt(str2);
        Iterator it4 = listG0.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (Cg.m.P((String) next4, "@LOC", false)) {
                obj = next4;
                break;
            }
        }
        this.f30724x = obj != null;
        Float fValueOf = Float.valueOf(f10);
        Integer numValueOf = Integer.valueOf(i10);
        this.f30722v = fValueOf.floatValue();
        this.f30719s = str;
        this.f30723w = numValueOf.intValue();
        j();
    }

    public final void i(String locationLatlng, String locationAddress, Context context, Map<String, C3599a> fontsMap, C3719a.C0452a c0452a, String str) {
        kotlin.jvm.internal.l.f(locationLatlng, "locationLatlng");
        kotlin.jvm.internal.l.f(locationAddress, "locationAddress");
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(fontsMap, "fontsMap");
        this.f30720t = locationLatlng;
        this.f30721u = k(context, locationAddress, (LinkedHashMap) fontsMap, c0452a, str);
        j();
    }

    public final void j() {
        if (!kotlin.jvm.internal.l.a(this.f30719s, "location_latlng") && !kotlin.jvm.internal.l.a(this.f30719s, "location_latlng_switch")) {
            if (kotlin.jvm.internal.l.a(this.f30719s, "location_address") || kotlin.jvm.internal.l.a(this.f30719s, "location_address_list") || kotlin.jvm.internal.l.a(this.f30719s, "location_address_switch")) {
                h(this.f30721u);
                return;
            }
            return;
        }
        if (!this.f30724x) {
            h(this.f30720t);
            return;
        }
        h(this.f30720t);
        String string = this.f30739n;
        kotlin.jvm.internal.l.f(string, "<this>");
        int iW = p.W(string, " ", 0, false, 2);
        if (iW >= 0) {
            int i10 = 1 + iW;
            if (i10 < iW) {
                throw new IndexOutOfBoundsException(X.g(i10, iW, "End index (", ") is less than start index (", ")."));
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append((CharSequence) string, 0, iW);
            sb2.append((CharSequence) "\n");
            sb2.append((CharSequence) string, i10, string.length());
            string = sb2.toString();
        }
        this.f30739n = Cg.m.N(string, " ", "");
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Iterator, java.util.PrimitiveIterator$OfInt] */
    public final String k(Context context, String str, LinkedHashMap linkedHashMap, C3719a.C0452a c0452a, String str2) {
        C3599a c3599a;
        if (this.f30722v <= 0.0f || str.length() == 0 || (c3599a = (C3599a) linkedHashMap.get(this.f30740o)) == null) {
            return str;
        }
        Cg.g gVar = Bc.a.f1095a;
        TextPaint textPaintC = a.C0011a.c(context, c3599a, c0452a, str2);
        float f10 = this.f30722v * 1080;
        int i10 = this.f30723w;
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
                if (i11 < this.f30723w - 1) {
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
        return u.a0(arrayList2, "\n", null, null, C3779h.f30718a, 30);
    }
}
