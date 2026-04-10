package H4;

import Eg.V;
import b0.C1329w;
import c5.C1426a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import e0.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_common";
    }

    @Override // Ib.a
    public final void d(Ib.g params) {
        String str;
        Object obj;
        kotlin.jvm.internal.l.f(params, "params");
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        kotlin.jvm.internal.l.c(c1329w);
        String componentValue = c1329w.getComponentValue(iB);
        if (iB == 171 && c1329w.f11324c) {
            str = kotlin.jvm.internal.l.a(componentValue, SessionDescription.SUPPORTED_SDP_VERSION) ? "classic" : "master";
            obj = "attr_portrait_color";
        } else {
            str = kotlin.jvm.internal.l.a(componentValue, SessionDescription.SUPPORTED_SDP_VERSION) ? "vivid" : "classic";
            obj = "attr_color_type";
        }
        params.a("click", "attr_trigger_mode");
        if (Z.a.f().N()) {
            params.a("M_idphoto", "attr_module_name");
        } else {
            q qVarF2 = Z.a.f();
            int iB2 = qVarF2.B(qVarF2.f21573r);
            String strJ = C1426a.j(iB2);
            if (iB2 == 185) {
                strJ = strJ + W1.c.f9761a;
            }
            params.a(strJ, "attr_module_name");
        }
        params.a(obj, "attr_feature_name");
        params.a(V.b(str), "attr_value");
        params.a("top_bar", "attr_menu_place");
    }
}
