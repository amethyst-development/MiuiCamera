package i;

import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: i.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2731h {
    public static final boolean[] b = new boolean[256];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f22521a = new boolean[256];

    static {
        char c6 = 0;
        while (true) {
            boolean[] zArr = b;
            if (c6 >= zArr.length) {
                return;
            }
            boolean[] zArr2 = f22521a;
            boolean z4 = true;
            boolean z7 = c6 == ':' || ('A' <= c6 && c6 <= 'Z') || c6 == '_' || (('a' <= c6 && c6 <= 'z') || ((192 <= c6 && c6 <= 214) || ((216 <= c6 && c6 <= 246) || (248 <= c6 && c6 <= 255))));
            zArr2[c6] = z7;
            if (!z7 && c6 != '-' && c6 != '.' && (('0' > c6 || c6 > '9') && c6 != 183)) {
                z4 = false;
            }
            zArr[c6] = z4;
            c6 = (char) (c6 + 1);
        }
    }

    public static boolean a(char c6) {
        return ((c6 > 31 && c6 != 127) || c6 == '\t' || c6 == '\n' || c6 == '\r') ? false : true;
    }

    public static boolean b(char c6) {
        return (c6 <= 255 && b[c6]) || c(c6) || (c6 >= 768 && c6 <= 879) || (c6 >= 8255 && c6 <= 8256);
    }

    public static boolean c(char c6) {
        return (c6 <= 255 && f22521a[c6]) || (c6 >= 256 && c6 <= 767) || ((c6 >= 880 && c6 <= 893) || ((c6 >= 895 && c6 <= 8191) || ((c6 >= 8204 && c6 <= 8205) || ((c6 >= 8304 && c6 <= 8591) || ((c6 >= 11264 && c6 <= 12271) || ((c6 >= 12289 && c6 <= 55295) || ((c6 >= 63744 && c6 <= 64975) || ((c6 >= 65008 && c6 <= 65533) || (c6 >= 0 && c6 <= 65535)))))))));
    }

    public static boolean d(String str) {
        if (str.length() > 0 && (!c(str.charAt(0)) || str.charAt(0) == ':')) {
            return false;
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            if (!b(str.charAt(i10)) || str.charAt(i10) == ':') {
                return false;
            }
        }
        return true;
    }

    public static String e(String str) {
        if ("x-default".equals(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 1;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != ' ') {
                if (cCharAt == '-' || cCharAt == '_') {
                    stringBuffer.append(NameUtil.HYPHEN);
                    i10++;
                } else {
                    stringBuffer.append(i10 != 2 ? Character.toLowerCase(str.charAt(i11)) : Character.toUpperCase(str.charAt(i11)));
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String[] f(String str) {
        int iIndexOf = str.indexOf(61);
        String strSubstring = str.substring(str.charAt(1) == '?' ? 2 : 1, iIndexOf);
        char cCharAt = str.charAt(iIndexOf + 1);
        int i10 = iIndexOf + 2;
        int length = str.length() - 2;
        StringBuffer stringBuffer = new StringBuffer(length - iIndexOf);
        while (i10 < length) {
            stringBuffer.append(str.charAt(i10));
            int i11 = i10 + 1;
            i10 = str.charAt(i11) == cCharAt ? i10 + 2 : i11;
        }
        return new String[]{strSubstring, stringBuffer.toString()};
    }
}
