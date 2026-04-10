package dd;

import Eg.V;
import Ib.g;
import com.android.camera.data.data.o;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: dd.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2239c extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "M_funArMimoji2_";
    }

    @Override // Ib.a
    public final void d(g params) {
        l.f(params, "params");
        params.a(V.c(o.i()), "attr_pro_mode_headset");
        params.a(V.c(o.i()), "attr_pro_mode_bluetooth_earphone_video");
        params.a(V.c(o.j()), "attr_pro_mode_karaoke");
        params.a(V.c(o.j()), "attr_pro_mode_karaoke_video");
        params.a(V.c(o.a()), "attr_pro_mode_ai_noise_reduction");
        params.a(V.c(o.a()), "attr_pro_mode_ai_noise_reduction_video");
    }
}
