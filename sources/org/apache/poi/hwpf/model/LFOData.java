package org.apache.poi.hwpf.model;

import java.io.IOException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class LFOData {
    private int _cp;
    private ListFormatOverrideLevel[] _rgLfoLvl;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LFOData() {
        this._cp = 0;
        this._rgLfoLvl = new ListFormatOverrideLevel[0];
    }

    public int getCp() {
        return this._cp;
    }

    public ListFormatOverrideLevel[] getRgLfoLvl() {
        return this._rgLfoLvl;
    }

    public int getSizeInBytes() {
        int sizeInBytes = 4;
        for (ListFormatOverrideLevel listFormatOverrideLevel : this._rgLfoLvl) {
            sizeInBytes += listFormatOverrideLevel.getSizeInBytes();
        }
        return sizeInBytes;
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        LittleEndian.putInt(this._cp, hWPFOutputStream);
        for (ListFormatOverrideLevel listFormatOverrideLevel : this._rgLfoLvl) {
            hWPFOutputStream.write(listFormatOverrideLevel.toByteArray());
        }
    }

    public LFOData(byte[] bArr, int i10, int i11) {
        this._cp = LittleEndian.getInt(bArr, i10);
        int sizeInBytes = i10 + 4;
        this._rgLfoLvl = new ListFormatOverrideLevel[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this._rgLfoLvl[i12] = new ListFormatOverrideLevel(bArr, sizeInBytes);
            sizeInBytes += this._rgLfoLvl[i12].getSizeInBytes();
        }
    }
}
