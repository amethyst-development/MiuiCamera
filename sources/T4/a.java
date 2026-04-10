package T4;

import A.S;
import Eg.V;
import H4.j;
import Ib.g;
import Ib.i;
import com.android.camera.data.data.o;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final void a(String str) {
        i iVar = new i();
        iVar.f3746a = "M_miLive_";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_operate_state");
        iVar.d();
    }

    public static final void b(String str) {
        a(str);
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(V.c(o.a()), "attr_pro_mode_ai_noise_reduction");
        iVar.b(new j());
        iVar.b(new A4.a(1));
        iVar.d();
    }

    public static final void c(String str, String str2) {
        i iVar = new i();
        iVar.f3746a = "M_miLive_";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        S.l(iVar, "attr_operate_state", str, "attr_menu_place", str2);
    }
}
