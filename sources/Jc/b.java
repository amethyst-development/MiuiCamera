package Jc;

import H.m;
import Ib.f;
import Ib.g;
import a5.C1161a;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4071a;

    @Override // Ib.f
    public final String a() {
        switch (this.f4071a) {
            case 0:
                return "key_front_back";
            default:
                return "M_superMoon_";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f4071a) {
            case 0:
                a aVar = (a) obj;
                l.f(params, "params");
                String str = aVar.b ? "value_preview_mini" : "value_preview_equal";
                params.a(String.valueOf(aVar.f4069a), "attr_video_duration");
                params.a(str, "attr_compose_type");
                params.a(aVar.f4070c, "attr_device_type");
                break;
            default:
                C1161a c1161a = (C1161a) obj;
                l.f(params, "params");
                params.a("super_moon_capture", "attr_feature_name");
                m mVar = c1161a.f10701a;
                params.a(mVar == null ? "super_moon_reset" : mVar.f3225a, "attr_super_moon_silhouette_key");
                m mVar2 = c1161a.b;
                params.a(mVar2 != null ? mVar2.f3225a : "super_moon_reset", "attr_super_moon_text_key");
                params.a((mVar == null && mVar2 == null) ? "false" : com.xiaomi.onetrack.util.a.f20365i, "attr_super_moon_has_effect");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f4071a) {
            case 0:
                return a.class;
            default:
                return C1161a.class;
        }
    }
}
