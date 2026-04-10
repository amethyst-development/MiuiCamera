package org.apache.poi.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class LittleEndianInputStream extends FilterInputStream implements LittleEndianInput {
    public LittleEndianInputStream(InputStream inputStream) {
        super(inputStream);
    }

    private static void checkEOF(int i10) {
        if (i10 < 0) {
            throw new RuntimeException("Unexpected end-of-file");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, org.apache.poi.util.LittleEndianInput
    public int available() {
        try {
            return super.available();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public byte readByte() {
        return (byte) readUByte();
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.util.LittleEndianInput
    public void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readInt() {
        try {
            int i10 = ((FilterInputStream) this).in.read();
            int i11 = ((FilterInputStream) this).in.read();
            int i12 = ((FilterInputStream) this).in.read();
            int i13 = ((FilterInputStream) this).in.read();
            checkEOF(i10 | i11 | i12 | i13);
            return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public long readLong() {
        try {
            int i10 = ((FilterInputStream) this).in.read();
            int i11 = ((FilterInputStream) this).in.read();
            int i12 = ((FilterInputStream) this).in.read();
            int i13 = ((FilterInputStream) this).in.read();
            int i14 = ((FilterInputStream) this).in.read();
            int i15 = ((FilterInputStream) this).in.read();
            int i16 = ((FilterInputStream) this).in.read();
            int i17 = ((FilterInputStream) this).in.read();
            checkEOF(i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17);
            return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + ((long) (i12 << 16)) + ((long) (i11 << 8)) + ((long) i10);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public short readShort() {
        return (short) readUShort();
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readUByte() {
        try {
            int i10 = ((FilterInputStream) this).in.read();
            checkEOF(i10);
            return i10;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readUShort() {
        try {
            int i10 = ((FilterInputStream) this).in.read();
            int i11 = ((FilterInputStream) this).in.read();
            checkEOF(i10 | i11);
            return (i11 << 8) + i10;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            try {
                int i13 = ((FilterInputStream) this).in.read();
                checkEOF(i13);
                bArr[i10] = (byte) i13;
                i10++;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
