package org.apache.poi.hdf.model.hdftypes;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class HeaderFooter {
    public static final int FOOTER_EVEN = 3;
    public static final int FOOTER_FIRST = 6;
    public static final int FOOTER_ODD = 4;
    public static final int HEADER_EVEN = 1;
    public static final int HEADER_FIRST = 5;
    public static final int HEADER_ODD = 2;
    private int _end;
    private int _start;
    private int _type;

    public HeaderFooter(int i10, int i11, int i12) {
        this._type = i10;
        this._start = i11;
        this._end = i12;
    }

    public int getEnd() {
        return this._end;
    }

    public int getStart() {
        return this._start;
    }

    public boolean isEmpty() {
        return this._start - this._end == 0;
    }
}
