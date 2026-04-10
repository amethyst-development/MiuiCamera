package org.apache.poi.hssf.record.chart;

import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public class ChartTitleFormatRecord extends StandardRecord {
    public static final short sid = 4176;
    private CTFormat[] _formats;

    public ChartTitleFormatRecord(RecordInputStream recordInputStream) {
        int uShort = recordInputStream.readUShort();
        this._formats = new CTFormat[uShort];
        for (int i10 = 0; i10 < uShort; i10++) {
            this._formats[i10] = new CTFormat(recordInputStream);
        }
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        return (this._formats.length * 4) + 2;
    }

    public int getFormatCount() {
        return this._formats.length;
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return sid;
    }

    public void modifyFormatRun(short s9, short s10) {
        int i10 = 0;
        int offset = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                return;
            }
            CTFormat cTFormat = cTFormatArr[i10];
            if (offset != 0) {
                cTFormat.setOffset(cTFormat.getOffset() + offset);
            } else if (s9 == cTFormat.getOffset()) {
                CTFormat[] cTFormatArr2 = this._formats;
                if (i10 < cTFormatArr2.length - 1) {
                    offset = s10 - (cTFormatArr2[i10 + 1].getOffset() - cTFormat.getOffset());
                }
            }
            i10++;
        }
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this._formats.length);
        int i10 = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                return;
            }
            cTFormatArr[i10].serialize(littleEndianOutput);
            i10++;
        }
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[CHARTTITLEFORMAT]\n    .format_runs       = ");
        stringBuffer.append(this._formats.length);
        stringBuffer.append("\n");
        int i10 = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                stringBuffer.append("[/CHARTTITLEFORMAT]\n");
                return stringBuffer.toString();
            }
            CTFormat cTFormat = cTFormatArr[i10];
            stringBuffer.append("       .char_offset= ");
            stringBuffer.append(cTFormat.getOffset());
            stringBuffer.append(",.fontidx= ");
            stringBuffer.append(cTFormat.getFontIndex());
            stringBuffer.append("\n");
            i10++;
        }
    }

    public static final class CTFormat {
        public static final int ENCODED_SIZE = 4;
        private int _fontIndex;
        private int _offset;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public CTFormat(short s9, short s10) {
            this._offset = s9;
            this._fontIndex = s10;
        }

        public int getFontIndex() {
            return this._fontIndex;
        }

        public int getOffset() {
            return this._offset;
        }

        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeShort(this._offset);
            littleEndianOutput.writeShort(this._fontIndex);
        }

        public void setOffset(int i10) {
            this._offset = i10;
        }

        public CTFormat(RecordInputStream recordInputStream) {
            this._offset = recordInputStream.readShort();
            this._fontIndex = recordInputStream.readShort();
        }
    }
}
