package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import org.apache.poi.hslf.exceptions.CorruptPowerPointFileException;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Record {
    protected static POILogger logger = POILogFactory.getLogger(Record.class);

    public static Record buildRecordAtOffset(byte[] bArr, int i10) {
        long uShort = LittleEndian.getUShort(bArr, i10 + 2);
        int uInt = (int) LittleEndian.getUInt(bArr, i10 + 4);
        if (uInt < 0) {
            uInt = 0;
        }
        return createRecordForType(uShort, bArr, i10, uInt + 8);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: org.apache.poi.hslf.record.Record */
    /* JADX WARN: Multi-variable type inference failed */
    public static Record createRecordForType(long j10, byte[] bArr, int i10, int i11) {
        Class<? extends Record> clsRecordHandlingClass = null;
        if (i10 + i11 > bArr.length) {
            logger.log(5, "Warning: Skipping record of type " + j10 + " at position " + i10 + " which claims to be longer than the file! (" + i11 + " vs " + (bArr.length - i10) + ")");
            return null;
        }
        try {
            clsRecordHandlingClass = RecordTypes.recordHandlingClass((int) j10);
            if (clsRecordHandlingClass == null) {
                clsRecordHandlingClass = RecordTypes.recordHandlingClass(RecordTypes.Unknown.typeID);
            }
            Class cls = Integer.TYPE;
            Record recordNewInstance = clsRecordHandlingClass.getDeclaredConstructor(byte[].class, cls, cls).newInstance(bArr, Integer.valueOf(i10), Integer.valueOf(i11));
            if (recordNewInstance instanceof PositionDependentRecord) {
                ((PositionDependentRecord) recordNewInstance).setLastOnDiskOffset(i10);
            }
            return recordNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e2, e2);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e4, e4);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e7 + "\nCause was : " + e7.getCause(), e7);
        }
    }

    public static Record[] findChildRecords(byte[] bArr, int i10, int i11) {
        ArrayList arrayList = new ArrayList(5);
        int i12 = i10;
        while (i12 <= (i10 + i11) - 8) {
            long uShort = LittleEndian.getUShort(bArr, i12 + 2);
            int uInt = (int) LittleEndian.getUInt(bArr, i12 + 4);
            if (uInt < 0) {
                uInt = 0;
            }
            if (i12 == 0 && uShort == 0 && uInt == 65535) {
                throw new CorruptPowerPointFileException("Corrupt document - starts with record of type 0000 and length 0xFFFF");
            }
            Record recordCreateRecordForType = createRecordForType(uShort, bArr, i12, uInt + 8);
            if (recordCreateRecordForType != null) {
                arrayList.add(recordCreateRecordForType);
            }
            i12 = i12 + 8 + uInt;
        }
        return (Record[]) arrayList.toArray(new Record[arrayList.size()]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void writeLittleEndian(int i10, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, i10);
        outputStream.write(bArr);
    }

    public abstract Record[] getChildRecords();

    public abstract long getRecordType();

    public abstract boolean isAnAtom();

    public abstract void writeOut(OutputStream outputStream) throws IOException;

    public static void writeLittleEndian(short s9, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, s9);
        outputStream.write(bArr);
    }
}
