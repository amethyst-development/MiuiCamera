package C6;

import I6.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f1683a = a.a(true);
    public static final e b;

    static {
        a.f1666c.clone();
        b = new e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        r7 = new char[]{'\\', 0, '0', '0', 0, 0};
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        r11 = r8 + 1;
        r8 = r14.charAt(r8);
        r12 = r3[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r12 >= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        r7[1] = 'u';
        r12 = C6.e.f1683a;
        r7[4] = r12[r8 >> 4];
        r7[5] = r12[r8 & 15];
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        r7[1] = (char) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        r8 = r9 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (r8 <= r1.length) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        r8 = r1.length - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        if (r8 <= 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        java.lang.System.arraycopy(r7, 0, r1, r9, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r5 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        r5 = new I6.n(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        r1 = r5.j();
        r10 = r10 - r8;
        java.lang.System.arraycopy(r7, r8, r1, 0, r10);
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        java.lang.System.arraycopy(r7, 0, r1, r9, r10);
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        r10 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r7 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static char[] a(String str) {
        int i10;
        int length = str.length();
        char[] cArrJ = new char[Math.min(Math.max(16, Math.min((length >> 3) + 6, 1000) + length), 32000)];
        int[] iArr = a.f1671j;
        int length2 = iArr.length;
        n nVar = null;
        char[] cArr = null;
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            if (i11 >= length) {
                break;
            }
            while (true) {
                char cCharAt = str.charAt(i11);
                if (cCharAt < length2 && iArr[cCharAt] != 0) {
                    break;
                }
                if (i12 >= cArrJ.length) {
                    if (nVar == null) {
                        nVar = new n(cArrJ);
                    }
                    cArrJ = nVar.j();
                    i12 = 0;
                }
                int i13 = i12 + 1;
                cArrJ[i12] = cCharAt;
                i11++;
                if (i11 >= length) {
                    i12 = i13;
                    break loop0;
                }
                i12 = i13;
            }
            i11 = i10;
        }
        if (nVar == null) {
            return Arrays.copyOfRange(cArrJ, 0, i12);
        }
        nVar.f3724i = i12;
        return nVar.e();
    }
}
