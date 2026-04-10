package D4;

import c5.C1426a;
import e0.q;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Ib.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1860a;

    @Override // Ib.f
    public final String a() {
        switch (this.f1860a) {
            case 0:
                return "key_camera_performance";
            case 1:
                return "key_multi_link_click";
            default:
                return "key_location";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        switch (this.f1860a) {
            case 0:
                j jVar = (j) obj;
                kotlin.jvm.internal.l.f(params, "params");
                q qVarF = Z.a.f();
                params.a(C1426a.j(qVarF.B(qVarF.f21573r)), "attr_end_camera_in_mode");
                params.a(Z.a.f().K() ? "front" : "back", "attr_end_camera_in_camera");
                params.a(Long.valueOf(jVar.f1858a), "attr_duration");
                params.a(Integer.valueOf(jVar.b), "attr_perf_cnt");
                params.a(Integer.valueOf(jVar.f1859c), "attr_provider_crash_cnt");
                break;
            case 1:
                Nb.b bVar = (Nb.b) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a("M_cinemaster_", "attr_module_name");
                params.a(String.valueOf(bVar.f5746a), "attr_device_cam_num");
                params.a(String.valueOf(bVar.b), "attr_device_mon_num");
                break;
            default:
                Qb.a aVar = (Qb.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a(Boolean.valueOf(aVar.f8041a), "attr_result");
                long j10 = aVar.b;
                if (j10 != 0) {
                    params.a(new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.ENGLISH).format(Long.valueOf(j10)), "attr_start_time");
                }
                params.a(Long.valueOf(aVar.f8042c), "attr_cost_time");
                params.a(Boolean.valueOf(aVar.d), "attr_hit_cache");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f1860a) {
            case 0:
                return j.class;
            case 1:
                return Nb.b.class;
            default:
                return Qb.a.class;
        }
    }
}
