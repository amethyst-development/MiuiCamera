package n9;

import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        boolean z4;
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        JSONArray jSONArray = it.l().f28812c.f30041g.f30057k;
        We.n nVar = r.f26727a;
        if (jSONArray == null || jSONArray.length() < 2) {
            z4 = false;
        } else {
            int iOptInt = jSONArray.optInt(0, Integer.MIN_VALUE);
            int iOptInt2 = jSONArray.optInt(1, Integer.MAX_VALUE);
            if (9 > iOptInt && 9 <= iOptInt2) {
                z4 = true;
            }
        }
        Ag.a.l("LimitationUtil", "filterByNameLength: nameLengthLimitation:" + jSONArray + " nameLength:9 isNameLengthInOfRange:" + z4);
        boolean z7 = (jSONArray == null || z4) ? false : true;
        if (z7) {
            Ag.a.l("LimitationUtil", "filterByNameLength: " + it.z() + " is not valid");
        }
        return Boolean.valueOf(z7);
    }
}
