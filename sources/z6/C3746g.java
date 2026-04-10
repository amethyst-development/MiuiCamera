package z6;

import A.X;
import com.android.camera.module.LongExposureModule;
import java.io.Serializable;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: z6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3746g implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3746g f30589g = new C3746g(C6.b.f1674c, -1, -1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30590a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30591c;
    public final int d;
    public final C6.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient String f30592f;

    public C3746g(C6.b bVar, long j10, long j11, int i10, int i11) {
        this.e = bVar == null ? C6.b.f1674c : bVar;
        this.f30590a = j10;
        this.b = j11;
        this.f30591c = i10;
        this.d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3746g)) {
            return false;
        }
        C3746g c3746g = (C3746g) obj;
        C6.b bVar = c3746g.e;
        C6.b bVar2 = this.e;
        if (bVar2 == null) {
            if (bVar != null) {
                return false;
            }
        } else if (!bVar2.equals(bVar)) {
            return false;
        }
        return this.f30591c == c3746g.f30591c && this.d == c3746g.d && this.b == c3746g.b && this.f30590a == c3746g.f30590a;
    }

    public final int hashCode() {
        return ((((this.e == null ? 1 : 2) ^ this.f30591c) + this.d) ^ ((int) this.b)) + ((int) this.f30590a);
    }

    public final String toString() {
        String str;
        String str2 = this.f30592f;
        C6.b bVar = this.e;
        boolean z4 = bVar.b;
        if (str2 == null) {
            StringBuilder sb2 = new StringBuilder(200);
            Object obj = bVar.f1675a;
            if (obj == null) {
                sb2.append("UNKNOWN");
            } else {
                Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
                String name = cls.getName();
                if (name.startsWith("java.")) {
                    name = cls.getSimpleName();
                } else if (obj instanceof byte[]) {
                    name = "byte[]";
                } else if (obj instanceof char[]) {
                    name = "char[]";
                }
                sb2.append('(');
                sb2.append(name);
                sb2.append(')');
                if (z4) {
                    int[] iArr = {-1, -1};
                    String str3 = " chars";
                    if (obj instanceof CharSequence) {
                        CharSequence charSequence = (CharSequence) obj;
                        C6.b.a(charSequence.length(), iArr);
                        int i10 = iArr[0];
                        str = charSequence.subSequence(i10, Math.min(iArr[1], LongExposureModule.NEXT_UPDATE_DELAY) + i10).toString();
                    } else if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        C6.b.a(cArr.length, iArr);
                        str = new String(cArr, iArr[0], Math.min(iArr[1], LongExposureModule.NEXT_UPDATE_DELAY));
                    } else if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        C6.b.a(bArr.length, iArr);
                        str3 = " bytes";
                        str = new String(bArr, iArr[0], Math.min(iArr[1], LongExposureModule.NEXT_UPDATE_DELAY), Charset.forName("UTF-8"));
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        sb2.append('\"');
                        int length = str.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            char cCharAt = str.charAt(i11);
                            if (!Character.isISOControl(cCharAt) || cCharAt == '\r' || cCharAt == '\n') {
                                sb2.append(cCharAt);
                            } else {
                                sb2.append("\\u");
                                char[] cArr2 = C6.a.f1665a;
                                sb2.append(cArr2[(cCharAt >> '\f') & 15]);
                                sb2.append(cArr2[(cCharAt >> '\b') & 15]);
                                sb2.append(cArr2[(cCharAt >> 4) & 15]);
                                sb2.append(cArr2[cCharAt & 15]);
                            }
                        }
                        sb2.append('\"');
                        if (iArr[1] > 500) {
                            sb2.append("[truncated ");
                            sb2.append(iArr[1] - LongExposureModule.NEXT_UPDATE_DELAY);
                            sb2.append(str3);
                            sb2.append(']');
                        }
                    }
                } else if (obj instanceof byte[]) {
                    int length2 = ((byte[]) obj).length;
                    sb2.append('[');
                    sb2.append(length2);
                    sb2.append(" bytes]");
                }
            }
            this.f30592f = sb2.toString();
        }
        String str4 = this.f30592f;
        StringBuilder sb3 = new StringBuilder(str4.length() + 40);
        X.n(sb3, "[Source: ", str4, "; ");
        int i12 = this.d;
        int i13 = this.f30591c;
        if (z4) {
            sb3.append("line: ");
            if (i13 >= 0) {
                sb3.append(i13);
            } else {
                sb3.append("UNKNOWN");
            }
            sb3.append(", column: ");
            if (i12 >= 0) {
                sb3.append(i12);
            } else {
                sb3.append("UNKNOWN");
            }
        } else if (i13 > 0) {
            sb3.append("line: ");
            sb3.append(i13);
            if (i12 > 0) {
                sb3.append(", column: ");
                sb3.append(i12);
            }
        } else {
            sb3.append("byte offset: #");
            long j10 = this.f30590a;
            if (j10 >= 0) {
                sb3.append(j10);
            } else {
                sb3.append("UNKNOWN");
            }
        }
        sb3.append(']');
        return sb3.toString();
    }
}
