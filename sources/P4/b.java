package P4;

import Ib.g;
import com.android.camera.data.data.h;
import e0.q;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_zoom";
    }

    @Override // Ib.a
    public final void d(g params) {
        int i10;
        String str;
        l.f(params, "params");
        q qVarF = Z.a.f();
        float fJ = h.J(qVarF.B(qVarF.f21573r));
        if (fJ < 1.0f || fJ > 15.0f) {
            i10 = 0;
        } else {
            int i11 = (int) ((fJ - 1.0f) / 2.0f);
            if (i11 > 6) {
                i11 = 6;
            }
            i10 = i11 + 1;
        }
        switch (i10) {
            case 0:
                str = "attr_video_zoom_min_to_1x";
                break;
            case 1:
                str = "attr_video_zoom_1x_to_3x";
                break;
            case 2:
                str = "attr_video_zoom_3x_to_5x";
                break;
            case 3:
                str = "attr_video_zoom_5x_to_7x";
                break;
            case 4:
                str = "attr_video_zoom_7x_to_9x";
                break;
            case 5:
                str = "attr_video_zoom_9x_to_11x";
                break;
            case 6:
                str = "attr_video_zoom_11x_to_13x";
                break;
            case 7:
                str = "attr_video_zoom_13x_to_15x";
                break;
            default:
                str = null;
                break;
        }
        if (str != null) {
            params.a(1, str);
            params.a(Wb.g.n(fJ), "attr_video_zoom_value");
        }
    }
}
