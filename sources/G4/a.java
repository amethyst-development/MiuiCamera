package G4;

import H4.d;
import Ib.g;
import Ib.i;
import c5.C1426a;
import com.android.camera.module.L;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final void a(String featureName, String str, Object obj) {
        l.f(featureName, "featureName");
        if (str == null) {
            str = "click";
        }
        e(featureName, obj, str, null);
    }

    public static final void b(Object obj, String featureName) {
        l.f(featureName, "featureName");
        e(featureName, obj, "click", "setting");
    }

    public static final void c(int i10, String str, Object obj) {
        d(C1426a.j(i10), str, obj);
    }

    public static final void d(String str, String str2, Object obj) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        l.c(str2);
        iVar.a(new d(str2, obj, C1426a.f11683a, null));
        iVar.c(str, "attr_module_name");
        iVar.d();
    }

    public static void e(String str, Object obj, String str2, String str3) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new d(str, obj, str2, str3));
        iVar.d();
    }

    public static void f(String str, Object obj, String str2, String str3) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new d(str, obj, str2, str3, true));
        iVar.d();
    }

    public static final void g(String str) {
        a(str, "click", C1426a.j(L.f15593a));
    }

    public static final void h(Object obj, String featureName) {
        l.f(featureName, "featureName");
        e(featureName, obj, "click", "watermark_edit_page");
    }
}
