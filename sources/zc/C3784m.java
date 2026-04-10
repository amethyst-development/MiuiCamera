package zc;

import Cg.p;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3784m extends C3785n {
    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        super.d(jSONObject, c3015h);
        String str = this.f30739n;
        String strSubstring = str.substring(p.W(str, "=", 0, false, 6) + 1);
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        this.f30739n = c3015h.a(strSubstring);
    }
}
