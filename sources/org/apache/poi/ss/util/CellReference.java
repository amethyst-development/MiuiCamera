package org.apache.poi.ss.util;

import A.Q;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.SheetNameFormatter;
import org.apache.poi.ss.usermodel.Cell;

/* JADX INFO: loaded from: classes7.dex */
public class CellReference {
    private static final char ABSOLUTE_REFERENCE_MARKER = '$';
    private static final char SHEET_NAME_DELIMITER = '!';
    private static final char SPECIAL_NAME_DELIMITER = '\'';
    private final int _colIndex;
    private final boolean _isColAbs;
    private final boolean _isRowAbs;
    private final int _rowIndex;
    private final String _sheetName;
    private static final Pattern CELL_REF_PATTERN = Pattern.compile("\\$?([A-Za-z]+)\\$?([0-9]+)");
    private static final Pattern COLUMN_REF_PATTERN = Pattern.compile("\\$?([A-Za-z]+)");
    private static final Pattern ROW_REF_PATTERN = Pattern.compile("\\$?([0-9]+)");
    private static final Pattern NAMED_RANGE_NAME_PATTERN = Pattern.compile("[_A-Za-z][_.A-Za-z0-9]*");

    public enum NameType {
        CELL,
        NAMED_RANGE,
        COLUMN,
        ROW,
        BAD_CELL_OR_NAMED_RANGE
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellReference(String str) {
        if (str.endsWith("#REF!")) {
            throw new IllegalArgumentException("Cell reference invalid: ".concat(str));
        }
        String[] strArrSeparateRefParts = separateRefParts(str);
        boolean z4 = false;
        this._sheetName = strArrSeparateRefParts[0];
        String strSubstring = strArrSeparateRefParts[1];
        boolean z7 = strSubstring.length() > 0 && strSubstring.charAt(0) == '$';
        this._isColAbs = z7;
        strSubstring = z7 ? strSubstring.substring(1) : strSubstring;
        if (strSubstring.length() == 0) {
            this._colIndex = -1;
        } else {
            this._colIndex = convertColStringToIndex(strSubstring);
        }
        String strSubstring2 = strArrSeparateRefParts[2];
        if (strSubstring2.length() > 0 && strSubstring2.charAt(0) == '$') {
            z4 = true;
        }
        this._isRowAbs = z4;
        strSubstring2 = z4 ? strSubstring2.substring(1) : strSubstring2;
        if (strSubstring2.length() == 0) {
            this._rowIndex = -1;
        } else {
            this._rowIndex = Integer.parseInt(strSubstring2) - 1;
        }
    }

    public static boolean cellReferenceIsWithinRange(String str, String str2, SpreadsheetVersion spreadsheetVersion) {
        if (isColumnWithnRange(str, spreadsheetVersion)) {
            return isRowWithnRange(str2, spreadsheetVersion);
        }
        return false;
    }

    public static NameType classifyCellReference(String str, SpreadsheetVersion spreadsheetVersion) {
        int length = str.length();
        if (length < 1) {
            throw new IllegalArgumentException("Empty string not allowed");
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '$' || cCharAt == '.' || cCharAt == '_' || Character.isLetter(cCharAt) || Character.isDigit(cCharAt)) {
            if (!Character.isDigit(str.charAt(length - 1))) {
                return validateNamedRangeName(str, spreadsheetVersion);
            }
            Matcher matcher = CELL_REF_PATTERN.matcher(str);
            return !matcher.matches() ? validateNamedRangeName(str, spreadsheetVersion) : cellReferenceIsWithinRange(matcher.group(1), matcher.group(2), spreadsheetVersion) ? NameType.CELL : str.indexOf(36) >= 0 ? NameType.BAD_CELL_OR_NAMED_RANGE : NameType.NAMED_RANGE;
        }
        throw new IllegalArgumentException("Invalid first char (" + cCharAt + ") of cell reference or named range.  Letter expected");
    }

    public static int convertColStringToIndex(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        int numericValue = 0;
        while (true) {
            if (length < 0) {
                break;
            }
            if (str.charAt(length) != '$') {
                numericValue += (Character.getNumericValue(r3) - 9) * ((int) Math.pow(26.0d, i10));
                i10++;
                length--;
            } else if (length != 0) {
                throw new IllegalArgumentException(Q.e("Bad col ref format '", str, "'"));
            }
        }
        return numericValue - 1;
    }

    public static String convertNumToColString(int i10) {
        int i11 = i10 + 1;
        String str = "";
        while (i11 > 0) {
            int i12 = i11 % 26;
            if (i12 == 0) {
                i12 = 26;
            }
            i11 = (i11 - i12) / 26;
            str = ((char) (i12 + 64)) + str;
        }
        return str;
    }

    public static boolean isColumnWithnRange(String str, SpreadsheetVersion spreadsheetVersion) {
        String lastColumnName = spreadsheetVersion.getLastColumnName();
        int length = lastColumnName.length();
        int length2 = str.length();
        if (length2 > length) {
            return false;
        }
        return length2 != length || str.toUpperCase().compareTo(lastColumnName) <= 0;
    }

    public static boolean isPartAbsolute(String str) {
        return str.charAt(0) == '$';
    }

