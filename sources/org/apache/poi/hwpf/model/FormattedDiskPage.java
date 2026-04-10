package org.apache.poi.hwpf.model;

import androidx.core.app.FrameMetricsAggregator;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public abstract class FormattedDiskPage {
    protected int _crun;
    protected byte[] _fkp;
    protected int _offset;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FormattedDiskPage() {
    }

    public int getEnd(int i10) {
        return LittleEndian.getInt(this._fkp, ((i10 + 1) * 4) + this._offset);
    }

    public abstract byte[] getGrpprl(int i10);

    public int getStart(int i10) {
        return LittleEndian.getInt(this._fkp, (i10 * 4) + this._offset);
    }

    public int size() {
        return this._crun;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FormattedDiskPage(byte[] bArr, int i10) {
        this._crun = LittleEndian.getUnsignedByte(bArr, i10 + FrameMetricsAggregator.EVERY_DURATION);
        this._fkp = bArr;
        this._offset = i10;
    }
}
