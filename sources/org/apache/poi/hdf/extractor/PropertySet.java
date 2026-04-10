package org.apache.poi.hdf.extractor;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class PropertySet {
    private int _dir;
    private String _name;
    private int _next;
    private int _num;
    private int _previous;
    private int _sb;
    private int _size;
    private int _type;

    public PropertySet(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this._name = str;
        this._type = i10;
        this._previous = i11;
        this._next = i12;
        this._dir = i13;
        this._sb = i14;
        this._size = i15;
        this._num = i16;
    }

    public int getSize() {
        return this._size;
    }

    public int getStartBlock() {
        return this._sb;
    }
}
