package org.apache.xmlbeans.impl.util;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.primitives.UnsignedBytes;
import okio.Utf8;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;

/* JADX INFO: loaded from: classes7.dex */
public final class Base64 {
    private static final int BASELENGTH = 255;
    private static final int EIGHTBIT = 8;
    private static final int FOURBYTE = 4;
    private static final int LOOKUPLENGTH = 64;
    private static final byte PAD = 61;
    private static final int SIGN = -128;
    private static final int SIXTEENBIT = 16;
    private static final int TWENTYFOURBITGROUP = 24;
    private static final boolean fDebug = false;
    private static byte[] base64Alphabet = new byte[255];
    private static byte[] lookUpBase64Alphabet = new byte[64];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 255; i11++) {
            base64Alphabet[i11] = -1;
        }
        for (int i12 = 90; i12 >= 65; i12--) {
            base64Alphabet[i12] = (byte) (i12 - 65);
        }
        for (int i13 = 122; i13 >= 97; i13--) {
            base64Alphabet[i13] = (byte) (i13 - 71);
        }
        for (int i14 = 57; i14 >= 48; i14--) {
            base64Alphabet[i14] = (byte) (i14 + 4);
        }
        byte[] bArr = base64Alphabet;
        bArr[43] = 62;
        bArr[47] = Utf8.REPLACEMENT_BYTE;
        for (int i15 = 0; i15 <= 25; i15++) {
            lookUpBase64Alphabet[i15] = (byte) (i15 + 65);
        }
        int i16 = 26;
        int i17 = 0;
        while (i16 <= 51) {
            lookUpBase64Alphabet[i16] = (byte) (i17 + 97);
            i16++;
            i17++;
        }
        int i18 = 52;
        while (i18 <= 61) {
            lookUpBase64Alphabet[i18] = (byte) (i10 + 48);
            i18++;
            i10++;
        }
        byte[] bArr2 = lookUpBase64Alphabet;
        bArr2[62] = AreaErrPtg.sid;
        bArr2[63] = 47;
    }

    public static byte[] decode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrRemoveWhiteSpace = removeWhiteSpace(bArr);
        if (bArrRemoveWhiteSpace.length % 4 != 0) {
            return null;
        }
        int length = bArrRemoveWhiteSpace.length / 4;
        if (length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[length * 3];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length - 1) {
            int i13 = i11 + 1;
            byte b = bArrRemoveWhiteSpace[i11];
            if (isData(b)) {
                int i14 = i11 + 2;
                byte b4 = bArrRemoveWhiteSpace[i13];
                if (isData(b4)) {
                    int i15 = i11 + 3;
                    byte b10 = bArrRemoveWhiteSpace[i14];
                    if (isData(b10)) {
                        i11 += 4;
                        byte b11 = bArrRemoveWhiteSpace[i15];
                        if (isData(b11)) {
                            byte[] bArr3 = base64Alphabet;
                            byte b12 = bArr3[b];
                            byte b13 = bArr3[b4];
                            byte b14 = bArr3[b10];
                            byte b15 = bArr3[b11];
                            bArr2[i12] = (byte) ((b12 << 2) | (b13 >> 4));
                            int i16 = i12 + 2;
                            bArr2[i12 + 1] = (byte) (((b13 & 15) << 4) | ((b14 >> 2) & 15));
                            i12 += 3;
                            bArr2[i16] = (byte) ((b14 << 6) | b15);
                            i10++;
                        }
                    }
                }
            }
            return null;
        }
        int i17 = i11 + 1;
        byte b16 = bArrRemoveWhiteSpace[i11];
        if (!isData(b16)) {
            return null;
        }
        int i18 = i11 + 2;
        byte b17 = bArrRemoveWhiteSpace[i17];
        if (!isData(b17)) {
            return null;
        }
        byte[] bArr4 = base64Alphabet;
        byte b18 = bArr4[b16];
        byte b19 = bArr4[b17];
        byte b20 = bArrRemoveWhiteSpace[i18];
        byte b21 = bArrRemoveWhiteSpace[i11 + 3];
        if (isData(b20) && isData(b21)) {
            byte[] bArr5 = base64Alphabet;
            byte b22 = bArr5[b20];
            byte b23 = bArr5[b21];
            bArr2[i12] = (byte) ((b18 << 2) | (b19 >> 4));
            bArr2[i12 + 1] = (byte) (((b19 & 15) << 4) | ((b22 >> 2) & 15));
            bArr2[i12 + 2] = (byte) (b23 | (b22 << 6));
            return bArr2;
        }
        if (isPad(b20) && isPad(b21)) {
            if ((b19 & 15) != 0) {
                return null;
            }
            int i19 = i10 * 3;
            byte[] bArr6 = new byte[i19 + 1];
            System.arraycopy(bArr2, 0, bArr6, 0, i19);
            bArr6[i12] = (byte) ((b18 << 2) | (b19 >> 4));
            return bArr6;
        }
        if (isPad(b20) || !isPad(b21)) {
            return null;
        }
        byte b24 = base64Alphabet[b20];
        if ((b24 & 3) != 0) {
            return null;
        }
        int i20 = i10 * 3;
        byte[] bArr7 = new byte[i20 + 2];
        System.arraycopy(bArr2, 0, bArr7, 0, i20);
        bArr7[i12] = (byte) ((b18 << 2) | (b19 >> 4));
        bArr7[i12 + 1] = (byte) (((b24 >> 2) & 15) | ((b19 & 15) << 4));
        return bArr7;
    }

    public static byte[] encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        int i10 = length % 24;
        int i11 = length / 24;
        byte[] bArr2 = i10 != 0 ? new byte[(i11 + 1) * 4] : new byte[i11 * 4];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 * 3;
            byte b = bArr[i13];
            byte b4 = bArr[i13 + 1];
            byte b10 = bArr[i13 + 2];
            byte b11 = (byte) (b4 & 15);
            byte b12 = (byte) (b & 3);
            int i14 = i12 * 4;
            int i15 = b & UnsignedBytes.MAX_POWER_OF_TWO;
            int i16 = b >> 2;
            if (i15 != 0) {
                i16 ^= 192;
            }
            byte b13 = (byte) i16;
            int i17 = b4 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i18 = b4 >> 4;
            if (i17 != 0) {
                i18 ^= PsExtractor.VIDEO_STREAM_MASK;
            }
            byte b14 = (byte) i18;
            byte b15 = (byte) ((b10 & UnsignedBytes.MAX_POWER_OF_TWO) == 0 ? b10 >> 6 : (b10 >> 6) ^ 252);
            byte[] bArr3 = lookUpBase64Alphabet;
            bArr2[i14] = bArr3[b13];
            bArr2[i14 + 1] = bArr3[b14 | (b12 << 4)];
            bArr2[i14 + 2] = bArr3[(b11 << 2) | b15];
            bArr2[i14 + 3] = bArr3[b10 & Utf8.REPLACEMENT_BYTE];
            i12++;
        }
        int i19 = i12 * 3;
        int i20 = i12 * 4;
        if (i10 == 8) {
            byte b16 = bArr[i19];
            byte b17 = (byte) (b16 & 3);
            int i21 = b16 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i22 = b16 >> 2;
            if (i21 != 0) {
                i22 ^= 192;
            }
            byte b18 = (byte) i22;
            byte[] bArr4 = lookUpBase64Alphabet;
            bArr2[i20] = bArr4[b18];
            bArr2[i20 + 1] = bArr4[b17 << 4];
            bArr2[i20 + 2] = 61;
            bArr2[i20 + 3] = 61;
        } else if (i10 == 16) {
            byte b19 = bArr[i19];
            byte b20 = bArr[i19 + 1];
            byte b21 = (byte) (b20 & 15);
            byte b22 = (byte) (b19 & 3);
            int i23 = b19 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i24 = b19 >> 2;
            if (i23 != 0) {
                i24 ^= 192;
            }
            byte b23 = (byte) i24;
            int i25 = b20 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i26 = b20 >> 4;
            if (i25 != 0) {
                i26 ^= PsExtractor.VIDEO_STREAM_MASK;
            }
            byte b24 = (byte) i26;
            byte[] bArr5 = lookUpBase64Alphabet;
            bArr2[i20] = bArr5[b23];
            bArr2[i20 + 1] = bArr5[b24 | (b22 << 4)];
            bArr2[i20 + 2] = bArr5[b21 << 2];
            bArr2[i20 + 3] = 61;
        }
        return bArr2;
    }

    public static boolean isBase64(byte b) {
        return isWhiteSpace(b) || isPad(b) || isData(b);
    }

    public static boolean isData(byte b) {
        return base64Alphabet[b] != -1;
    }

    public static boolean isPad(byte b) {
        return b == 61;
    }

    public static boolean isWhiteSpace(byte b) {
        return b == 32 || b == 13 || b == 10 || b == 9;
    }

    public static byte[] removeWhiteSpace(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i10 = 0;
        for (byte b : bArr) {
            if (!isWhiteSpace(b)) {
                i10++;
            }
        }
        if (i10 == length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (!isWhiteSpace(bArr[i12])) {
                bArr2[i11] = bArr[i12];
                i11++;
            }
        }
        return bArr2;
    }
}
