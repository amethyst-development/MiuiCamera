package org.apache.poi.hssf.record;

import A.C0589l2;
import A.X;
import java.io.ByteArrayOutputStream;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianOutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SubRecord {

    public static final class UnknownSubRecord extends SubRecord {
        private final byte[] _data;
        private final int _sid;

        public UnknownSubRecord(LittleEndianInput littleEndianInput, int i10, int i11) {
            this._sid = i10;
            byte[] bArr = new byte[i11];
            littleEndianInput.readFully(bArr);
            this._data = bArr;
        }

        @Override // org.apache.poi.hssf.record.SubRecord
        public Object clone() {
            return this;
        }

        @Override // org.apache.poi.hssf.record.SubRecord
        public int getDataSize() {
            return this._data.length;
        }

        @Override // org.apache.poi.hssf.record.SubRecord
        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeShort(this._sid);
            littleEndianOutput.writeShort(this._data.length);
            littleEndianOutput.write(this._data);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            X.l(UnknownSubRecord.class, stringBuffer, " [sid=");
            C0589l2.e(stringBuffer, " size=", this._sid);
            stringBuffer.append(this._data.length);
            stringBuffer.append(" : ");
            stringBuffer.append(HexDump.toHex(this._data));
            stringBuffer.append("]\n");
            return stringBuffer.toString();
        }
    }

    public static SubRecord createSubRecord(LittleEndianInput littleEndianInput, int i10) {
        int uShort = littleEndianInput.readUShort();
        int uShort2 = littleEndianInput.readUShort();
        return uShort != 0 ? uShort != 6 ? uShort != 9 ? uShort != 19 ? uShort != 21 ? uShort != 12 ? uShort != 13 ? new UnknownSubRecord(littleEndianInput, uShort, uShort2) : new NoteStructureSubRecord(littleEndianInput, uShort2) : new FtCblsSubRecord(littleEndianInput, uShort2) : new CommonObjectDataSubRecord(littleEndianInput, uShort2) : new LbsDataSubRecord(littleEndianInput, uShort2, i10) : new EmbeddedObjectRefSubRecord(littleEndianInput, uShort2) : new GroupMarkerSubRecord(littleEndianInput, uShort2) : new EndSubRecord(littleEndianInput, uShort2);
    }

    public abstract Object clone();

    public abstract int getDataSize();

    public boolean isTerminating() {
        return false;
    }

    public abstract void serialize(LittleEndianOutput littleEndianOutput);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] serialize() {
        int dataSize = getDataSize() + 4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(dataSize);
        serialize(new LittleEndianOutputStream(byteArrayOutputStream));
        if (byteArrayOutputStream.size() == dataSize) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new RuntimeException("write size mismatch");
    }
}
