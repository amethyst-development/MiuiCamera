package org.apache.poi.xssf.streaming;

import A.C0644w3;
import A.W;
import K2.j;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.apache.poi.ss.formula.FormulaParseException;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaError;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFHyperlink;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class SXSSFCell implements Cell {
    Property _firstProperty;
    SXSSFRow _row;
    CellStyle _style;
    Value _value;

    public static class BlankValue implements Value {
        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 3;
        }
    }

    public static class BooleanFormulaValue extends FormulaValue {
        boolean _preEvaluatedValue;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.FormulaValue
        public int getFormulaType() {
            return 4;
        }

        public boolean getPreEvaluatedValue() {
            return this._preEvaluatedValue;
        }

        public void setPreEvaluatedValue(boolean z4) {
            this._preEvaluatedValue = z4;
        }
    }

    public static class BooleanValue implements Value {
        boolean _value;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 4;
        }

        public boolean getValue() {
            return this._value;
        }

        public void setValue(boolean z4) {
            this._value = z4;
        }
    }

    public static class CommentProperty extends Property {
        public CommentProperty(Object obj) {
            super(obj);
        }

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Property
        public int getType() {
            return 1;
        }
    }

    public static class ErrorFormulaValue extends FormulaValue {
        byte _preEvaluatedValue;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.FormulaValue
        public int getFormulaType() {
            return 5;
        }

        public byte getPreEvaluatedValue() {
            return this._preEvaluatedValue;
        }

        public void setPreEvaluatedValue(byte b) {
            this._preEvaluatedValue = b;
        }
    }

    public static class ErrorValue implements Value {
        byte _value;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 5;
        }

        public byte getValue() {
            return this._value;
        }

        public void setValue(byte b) {
            this._value = b;
        }
    }

    public static abstract class FormulaValue implements Value {
        String _value;

        public abstract int getFormulaType();

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 2;
        }

        public String getValue() {
            return this._value;
        }

        public void setValue(String str) {
            this._value = str;
        }
    }

    public static class HyperlinkProperty extends Property {
        public HyperlinkProperty(Object obj) {
            super(obj);
        }

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Property
        public int getType() {
            return 2;
        }
    }

    public static class NumericFormulaValue extends FormulaValue {
        double _preEvaluatedValue;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.FormulaValue
        public int getFormulaType() {
            return 0;
        }

        public double getPreEvaluatedValue() {
            return this._preEvaluatedValue;
        }

        public void setPreEvaluatedValue(double d) {
            this._preEvaluatedValue = d;
        }
    }

    public static class NumericValue implements Value {
        double _value;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 0;
        }

        public double getValue() {
            return this._value;
        }

        public void setValue(double d) {
            this._value = d;
        }
    }

    public static class PlainStringValue extends StringValue {
        String _value;

        public String getValue() {
            return this._value;
        }

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.StringValue
        public boolean isRichText() {
            return false;
        }

        public void setValue(String str) {
            this._value = str;
        }
    }

    public static abstract class Property {
        static final int COMMENT = 1;
        static final int HYPERLINK = 2;
        Property _next;
        Object _value;

        public Property(Object obj) {
            this._value = obj;
        }

        public abstract int getType();

        public Object getValue() {
            return this._value;
        }

        public void setValue(Object obj) {
            this._value = obj;
        }
    }

    public static class RichTextValue extends StringValue {
        RichTextString _value;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.StringValue, org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 1;
        }

        public RichTextString getValue() {
            return this._value;
        }

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.StringValue
        public boolean isRichText() {
            return true;
        }

        public void setValue(RichTextString richTextString) {
            this._value = richTextString;
        }
    }

    public static class StringFormulaValue extends FormulaValue {
        String _preEvaluatedValue;

        @Override // org.apache.poi.xssf.streaming.SXSSFCell.FormulaValue
        public int getFormulaType() {
            return 1;
        }

        public String getPreEvaluatedValue() {
            return this._preEvaluatedValue;
        }

        public void setPreEvaluatedValue(String str) {
            this._preEvaluatedValue = str;
        }
    }

    public static abstract class StringValue implements Value {
        @Override // org.apache.poi.xssf.streaming.SXSSFCell.Value
        public int getType() {
            return 1;
        }

        public abstract boolean isRichText();
    }

    public interface Value {
        int getType();
    }

    public SXSSFCell(SXSSFRow sXSSFRow, int i10) {
        this._row = sXSSFRow;
        setType(i10);
    }

    private boolean convertCellValueToBoolean() {
        int cellType = getCellType();
        if (cellType == 2) {
            cellType = getCachedFormulaResultType();
        }
        if (cellType == 0) {
            return getNumericCellValue() != 0.0d;
        }
        if (cellType == 1) {
            return Boolean.parseBoolean(getStringCellValue());
        }
        if (cellType != 3) {
            if (cellType == 4) {
                return getBooleanCellValue();
            }
            if (cellType != 5) {
                throw new RuntimeException(j.g(cellType, "Unexpected cell type (", ")"));
            }
        }
        return false;
    }

    private String convertCellValueToString() {
        int cellType = getCellType();
        if (cellType != 0) {
            if (cellType == 1) {
                return getStringCellValue();
            }
            if (cellType == 2 || cellType == 3) {
                return "";
            }
            if (cellType == 4) {
                return getBooleanCellValue() ? "TRUE" : "FALSE";
            }
            if (cellType != 5) {
                throw new IllegalStateException(j.g(cellType, "Unexpected cell type (", ")"));
            }
        }
        return FormulaError.forInt(getErrorCellValue()).getString();
    }

    private static String getCellTypeName(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? j.g(i10, "#unknown cell type (", ")#") : IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR : "boolean" : "blank" : "formula" : "text" : "numeric";
    }

    private static RuntimeException typeMismatch(int i10, int i11, boolean z4) {
        StringBuilder sb2 = new StringBuilder("Cannot get a ");
        sb2.append(getCellTypeName(i10));
        sb2.append(" value from a ");
        sb2.append(getCellTypeName(i11));
        sb2.append(" ");
        return new IllegalStateException(W.h(sb2, z4 ? "formula " : "", "cell"));
    }

    public int computeTypeFromFormula(String str) {
        return 0;
    }

    public void ensureFormulaType(int i10) {
        if (this._value.getType() == 2 && ((FormulaValue) this._value).getFormulaType() == i10) {
            return;
        }
        setFormulaType(i10);
    }

    public void ensurePlainStringType() {
        if (this._value.getType() != 1 || ((StringValue) this._value).isRichText()) {
            this._value = new PlainStringValue();
        }
    }

    public void ensureRichTextStringType() {
        if (this._value.getType() == 1 && ((StringValue) this._value).isRichText()) {
            return;
        }
        this._value = new RichTextValue();
    }

    public void ensureType(int i10) {
        if (this._value.getType() != i10) {
            setType(i10);
        }
    }

    public void ensureTypeOrFormulaType(int i10) {
        if (this._value.getType() == i10) {
            if (i10 == 1 && ((StringValue) this._value).isRichText()) {
                setType(1);
                return;
            }
            return;
        }
        if (this._value.getType() != 2) {
            setType(i10);
        } else {
            if (((FormulaValue) this._value).getFormulaType() == i10) {
                return;
            }
            setFormulaType(i10);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public CellRangeAddress getArrayFormulaRange() {
        return null;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public boolean getBooleanCellValue() {
        int cellType = getCellType();
        if (cellType == 2) {
            if (((FormulaValue) this._value).getFormulaType() == 4) {
                return ((BooleanFormulaValue) this._value).getPreEvaluatedValue();
            }
            throw typeMismatch(4, 2, false);
        }
        if (cellType == 3) {
            return false;
        }
        if (cellType == 4) {
            return ((BooleanValue) this._value).getValue();
        }
        throw typeMismatch(4, cellType, false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getCachedFormulaResultType() {
        if (this._value.getType() == 2) {
            return ((FormulaValue) this._value).getFormulaType();
        }
        throw new IllegalStateException("Only formula cells have cached results");
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Comment getCellComment() {
        return (Comment) getPropertyValue(1);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public String getCellFormula() {
        if (this._value.getType() == 2) {
            return ((FormulaValue) this._value).getValue();
        }
        throw typeMismatch(2, this._value.getType(), false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public CellStyle getCellStyle() {
        CellStyle cellStyle = this._style;
        return cellStyle == null ? ((SXSSFWorkbook) getRow().getSheet().getWorkbook()).getCellStyleAt((short) 0) : cellStyle;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getCellType() {
        return this._value.getType();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getColumnIndex() {
        return this._row.getCellIndex(this);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Date getDateCellValue() {
        if (getCellType() == 3) {
            return null;
        }
        return DateUtil.getJavaDate(getNumericCellValue(), false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public byte getErrorCellValue() {
        int cellType = getCellType();
        if (cellType == 2) {
            if (((FormulaValue) this._value).getFormulaType() == 5) {
                return ((ErrorFormulaValue) this._value).getPreEvaluatedValue();
            }
            throw typeMismatch(5, 2, false);
        }
        if (cellType == 3) {
            return (byte) 0;
        }
        if (cellType == 5) {
            return ((ErrorValue) this._value).getValue();
        }
        throw typeMismatch(5, cellType, false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Hyperlink getHyperlink() {
        return (Hyperlink) getPropertyValue(2);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public double getNumericCellValue() {
        int cellType = getCellType();
        if (cellType == 0) {
            return ((NumericValue) this._value).getValue();
        }
        if (cellType != 2) {
            if (cellType == 3) {
                return 0.0d;
            }
            throw typeMismatch(0, cellType, false);
        }
        if (((FormulaValue) this._value).getFormulaType() == 0) {
            return ((NumericFormulaValue) this._value).getPreEvaluatedValue();
        }
        throw typeMismatch(0, 2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object getPropertyValue(int i10) {
        return getPropertyValue(i10, null);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public RichTextString getRichStringCellValue() {
        int cellType = getCellType();
        if (getCellType() != 1) {
            throw typeMismatch(1, cellType, false);
        }
        if (((StringValue) this._value).isRichText()) {
            return ((RichTextValue) this._value).getValue();
        }
        return getSheet().getWorkbook().getCreationHelper().createRichTextString(getStringCellValue());
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Row getRow() {
        return this._row;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getRowIndex() {
        return this._row.getRowNum();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Sheet getSheet() {
        return this._row.getSheet();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public String getStringCellValue() {
        int cellType = getCellType();
        if (cellType == 1) {
            return ((StringValue) this._value).isRichText() ? ((RichTextValue) this._value).getValue().getString() : ((PlainStringValue) this._value).getValue();
        }
        if (cellType != 2) {
            if (cellType == 3) {
                return "";
            }
            throw typeMismatch(1, cellType, false);
        }
        if (((FormulaValue) this._value).getFormulaType() == 1) {
            return ((StringFormulaValue) this._value).getPreEvaluatedValue();
        }
        throw typeMismatch(1, 2, false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public boolean isPartOfArrayFormulaGroup() {
        return false;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void removeCellComment() {
        removeProperty(1);
    }

    public void removeProperty(int i10) {
        Property property = this._firstProperty;
        Property property2 = null;
        while (property != null && property.getType() != i10) {
            property2 = property;
            property = property._next;
        }
        if (property != null) {
            if (property2 != null) {
                property2._next = property._next;
            } else {
                this._firstProperty = property._next;
            }
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setAsActiveCell() {
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellComment(Comment comment) {
        setProperty(1, comment);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellErrorValue(byte b) {
        ensureType(5);
        if (this._value.getType() == 2) {
            ((ErrorFormulaValue) this._value).setPreEvaluatedValue(b);
        } else {
            ((ErrorValue) this._value).setValue(b);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellFormula(String str) throws FormulaParseException {
        if (str == null) {
            setType(3);
        } else {
            ensureFormulaType(computeTypeFromFormula(str));
            ((FormulaValue) this._value).setValue(str);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellStyle(CellStyle cellStyle) {
        this._style = cellStyle;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellType(int i10) {
        ensureType(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(double d) {
        if (Double.isInfinite(d)) {
            setCellErrorValue(FormulaError.DIV0.getCode());
            return;
        }
        if (Double.isNaN(d)) {
            setCellErrorValue(FormulaError.NUM.getCode());
            return;
        }
        ensureTypeOrFormulaType(0);
        if (this._value.getType() == 2) {
            ((NumericFormulaValue) this._value).setPreEvaluatedValue(d);
        } else {
            ((NumericValue) this._value).setValue(d);
        }
    }

    public void setFormulaType(int i10) {
        if (i10 == 0) {
            this._value = new NumericFormulaValue();
            return;
        }
        if (i10 == 1) {
            this._value = new StringFormulaValue();
        } else if (i10 == 4) {
            this._value = new BooleanFormulaValue();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(C0644w3.i("Illegal type ", i10));
            }
            this._value = new ErrorFormulaValue();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setHyperlink(Hyperlink hyperlink) {
        setProperty(2, hyperlink);
        XSSFHyperlink xSSFHyperlink = (XSSFHyperlink) hyperlink;
        xSSFHyperlink.getCTHyperlink().setRef(new CellReference(getRowIndex(), getColumnIndex()).formatAsString());
        ((SXSSFSheet) getSheet())._sh.addHyperlink(xSSFHyperlink);
    }

    public void setProperty(int i10, Object obj) {
        Property commentProperty = this._firstProperty;
        Property property = null;
        while (commentProperty != null && commentProperty.getType() != i10) {
            property = commentProperty;
            commentProperty = commentProperty._next;
        }
        if (commentProperty != null) {
            commentProperty.setValue(obj);
            return;
        }
        if (i10 == 1) {
            commentProperty = new CommentProperty(obj);
        } else if (i10 == 2) {
            commentProperty = new HyperlinkProperty(obj);
        }
        if (property != null) {
            property._next = commentProperty;
        } else {
            this._firstProperty = commentProperty;
        }
    }

    public void setType(int i10) {
        if (i10 == 0) {
            this._value = new NumericValue();
            return;
        }
        if (i10 == 1) {
            PlainStringValue plainStringValue = new PlainStringValue();
            if (this._value != null) {
                plainStringValue.setValue(convertCellValueToString());
            }
            this._value = plainStringValue;
            return;
        }
        if (i10 == 2) {
            this._value = new NumericFormulaValue();
            return;
        }
        if (i10 == 3) {
            this._value = new BlankValue();
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new IllegalArgumentException(C0644w3.i("Illegal type ", i10));
            }
            this._value = new ErrorValue();
        } else {
            BooleanValue booleanValue = new BooleanValue();
            if (this._value != null) {
                booleanValue.setValue(convertCellValueToBoolean());
            }
            this._value = booleanValue;
        }
    }

    public String toString() {
        int cellType = getCellType();
        if (cellType == 0) {
            if (DateUtil.isCellDateFormatted(this)) {
                return new SimpleDateFormat("dd-MMM-yyyy").format(getDateCellValue());
            }
            return getNumericCellValue() + "";
        }
        if (cellType == 1) {
            return getRichStringCellValue().toString();
        }
        if (cellType == 2) {
            return getCellFormula();
        }
        if (cellType == 3) {
            return "";
        }
        if (cellType == 4) {
            return getBooleanCellValue() ? "TRUE" : "FALSE";
        }
        if (cellType == 5) {
            return ErrorEval.getText(getErrorCellValue());
        }
        return "Unknown Cell Type: " + getCellType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Object getPropertyValue(int i10, String str) {
        Property property = this._firstProperty;
        while (property != null && property.getType() != i10) {
            property = property._next;
        }
        return property == null ? str : property.getValue();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(Date date) {
        setCellValue(DateUtil.getExcelDate(date, false));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(Calendar calendar) {
        setCellValue(DateUtil.getExcelDate(calendar, false));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(RichTextString richTextString) {
        ensureRichTextStringType();
        ((RichTextValue) this._value).setValue(richTextString);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(String str) {
        ensureTypeOrFormulaType(1);
        if (this._value.getType() == 2) {
            ((StringFormulaValue) this._value).setPreEvaluatedValue(str);
        } else {
            ((PlainStringValue) this._value).setValue(str);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(boolean z4) {
        ensureTypeOrFormulaType(4);
        if (this._value.getType() == 2) {
            ((BooleanFormulaValue) this._value).setPreEvaluatedValue(z4);
        } else {
            ((BooleanValue) this._value).setValue(z4);
        }
    }
}
