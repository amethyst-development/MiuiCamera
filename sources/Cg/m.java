package Cg;

import A.B2;
import A.C0589l2;
import Xe.AbstractC1123c;
import java.util.Comparator;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public class m extends l {
    public static String G(char[] cArr, int i10, int i11) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int length = cArr.length;
        aVar.getClass();
        if (i10 < 0 || i11 > length) {
            StringBuilder sbB = C0589l2.b(i10, i11, "startIndex: ", ", endIndex: ", ", size: ");
            sbB.append(length);
            throw new IndexOutOfBoundsException(sbB.toString());
        }
        if (i10 <= i11) {
            return new String(cArr, i10, i11 - i10);
        }
        throw new IllegalArgumentException(B2.e(i10, i11, "startIndex: ", " > endIndex: "));
    }

    public static boolean H(String str, String suffix, boolean z4) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(suffix, "suffix");
        return !z4 ? str.endsWith(suffix) : K(str.length() - suffix.length(), 0, str, suffix, true, suffix.length());
    }

    public static boolean I(String str, String str2, boolean z4) {
        return str == null ? str2 == null : !z4 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator J() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.l.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    public static boolean K(int i10, int i11, String str, String other, boolean z4, int i12) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        return !z4 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z4, i10, other, i11, i12);
    }

    public static String L(String str, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + NameUtil.PERIOD).toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.c(string);
        return string;
    }

    public static String M(String str, char c6, char c10) {
        kotlin.jvm.internal.l.f(str, "<this>");
        String strReplace = str.replace(c6, c10);
        kotlin.jvm.internal.l.e(strReplace, "replace(...)");
        return strReplace;
    }

    public static String N(String str, String str2, String newValue) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(newValue, "newValue");
        int iU = p.U(0, str, str2, false);
        if (iU < 0) {
            return str;
        }
        int length = str2.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb2.append((CharSequence) str, i11, iU);
            sb2.append(newValue);
            i11 = iU + length;
            if (iU >= str.length()) {
                break;
            }
            iU = p.U(iU + i10, str, str2, false);
        } while (iU > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        return string;
    }

    public static boolean O(int i10, String str, String str2, boolean z4) {
        kotlin.jvm.internal.l.f(str, "<this>");
        return !z4 ? str.startsWith(str2, i10) : K(i10, 0, str, str2, z4, str2.length());
    }

    public static boolean P(String str, String prefix, boolean z4) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(prefix, "prefix");
        return !z4 ? str.startsWith(prefix) : K(0, 0, str, prefix, z4, prefix.length());
    }
}
