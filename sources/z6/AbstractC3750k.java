package z6;

import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX INFO: renamed from: z6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3750k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30617a;
    public int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3750k(AbstractC3750k abstractC3750k) {
        this.f30617a = abstractC3750k.f30617a;
        this.b = abstractC3750k.b;
    }

    public abstract String a();

    public abstract Object b();

    public abstract AbstractC3750k c();

    public final boolean d() {
        return this.f30617a == 1;
    }

    public final boolean e() {
        return this.f30617a == 2;
    }

    public final boolean f() {
        return this.f30617a == 0;
    }

    public abstract void g(Object obj);

    public final String h() {
        int i10 = this.f30617a;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "?" : "Object" : SoapEncSchemaTypeSystem.SOAP_ARRAY : "root";
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i10 = this.f30617a;
        if (i10 != 0) {
            if (i10 != 1) {
                sb2.append('{');
                String strA = a();
                if (strA != null) {
                    sb2.append('\"');
                    int[] iArr = C6.a.f1671j;
                    int length = iArr.length;
                    int length2 = strA.length();
                    while (i < length2) {
                        char cCharAt = strA.charAt(i);
                        if (cCharAt >= length || iArr[cCharAt] == 0) {
                            sb2.append(cCharAt);
                        } else {
                            sb2.append('\\');
                            int i11 = iArr[cCharAt];
                            if (i11 < 0) {
                                sb2.append("u00");
                                char[] cArr = C6.a.f1665a;
                                sb2.append(cArr[cCharAt >> 4]);
                                sb2.append(cArr[cCharAt & 15]);
                            } else {
                                sb2.append((char) i11);
                            }
                        }
                        i++;
                    }
                    sb2.append('\"');
                } else {
                    sb2.append('?');
                }
                sb2.append('}');
            } else {
                sb2.append('[');
                int i12 = this.b;
                sb2.append(i12 >= 0 ? i12 : 0);
                sb2.append(']');
            }
        } else {
            sb2.append("/");
        }
        return sb2.toString();
    }

    public AbstractC3750k(int i10) {
        this.f30617a = i10;
        this.b = -1;
    }
}
