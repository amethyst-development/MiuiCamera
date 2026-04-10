package ni;

import Ih.l;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: ni.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3064a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Locale f26907a = Locale.getDefault();
    public static char b = new DecimalFormatSymbols(f26907a).getZeroDigit();

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(int i10, int i11) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            throw new NullPointerException("locale == null");
        }
        if (!locale.equals(f26907a)) {
            b = new DecimalFormatSymbols(locale).getZeroDigit();
            f26907a = locale;
        }
        char c6 = b;
        StringBuilder sb2 = (StringBuilder) l.b.a();
        if (i11 < 0) {
            i11 = -i11;
            i10--;
            sb2.append(NameUtil.HYPHEN);
        }
        if (i11 >= 10000) {
            String string = Integer.toString(i11);
            for (int length = string.length(); length < i10; length++) {
                sb2.append('0');
            }
            sb2.append(string);
        } else {
            for (int i12 = i11 >= 1000 ? 4 : i11 >= 100 ? 3 : i11 >= 10 ? 2 : 1; i12 < i10; i12++) {
                sb2.append('0');
            }
            sb2.append(i11);
        }
        String string2 = sb2.toString();
        l.e eVar = l.b;
        eVar.b(sb2);
        if (c6 == '0') {
            return string2;
        }
        int length2 = string2.length();
        int i13 = c6 - '0';
        StringBuilder sb3 = (StringBuilder) eVar.a();
        for (int i14 = 0; i14 < length2; i14++) {
            char cCharAt = string2.charAt(i14);
            if (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = (char) (cCharAt + i13);
            }
            sb3.append(cCharAt);
        }
        String string3 = sb3.toString();
        l.b.b(sb3);
        return string3;
    }
}
