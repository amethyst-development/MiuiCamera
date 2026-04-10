package H4;

import Eg.V;
import android.text.TextUtils;
import c5.C1426a;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Ib.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3306a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void, u4.a.d.create():java.util.List<Ib.f<? extends java.lang.Object>>] */
    public /* synthetic */ g(int i10) {
        this.f3306a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f3306a) {
            case 0:
                return "key_common";
            default:
                return "M_cinemaster_";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Ib.f
    public final void b(Object obj, Ib.g params) {
        switch (this.f3306a) {
            case 0:
                f fVar = (f) obj;
                kotlin.jvm.internal.l.f(params, "params");
                String str = fVar.f3304a;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    String strB = fVar.b;
                    switch (iHashCode) {
                        case -1648924556:
                            if (str.equals("exposureTime")) {
                                strB = C1426a.b(strB);
                                break;
                            }
                            break;
                        case 97004:
                            if (str.equals("awb")) {
                                strB = C1426a.a(strB);
                            }
                            break;
                        case 104581:
                            if (str.equals("iso")) {
                                strB = C1426a.i(strB);
                                break;
                            }
                            break;
                        case 178374131:
                            if (!str.equals("variable_aperture")) {
                            }
                            break;
                        case 424554666:
                            if (!str.equals("exposureValue")) {
                            }
                            break;
                        case 1583114416:
                            if (str.equals("focus_position")) {
                                int i10 = Integer.parseInt(strB);
                                String str2 = C1426a.f11683a;
                                strB = (-1 == i10 || 1000 == i10) ? TtmlNode.TEXT_EMPHASIS_AUTO : V.d((1000 - i10) / 10);
                                break;
                            }
                            break;
                    }
                    if (strB != null) {
                        String str3 = TextUtils.equals("exposureValue", str) ? "slide" : "click";
                        if (8 == fVar.f3305c) {
                            str3 = "grip";
                        }
                        params.a(str3, "attr_trigger_mode");
                        params.a(str, "attr_feature_name");
                        params.a(V.b(strB), "attr_value");
                        params.a("icon", "attr_menu_place");
                    }
                }
                break;
            default:
                Hb.a aVar = (Hb.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a(V.c(com.android.camera.data.data.h.J0(aVar.f3411c)), "attr_audio_map_video");
                params.a(V.c(o.j()), "attr_pro_mode_karaoke_video");
                params.a(String.valueOf(aVar.f3417k), "attr_video_time");
                params.a("camera", "attr_device_role");
                params.a(String.valueOf(v.K()), "attr_disp");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f3306a) {
            case 0:
                return f.class;
            default:
                return Hb.a.class;
        }
    }
}
