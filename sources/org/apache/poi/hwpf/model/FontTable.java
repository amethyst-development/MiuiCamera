package org.apache.poi.hwpf.model;

import java.io.IOException;
import org.apache.poi.hwpf.model.io.HWPFFileSystem;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class FontTable {
    private static final POILogger _logger = POILogFactory.getLogger(FontTable.class);
    private short _extraDataSz;
    private Ffn[] _fontNames;
    private short _stringCount;
    private int fcSttbfffn;
    private int lcbSttbfffn;

    public FontTable(byte[] bArr, int i10, int i11) {
        this._fontNames = null;
        this.lcbSttbfffn = i11;
        this.fcSttbfffn = i10;
        this._stringCount = LittleEndian.getShort(bArr, i10);
        this._extraDataSz = LittleEndian.getShort(bArr, i10 + 2);
        int size = i10 + 4;
        this._fontNames = new Ffn[this._stringCount];
        for (int i12 = 0; i12 < this._stringCount; i12++) {
            this._fontNames[i12] = new Ffn(bArr, size);
            size += this._fontNames[i12].getSize();
        }
    }

    public boolean equals(Object obj) {
        FontTable fontTable = (FontTable) obj;
        if (fontTable.getStringCount() != this._stringCount || fontTable.getExtraDataSz() != this._extraDataSz) {
            return false;
        }
        Ffn[] fontNames = fontTable.getFontNames();
        boolean z4 = true;
        for (int i10 = 0; i10 < this._stringCount; i10++) {
            if (!this._fontNames[i10].equals(fontNames[i10])) {
                z4 = false;
            }
        }
        return z4;
    }

    public String getAltFont(int i10) {
        if (i10 < this._stringCount) {
            return this._fontNames[i10].getAltFontName();
        }
        _logger.log(3, "Mismatch in chpFtc with stringCount");
        return null;
    }

    public short getExtraDataSz() {
        return this._extraDataSz;
    }

    public Ffn[] getFontNames() {
        return this._fontNames;
    }

    public String getMainFont(int i10) {
        if (i10 < this._stringCount) {
            return this._fontNames[i10].getMainFontName();
        }
        _logger.log(3, "Mismatch in chpFtc with stringCount");
        return null;
    }

    public int getSize() {
        return this.lcbSttbfffn;
    }

    public short getStringCount() {
        return this._stringCount;
    }

    public void setStringCount(short s9) {
        this._stringCount = s9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem) throws IOException {
        writeTo(hWPFFileSystem.getStream("1Table"));
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, this._stringCount);
        hWPFOutputStream.write(bArr);
        LittleEndian.putShort(bArr, this._extraDataSz);
        hWPFOutputStream.write(bArr);
        int i10 = 0;
        while (true) {
            Ffn[] ffnArr = this._fontNames;
            if (i10 >= ffnArr.length) {
                return;
            }
            hWPFOutputStream.write(ffnArr[i10].toByteArray());
            i10++;
        }
    }
}
