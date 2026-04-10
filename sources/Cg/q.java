package Cg;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class q extends p {
    public static String o0(int i10, String str) {
        if (i10 < 0) {
            throw new IllegalArgumentException(K2.j.g(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length() - i10;
        if (length < 0) {
            length = 0;
        }
        return q0(length, str);
    }

    public static char p0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(p.T(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String q0(int i10, String str) {
        kotlin.jvm.internal.l.f(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(K2.j.g(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(0, i10);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }
}
