package org.apache.poi.hssf.record.pivottable;

import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
import org.apache.poi.hssf.record.RecordFormatException;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class PageItemRecord extends StandardRecord {
    public static final short sid = 182;
    private final FieldInfo[] _fieldInfos;

    public static final class FieldInfo {
        public static final int ENCODED_SIZE = 6;
        private int _idObj;
        private int _isxvd;
        private int _isxvi;

        public FieldInfo(RecordInputStream recordInputStream) {
            this._isxvi = recordInputStream.readShort();
            this._isxvd = recordInputStream.readShort();
            this._idObj = recordInputStream.readShort();
        }

        public void appendDebugInfo(StringBuffer stringBuffer) {
            stringBuffer.append('(');
            stringBuffer.append("isxvi=");
            C0589l2.e(stringBuffer, " isxvd=", this._isxvi);
            C0589l2.e(stringBuffer, " idObj=", this._isxvd);
            stringBuffer.append(HexDump.shortToHex(this._idObj));
            stringBuffer.append(')');
        }

        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeShort(this._isxvi);
            littleEndianOutput.writeShort(this._isxvd);
            littleEndianOutput.writeShort(this._idObj);
        }
    }

    public PageItemRecord(RecordInputStream recordInputStream) {
        int iRemaining = recordInputStream.remaining();
        if (iRemaining % 6 != 0) {
            throw new RecordFormatException(C0644w3.i("Bad data size ", iRemaining));
        }
        int i10 = iRemaining / 6;
        FieldInfo[] fieldInfoArr = new FieldInfo[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fieldInfoArr[i11] = new FieldInfo(recordInputStream);
        }
        this._fieldInfos = fieldInfoArr;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        return this._fieldInfos.length * 6;
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 182;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        int i10 = 0;
        while (true) {
            FieldInfo[] fieldInfoArr = this._fieldInfos;
            if (i10 >= fieldInfoArr.length) {
                return;
            }
            fieldInfoArr[i10].serialize(littleEndianOutput);
            i10++;
        }
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBufferJ = C0594m2.j("[SXPI]\n");
        for (int i10 = 0; i10 < this._fieldInfos.length; i10++) {
            stringBufferJ.append("    item[");
            stringBufferJ.append(i10);
            stringBufferJ.append("]=");
            this._fieldInfos[i10].appendDebugInfo(stringBufferJ);
            stringBufferJ.append('\n');
        }
        stringBufferJ.append("[/SXPI]\n");
        return stringBufferJ.toString();
    }
}
