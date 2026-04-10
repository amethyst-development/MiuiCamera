package Z4;

import A.C0542c0;
import Eg.V;
import Ib.g;
import P0.d;
import android.text.TextUtils;
import b0.C1289b0;
import b0.C1324t0;
import b0.C1334y0;
import b0.H0;
import b0.J0;
import b0.N0;
import b0.Q;
import b0.S;
import c5.C1426a;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import e0.q;
import g0.C2618a;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "M_street_";
    }

    @Override // Ib.a
    public final void d(g params) {
        l.f(params, "params");
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        params.a(((C1289b0) C0542c0.g(C1289b0.class)).getComponentValue(iB), "attr_focus_distance");
        Object objV = Z.a.a().v(Q.class);
        l.c(objV);
        String componentValue = ((Q) objV).getComponentValue(iB);
        l.e(componentValue, "getComponentValue(...)");
        int i10 = Integer.parseInt(componentValue);
        String strG = ((S) C0542c0.g(S.class)).g(iB, i10);
        l.e(strG, "getComponentValueWithParentEffect(...)");
        int i11 = Integer.parseInt(strG);
        String strG2 = ((C1324t0) C0542c0.g(C1324t0.class)).g(iB, i10);
        l.e(strG2, "getComponentValueWithParentEffect(...)");
        int i12 = Integer.parseInt(strG2);
        String strG3 = ((N0) C0542c0.g(N0.class)).g(iB, i10);
        l.e(strG3, "getComponentValueWithParentEffect(...)");
        int i13 = Integer.parseInt(strG3);
        String strG4 = ((J0) C0542c0.g(J0.class)).g(iB, i10);
        l.e(strG4, "getComponentValueWithParentEffect(...)");
        int i14 = Integer.parseInt(strG4);
        String strG5 = ((H0) C0542c0.g(H0.class)).g(iB, i10);
        l.e(strG5, "getComponentValueWithParentEffect(...)");
        int i15 = Integer.parseInt(strG5);
        String strG6 = ((C1334y0) C0542c0.g(C1334y0.class)).g(iB, i10);
        l.e(strG6, "getComponentValueWithParentEffect(...)");
        int i16 = Integer.parseInt(strG6);
        if (i10 == d.f6466Y) {
            i11 = 0;
        }
        params.a(C1426a.l(i10), "attr_click_portrait_style");
        params.a(V.l(i11), "attr_style_value");
        params.a(V.l(i12), "attr_contrast");
        params.a(V.l(i13), "attr_color_temperature");
        params.a(V.l(i14), "attr_texture");
        params.a(V.l(i15), "attr_noise");
        params.a(V.l(i16), "attr_dark_corner");
        params.a(V.c(j.v()), "attr_super_view");
        params.a("click", "attr_trigger_mode");
        params.a("M_street_", "attr_module_name");
        params.a(V.c(v.v(iB)), "attr_car_pan");
        String strL = Z.a.j().l("pref_camera_street_workspace_used_key", "");
        if (TextUtils.isEmpty(strL) || TextUtils.equals(strL, "Default")) {
            strL = "none";
        } else {
            Object objV2 = Z.a.j().v(C2618a.class);
            l.c(objV2);
            if (!((C2618a) objV2).b) {
                strL = "custom";
            }
        }
        params.a(strL, "attr_custom_street_template");
        q qVarF2 = Z.a.f();
        params.a(qVarF2.B(qVarF2.f21573r) == 229 ? "special" : "normal", "attr_street_style");
        params.a(o.u(), "attr_shutter_pic");
        q qVarF3 = Z.a.f();
        C3593b.C0436b.f29857a.D();
        params.a(Boolean.valueOf(qVarF3.g("pref_camera_handle_equip_street", false)), "attr_equip_street");
    }
}
