package H4;

import Eg.V;
import android.text.TextUtils;
import c5.C1426a;
import e0.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Ib.f<d> {
    @Override // Ib.f
    public final String a() {
        return "key_common";
    }

    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        d dVar = (d) obj;
        kotlin.jvm.internal.l.f(params, "params");
        String str = dVar.f3303c;
        if (TextUtils.isEmpty(str)) {
            params.a("click", "attr_trigger_mode");
        } else {
            params.a(str, "attr_trigger_mode");
        }
        if (dVar.e) {
            if (Z.a.f().N()) {
                params.a("M_idphoto", "attr_module_name");
            } else {
                q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                String strJ = C1426a.j(iB);
                if (iB == 185) {
                    strJ = strJ + W1.c.f9761a;
                }
                params.a(strJ, "attr_module_name");
            }
        }
        params.a(dVar.f3302a, "attr_feature_name");
        params.a(V.b(dVar.b), "attr_value");
        params.a(dVar.d, "attr_menu_place");
    }

    @Override // Ib.f
    public final Class<d> c() {
        return d.class;
    }
}
