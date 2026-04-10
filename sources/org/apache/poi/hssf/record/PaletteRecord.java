package org.apache.poi.hssf.record;

import A.S;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class PaletteRecord extends StandardRecord {
    public static final short FIRST_COLOR_INDEX = 8;
    public static final byte STANDARD_PALETTE_SIZE = 56;
    public static final short sid = 146;
    private final List<PColor> _colors;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PaletteRecord() {
        PColor[] pColorArrCreateDefaultPalette = createDefaultPalette();
        this._colors = new ArrayList(pColorArrCreateDefaultPalette.length);
        for (PColor pColor : pColorArrCreateDefaultPalette) {
            this._colors.add(pColor);
        }
    }

    private static PColor[] createDefaultPalette() {
        return new PColor[]{pc(0, 0, 0), pc(255, 255, 255), pc(255, 0, 0), pc(0, 255, 0), pc(0, 0, 255), pc(255, 255, 0), pc(255, 0, 255), pc(0, 255, 255), pc(128, 0, 0), pc(0, 128, 0), pc(0, 0, 128), pc(128, 128, 0), pc(128, 0, 128), pc(0, 128, 128), pc(192, 192, 192), pc(128, 128, 128), pc(153, 153, 255), pc(153, 51, 102), pc(255, 255, 204), pc(204, 255, 255), pc(102, 0, 102), pc(255, 128, 128), pc(0, 102, 204), pc(204, 204, 255), pc(0, 0, 128), pc(255, 0, 255), pc(255, 255, 0), pc(0, 255, 255), pc(128, 0, 128), pc(128, 0, 0), pc(0, 128, 128), pc(0, 0, 255), pc(0, 204, 255), pc(204, 255, 255), pc(204, 255, 204), pc(255, 255, 153), pc(153, 204, 255), pc(255, 153, 204), pc(204, 153, 255), pc(255, 204, 153), pc(51, 102, 255), pc(51, 204, 204), pc(153, 204, 0), pc(255, 204, 0), pc(255, 153, 0), pc(255, 102, 0), pc(102, 102, 153), pc(150, 150, 150), pc(0, 51, 102), pc(51, 153, 102), pc(0, 51, 0), pc(51, 51, 0), pc(153, 51, 0), pc(153, 51, 102), pc(51, 51, 153), pc(51, 51, 51)};
    }

    private static PColor pc(int i10, int i11, int i12) {
        return new PColor(i10, i11, i12);
    }

    public byte[] getColor(int i10) {
        int i11 = i10 - 8;
        if (i11 < 0 || i11 >= this._colors.size()) {
            return null;
        }
        return this._colors.get(i11).getTriplet();
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        return S.c(4, 2, this._colors);
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 146;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this._colors.size());
        for (int i10 = 0; i10 < this._colors.size(); i10++) {
            this._colors.get(i10).serialize(littleEndianOutput);
        }
    }

    public void setColor(short s9, byte b, byte b4, byte b10) {
        int i10 = s9 - 8;
        if (i10 < 0 || i10 >= 56) {
            return;
        }
        while (this._colors.size() <= i10) {
            this._colors.add(new PColor(0, 0, 0));
        }
        this._colors.set(i10, new PColor(b, b4, b10));
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[PALETTE]\n  numcolors     = ");
        stringBuffer.append(this._colors.size());
        stringBuffer.append('\n');
        for (int i10 = 0; i10 < this._colors.size(); i10++) {
            PColor pColor = this._colors.get(i10);
            stringBuffer.append("* colornum      = ");
            stringBuffer.append(i10);
            stringBuffer.append('\n');
            stringBuffer.append(pColor.toString());
            stringBuffer.append("/*colornum      = ");
            stringBuffer.append(i10);
            stringBuffer.append('\n');
        }
        stringBuffer.append("[/PALETTE]\n");
        return stringBuffer.toString();
    }

    public static final class PColor {
        public static final short ENCODED_SIZE = 4;
        private int _blue;
        private int _green;
        private int _red;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public PColor(int i10, int i11, int i12) {
            this._red = i10;
            this._green = i11;
            this._blue = i12;
        }

        public byte[] getTriplet() {
            return new byte[]{(byte) this._red, (byte) this._green, (byte) this._blue};
        }

        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeByte(this._red);
            littleEndianOutput.writeByte(this._green);
            littleEndianOutput.writeByte(this._blue);
            littleEndianOutput.writeByte(0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("  red   = ");
            stringBuffer.append(this._red & 255);
            stringBuffer.append("\n  green = ");
            stringBuffer.append(this._green & 255);
            stringBuffer.append("\n  blue  = ");
            stringBuffer.append(this._blue & 255);
            stringBuffer.append('\n');
            return stringBuffer.toString();
        }

        public PColor(RecordInputStream recordInputStream) {
            this._red = recordInputStream.readByte();
            this._green = recordInputStream.readByte();
            this._blue = recordInputStream.readByte();
            recordInputStream.readByte();
        }
    }

    public PaletteRecord(RecordInputStream recordInputStream) {
        short s9 = recordInputStream.readShort();
        this._colors = new ArrayList(s9);
        for (int i10 = 0; i10 < s9; i10++) {
            this._colors.add(new PColor(recordInputStream));
        }
    }
}
