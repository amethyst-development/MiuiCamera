package zc;

import A.C0644w3;
import A.P;
import A.X;
import Ae.a;
import Cg.p;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.Locale;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;
import we.C3601a;

/* JADX INFO: renamed from: zc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3783l extends C3785n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f30735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30736t;

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        super.d(jSONObject, c3015h);
        this.f30735s = jSONObject.optBoolean("text_upper");
        String str = this.f30739n;
        String strSubstring = str.substring(p.W(str, "=", 0, false, 6) + 1);
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        this.f30736t = strSubstring;
        We.j jVarA = Re.a.a();
        i((String) jVarA.f9910a, (String) jVarA.b, this.f30735s);
    }

    public final void i(String str, String str2, boolean z4) {
        String str3 = this.f30736t;
        if (str3 == null) {
            kotlin.jvm.internal.l.n("modelFormat");
            throw null;
        }
        if ("leitzphone powered by xiaomi".equalsIgnoreCase(str2) || "17 ultra by leica".equalsIgnoreCase(str2)) {
            this.f30739n = "";
            Ag.a.l("WmModelView", "phone is lcc_gl");
            return;
        }
        int i10 = Ae.a.f918a;
        C3601a c3601aA = a.C0002a.a(str, str2, "", z4);
        String str4 = c3601aA.f29916a;
        String str5 = c3601aA.b;
        String str6 = c3601aA.f29917c;
        String str7 = c3601aA.d;
        StringBuilder sbG = P.g("logo&brand = *", str, " ", str2, "*    brandData.series = *");
        X.o(sbG, str4, "*    brandData.versionNumber = *", str5, "*    brandData.colorVersionNumber = *");
        Ag.a.l("WmModelView", C0644w3.l(sbG, str6, "*    brandData.versionName = *", str7, CloudFilterItem.FILTER_TYPE_ALL));
        if (z4) {
            if (str != null) {
                str = str.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.l.e(str, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            } else {
                str = null;
            }
        }
        String strN = Cg.m.N(Cg.m.N(Cg.m.N(Cg.m.N(str3, "@{logo}", String.valueOf(str)), "@{series}", String.valueOf(c3601aA.f29916a)), "@{versionNumber}", String.valueOf(c3601aA.b)), "@{versionName}", String.valueOf(c3601aA.d));
        if (p.Y(strN)) {
            this.f30739n = "";
        } else {
            this.f30739n = strN;
        }
        Ag.a.l("WmModelView", "updateModelString: " + this.f30739n);
    }
}
