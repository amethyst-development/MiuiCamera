package org.apache.poi.hpsf;

import K2.j;
import V1.A;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class TypeWriter {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int writeToStream(OutputStream outputStream, short s9) throws IOException {
        LittleEndian.putShort(outputStream, s9);
        return 2;
    }

    public static int writeUIntToStream(OutputStream outputStream, long j10) throws IOException {
        long j11 = j10 & (-4294967296L);
        if (j11 != 0 && j11 != -4294967296L) {
            throw new IllegalPropertySetDataException(A.d(j10, "Value ", " cannot be represented by 4 bytes."));
        }
        LittleEndian.putUInt(j10, outputStream);
        return 4;
    }

    public static void writeUShortToStream(OutputStream outputStream, int i10) throws IOException {
        if (((-65536) & i10) != 0) {
            throw new IllegalPropertySetDataException(j.g(i10, "Value ", " cannot be represented by 2 bytes."));
        }
        LittleEndian.putUShort(i10, outputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int writeToStream(OutputStream outputStream, int i10) throws IOException {
        LittleEndian.putInt(i10, outputStream);
        return 4;
    }

    public static int writeToStream(OutputStream outputStream, long j10) throws IOException {
        LittleEndian.putLong(j10, outputStream);
        return 8;
    }

    public static int writeToStream(OutputStream outputStream, ClassID classID) throws IOException {
        byte[] bArr = new byte[16];
        classID.write(bArr, 0);
        outputStream.write(bArr, 0, 16);
        return 16;
    }

    public static void writeToStream(OutputStream outputStream, Property[] propertyArr, int i10) throws IOException, UnsupportedVariantTypeException {
        if (propertyArr == null) {
            return;
        }
        for (Property property : propertyArr) {
            writeUIntToStream(outputStream, property.getID());
            writeUIntToStream(outputStream, r2.getSize());
        }
        for (Property property2 : propertyArr) {
            writeUIntToStream(outputStream, property2.getType());
            VariantSupport.write(outputStream, (int) r2, property2.getValue(), i10);
        }
    }

    public static int writeToStream(OutputStream outputStream, double d) throws IOException {
        LittleEndian.putDouble(d, outputStream);
        return 8;
    }
}
