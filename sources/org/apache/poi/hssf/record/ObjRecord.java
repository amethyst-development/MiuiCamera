package org.apache.poi.hssf.record;

import Mf.f;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.LittleEndianByteArrayOutputStream;
import org.apache.poi.util.LittleEndianInputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class ObjRecord extends Record {
    private static int MAX_PAD_ALIGNMENT = 4;
    private static final int NORMAL_PAD_ALIGNMENT = 2;
    public static final short sid = 93;
    private boolean _isPaddedToQuadByteMultiple;
    private final byte[] _uninterpretedData;
    private List<SubRecord> subrecords;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ObjRecord() {
        this.subrecords = new ArrayList(2);
        this._uninterpretedData = null;
    }

    private static boolean canPaddingBeDiscarded(byte[] bArr, int i10) {
        for (int length = bArr.length - i10; length < bArr.length; length++) {
            if (bArr[length] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addSubRecord(int i10, SubRecord subRecord) {
        this.subrecords.add(i10, subRecord);
    }

    public void clearSubRecords() {
        this.subrecords.clear();
    }

    @Override // org.apache.poi.hssf.record.Record
    public Object clone() {
        ObjRecord objRecord = new ObjRecord();
        for (int i10 = 0; i10 < this.subrecords.size(); i10++) {
            objRecord.addSubRecord((SubRecord) this.subrecords.get(i10).clone());
        }
        return objRecord;
    }

    @Override // org.apache.poi.hssf.record.RecordBase
    public int getRecordSize() {
        byte[] bArr = this._uninterpretedData;
        if (bArr != null) {
            return bArr.length + 4;
        }
        int dataSize = 0;
        for (int size = this.subrecords.size() - 1; size >= 0; size--) {
            dataSize += this.subrecords.get(size).getDataSize() + 4;
        }
        if (this._isPaddedToQuadByteMultiple) {
            while (dataSize % MAX_PAD_ALIGNMENT != 0) {
                dataSize++;
            }
        } else {
            while (dataSize % 2 != 0) {
                dataSize++;
            }
        }
        return dataSize + 4;
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 93;
    }

    public List<SubRecord> getSubRecords() {
        return this.subrecords;
    }

    @Override // org.apache.poi.hssf.record.RecordBase
    public int serialize(int i10, byte[] bArr) {
        int recordSize = getRecordSize();
        int i11 = recordSize - 4;
        LittleEndianByteArrayOutputStream littleEndianByteArrayOutputStream = new LittleEndianByteArrayOutputStream(bArr, i10, recordSize);
        littleEndianByteArrayOutputStream.writeShort(93);
        littleEndianByteArrayOutputStream.writeShort(i11);
        byte[] bArr2 = this._uninterpretedData;
        if (bArr2 == null) {
            for (int i12 = 0; i12 < this.subrecords.size(); i12++) {
                this.subrecords.get(i12).serialize(littleEndianByteArrayOutputStream);
            }
            int i13 = i10 + i11;
            while (littleEndianByteArrayOutputStream.getWriteIndex() < i13) {
                littleEndianByteArrayOutputStream.writeByte(0);
            }
        } else {
            littleEndianByteArrayOutputStream.write(bArr2);
        }
        return recordSize;
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[OBJ]\n");
        for (int i10 = 0; i10 < this.subrecords.size(); i10++) {
            SubRecord subRecord = this.subrecords.get(i10);
            stringBuffer.append("SUBRECORD: ");
            stringBuffer.append(subRecord.toString());
        }
        stringBuffer.append("[/OBJ]\n");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean addSubRecord(SubRecord subRecord) {
        return this.subrecords.add(subRecord);
    }

    public ObjRecord(RecordInputStream recordInputStream) {
        SubRecord subRecordCreateSubRecord;
        byte[] remainder = recordInputStream.readRemainder();
        if (LittleEndian.getUShort(remainder, 0) != 21) {
            this._uninterpretedData = remainder;
            this.subrecords = null;
            return;
        }
        this.subrecords = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(remainder);
        LittleEndianInputStream littleEndianInputStream = new LittleEndianInputStream(byteArrayInputStream);
        CommonObjectDataSubRecord commonObjectDataSubRecord = (CommonObjectDataSubRecord) SubRecord.createSubRecord(littleEndianInputStream, 0);
        this.subrecords.add(commonObjectDataSubRecord);
        do {
            subRecordCreateSubRecord = SubRecord.createSubRecord(littleEndianInputStream, commonObjectDataSubRecord.getObjectType());
            this.subrecords.add(subRecordCreateSubRecord);
        } while (!subRecordCreateSubRecord.isTerminating());
        int iAvailable = byteArrayInputStream.available();
        if (iAvailable > 0) {
            int length = remainder.length;
            int i10 = MAX_PAD_ALIGNMENT;
            boolean z4 = length % i10 == 0;
            this._isPaddedToQuadByteMultiple = z4;
            if (iAvailable >= (z4 ? i10 : 2)) {
                if (canPaddingBeDiscarded(remainder, iAvailable)) {
                    this._isPaddedToQuadByteMultiple = false;
                } else {
                    StringBuilder sbG = f.g(iAvailable, "Leftover ", " bytes in subrecord data ");
                    sbG.append(HexDump.toHex(remainder));
                    throw new RecordFormatException(sbG.toString());
                }
            }
        } else {
            this._isPaddedToQuadByteMultiple = false;
        }
        this._uninterpretedData = null;
    }
}
