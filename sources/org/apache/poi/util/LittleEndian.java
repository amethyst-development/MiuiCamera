package org.apache.poi.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class LittleEndian implements LittleEndianConsts {

    public static final class BufferUnderrunException extends IOException {
        private static final long serialVersionUID = 8736973884877006145L;

        public BufferUnderrunException() {
            super("buffer underrun");
        }
    }

    private LittleEndian() {
    }

    public static byte[] getByteArray(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double getDouble(byte[] bArr) {
        return Double.longBitsToDouble(getLong(bArr, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float getFloat(byte[] bArr) {
        return getFloat(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int getInt(byte[] bArr) {
        return getInt(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long getLong(byte[] bArr) {
        return getLong(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static short getShort(byte[] bArr) {
        return getShort(bArr, 0);
    }

    public static short[] getShortArray(byte[] bArr, int i10, int i11) {
        int i12 = i11 / 2;
        short[] sArr = new short[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            sArr[i13] = getShort(bArr, (i13 * 2) + i10);
        }
        return sArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static short getUByte(byte[] bArr) {
        return (short) (bArr[0] & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long getUInt(byte[] bArr) {
        return getUInt(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int getUShort(byte[] bArr) {
        return getUShort(bArr, 0);
    }

    @Deprecated
    public static int getUnsignedByte(byte[] bArr, int i10) {
        return bArr[i10] & 255;
    }

    public static void putByte(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putDouble(byte[] bArr, int i10, double d) {
        putLong(bArr, i10, Double.doubleToLongBits(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putFloat(byte[] bArr, int i10, float f10) {
        putInt(bArr, i10, Float.floatToIntBits(f10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void putInt(byte[] bArr, int i10) {
        putInt(bArr, 0, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putLong(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >>> 56) & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putShort(byte[] bArr, int i10, short s9) {
        bArr[i10] = (byte) (s9 & 255);
        bArr[i10 + 1] = (byte) ((s9 >>> 8) & 255);
    }

    public static void putShortArray(byte[] bArr, int i10, short[] sArr) {
        for (short s9 : sArr) {
            putShort(bArr, i10, s9);
            i10 += 2;
        }
    }

    public static void putUByte(byte[] bArr, int i10, short s9) {
        bArr[i10] = (byte) (s9 & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putUInt(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 24) & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void putUShort(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >>> 8) & 255);
    }

    public static int readInt(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        if ((i10 | i11 | i12 | i13) >= 0) {
            return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
        }
        throw new BufferUnderrunException();
    }

    public static long readLong(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        int i14 = inputStream.read();
        int i15 = inputStream.read();
        int i16 = inputStream.read();
        int i17 = inputStream.read();
        if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) >= 0) {
            return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + ((long) (i12 << 16)) + ((long) (i11 << 8)) + ((long) i10);
        }
        throw new BufferUnderrunException();
    }

    public static short readShort(InputStream inputStream) throws IOException {
        return (short) readUShort(inputStream);
    }

    public static long readUInt(InputStream inputStream) throws IOException {
        return ((long) readInt(inputStream)) & 4294967295L;
    }

    public static int readUShort(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        if ((i10 | i11) >= 0) {
            return (i11 << 8) + i10;
        }
        throw new BufferUnderrunException();
    }

    public static int ubyteToInt(byte b) {
        return b & 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static double getDouble(byte[] bArr, int i10) {
        return Double.longBitsToDouble(getLong(bArr, i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static float getFloat(byte[] bArr, int i10) {
        return Float.intBitsToFloat(getInt(bArr, i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int getInt(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        return ((bArr[i10 + 3] & 255) << 24) + ((bArr[i10 + 2] & 255) << 16) + (i12 << 8) + i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static long getLong(byte[] bArr, int i10) {
        long j10 = bArr[i10 + 7] & 255;
        for (int i11 = i10 + 7; i11 >= i10; i11--) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static short getShort(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & 255) << 8) + (bArr[i10] & 255));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static short getUByte(byte[] bArr, int i10) {
        return (short) (bArr[i10] & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static long getUInt(byte[] bArr, int i10) {
        return ((long) getInt(bArr, i10)) & 4294967295L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int getUShort(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) + (bArr[i10] & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void putDouble(double d, OutputStream outputStream) throws IOException {
        putLong(Double.doubleToLongBits(d), outputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void putFloat(float f10, OutputStream outputStream) throws IOException {
        putInt(Float.floatToIntBits(f10), outputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void putInt(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >>> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >>> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >>> 24) & 255);
    }

    @Deprecated
    public static void putShort(byte[] bArr, short s9) {
        putShort(bArr, 0, s9);
    }

    public static void putUShort(int i10, OutputStream outputStream) throws IOException {
        outputStream.write((byte) (i10 & 255));
        outputStream.write((byte) ((i10 >>> 8) & 255));
    }

    public static void putShort(OutputStream outputStream, short s9) throws IOException {
        outputStream.write((byte) (s9 & 255));
        outputStream.write((byte) ((s9 >>> 8) & 255));
    }

    @Deprecated
    public static void putUInt(byte[] bArr, long j10) {
        putUInt(bArr, 0, j10);
    }

    public static void putInt(int i10, OutputStream outputStream) throws IOException {
        outputStream.write((byte) (i10 & 255));
        outputStream.write((byte) ((i10 >>> 8) & 255));
        outputStream.write((byte) ((i10 >>> 16) & 255));
        outputStream.write((byte) ((i10 >>> 24) & 255));
    }

    public static void putUInt(long j10, OutputStream outputStream) throws IOException {
        outputStream.write((byte) (j10 & 255));
        outputStream.write((byte) ((j10 >>> 8) & 255));
        outputStream.write((byte) ((j10 >>> 16) & 255));
        outputStream.write((byte) ((j10 >>> 24) & 255));
    }

    public static void putLong(long j10, OutputStream outputStream) throws IOException {
        outputStream.write((byte) (j10 & 255));
        outputStream.write((byte) ((j10 >>> 8) & 255));
        outputStream.write((byte) ((j10 >>> 16) & 255));
        outputStream.write((byte) ((j10 >>> 24) & 255));
        outputStream.write((byte) ((j10 >>> 32) & 255));
        outputStream.write((byte) ((j10 >>> 40) & 255));
        outputStream.write((byte) ((j10 >>> 48) & 255));
        outputStream.write((byte) ((j10 >>> 56) & 255));
    }
}
