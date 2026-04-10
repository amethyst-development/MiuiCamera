package org.apache.poi.hwpf.sprm;

import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class SprmIterator {
    private byte[] _grpprl;
    int _offset;

    public SprmIterator(byte[] bArr, int i10) {
        this._grpprl = bArr;
        this._offset = i10;
    }

    public boolean hasNext() {
        return this._offset < this._grpprl.length - 1;
    }

    public SprmOperation next() {
        SprmOperation sprmOperation = new SprmOperation(this._grpprl, this._offset);
        this._offset = sprmOperation.size() + this._offset;
        return sprmOperation;
    }
}
