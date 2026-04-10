package zc;

import A.M;
import Cg.p;
import Cg.q;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.Locale;
import n9.C3015H;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3774c extends C3785n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f30685s;

    @Override // zc.C3785n, zc.AbstractC3772a, Ac.a
    public final void d(JSONObject jSONObject, C3015H c3015h) throws JSONException {
        super.d(jSONObject, c3015h);
        String str = this.f30739n;
        String strSubstring = str.substring(p.W(str, "=", 0, false, 6) + 1);
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        this.f30685s = strSubstring;
        i(35, "1/60", 1.8f, 200);
    }

    @Override // zc.C3785n, zc.AbstractC3772a
    public final void f(JSONObject jSONObject) throws JSONException {
        super.f(jSONObject);
        String str = this.f30685s;
        if (str != null) {
            jSONObject.put("text", "@exif=".concat(str));
        } else {
            kotlin.jvm.internal.l.n("exifFormat");
            throw null;
        }
    }

    public final void i(int i10, String str, float f10, int i11) {
        String strO0;
        String strN = this.f30685s;
        if (strN == null) {
            kotlin.jvm.internal.l.n("exifFormat");
            throw null;
        }
        StringBuilder sbH = M.h("updateExifString start: ", strN, " (focal:", i10, " aperture:");
        sbH.append(f10);
        sbH.append(" speed:");
        sbH.append(str);
        sbH.append(" iso:");
        sbH.append(i11);
        sbH.append(")");
        Ag.a.l("WmExifView", sbH.toString());
        if (p.Q(strN, "@{focal}", false)) {
            if (i10 <= 0) {
                this.f30739n = "";
                return;
            }
            strN = Cg.m.N(strN, "@{focal}", String.valueOf(i10));
        }
        if (p.Q(strN, "@{aperture}", false)) {
            if (f10 <= 0.0f) {
                this.f30739n = "";
                return;
            }
            if (f10 % 1.0f == 0.0f) {
                strO0 = androidx.concurrent.futures.a.e((int) f10, ".0");
            } else {
                strO0 = String.format(Locale.CHINA, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                if (Cg.m.H(strO0, "00", false)) {
                    strO0 = q.o0(2, strO0);
                } else if (Cg.m.H(strO0, SessionDescription.SUPPORTED_SDP_VERSION, false)) {
                    strO0 = q.o0(1, strO0);
                }
            }
            strN = Cg.m.N(strN, "@{aperture}", strO0);
        }
        if (p.Q(strN, "@{speed}", false)) {
            if (str.length() <= 0) {
                this.f30739n = "";
                return;
            }
            strN = Cg.m.N(strN, "@{speed}", str);
        }
        if (p.Q(strN, "@{iso}", false)) {
            if (i11 <= 0) {
                this.f30739n = "";
                return;
            }
            strN = Cg.m.N(strN, "@{iso}", String.valueOf(i11));
        }
        this.f30739n = strN;
        Ag.a.l("WmExifView", "updateExifString end: ".concat(strN));
    }
}
