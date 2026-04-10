package n9;

import com.market.sdk.utils.Constants$Properties;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f26731a = new s(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        boolean z4;
        boolean z7;
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        xc.d dVar = it.l().f28812c.f30041g;
        ArrayList arrayList = dVar.d;
        ArrayList arrayList2 = dVar.e;
        String strB = Wb.f.b(Constants$Properties.RO_MIUI_BUILD_REGION, "cn");
        if (arrayList.isEmpty()) {
            z4 = false;
            break;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (Cg.m.I((String) it2.next(), strB, true)) {
                    z4 = false;
                    break;
                }
            }
        }
        z4 = true;
        if (arrayList2.isEmpty() || arrayList2.isEmpty()) {
            z7 = false;
        } else {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (Cg.m.I((String) it3.next(), strB, true)) {
                    z7 = true;
                    break;
                }
            }
            z7 = false;
        }
        boolean z10 = z4 || z7;
        if (z10) {
            Ag.a.l("LimitationUtil", "filterByBuildRegion: " + it.z() + " is not valid");
        }
        return Boolean.valueOf(z10);
    }
}
