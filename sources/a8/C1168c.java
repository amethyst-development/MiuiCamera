package a8;

import A3.H2;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: a8.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C1168c {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(String str, String str2, Map<String, String> map) {
        String string;
        if (map == null) {
            return null;
        }
        StringBuilder sbI = H2.i(str2, "-r");
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        l.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        sbI.append(upperCase);
        String string2 = sbI.toString();
        if (!map.containsKey(string2)) {
            int iHashCode = str2.hashCode();
            if (iHashCode == 3325) {
                if (str2.equals("he")) {
                    string2 = "iw";
                }
                StringBuilder sbI2 = H2.i(string2, "-r");
                String upperCase2 = str.toUpperCase(locale);
                l.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                sbI2.append(upperCase2);
                string = sbI2.toString();
                if (map.containsKey(string)) {
                }
            } else if (iHashCode != 3355) {
                string2 = (iHashCode == 3856 && str2.equals("yi")) ? "ji" : str2;
                StringBuilder sbI22 = H2.i(string2, "-r");
                String upperCase22 = str.toUpperCase(locale);
                l.e(upperCase22, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                sbI22.append(upperCase22);
                string = sbI22.toString();
                if (map.containsKey(string)) {
                    string2 = string;
                }
            } else {
                if (str2.equals(TtmlNode.ATTR_ID)) {
                    string2 = "in";
                }
                StringBuilder sbI222 = H2.i(string2, "-r");
                String upperCase222 = str.toUpperCase(locale);
                l.e(upperCase222, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                sbI222.append(upperCase222);
                string = sbI222.toString();
                if (map.containsKey(string)) {
                }
            }
        }
        if (map.containsKey(string2)) {
            str2 = string2;
        }
        if (!map.containsKey(str2)) {
            str2 = "default";
        }
        return map.get(str2);
    }
}
