package Q4;

import A.C0542c0;
import Eg.V;
import Ib.f;
import b0.C1290c;
import com.android.camera.data.data.h;
import kotlin.jvm.internal.l;
import v9.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f<g> {
    @Override // Ib.f
    public final String a() {
        return "M_capture_";
    }

    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        g gVar = (g) obj;
        l.f(params, "params");
        params.a(Long.valueOf(gVar.f29235i), "attr_time_stamp");
        params.a((h.g(gVar.f29238l) || gVar.f29231c != 0) ? Integer.valueOf(gVar.f29231c) : !((C1290c) C0542c0.g(C1290c.class)).isEmpty() ? "off" : null, "attr_ai_scene");
        if (gVar.f29238l == 163) {
            if (!Z.a.f().N()) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.C4()) {
                    params.a(gVar.f29232f ? "off" : androidx.concurrent.futures.a.e(gVar.e, "ms"), "attr_supernight_in_m_capture_");
                    params.a(V.c(gVar.d), "attr_predictive_night_status");
                }
            }
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.Y();
            params.a("none", "attr_focus_position");
        }
    }

    @Override // Ib.f
    public final Class<g> c() {
        return g.class;
    }
}
