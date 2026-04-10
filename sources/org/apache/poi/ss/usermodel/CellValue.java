package org.apache.poi.ss.usermodel;

import A.C0542c0;
import androidx.appcompat.widget.a;
import org.apache.poi.ss.formula.eval.ErrorEval;

/* JADX INFO: loaded from: classes7.dex */
public final class CellValue {
    private final boolean _booleanValue;
    private final int _cellType;
    private final int _errorCode;
    private final double _numberValue;
    private final String _textValue;
    public static final CellValue TRUE = new CellValue(4, 0.0d, true, null, 0);
    public static final CellValue FALSE = new CellValue(4, 0.0d, false, null, 0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private CellValue(int i10, double d, boolean z4, String str, int i11) {
        this._cellType = i10;
        this._numberValue = d;
        this._booleanValue = z4;
        this._textValue = str;
        this._errorCode = i11;
    }

    public static CellValue getError(int i10) {
        return new CellValue(5, 0.0d, false, null, i10);
    }

    public static CellValue valueOf(boolean z4) {
        return z4 ? TRUE : FALSE;
    }

    public String formatAsString() {
        int i10 = this._cellType;
        return i10 != 0 ? i10 != 1 ? i10 != 4 ? i10 != 5 ? C0542c0.k(new StringBuilder("<error unexpected cell type "), ">", this._cellType) : ErrorEval.getText(this._errorCode) : this._booleanValue ? "TRUE" : "FALSE" : a.h(new StringBuilder("\""), this._textValue, '\"') : String.valueOf(this._numberValue);
    }

    public boolean getBooleanValue() {
        return this._booleanValue;
    }

    public int getCellType() {
        return this._cellType;
    }

    public byte getErrorValue() {
        return (byte) this._errorCode;
    }

    public double getNumberValue() {
        return this._numberValue;
    }

    public String getStringValue() {
        return this._textValue;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(CellValue.class.getName());
        stringBuffer.append(" [");
        stringBuffer.append(formatAsString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public CellValue(double d) {
        this(0, d, false, null, 0);
    }

    public CellValue(String str) {
        this(1, 0.0d, false, str, 0);
    }
}
