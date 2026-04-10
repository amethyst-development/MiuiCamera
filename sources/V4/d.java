package V4;

import A.C0636v0;
import Eg.V;
import Ib.f;
import Ib.g;
import P5.C0998h;
import S5.b;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import f0.d0;
import java.util.List;
import kotlin.jvm.internal.l;
import s0.C3290b;
import v4.C3484b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements f<c> {
    @Override // Ib.f
    public final String a() {
        return "key_mi_live_video_segment";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        List<b.a> list;
        c cVar = (c) obj;
        l.f(params, "params");
        params.a(cVar.f8967a, "attr_mi_live_kaleidoscope_name");
        params.a(String.valueOf(cVar.b), "attr_loop_music");
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var != null) {
            S5.b bVar = d0Var.f21803h;
            if (C0998h.R3(d0Var.f21801g) && bVar != null && (list = bVar.f8391c) != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strA = C0636v0.a(list.get(i10).f8392a);
                    String str = (String) C3484b.f29088a.get(strA);
                    if (str != null) {
                        params.a(V.l(cVar.f8968c.a(strA)), str);
                    }
                }
            }
        }
        String strB = C3484b.b(j.o(190));
        if (cVar.d && strB != null) {
            params.a(strB, "attr_makeup_name");
        }
        params.a(V.c(cVar.e), "back_shoot");
        params.a(C3290b.Q() ? com.xiaomi.onetrack.h.d.a.f20301j : C3290b.V() ? "down" : "off", "watch_shot_exchange");
        params.a(String.valueOf(cVar.f8969f), "attr_music_time");
        params.a(String.valueOf(cVar.f8970g), "attr_original");
        params.a(cVar.f8971h, "attr_menu_place");
        params.a(Wb.g.n(Ag.a.z(h.J(190))), "attr_zoom_ratio");
        params.a(cVar.f8972i, "attr_page_id");
        params.a(cVar.f8973j, "attr_operate_state");
    }

    @Override // Ib.f
    public final Class<c> c() {
        return c.class;
    }
}
