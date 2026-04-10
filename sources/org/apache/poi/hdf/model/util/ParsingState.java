package org.apache.poi.hdf.model.util;

import org.apache.poi.hdf.model.hdftypes.FormattedDiskPage;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class ParsingState {
    int _currentPageIndex = 0;
    int _currentPropIndex = 0;
    FormattedDiskPage _fkp;

    public ParsingState(int i10, FormattedDiskPage formattedDiskPage) {
        this._fkp = formattedDiskPage;
    }

    public int getCurrentPageIndex() {
        return this._currentPageIndex;
    }

    public int getCurrentPropIndex() {
        return this._currentPropIndex;
    }

    public FormattedDiskPage getFkp() {
        return this._fkp;
    }

    public void setState(int i10, FormattedDiskPage formattedDiskPage, int i11) {
        this._currentPageIndex = i10;
        this._fkp = formattedDiskPage;
        this._currentPropIndex = i11;
    }
}
