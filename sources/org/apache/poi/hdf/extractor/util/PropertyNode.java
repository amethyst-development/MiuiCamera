package org.apache.poi.hdf.extractor.util;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class PropertyNode implements Comparable {
    private int _fcEnd;
    private int _fcStart;
    private byte[] _grpprl;

    public PropertyNode(int i10, int i11, byte[] bArr) {
        this._fcStart = i10;
        this._fcEnd = i11;
        this._grpprl = bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        int start = ((PropertyNode) obj).getStart();
        int i10 = this._fcStart;
        if (i10 == start) {
            return 0;
        }
        return i10 < start ? -1 : 1;
    }

    public int getEnd() {
        return this._fcEnd;
    }

    public byte[] getGrpprl() {
        return this._grpprl;
    }

    public int getStart() {
        return this._fcStart;
    }
}
