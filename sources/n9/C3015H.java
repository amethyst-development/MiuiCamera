package n9;

import Ef.C0802e;
import L0.C0926s;
import hf.C2712j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.json.JSONObject;

/* JADX INFO: renamed from: n9.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3015H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f26707a;

    public C3015H(String filePath) {
        JSONObject jSONObject;
        kotlin.jvm.internal.l.f(filePath, "filePath");
        Ag.a.l("WmTranslator", "init: ".concat(filePath));
        try {
            try {
                try {
                    jSONObject = new JSONObject(C2712j.M(new File(filePath), Cg.a.b));
                } catch (FileNotFoundException e) {
                    Ag.a.A("file not exist: ".concat(filePath), e);
                    throw e;
                }
            } catch (Exception e2) {
                Ag.a.n("JsonLoader", "load fail", e2);
                throw e2;
            }
        } catch (Exception e4) {
            Ag.a.n("WmTranslator", "load json error", e4);
            jSONObject = null;
        }
        this.f26707a = jSONObject;
    }

    public final String a(String str) {
        if (str == null) {
            return "";
        }
        if (!Cg.m.P(str, "@", false)) {
            return str;
        }
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        JSONObject jSONObject = this.f26707a;
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(strSubstring) : null;
        if (jSONObjectOptJSONObject == null) {
            Ag.a.n("WmTranslator", "no translate for: ".concat(strSubstring), null);
        } else {
            Locale locale = Locale.getDefault();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            kotlin.jvm.internal.l.e(itKeys, "languages.keys()");
            List listK = Bg.w.K(Bg.w.E(Bg.q.x(itKeys), new C3014G(this, locale)));
            if (listK.isEmpty()) {
                strSubstring = jSONObjectOptJSONObject.optString("default");
                kotlin.jvm.internal.l.e(strSubstring, "languages.optString(\"default\")");
            } else {
                Optional optionalFindFirst = listK.stream().filter(new C0926s(new C0802e(locale, 3), 4)).findFirst();
                if (optionalFindFirst.isPresent()) {
                    strSubstring = jSONObjectOptJSONObject.optString((String) optionalFindFirst.get());
                    kotlin.jvm.internal.l.e(strSubstring, "languages.optString(nations.get())");
                } else {
                    strSubstring = jSONObjectOptJSONObject.optString((String) Xe.u.c0(listK));
                    kotlin.jvm.internal.l.e(strSubstring, "languages.optString(langs.last())");
                }
            }
        }
        return Cg.m.N(Cg.m.N(Cg.m.N(strSubstring, "\\n", "\n"), "\\\"", "\""), "\\'", "'");
    }
}
