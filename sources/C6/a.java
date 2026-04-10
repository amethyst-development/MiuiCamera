package C6;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f1665a;
    public static final char[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f1666c;
    public static final byte[] d;
    public static final int[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f1667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f1668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f1669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f1670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f1671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1672k;

    /* JADX INFO: renamed from: C6.a$a, reason: collision with other inner class name */
    public static class C0014a {
        public static final C0014a b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[][] f1673a;

        static {
            C0014a c0014a = new C0014a();
            c0014a.f1673a = new int[128][];
            b = c0014a;
        }
    }

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f1665a = charArray;
        b = "0123456789abcdef".toCharArray();
        int length = charArray.length;
        f1666c = new byte[length];
        d = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            f1666c[i10] = (byte) f1665a[i10];
            d[i10] = (byte) b[i10];
        }
        int[] iArr = new int[256];
        for (int i11 = 0; i11 < 32; i11++) {
            iArr[i11] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        e = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i12 = 128; i12 < 256; i12++) {
            iArr2[i12] = (i12 & 224) == 192 ? 2 : (i12 & PsExtractor.VIDEO_STREAM_MASK) == 224 ? 3 : (i12 & 248) == 240 ? 4 : -1;
        }
        f1667f = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i13 = 33; i13 < 256; i13++) {
            if (Character.isJavaIdentifierPart((char) i13)) {
                iArr3[i13] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f1668g = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f1669h = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f1667f;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f1670i = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        int[] iArr8 = new int[128];
        for (int i14 = 0; i14 < 32; i14++) {
            iArr8[i14] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f1671j = iArr8;
        int[] iArr9 = new int[256];
        f1672k = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i15 = 0; i15 < 10; i15++) {
            f1672k[i15 + 48] = i15;
        }
        for (int i16 = 0; i16 < 6; i16++) {
            int[] iArr10 = f1672k;
            int i17 = i16 + 10;
            iArr10[i16 + 97] = i17;
            iArr10[i16 + 65] = i17;
        }
    }

    public static char[] a(boolean z4) {
        return (char[]) (z4 ? f1665a.clone() : b.clone());
    }
}
