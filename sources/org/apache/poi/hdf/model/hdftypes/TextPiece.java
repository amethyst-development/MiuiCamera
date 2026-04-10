package org.apache.poi.hdf.model.hdftypes;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class TextPiece extends PropertyNode implements Comparable {
    private int _length;
    private boolean _usesUnicode;

    public TextPiece(int i10, int i11, boolean z4) {
        super(i10, i10 + i11, null);
        this._usesUnicode = z4;
        this._length = i11;
    }

    public boolean usesUnicode() {
        return this._usesUnicode;
    }
}
