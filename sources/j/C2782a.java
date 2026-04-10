package j;

import Af.m;
import h.C2661c;
import h.C2663e;
import i.C2731h;
import i.C2740q;

/* JADX INFO: renamed from: j.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2782a {
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m a(String str, String str2) throws C2661c {
        C2783b c2783b;
        int i10;
        int i11;
        C2783b c2783b2;
        char c6;
        if (str == null || str2 == null) {
            throw new C2661c("Parameter must not be null", 4);
        }
        m mVar = new m(4);
        int i12 = 0;
        while (i12 < str2.length() && "/[*".indexOf(str2.charAt(i12)) < 0) {
            i12++;
        }
        if (i12 == 0) {
            throw new C2661c("Empty initial XMPPath step", 102);
        }
        String strD = d(str, str2.substring(0, i12));
        l.a aVarA = C2663e.f22296a.a(strD);
        int i13 = 3;
        if (aVarA == null) {
            mVar.o(new C2783b(str, Integer.MIN_VALUE));
            c2783b = new C2783b(strD, 1);
        } else {
            mVar.o(new C2783b(aVarA.getNamespace(), Integer.MIN_VALUE));
            C2783b c2783b3 = new C2783b(d(aVarA.getNamespace(), aVarA.a()), 1);
            c2783b3.f22911c = true;
            c2783b3.d = aVarA.b().f23122a;
            mVar.o(c2783b3);
            if (!aVarA.b().c(4096)) {
                if (aVarA.b().c(512)) {
                    c2783b = new C2783b("[1]", 3);
                    c2783b.f22911c = true;
                    i10 = aVarA.b().f23122a;
                }
                int i14 = 0;
                int i15 = 0;
                while (i12 < str2.length()) {
                    if (str2.charAt(i12) == '/' && (i12 = i12 + 1) >= str2.length()) {
                        throw new C2661c("Empty XMPPath segment", 102);
                    }
                    if (str2.charAt(i12) == '*' && ((i12 = i12 + 1) >= str2.length() || str2.charAt(i12) != '[')) {
                        throw new C2661c("Missing '[' after '*'", 102);
                    }
                    if (str2.charAt(i12) != '[') {
                        int i16 = i12;
                        while (i16 < str2.length() && "/[*".indexOf(str2.charAt(i16)) < 0) {
                            i16++;
                        }
                        if (i16 == i12) {
                            throw new C2661c("Empty XMPPath segment", 102);
                        }
                        c2783b2 = new C2783b(str2.substring(i12, i16), 1);
                        i11 = i16;
                        i14 = i12;
                        i12 = i11;
                    } else {
                        int i17 = i12 + 1;
                        if ('0' > str2.charAt(i17) || str2.charAt(i17) > '9') {
                            i11 = i17;
                            while (i11 < str2.length() && str2.charAt(i11) != ']' && str2.charAt(i11) != '=') {
                                i11++;
                            }
                            if (i11 >= str2.length()) {
                                throw new C2661c("Missing ']' or '=' for array index", 102);
                            }
                            if (str2.charAt(i11) != ']') {
                                char cCharAt = str2.charAt(i11 + 1);
                                if (cCharAt != '\'' && cCharAt != '\"') {
                                    throw new C2661c("Invalid quote in array selector", 102);
                                }
                                int i18 = i11 + 2;
                                while (i18 < str2.length()) {
                                    if (str2.charAt(i18) == cCharAt) {
                                        int i19 = i18 + 1;
                                        if (i19 >= str2.length() || str2.charAt(i19) != cCharAt) {
                                            break;
                                        }
                                        i18 = i19;
                                    }
                                    i18++;
                                }
                                if (i18 >= str2.length()) {
                                    throw new C2661c("No terminating quote for array selector", 102);
                                }
                                int i20 = i18 + 1;
                                c2783b2 = new C2783b(null, 6);
                                i17 = i20;
                                i14 = i17;
                            } else {
                                if (!"[last()".equals(str2.substring(i12, i11))) {
                                    throw new C2661c("Invalid non-numeric array index", 102);
                                }
                                i17 = i11;
                                i11 = i15;
                                c2783b2 = new C2783b(null, 4);
                            }
                        } else {
                            while (i17 < str2.length() && '0' <= str2.charAt(i17) && str2.charAt(i17) <= '9') {
                                i17++;
                            }
                            int i21 = i15;
                            c2783b2 = new C2783b(null, i13);
                            i11 = i21;
                        }
                        if (i17 >= str2.length() || str2.charAt(i17) != ']') {
                            throw new C2661c("Missing ']' for array index", 102);
                        }
                        int i22 = i17 + 1;
                        c2783b2.f22910a = str2.substring(i12, i22);
                        i12 = i22;
                    }
                    int i23 = c2783b2.b;
                    if (i23 == 1) {
                        if (c2783b2.f22910a.charAt(0) == '@') {
                            String str3 = "?" + c2783b2.f22910a.substring(1);
                            c2783b2.f22910a = str3;
                            if (!"?xml:lang".equals(str3)) {
                                throw new C2661c("Only xml:lang allowed with '@'", 102);
                            }
                        }
                        if (c2783b2.f22910a.charAt(0) == '?') {
                            i14++;
                            c2783b2.b = 2;
                        }
                        b(str2.substring(i14, i11));
                    } else {
                        if (i23 == 6) {
                            if (c2783b2.f22910a.charAt(1) == '@') {
                                String str4 = "[?" + c2783b2.f22910a.substring(2);
                                c2783b2.f22910a = str4;
                                if (!str4.startsWith("[?xml:lang=")) {
                                    throw new C2661c("Only xml:lang allowed with '@'", 102);
                                }
                            }
                            if (c2783b2.f22910a.charAt(1) == '?') {
                                i14++;
                                c6 = 5;
                                c2783b2.b = 5;
                                b(str2.substring(i14, i11));
                            }
                        }
                        mVar.o(c2783b2);
                        i15 = i11;
                        i13 = 3;
                    }
                    c6 = 5;
                    mVar.o(c2783b2);
                    i15 = i11;
                    i13 = 3;
                }
                return mVar;
            }
            c2783b = new C2783b("[?xml:lang='x-default']", 5);
            c2783b.f22911c = true;
            i10 = aVarA.b().f23122a;
            c2783b.d = i10;
        }
        mVar.o(c2783b);
        int i142 = 0;
        int i152 = 0;
        while (i12 < str2.length()) {
        }
        return mVar;
    }

    public static void b(String str) throws C2661c {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (C2731h.d(strSubstring)) {
                if (C2663e.f22296a.c(strSubstring) == null) {
                    throw new C2661c("Unknown namespace prefix for qualified name", 102);
                }
                return;
            }
        }
        throw new C2661c("Ill-formed qualified name", 102);
    }

    public static void c(String str) throws C2661c {
        boolean[] zArr = C2731h.f22521a;
        if (str.length() <= 0 || C2731h.c(str.charAt(0))) {
            for (int i10 = 1; i10 < str.length(); i10++) {
                if (C2731h.b(str.charAt(i10))) {
                }
            }
            return;
        }
        throw new C2661c("Bad XML name", 102);
    }

    public static String d(String str, String str2) throws C2661c {
        if (str == null || str.length() == 0) {
            throw new C2661c("Schema namespace URI is required", 101);
        }
        if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new C2661c("Top level name must not be a qualifier", 102);
        }
        if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new C2661c("Top level name must be simple", 102);
        }
        C2740q c2740q = C2663e.f22296a;
        String strB = c2740q.b(str);
        if (strB == null) {
            throw new C2661c("Unregistered schema namespace URI", 101);
        }
        int iIndexOf = str2.indexOf(58);
        if (iIndexOf < 0) {
            c(str2);
            return strB.concat(str2);
        }
        c(str2.substring(0, iIndexOf));
        c(str2.substring(iIndexOf));
        String strSubstring = str2.substring(0, iIndexOf + 1);
        String strB2 = c2740q.b(str);
        if (strB2 == null) {
            throw new C2661c("Unknown schema namespace prefix", 101);
        }
        if (strSubstring.equals(strB2)) {
            return str2;
        }
        throw new C2661c("Schema namespace URI and prefix mismatch", 101);
    }
}
