package Kc;

import Eg.V;
import Ib.f;
import Ib.g;
import V4.e;
import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.C2855c;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4364a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str) {
        switch (str.hashCode()) {
            case -1735290593:
                if (str.equals("pref_beauty_body_slim_ratio")) {
                    return "attr_mi_live_body_slim";
                }
                return null;
            case -1262324777:
                if (str.equals("pref_beauty_whole_body_slim_ratio")) {
                    return "attr_mi_live_whole_body_slim";
                }
                break;
            case -146567779:
                if (str.equals("key_beauty_leg_slim_ratio")) {
                    return "attr_mi_live_leg_slim";
                }
                break;
            case 894643879:
                if (str.equals("pref_beautify_slim_face_ratio_key")) {
                    return "attr_mi_live_shrink_face_ratio";
                }
                break;
            case 917154040:
                if (str.equals("pref_beautify_skin_smooth_ratio_key")) {
                    return "attr_mi_live_smooth_ratio";
                }
                break;
            case 1048736236:
                if (str.equals("pref_beautify_enlarge_eye_ratio_key")) {
                    return "attr_mi_live_enlarge_eye_ratio";
                }
                break;
            case 1709402593:
                if (str.equals("pref_beauty_shoulder_slim_ratio")) {
                    return "attr_mi_live_shoulder_slim";
                }
                break;
            case 1945143841:
                if (str.equals("pref_beauty_head_slim_ratio")) {
                    return "attr_mi_live_head_slim";
                }
                break;
        }
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f4364a) {
            case 0:
                return "key_multi_camera_dual_video";
            case 1:
                return "key_common_tips";
            case 2:
                return "key_vlog2_click";
            default:
                return "key_mi_live_video_segment";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f4364a) {
            case 0:
                l.f(params, "params");
                throw null;
            case 1:
                Lb.a aVar = (Lb.a) obj;
                l.f(params, "params");
                params.a(aVar.f4939a, "attr_feature_name");
                params.a(V.b(aVar.b), "attr_value");
                return;
            case 2:
                Ob.a aVar2 = (Ob.a) obj;
                l.f(params, "params");
                params.a(aVar2.f6180a, "attr_operate_state");
                params.a(aVar2.b, "attr_vv_template_name");
                params.a(aVar2.f6181c, "attr_vv_template_number");
                params.a(aVar2.d, "attr_demo_size");
                params.a(aVar2.e, "attr_demo_site");
                params.a(aVar2.f6182f, "attr_exit_save");
                return;
            default:
                e eVar = (e) obj;
                l.f(params, "params");
                String strD = d("pref_beautify_skin_smooth_ratio_key");
                C1497p c1497p = eVar.b;
                if (strD != null) {
                    params.a(V.l(c1497p.a("pref_beautify_skin_smooth_ratio_key")), strD);
                }
                if (eVar.f8974a) {
                    C2855c c2855cP = Ae.b.p(X.b.f9962t);
                    while (c2855cP.hasNext()) {
                        String str = (String) c2855cP.next();
                        l.c(str);
                        String strD2 = d(str);
                        if (strD2 != null) {
                            params.a(V.l(c1497p.a(str)), strD2);
                        }
                    }
                } else {
                    C2855c c2855cP2 = Ae.b.p(X.b.f9954l);
                    while (c2855cP2.hasNext()) {
                        String str2 = (String) c2855cP2.next();
                        l.c(str2);
                        String strD3 = d(str2);
                        if (strD3 != null) {
                            params.a(V.l(c1497p.a(str2)), strD3);
                        }
                    }
                }
                params.a(eVar.f8975c, "attr_mi_live_kaleidoscope_name");
                return;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f4364a) {
            case 0:
                return b.class;
            case 1:
                return Lb.a.class;
            case 2:
                return Ob.a.class;
            default:
                return e.class;
        }
    }
}
