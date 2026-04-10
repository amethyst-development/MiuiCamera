package b5;

import Eg.V;
import Ib.f;
import Ib.g;
import android.text.TextUtils;
import b0.C1292d;
import b0.C1298g;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.module.video.D;
import f0.n0;
import j4.C2792a;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: renamed from: b5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1350a implements f<Hb.a> {
    @Override // Ib.f
    public final String a() {
        return "M_proVideo_";
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r5v2 */
    @Override // Ib.f
    public final void b(Object obj, g params) {
        String str;
        Hb.a aVar = (Hb.a) obj;
        l.f(params, "params");
        int i10 = aVar.f3412f;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        params.a(V.p(sb2.toString()), "attr_quality");
        params.a(String.valueOf(aVar.f3414h), "attr_video_fps");
        int iU = v.W() ? h.U() : h.K();
        params.a(C1426a.c(iU), "attr_filter");
        params.a(C1426a.d(h.w(iU, true)), "attr_value_filter");
        params.a(String.valueOf(o.K()), "attr_gradient");
        params.a(String.valueOf(o.E()), "attr_center_mark");
        params.a(V.c(o.X(aVar.f3411c)), "attr_log");
        int i11 = D.b;
        if (C2792a.b()) {
            params.a("on", "attr_bluetooth_sco");
        }
        params.a(V.c(aVar.f3422p), "attr_auto_hibernation");
        params.a(String.valueOf(aVar.f3423q), "attr_auto_hibernation_count");
        params.a(V.c(h.J0(aVar.f3411c)), "attr_audio_map");
        params.a(V.c(h.I0(aVar.f3411c)), "attr_histogram_video");
        params.a(V.c(o.i()), "attr_pro_mode_headset");
        params.a(V.c(o.i()), "attr_pro_mode_bluetooth_earphone_video");
        params.a(V.c(o.j()), "attr_pro_mode_karaoke");
        C3593b.C0436b.f29857a.getClass();
        params.a(V.c(h.b0()), C3593b.d0() ? "attr_video_surround_sound" : "attr_video_3d_video");
        params.a(V.c(o.a()), D.a.b() ? "attr_video_intel_replace_wind_denoise_video" : "attr_pro_mode_ai_noise_reduction_video");
        int i12 = aVar.f3411c;
        if (aVar.f3410a) {
            params.a(V.c(v.q(i12)), "attr_ai_audio_single_video");
        } else {
            boolean z4 = i12 == 164 || i12 == 180;
            if (C3593b.d0() && z4) {
                C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
                C1298g c1298g = (C1298g) Z.a.a().v(C1298g.class);
                l.c(c1292d);
                c1292d.h();
                l.c(c1298g);
                String componentValue = c1298g.getComponentValue(i12);
                params.a("surround_pickup", "attr_ai_audio_pickup_type");
                params.a(String.valueOf(componentValue), "attr_audio_gain_adjustment");
            } else if (C3593b.d0()) {
                params.a(V.c(o.A(i12)), "attr_ai_audio_zoom_focus");
            } else {
                params.a(V.c(j.B(i12)), "attr_ai_audio_new");
            }
        }
        params.a(Hg.g.q(), "attr_video_hdr10_types");
        int i13 = aVar.f3411c;
        if (i13 == 180 && o.X(i13)) {
            n0 n0Var = (n0) Z.a.i().v(n0.class);
            l.c(n0Var);
            int iG = n0Var.g();
            str = iG == 0 ? "none" : iG == n0Var.h(i13).getList().size() - 1 ? "709" : "import";
        } else {
            str = null;
        }
        params.a(str, "attr_lut");
        String strF = C1426a.f(aVar.f3411c);
        if (!TextUtils.isEmpty(strF)) {
            params.a(strF, "attr_variable_aperture");
        }
        int i14 = aVar.f3411c;
        if (i14 == 180) {
            params.a(V.c(j.G(i14)), "attr_cinelook");
        }
    }

    @Override // Ib.f
    public final Class<Hb.a> c() {
        return Hb.a.class;
    }
}
