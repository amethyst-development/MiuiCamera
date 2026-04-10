package org.apache.poi.hdf.extractor;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class Utils {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int convertBytesToInt(byte b, byte b4, byte b10, byte b11) {
        return ((b & 255) << 24) | ((b4 & 255) << 16) | ((b10 & 255) << 8) | (b11 & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static short convertBytesToShort(byte b, byte b4) {
        return (short) convertBytesToInt((byte) 0, (byte) 0, b, b4);
    }

    public static int convertUnsignedByteToInt(byte b) {
        return b & 255;
    }

    public static char getUnicodeCharacter(byte[] bArr, int i10) {
        return (char) convertBytesToShort(bArr, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int convertBytesToInt(byte[] bArr, int i10) {
        return convertBytesToInt(bArr[i10 + 3], bArr[i10 + 2], bArr[i10 + 1], bArr[i10]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static short convertBytesToShort(byte[] bArr, int i10) {
        return convertBytesToShort(bArr[i10 + 1], bArr[i10]);
    }
}
