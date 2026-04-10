package F9;

import P8.y;
import We.n;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f2832a = new y(new y.a());
    public static final n b = Ag.a.w(new a(0));

    public static final G9.b a() {
        return (G9.b) b.getValue();
    }

    public static final boolean b(String str) {
        long j10 = Z.a.f().j(str, 0L);
        if (j10 == 0) {
            return true;
        }
        long j11 = 1000;
        return (System.currentTimeMillis() / j11) - (j10 / j11) > 43200;
    }

    public static final void c(LinkedHashMap linkedHashMap, String str, Object obj) {
        if (obj != null) {
            linkedHashMap.put(str, obj);
        }
    }
}
