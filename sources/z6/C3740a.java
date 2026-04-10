package z6;

import A.B2;
import A.C0594m2;
import A.Q;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: z6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3740a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int[] f30560a;
    public final transient char[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient byte[] f30561c;
    public final String d;
    public final char e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC0459a f30564h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z6.a$a, reason: collision with other inner class name */
    public static final class EnumC0459a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0459a f30565a;
        public static final EnumC0459a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ EnumC0459a[] f30566c;

        static {
            EnumC0459a enumC0459a = new EnumC0459a("PADDING_FORBIDDEN", 0);
            f30565a = enumC0459a;
            EnumC0459a enumC0459a2 = new EnumC0459a("PADDING_REQUIRED", 1);
            b = enumC0459a2;
            f30566c = new EnumC0459a[]{enumC0459a, enumC0459a2, new EnumC0459a("PADDING_ALLOWED", 2)};
        }

        public EnumC0459a() {
            throw null;
        }

        public static EnumC0459a valueOf(String str) {
            return (EnumC0459a) Enum.valueOf(EnumC0459a.class, str);
        }

        public static EnumC0459a[] values() {
            return (EnumC0459a[]) f30566c.clone();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3740a(String str, String str2, boolean z4, char c6, int i10) {
        int[] iArr = new int[128];
        this.f30560a = iArr;
        char[] cArr = new char[64];
        this.b = cArr;
        this.f30561c = new byte[64];
        this.d = str;
        this.f30563g = z4;
        this.e = c6;
        this.f30562f = i10;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException(K2.j.g(length, "Base64Alphabet length must be exactly 64 (was ", ")"));
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < length; i11++) {
            char c10 = this.b[i11];
            this.f30561c[i11] = (byte) c10;
            this.f30560a[c10] = i11;
        }
        if (z4) {
            this.f30560a[c6] = -2;
        }
        this.f30564h = z4 ? EnumC0459a.b : EnumC0459a.f30565a;
    }

    public final void a(String str, int i10, char c6) throws IllegalArgumentException {
        String strH;
        if (c6 <= ' ') {
            strH = "Illegal white space character (code 0x" + Integer.toHexString(c6) + ") as character #" + (i10 + 1) + " of 4-char base64 unit: can only used between units";
        } else {
            char c10 = this.e;
            if (c6 == c10) {
                strH = "Unexpected padding character ('" + c10 + "') as character #" + (i10 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
            } else if (!Character.isDefined(c6) || Character.isISOControl(c6)) {
                strH = C0594m2.h(new StringBuilder("Illegal character (code 0x"), ") in base64 content", c6);
            } else {
                StringBuilder sb2 = new StringBuilder("Illegal character '");
                sb2.append(c6);
                sb2.append("' (code 0x");
                strH = C0594m2.h(sb2, ") in base64 content", c6);
            }
        }
        if (str != null) {
            strH = B2.g(strH, ": ", str);
        }
        throw new IllegalArgumentException(strH);
    }

    public final void b(String str, I6.c cVar) throws IllegalArgumentException {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt > ' ') {
                int iC = c(cCharAt);
                if (iC < 0) {
                    a(null, 0, cCharAt);
                    throw null;
                }
                if (i11 >= length) {
                    throw new IllegalArgumentException(h());
                }
                int i12 = i10 + 2;
                char cCharAt2 = str.charAt(i11);
                int iC2 = c(cCharAt2);
                if (iC2 < 0) {
                    a(null, 1, cCharAt2);
                    throw null;
                }
                int i13 = (iC << 6) | iC2;
                EnumC0459a enumC0459a = EnumC0459a.b;
                EnumC0459a enumC0459a2 = this.f30564h;
                if (i12 >= length) {
                    if (enumC0459a2 == enumC0459a) {
                        throw new IllegalArgumentException(h());
                    }
                    cVar.b(i13 >> 4);
                    return;
                }
                int i14 = i10 + 3;
                char cCharAt3 = str.charAt(i12);
                int iC3 = c(cCharAt3);
                String str2 = this.d;
                EnumC0459a enumC0459a3 = EnumC0459a.f30565a;
                if (iC3 >= 0) {
                    int i15 = (i13 << 6) | iC3;
                    if (i14 >= length) {
                        if (enumC0459a2 == enumC0459a) {
                            throw new IllegalArgumentException(h());
                        }
                        cVar.d(i15 >> 2);
                        return;
                    }
                    i10 += 4;
                    char cCharAt4 = str.charAt(i14);
                    int iC4 = c(cCharAt4);
                    if (iC4 >= 0) {
                        cVar.c((i15 << 6) | iC4);
                    } else {
                        if (iC4 != -2) {
                            a(null, 3, cCharAt4);
                            throw null;
                        }
                        if (enumC0459a2 == enumC0459a3) {
                            throw new IllegalArgumentException(Q.e("Unexpected end of base64-encoded String: base64 variant '", str2, "' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured"));
                        }
                        cVar.d(i15 >> 2);
                    }
                } else {
                    if (iC3 != -2) {
                        a(null, 2, cCharAt3);
                        throw null;
                    }
                    if (enumC0459a2 == enumC0459a3) {
                        throw new IllegalArgumentException(Q.e("Unexpected end of base64-encoded String: base64 variant '", str2, "' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured"));
                    }
                    if (i14 >= length) {
                        throw new IllegalArgumentException(h());
                    }
                    i10 += 4;
                    char cCharAt5 = str.charAt(i14);
                    char c6 = this.e;
                    if (cCharAt5 != c6) {
                        a("expected padding character '" + c6 + "'", 3, cCharAt5);
                        throw null;
                    }
                    cVar.b(i13 >> 4);
                }
            } else {
                i10 = i11;
            }
        }
    }

    public final int c(char c6) {
        if (c6 <= 127) {
            return this.f30560a[c6];
        }
        return -1;
    }

    public final int d(int i10) {
        if (i10 <= 127) {
            return this.f30560a[i10];
        }
        return -1;
    }

    public final String e(byte[] bArr) {
        char[] cArr;
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
        int i10 = this.f30562f >> 2;
        int i11 = length - 3;
        int i12 = 0;
        loop0: while (true) {
            int i13 = i10;
            do {
                cArr = this.b;
                if (i12 > i11) {
                    break loop0;
                }
                int i14 = i12 + 2;
                int i15 = ((bArr[i12 + 1] & 255) | (bArr[i12] << 8)) << 8;
                i12 += 3;
                int i16 = i15 | (bArr[i14] & 255);
                sb2.append(cArr[(i16 >> 18) & 63]);
                sb2.append(cArr[(i16 >> 12) & 63]);
                sb2.append(cArr[(i16 >> 6) & 63]);
                sb2.append(cArr[i16 & 63]);
                i13--;
            } while (i13 > 0);
            sb2.append("\\n");
        }
        int i17 = length - i12;
        if (i17 > 0) {
            int i18 = i12 + 1;
            int i19 = bArr[i12] << 16;
            if (i17 == 2) {
                i19 |= (bArr[i18] & 255) << 8;
            }
            sb2.append(cArr[(i19 >> 18) & 63]);
            sb2.append(cArr[(i19 >> 12) & 63]);
            if (this.f30563g) {
                char c6 = this.e;
                sb2.append(i17 == 2 ? cArr[(i19 >> 6) & 63] : c6);
                sb2.append(c6);
            } else if (i17 == 2) {
                sb2.append(cArr[(i19 >> 6) & 63]);
            }
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C3740a.class) {
            return false;
        }
        C3740a c3740a = (C3740a) obj;
        return c3740a.e == this.e && c3740a.f30562f == this.f30562f && c3740a.f30563g == this.f30563g && c3740a.f30564h == this.f30564h && this.d.equals(c3740a.d);
    }

    public final int f(char[] cArr, int i10, int i11) {
        char[] cArr2 = this.b;
        cArr[i11] = cArr2[(i10 >> 18) & 63];
        cArr[i11 + 1] = cArr2[(i10 >> 12) & 63];
        int i12 = i11 + 3;
        cArr[i11 + 2] = cArr2[(i10 >> 6) & 63];
        int i13 = i11 + 4;
        cArr[i12] = cArr2[i10 & 63];
        return i13;
    }

    public final int g(int i10, char[] cArr, int i11, int i12) {
        char[] cArr2 = this.b;
        cArr[i12] = cArr2[(i10 >> 18) & 63];
        int i13 = i12 + 2;
        cArr[i12 + 1] = cArr2[(i10 >> 12) & 63];
        if (!this.f30563g) {
            if (i11 != 2) {
                return i13;
            }
            int i14 = i12 + 3;
            cArr[i13] = cArr2[(i10 >> 6) & 63];
            return i14;
        }
        int i15 = i12 + 3;
        char c6 = this.e;
        cArr[i13] = i11 == 2 ? cArr2[(i10 >> 6) & 63] : c6;
        int i16 = i12 + 4;
        cArr[i15] = c6;
        return i16;
    }

    public final String h() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", this.d, Character.valueOf(this.e));
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return this.d;
    }

    public C3740a(C3740a c3740a) {
        EnumC0459a enumC0459a = c3740a.f30564h;
        int[] iArr = new int[128];
        this.f30560a = iArr;
        char[] cArr = new char[64];
        this.b = cArr;
        byte[] bArr = new byte[64];
        this.f30561c = bArr;
        this.d = "MIME-NO-LINEFEEDS";
        byte[] bArr2 = c3740a.f30561c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = c3740a.b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = c3740a.f30560a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f30563g = true;
        this.e = '=';
        this.f30562f = Integer.MAX_VALUE;
        this.f30564h = enumC0459a;
    }
}
