package zc;

import A.N2;
import Cg.e;
import Cg.p;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends C3785n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f30754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f30755u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f30757w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f30753s = "WmTimeView";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f30756v = "@time=@lunar";

    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        super.d(jSONObject, c3015h);
        String str = this.f30739n;
        if (Cg.m.P(str, this.f30756v, false)) {
            Pattern patternCompile = Pattern.compile("@lunar\\(([^)]*)\\)");
            kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(str);
            kotlin.jvm.internal.l.e(matcher, "matcher(...)");
            Cg.e eVar = !matcher.find(0) ? null : new Cg.e(matcher, str);
            String str2 = eVar != null ? (String) ((e.a) eVar.a()).get(1) : null;
            this.f30755u = str2;
            this.f30757w = true;
            Ag.a.l(this.f30753s, N2.g("lunar time format ", str2));
            this.f30754t = null;
        } else {
            this.f30757w = false;
            this.f30755u = null;
            String strSubstring = str.substring(p.W(str, "=", 0, false, 6) + 1);
            kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            this.f30754t = c3015h.a(strSubstring);
        }
        j(System.currentTimeMillis(), true);
    }

    @Override // zc.C3785n, zc.AbstractC3772a
    public final void f(JSONObject jSONObject) throws JSONException {
        super.f(jSONObject);
        String str = this.f30754t;
        if (str == null) {
            str = this.f30755u;
        }
        jSONObject.put("text", "@time=" + str);
    }

    public final TimeUnit i() {
        String str = this.f30754t;
        if (str == null) {
            return null;
        }
        if (p.Q(str, "ss", false)) {
            return TimeUnit.SECONDS;
        }
        String str2 = this.f30754t;
        kotlin.jvm.internal.l.c(str2);
        if (p.Q(str2, "mm", false)) {
            return TimeUnit.MINUTES;
        }
        String str3 = this.f30754t;
        kotlin.jvm.internal.l.c(str3);
        if (p.Q(str3, "HH", false)) {
            return TimeUnit.HOURS;
        }
        String str4 = this.f30754t;
        kotlin.jvm.internal.l.c(str4);
        if (p.Q(str4, "dd", false)) {
            return TimeUnit.DAYS;
        }
        return null;
    }

    public final void j(long j10, boolean z4) {
        String str;
        if (j10 <= 0) {
            j10 = System.currentTimeMillis();
        }
        if (!this.f30757w) {
            if (z4) {
                str = new SimpleDateFormat(this.f30754t, Locale.CHINA).format(new Date(j10));
                kotlin.jvm.internal.l.e(str, "{\n                Simple…timestamp))\n            }");
            } else {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f30754t, Locale.CHINA);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                str = simpleDateFormat.format(new Date(j10));
                kotlin.jvm.internal.l.e(str, "{\n                Simple…timestamp))\n            }");
            }
            this.f30739n = str;
            return;
        }
        L8.a aVar = new L8.a(new Date(j10));
        String str2 = this.f30755u;
        if (str2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String[] strArr = M8.a.f5184a;
        String str3 = strArr[aVar.f4808i + 1];
        kotlin.jvm.internal.l.e(str3, "lunar.yearGan");
        String strN = Cg.m.N(str2, "${yearGan}", str3);
        String[] strArr2 = M8.a.b;
        String str4 = strArr2[aVar.f4809j + 1];
        kotlin.jvm.internal.l.e(str4, "lunar.yearZhi");
        String strN2 = Cg.m.N(strN, "${yearZhi}", str4);
        String str5 = strArr[aVar.f4806g + 1];
        kotlin.jvm.internal.l.e(str5, "lunar.monthGan");
        String strN3 = Cg.m.N(strN2, "${monthGan}", str5);
        String str6 = strArr2[aVar.f4807h + 1];
        kotlin.jvm.internal.l.e(str6, "lunar.monthZhi");
        String strN4 = Cg.m.N(strN3, "${monthZhi}", str6);
        String str7 = strArr[aVar.e + 1];
        kotlin.jvm.internal.l.e(str7, "lunar.dayGan");
        String strN5 = Cg.m.N(strN4, "${dayGan}", str7);
        String str8 = strArr2[aVar.f4805f + 1];
        kotlin.jvm.internal.l.e(str8, "lunar.dayZhi");
        String strN6 = Cg.m.N(strN5, "${dayZhi}", str8);
        String strB = aVar.b();
        kotlin.jvm.internal.l.e(strB, "lunar.monthInChinese");
        String strN7 = Cg.m.N(strN6, "${monthInChinese}", strB);
        String str9 = M8.a.f5186f[aVar.f4804c];
        kotlin.jvm.internal.l.e(str9, "lunar.dayInChinese");
        String strN8 = Cg.m.N(strN7, "${dayInChinese}", str9);
        String str10 = M8.a.e[aVar.f4809j + 1];
        kotlin.jvm.internal.l.e(str10, "lunar.yearShengXiao");
        String strN9 = Cg.m.N(strN8, "${yearShengXiao}", str10);
        String strA = aVar.a();
        kotlin.jvm.internal.l.e(strA, "lunar.jieQi");
        this.f30739n = Cg.m.N(strN9, "${jieQi}", strA);
    }
}
