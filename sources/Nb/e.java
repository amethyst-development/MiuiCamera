package Nb;

import A.K0;
import Eg.V;
import Ib.f;
import Ib.g;
import V3.InterfaceC1097u;
import b5.C1351b;
import c5.C1426a;
import com.android.camera.data.data.o;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5749a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void, u4.a.c.create():java.util.List<Ib.f<? extends java.lang.Object>>] */
    public /* synthetic */ e(int i10) {
        this.f5749a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f5749a) {
            case 0:
                return "key_multi_link_click";
            default:
                return "M_proVideo_";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f5749a) {
            case 0:
                a aVar = (a) obj;
                l.f(params, "params");
                params.a(aVar.f5744a, "attr_feature_name");
                params.a(aVar.b, "attr_device_role");
                params.a(aVar.f5745c, "attr_remote");
                break;
            default:
                C1351b c1351b = (C1351b) obj;
                l.f(params, "params");
                InterfaceC1097u.impl().ifPresent(new K0(new V2.c(params, 1), 11));
                boolean z4 = false;
                int i10 = Z.a.f().i("pref_compute_render_mode", 0);
                params.a(V.c(i10 == 1 && Z.a.f().g("pref_camera_pro_video_waveform_graph", true)), "attr_oscillogram");
                if (i10 == 0 && o.V(180)) {
                    z4 = true;
                }
                params.a(V.c(z4), "attr_histogram");
                params.a(C1426a.b.get(c1351b.f11350a), "attr_trigger_mode");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f5749a) {
            case 0:
                return a.class;
            default:
                return C1351b.class;
        }
    }
}
