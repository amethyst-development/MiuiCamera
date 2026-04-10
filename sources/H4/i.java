package H4;

import c5.C1426a;
import com.android.camera.data.data.v;
import com.android.camera.module.L;
import com.xiaomi.onetrack.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Ib.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3308a;

    @Override // Ib.f
    public final String a() {
        switch (this.f3308a) {
            case 0:
                return "key_common";
            default:
                return "M_cinemaster_";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        switch (this.f3308a) {
            case 0:
                h hVar = (h) obj;
                kotlin.jvm.internal.l.f(params, "params");
                int i10 = hVar.b;
                if (i10 == 162) {
                    params.a(1, "attr_shortcut_video_mode");
                } else if (i10 != 163) {
                    if (i10 == 167) {
                        params.a(1, "attr_shortcut_pro_mode");
                    } else if (i10 == 186) {
                        params.a(1, "attr_shortcut_docs_mode");
                    }
                } else if (hVar.f3307a) {
                    params.a(1, "attr_shortcut_selfie_mode");
                }
                params.a("click", "attr_trigger_mode");
                params.a(C1426a.j(L.f15593a), "attr_value");
                break;
            default:
                kotlin.jvm.internal.l.f(params, "params");
                params.a(a.C0282a.b, "attr_device_role");
                params.a("on", "attr_remote");
                params.a(String.valueOf(((R4.a) obj).f8163a), "attr_device_mon_num");
                params.a(String.valueOf(v.K()), "attr_disp");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f3308a) {
            case 0:
                return h.class;
            default:
                return R4.a.class;
        }
    }
}
