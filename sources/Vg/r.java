package Vg;

import A.N;
import A.N2;
import A3.H2;

/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9449a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9450c;
    public final StringBuilder d;
    public final String e;

    public r(String source) {
        kotlin.jvm.internal.l.f(source, "source");
        n nVar = new n();
        nVar.f9436a = new Object[8];
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        nVar.b = iArr;
        nVar.f9437c = -1;
        this.b = nVar;
        this.d = new StringBuilder();
        this.e = source;
    }

    public static /* synthetic */ void m(r rVar, String str, int i10, String str2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = rVar.f9449a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        rVar.l(i10, str, str2);
        throw null;
    }

    public final int a(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.d.append((char) (o(charSequence, i10 + 3) + (o(charSequence, i10) << 12) + (o(charSequence, i10 + 1) << 8) + (o(charSequence, i10 + 2) << 4)));
            return i11;
        }
        this.f9449a = i10;
        if (i11 < charSequence.length()) {
            return a(charSequence, this.f9449a);
        }
        m(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean b() {
        int i10 = this.f9449a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length()) {
                this.f9449a = i10;
                return false;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9449a = i10;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i10++;
        }
    }

    public final void c(int i10, String str) {
        if (p().length() - i10 < str.length()) {
            m(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (p().charAt(i10 + i11) | ' ')) {
                m(this, "Expected valid boolean literal prefix, but had '" + i() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f9449a = str.length() + i10;
    }

    public final String d() {
        f('\"');
        int i10 = this.f9449a;
        String str = this.e;
        int iV = Cg.p.V(str, '\"', i10, false, 4);
        if (iV == -1) {
            i();
            n((byte) 1, false);
            throw null;
        }
        int i11 = i10;
        while (i11 < iV) {
            if (str.charAt(i11) == '\\') {
                int iR = this.f9449a;
                char cCharAt = str.charAt(i11);
                boolean z4 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        this.d.append((CharSequence) p(), iR, i11);
                        int iR2 = r(i11 + 1);
                        if (iR2 == -1) {
                            m(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA = iR2 + 1;
                        char cCharAt2 = str.charAt(iR2);
                        if (cCharAt2 == 'u') {
                            iA = a(str, iA);
                        } else {
                            char c6 = cCharAt2 < 'u' ? d.f9429a[cCharAt2] : (char) 0;
                            if (c6 == 0) {
                                m(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            this.d.append(c6);
                        }
                        iR = r(iA);
                        if (iR == -1) {
                            m(this, "Unexpected EOF", iR, null, 4);
                            throw null;
                        }
                    } else {
                        i11++;
                        if (i11 >= str.length()) {
                            this.d.append((CharSequence) p(), iR, i11);
                            iR = r(i11);
                            if (iR == -1) {
                                m(this, "Unexpected EOF", iR, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = str.charAt(i11);
                        }
                    }
                    i11 = iR;
                    z4 = true;
                    cCharAt = str.charAt(i11);
                }
                String string = !z4 ? p().subSequence(iR, i11).toString() : k(iR, i11);
                this.f9449a = i11 + 1;
                return string;
            }
            i11++;
        }
        this.f9449a = iV + 1;
        String strSubstring = str.substring(i10, iV);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.f9449a = r3.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        return 10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte e() {
        int i10 = this.f9449a;
        while (true) {
            String str = this.e;
            if (i10 == -1 || i10 >= str.length()) {
                break;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9449a = i11;
                return Ae.b.b(cCharAt);
            }
            i10 = i11;
        }
    }

    public void f(char c6) {
        int i10 = this.f9449a;
        if (i10 == -1) {
            v(c6);
            throw null;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length()) {
                this.f9449a = -1;
                v(c6);
                throw null;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9449a = i11;
                if (cCharAt == c6) {
                    return;
                }
                v(c6);
                throw null;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0191, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0197, code lost:
    
        throw new We.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0198, code lost:
    
        if (r13 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x019f, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01a2, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a3, code lost:
    
        m(r19, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a9, code lost:
    
        m(r19, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ae, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:?, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f2, code lost:
    
        m(r19, "Unexpected symbol '" + r9 + "' in numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010d, code lost:
    
        if (r11 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010f, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0111, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        if (r1 == r11) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        if (r13 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0118, code lost:
    
        if (r1 == (r11 - 1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x011f, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0121, code lost:
    
        if (r3 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012d, code lost:
    
        if (p().charAt(r11) != '\"') goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x012f, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0132, code lost:
    
        m(r19, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0139, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x013a, code lost:
    
        m(r19, r18, 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0141, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0142, code lost:
    
        r19.f9449a = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0144, code lost:
    
        if (r12 == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0146, code lost:
    
        r1 = r14;
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014b, code lost:
    
        if (r5 != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014d, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0155, code lost:
    
        if (r5 != true) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0157, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015c, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0161, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0167, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x016f, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0171, code lost:
    
        r14 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0173, code lost:
    
        m(r19, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018c, code lost:
    
        m(r19, "Numeric value overflow", 0, null, 6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g() {
        boolean z4;
        String str;
        int iR = r(s());
        String str2 = "EOF";
        int i10 = 0;
        if (iR < p().length() && iR != -1) {
            if (p().charAt(iR) == '\"') {
                iR++;
                if (iR == p().length()) {
                    m(this, "EOF", 0, null, 6);
                    throw null;
                }
                z4 = true;
            } else {
                z4 = false;
            }
            int i11 = iR;
            boolean z7 = false;
            boolean z10 = false;
            boolean z11 = false;
            long j10 = 0;
            long j11 = 0;
            while (true) {
                if (i11 == p().length()) {
                    str = str2;
                    break;
                }
                char cCharAt = p().charAt(i11);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z7) {
                    if (i11 == iR) {
                        m(this, "Unexpected symbol " + cCharAt + " in numeric literal", i10, null, 6);
                        throw null;
                    }
                    i11++;
                    z7 = true;
                } else if (cCharAt == '-' && z7) {
                    if (i11 == iR) {
                        m(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i11++;
                    i10 = 0;
                    z11 = false;
                } else if (cCharAt != '+' || !z7) {
                    str = str2;
                    if (cCharAt != '-') {
                        if (Ae.b.b(cCharAt) != 0) {
                            break;
                        }
                        i11++;
                        int i12 = cCharAt - '0';
                        if (i12 < 0 || i12 >= 10) {
                            break;
                        }
                        if (z7) {
                            j10 = (j10 * ((long) 10)) + ((long) i12);
                        } else {
                            j11 = (j11 * ((long) 10)) - ((long) i12);
                            if (j11 > 0) {
                                m(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        str2 = str;
                        i10 = 0;
                    } else {
                        if (i11 != iR) {
                            m(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i11++;
                        str2 = str;
                        i10 = 0;
                        z10 = true;
                    }
                } else {
                    if (i11 == iR) {
                        m(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i11++;
                    i10 = 0;
                }
                z11 = true;
            }
        } else {
            m(this, "EOF", 0, null, 6);
            throw null;
        }
    }

    public final String h() {
        String str = this.f9450c;
        if (str == null) {
            return d();
        }
        kotlin.jvm.internal.l.c(str);
        this.f9450c = null;
        return str;
    }

    public final String i() {
        String strK;
        String str = this.f9450c;
        if (str != null) {
            kotlin.jvm.internal.l.c(str);
            this.f9450c = null;
            return str;
        }
        int iS = s();
        if (iS >= p().length() || iS == -1) {
            m(this, "EOF", iS, null, 4);
            throw null;
        }
        byte b = Ae.b.b(p().charAt(iS));
        if (b == 1) {
            return h();
        }
        if (b != 0) {
            m(this, "Expected beginning of the string, but got " + p().charAt(iS), 0, null, 6);
            throw null;
        }
        boolean z4 = false;
        while (Ae.b.b(p().charAt(iS)) == 0) {
            iS++;
            if (iS >= p().length()) {
                this.d.append((CharSequence) p(), this.f9449a, iS);
                int iR = r(iS);
                if (iR == -1) {
                    this.f9449a = iS;
                    return k(0, 0);
                }
                iS = iR;
                z4 = true;
            }
        }
        if (z4) {
            strK = k(this.f9449a, iS);
        } else {
            strK = p().subSequence(this.f9449a, iS).toString();
        }
        this.f9449a = iS;
        return strK;
    }

    public final String j() {
        String strI = i();
        if (!kotlin.jvm.internal.l.a(strI, "null") || p().charAt(this.f9449a - 1) == '\"') {
            return strI;
        }
        m(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public final String k(int i10, int i11) {
        this.d.append((CharSequence) p(), i10, i11);
        StringBuilder sb2 = this.d;
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        sb2.setLength(0);
        return string;
    }

    public final void l(int i10, String message, String hint) {
        kotlin.jvm.internal.l.f(message, "message");
        kotlin.jvm.internal.l.f(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbI = H2.i(message, " at path: ");
        sbI.append(this.b.a());
        sbI.append(strConcat);
        throw Jg.i.a(p(), i10, sbI.toString());
    }

    public final void n(byte b, boolean z4) {
        String str = b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == 127 ? "invalid token" : "valid token";
        int i10 = z4 ? this.f9449a - 1 : this.f9449a;
        m(this, N2.h("Expected ", str, ", but had '", (this.f9449a == p().length() || i10 < 0) ? "EOF" : String.valueOf(p().charAt(i10)), "' instead"), i10, null, 4);
        throw null;
    }

    public final int o(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public final String p() {
        return this.e;
    }

    public byte q() {
        String strP = p();
        int i10 = this.f9449a;
        while (true) {
            int iR = r(i10);
            if (iR == -1) {
                this.f9449a = iR;
                return (byte) 10;
            }
            char cCharAt = strP.charAt(iR);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f9449a = iR;
                return Ae.b.b(cCharAt);
            }
            i10 = iR + 1;
        }
    }

    public final int r(int i10) {
        if (i10 < this.e.length()) {
            return i10;
        }
        return -1;
    }

    public int s() {
        char cCharAt;
        int i10 = this.f9449a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length() || !((cCharAt = str.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f9449a = i10;
        return i10;
    }

    public final boolean t() {
        int iS = s();
        String strP = p();
        if (iS >= strP.length() || iS == -1 || strP.charAt(iS) != ',') {
            return false;
        }
        this.f9449a++;
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JsonReader(source='");
        sb2.append((Object) p());
        sb2.append("', currentPosition=");
        return N.h(sb2, this.f9449a, ')');
    }

    public final boolean u(boolean z4) {
        int iR = r(s());
        int length = p().length() - iR;
        if (length < 4 || iR == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != p().charAt(iR + i10)) {
                return false;
            }
        }
        if (length > 4 && Ae.b.b(p().charAt(iR + 4)) == 0) {
            return false;
        }
        if (!z4) {
            return true;
        }
        this.f9449a = iR + 4;
        return true;
    }

    public final void v(char c6) {
        int i10 = this.f9449a;
        if (i10 > 0 && c6 == '\"') {
            try {
                this.f9449a = i10 - 1;
                String strI = i();
                this.f9449a = i10;
                if (kotlin.jvm.internal.l.a(strI, "null")) {
                    l(this.f9449a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th2) {
                this.f9449a = i10;
                throw th2;
            }
        }
        n(Ae.b.b(c6), true);
        throw null;
    }
}
