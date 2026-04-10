package org.apache.xmlbeans.impl.common;

/* JADX INFO: loaded from: classes7.dex */
public class XmlWhitespace {
    public static final int WS_COLLAPSE = 3;
    public static final int WS_PRESERVE = 1;
    public static final int WS_REPLACE = 2;
    public static final int WS_UNSPECIFIED = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String collapse(String str) {
        return collapse(str, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isAllSpace(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!isSpace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSpace(char c6) {
        return c6 == '\t' || c6 == '\n' || c6 == '\r' || c6 == ' ';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String collapse(String str, int i10) {
        int length;
        int i11;
        int i12;
        if (i10 == 1 || i10 == 0) {
            return str;
        }
        if (str.indexOf(10) >= 0) {
            str = str.replace('\n', ' ');
        }
        if (str.indexOf(9) >= 0) {
            str = str.replace('\t', ' ');
        }
        if (str.indexOf(13) >= 0) {
            str = str.replace('\r', ' ');
        }
        String str2 = str;
        if (i10 == 2 || (length = str2.length()) == 0) {
            return str2;
        }
        if (str2.charAt(0) != ' ') {
            i11 = 2;
            while (true) {
                if (i11 < length) {
                    if (str2.charAt(i11) == ' ') {
                        if (str2.charAt(i11 - 1) == ' ' || i11 == length - 1) {
                            break;
                        }
                        i11++;
                        if (str2.charAt(i11) == ' ') {
                            break;
                        }
                    }
                    i11 += 2;
                } else if (i11 != length || str2.charAt(i11 - 1) != ' ') {
                    return str2;
                }
            }
            i12 = i11;
        } else {
            i11 = 0;
            while (true) {
                int i13 = i11 + 1;
                if (i13 >= str2.length() || str2.charAt(i13) != ' ') {
                    break;
                }
                i11 = i13;
            }
            i12 = 0;
        }
        char[] charArray = str2.toCharArray();
        loop1: while (true) {
            i11++;
            if (i11 >= length) {
                break;
            }
            if (str2.charAt(i11) != ' ') {
                while (true) {
                    int i14 = i12 + 1;
                    int i15 = i11 + 1;
                    charArray[i12] = charArray[i11];
                    if (i15 >= length) {
                        i12 = i14;
                        break loop1;
                    }
                    char c6 = charArray[i15];
                    if (c6 == ' ') {
                        i12 += 2;
                        i11 += 2;
                        charArray[i14] = c6;
                        if (i11 >= length) {
                            break loop1;
                        }
                        if (charArray[i11] == ' ') {
                            break;
                        }
                    } else {
                        i12 = i14;
                        i11 = i15;
                    }
                }
            }
        }
        if (i12 != 0) {
            int i16 = i12 - 1;
            if (charArray[i16] == ' ') {
                i12 = i16;
            }
        }
        return new String(charArray, 0, i12);
    }

    public static boolean isAllSpace(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!isSpace(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }
}
