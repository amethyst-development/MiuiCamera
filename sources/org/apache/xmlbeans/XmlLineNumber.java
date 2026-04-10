package org.apache.xmlbeans;

import org.apache.xmlbeans.XmlCursor;

/* JADX INFO: loaded from: classes7.dex */
public class XmlLineNumber extends XmlCursor.XmlBookmark {
    private int _column;
    private int _line;
    private int _offset;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlLineNumber(int i10) {
        this(i10, -1, -1);
    }

    public int getColumn() {
        return this._column;
    }

    public int getLine() {
        return this._line;
    }

    public int getOffset() {
        return this._offset;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlLineNumber(int i10, int i11) {
        this(i10, i11, -1);
    }

    public XmlLineNumber(int i10, int i11, int i12) {
        super(false);
        this._line = i10;
        this._column = i11;
        this._offset = i12;
    }
}
