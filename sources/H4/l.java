package H4;

import Eg.V;
import com.android.camera.data.data.o;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Ib.f<k> {
    @Override // Ib.f
    public final String a() {
        return "key_common";
    }

    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        String str;
        k kVar = (k) obj;
        kotlin.jvm.internal.l.f(params, "params");
        String strZ = o.z();
        if (strZ != null) {
            int iHashCode = strZ.hashCode();
            if (iHashCode != -62498093) {
                if (iHashCode != 1097632449) {
                    if (iHashCode != 1975030609 || !strZ.equals("watermark_punch_in")) {
                        return;
                    } else {
                        str = "attr_watermark_punch_in";
                    }
                } else if (!strZ.equals("watermark_regular")) {
                    return;
                } else {
                    str = "attr_watermark_regular";
                }
            } else if (!strZ.equals("watermark_leica")) {
                return;
            } else {
                str = "attr_watermark_leica";
            }
            String str2 = kVar.f3309a.booleanValue() ? "customize_true" : "customize_none";
            params.a("click", "attr_trigger_mode");
            params.a(str, "attr_feature_name");
            params.a(V.b(str2), "attr_value");
            params.a("setting", "attr_menu_place");
        }
    }

    @Override // Ib.f
    public final Class<k> c() {
        return k.class;
    }
}
