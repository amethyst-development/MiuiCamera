package Re;

import Cg.p;
import Wb.f;
import We.j;
import Xe.u;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static j a() {
        String marketName = f.b("ro.product.marketname", "XIAOMI PHONE");
        l.e(marketName, "marketName");
        List listH0 = p.h0(marketName, new String[]{" "}, 2, 2);
        Ag.a.l("MarketName", "marketName = [" + listH0 + "]");
        String str = (String) listH0.get(0);
        Locale ROOT = Locale.ROOT;
        l.e(ROOT, "ROOT");
        String upperCase = str.toUpperCase(ROOT);
        l.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int i10 = Ae.a.f918a;
        String str2 = "Redmi";
        if (!upperCase.equals("Redmi")) {
            str2 = "POCO";
            if (!upperCase.equals("POCO")) {
                str2 = "XIAOMI";
            }
        }
        String str3 = (String) u.X(1, listH0);
        if (str3 == null) {
            str3 = "PHONE";
        }
        return new j(str2, str3);
    }
}
