package n9;

import com.market.sdk.utils.Constants$Properties;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import n9.r;

/* JADX INFO: renamed from: n9.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3008A extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.a f26683a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3008A(r.a aVar) {
        super(1);
        this.f26683a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        List list;
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        LinkedHashMap linkedHashMap = it.l().f28812c.f30041g.f30058l;
        if (!linkedHashMap.isEmpty()) {
            List list2 = (List) linkedHashMap.get(Constants$Properties.RO_MIUI_BUILD_REGION);
            List list3 = (List) linkedHashMap.get("ro.boot.product.theme_customize");
            List list4 = list2;
            if (list4 != null && !list4.isEmpty() && (list = list3) != null && !list.isEmpty()) {
                We.n nVar = r.f26727a;
                String strB = Wb.f.b(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "");
                if (strB != null && Cg.p.Q(strB, "_global", false) && list2.contains("global") && Xe.u.O(list3, this.f26683a.d)) {
                    Ag.a.l("LimitationUtil", "filterCustomProperties: " + it.z() + " is not valid");
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }
}
