package D2;

import A.C0542c0;
import A.C0644w3;
import A.N2;
import Eg.V;
import Ib.f;
import Ib.g;
import Q4.b;
import android.text.TextUtils;
import b0.C1291c0;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.module.L;
import e0.q;
import f0.C2299a;
import f0.j0;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1836a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void, u4.a.a.create():java.util.List<Ib.f<? extends java.lang.Object>>] */
    public /* synthetic */ a(int i10) {
        this.f1836a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f1836a) {
            case 0:
                return "key_common";
            case 1:
                return "key_zoom";
            default:
                return "M_capture_";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f1836a) {
            case 0:
                l.f(params, "params");
                params.a((String) obj, "attr_video_subtitle");
                params.a(C1426a.j(L.f15593a), "attr_value");
                params.a("click", "attr_trigger_mode");
                break;
            case 1:
                P4.a aVar = (P4.a) obj;
                l.f(params, "params");
                String str = aVar.b;
                if (TextUtils.isEmpty(str)) {
                    params.a("click", "attr_zoom_adjusted_mode");
                } else {
                    params.a(str, "attr_zoom_adjusted_mode");
                }
                float f10 = aVar.f6500a;
                params.a(Wb.g.n(f10), "attr_zoom_ratio");
                if (aVar.f6501c) {
                    params.a(Float.valueOf(f10), "attr_sat_ratio");
                }
                Boolean bool = aVar.d;
                if (bool != null) {
                    params.a(V.c(bool.booleanValue()), "attr_in_recording");
                }
                break;
            default:
                b bVar = (b) obj;
                l.f(params, "params");
                q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                boolean zG = ((C1291c0) C0542c0.g(C1291c0.class)).g();
                String strG = "off";
                int i10 = bVar.f7993c;
                if (zG || !o.m0(iB) || bVar.f7992a == null) {
                    params.a("off", "attr_track_focus");
                } else {
                    params.a(Integer.valueOf(i10), "attr_track_focus");
                }
                if (bVar.b) {
                    if (v.s(iB)) {
                        int i11 = ((C2299a) Z.a.i().v(C2299a.class)).b;
                        strG = (1111111 == i11 || i11 <= 0) ? 1111111 != i10 ? C0644w3.i("on_ai_", i10) : null : C0644w3.i("on_ai_", i11);
                    } else if (v.M(iB)) {
                        strG = N2.g("on_creative_", ((C2299a) Z.a.i().v(C2299a.class)).getComponentValue(iB));
                    }
                    if (!TextUtils.isEmpty(strG)) {
                        params.a(C1426a.j(iB), "attr_module_name");
                        params.a("click", "attr_trigger_mode");
                        params.a("icon", "attr_menu_place");
                        params.a(strG, "attr_ai_composition");
                    }
                }
                if (iB == 163 && !Z.a.f().K() && bVar.d) {
                    j0 j0Var = (j0) Z.a.i().v(j0.class);
                    l.c(j0Var);
                    params.a(V.c(j0Var.f21890a && h.M0()), "attr_auto_super_moon");
                    break;
                }
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f1836a) {
            case 0:
                return String.class;
            case 1:
                return P4.a.class;
            default:
                return b.class;
        }
    }
}