    public static boolean isRowWithnRange(String str, SpreadsheetVersion spreadsheetVersion) {
        int i10 = Integer.parseInt(str);
        if (i10 >= 0) {
            return i10 != 0 && i10 <= spreadsheetVersion.getMaxRows();
        }
        throw new IllegalStateException(Q.e("Invalid rowStr '", str, "'."));
    }

    private static String parseSheetName(String str, int i10) {
        if (i10 < 0) {
            return null;
        }
        if (str.charAt(0) != '\'') {
            return str.substring(0, i10);
        }
        int i11 = i10 - 1;
        if (str.charAt(i11) != '\'') {
            throw new RuntimeException(Q.e("Mismatched quotes: (", str, ")"));
        }
        StringBuffer stringBuffer = new StringBuffer(i10);
        int i12 = 1;
        while (i12 < i11) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '\'') {
                if (i12 < i11) {
                    i12++;
                    if (str.charAt(i12) == '\'') {
                        stringBuffer.append(cCharAt);
                    }
                }
                throw new RuntimeException(Q.e("Bad sheet name quote escaping: (", str, ")"));
            }
            stringBuffer.append(cCharAt);
            i12++;
        }
        return stringBuffer.toString();
    }

    private static String[] separateRefParts(String str) {
        int iLastIndexOf = str.lastIndexOf(33);
        String sheetName = parseSheetName(str, iLastIndexOf);
        int i10 = iLastIndexOf + 1;
        int length = str.length();
        int i11 = str.charAt(i10) == '$' ? iLastIndexOf + 2 : i10;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (Character.isDigit(cCharAt) || cCharAt == '$') {
                break;
            }
            i11++;
        }
        return new String[]{sheetName, str.substring(i10, i11), str.substring(i11)};
    }

    private static NameType validateNamedRangeName(String str, SpreadsheetVersion spreadsheetVersion) {
        Matcher matcher = COLUMN_REF_PATTERN.matcher(str);
        if (matcher.matches() && isColumnWithnRange(matcher.group(1), spreadsheetVersion)) {
            return NameType.COLUMN;
        }
        Matcher matcher2 = ROW_REF_PATTERN.matcher(str);
        return (matcher2.matches() && isRowWithnRange(matcher2.group(1), spreadsheetVersion)) ? NameType.ROW : !NAMED_RANGE_NAME_PATTERN.matcher(str).matches() ? NameType.BAD_CELL_OR_NAMED_RANGE : NameType.NAMED_RANGE;
    }

    public void appendCellReference(StringBuffer stringBuffer) {
        if (this._colIndex != -1) {
            if (this._isColAbs) {
                stringBuffer.append(ABSOLUTE_REFERENCE_MARKER);
            }
            stringBuffer.append(convertNumToColString(this._colIndex));
        }
        if (this._rowIndex != -1) {
            if (this._isRowAbs) {
                stringBuffer.append(ABSOLUTE_REFERENCE_MARKER);
            }
            stringBuffer.append(this._rowIndex + 1);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CellReference)) {
            return false;
        }
        CellReference cellReference = (CellReference) obj;
        if (this._rowIndex != cellReference._rowIndex || this._colIndex != cellReference._colIndex) {
            return false;
        }
        boolean z4 = this._isRowAbs;
        boolean z7 = cellReference._isColAbs;
        return z4 == z7 && this._isColAbs == z7;
    }

    public String formatAsString() {
        StringBuffer stringBuffer = new StringBuffer(32);
        String str = this._sheetName;
        if (str != null) {
            SheetNameFormatter.appendFormat(stringBuffer, str);
            stringBuffer.append(SHEET_NAME_DELIMITER);
        }
        appendCellReference(stringBuffer);
        return stringBuffer.toString();
    }

    public String[] getCellRefParts() {
        return new String[]{this._sheetName, Integer.toString(this._rowIndex + 1), convertNumToColString(this._colIndex)};
    }

    public short getCol() {
        return (short) this._colIndex;
    }

    public int getRow() {
        return this._rowIndex;
    }

    public String getSheetName() {
        return this._sheetName;
    }

    public boolean isColAbsolute() {
        return this._isColAbs;
    }

    public boolean isRowAbsolute() {
        return this._isRowAbs;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(getClass().getName());
        stringBuffer.append(" [");
        stringBuffer.append(formatAsString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public CellReference(int i10, int i11) {
        this(i10, i11, false, false);
    }

    public CellReference(int i10, short s9) {
        this(i10, s9 & 65535, false, false);
    }

    public CellReference(Cell cell) {
        this(cell.getRowIndex(), cell.getColumnIndex(), false, false);
    }

    public CellReference(int i10, int i11, boolean z4, boolean z7) {
        this(null, i10, i11, z4, z7);
    }

    public CellReference(String str, int i10, int i11, boolean z4, boolean z7) {
        if (i10 < -1) {
            throw new IllegalArgumentException("row index may not be negative");
        }
        if (i11 >= -1) {
            this._sheetName = str;
            this._rowIndex = i10;
            this._colIndex = i11;
            this._isRowAbs = z4;
            this._isColAbs = z7;
            return;
        }
        throw new IllegalArgumentException("column index may not be negative");
    }
}
