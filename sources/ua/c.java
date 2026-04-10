package ua;

import A.S;
import Ib.g;
import Ib.i;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static final void a(String str) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("attr_ocr", "attr_feature_name");
        iVar.c(str, "attr_value");
        S.l(iVar, "attr_trigger_mode", "click", "attr_menu_place", "icon");
    }
}
