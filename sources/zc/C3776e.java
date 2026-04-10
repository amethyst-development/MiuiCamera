package zc;

import Bc.a;
import Cg.p;
import Eg.J;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;
import wc.C3599a;
import yc.C3719a;

/* JADX INFO: renamed from: zc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3776e extends C3785n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f30686s = -1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30687t = "";

    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        Object obj;
        Object next;
        Object next2;
        String str;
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
                if (Cg.m.P((String) next, "@greeting=", false)) {
                    break;
                }
            }
        }
        String str4 = (String) next;
        float f10 = (str4 == null || (str3 = (String) p.h0(str4, new String[]{"="}, 0, 6).get(1)) == null) ? 0.0f : Float.parseFloat(str3);
        Iterator it2 = listG0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (Cg.m.P((String) next2, "@defaultText=", false)) {
                    break;
                }
            }
        }
        String str5 = (String) next2;
        if (str5 == null || (str = (String) p.h0(str5, new String[]{"="}, 0, 6).get(1)) == null) {
            str = "";
        }
        Iterator it3 = listG0.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (Cg.m.P((String) next3, "@greetingMaxLines=", false)) {
                obj = next3;
                break;
            }
        }
        String str6 = (String) obj;
        if (str6 != null && (str2 = (String) p.h0(str6, new String[]{"="}, 0, 6).get(1)) != null) {
            Integer.parseInt(str2);
        }
        this.f30686s = Float.valueOf(f10).floatValue();
        this.f30687t = str;
    }

    @Override // zc.C3785n, zc.AbstractC3772a
    public final void f(JSONObject jSONObject) throws JSONException {
        super.f(jSONObject);
        jSONObject.put("text", J.h(this.f30739n));
    }

    public final boolean i(Context context, String str, Map<String, C3599a> fontsMap, C3719a.C0452a c0452a, String str2) {
        kotlin.jvm.internal.l.f(fontsMap, "fontsMap");
        Ag.a.l("WmGreetingTextView", "setCustomText: ".concat(str));
        Ag.a.l("WmGreetingTextView", "updateText: ".concat(str));
        if (this.f30686s <= 0.0f) {
            this.f30739n = str;
            return true;
        }
        C3599a c3599a = fontsMap.get(this.f30740o);
        kotlin.jvm.internal.l.c(c3599a);
        Cg.g gVar = Bc.a.f1095a;
        float fMeasureText = a.C0011a.c(context, c3599a, c0452a, str2).measureText(str);
        Ag.a.l("WmGreetingTextView", "updateText: " + fMeasureText);
        if (fMeasureText > this.f30686s * 1080) {
            return false;
        }
        this.f30739n = str;
        return true;
    }
}
