package n9;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f26736a = new y(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        com.xiaomi.cam.watermark.b element = bVar;
        kotlin.jvm.internal.l.f(element, "element");
        Map<String, Object> map = element.l().f28812c.f30041g.f30056j;
        boolean z4 = false;
        if (!map.isEmpty()) {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Object> next = it.next();
                Object value = next.getValue();
                if (!kotlin.jvm.internal.l.a(next.getValue().toString(), value instanceof String ? Wb.f.b(next.getKey(), "") : value instanceof Integer ? String.valueOf(Wb.f.e(next.getKey(), 0)) : value instanceof Boolean ? String.valueOf(Wb.f.c(next.getKey(), false)) : "unknown_type")) {
                    z4 = true;
                    break;
                }
            }
        }
        if (z4) {
            Ag.a.l("LimitationUtil", "filterBySystemProperties: " + element.G() + " is not valid");
        }
        return Boolean.valueOf(z4);
    }
}
