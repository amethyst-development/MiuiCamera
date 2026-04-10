package org.apache.poi.hssf.record;

import A.C0644w3;
import K2.j;
import org.apache.poi.ss.usermodel.ErrorConstants;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class BoolErrRecord extends CellRecord {
    public static final short sid = 517;
    private boolean _isError;
    private int _value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BoolErrRecord() {
    }

    @Override // org.apache.poi.hssf.record.CellRecord
    public void appendValueText(StringBuilder sb2) {
        if (isBoolean()) {
            sb2.append("  .boolVal = ");
            sb2.append(getBooleanValue());
            return;
        }
        sb2.append("  .errCode = ");
        sb2.append(ErrorConstants.getText(getErrorValue()));
        sb2.append(" (");
        sb2.append(HexDump.byteToHex(getErrorValue()));
        sb2.append(")");
    }

    @Override // org.apache.poi.hssf.record.Record
    public Object clone() {
        BoolErrRecord boolErrRecord = new BoolErrRecord();
        copyBaseFields(boolErrRecord);
        boolErrRecord._value = this._value;
        boolErrRecord._isError = this._isError;
        return boolErrRecord;
    }

    public boolean getBooleanValue() {
        return this._value != 0;
    }

    public byte getErrorValue() {
        return (byte) this._value;
    }

    @Override // org.apache.poi.hssf.record.CellRecord
    public String getRecordName() {
        return "BOOLERR";
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 517;
    }

    @Override // org.apache.poi.hssf.record.CellRecord
    public int getValueDataSize() {
        return 2;
    }

    public boolean isBoolean() {
        return !this._isError;
    }

    public boolean isError() {
        return this._isError;
    }

    @Override // org.apache.poi.hssf.record.CellRecord
    public void serializeValue(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(this._value);
        littleEndianOutput.writeByte(this._isError ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setValue(boolean z4) {
        this._value = z4 ? 1 : 0;
        this._isError = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BoolErrRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
        int iRemaining = recordInputStream.remaining();
        if (iRemaining == 2) {
            this._value = recordInputStream.readByte();
        } else {
            if (iRemaining != 3) {
                throw new RecordFormatException("Unexpected size (" + recordInputStream.remaining() + ") for BOOLERR record.");
            }
            this._value = recordInputStream.readUShort();
        }
        int uByte = recordInputStream.readUByte();
        if (uByte == 0) {
            this._isError = false;
        } else {
            if (uByte != 1) {
                throw new RecordFormatException(j.g(uByte, "Unexpected isError flag (", ") for BOOLERR record."));
            }
            this._isError = true;
        }
    }

    public void setValue(byte b) {
        if (b != 0 && b != 7 && b != 15 && b != 23 && b != 29 && b != 36 && b != 42) {
            throw new IllegalArgumentException(C0644w3.i("Error Value can only be 0,7,15,23,29,36 or 42. It cannot be ", b));
        }
        this._value = b;
        this._isError = true;
    }
}
