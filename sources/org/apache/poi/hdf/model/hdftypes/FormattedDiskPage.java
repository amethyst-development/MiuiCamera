package org.apache.poi.hdf.model.hdftypes;

import androidx.core.app.FrameMetricsAggregator;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class FormattedDiskPage {
    protected int _crun;
    protected byte[] _fkp;

    public FormattedDiskPage(byte[] bArr) {
        this._crun = LittleEndian.getUnsignedByte(bArr, FrameMetricsAggregator.EVERY_DURATION);
        this._fkp = bArr;
    }

    public int getEnd(int i10) {
        return LittleEndian.getInt(this._fkp, (i10 + 1) * 4);
    }

    public abstract byte[] getGrpprl(int i10);

    public int getStart(int i10) {
        return LittleEndian.getInt(this._fkp, i10 * 4);
    }

    public int size() {
        return this._crun;
    }
}
