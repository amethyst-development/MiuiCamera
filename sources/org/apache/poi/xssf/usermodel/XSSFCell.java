package org.apache.poi.xssf.usermodel;

import A.C0644w3;
import A.Q;
import A.W;
import K2.j;
import Mf.f;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.FormulaParser;
import org.apache.poi.ss.formula.FormulaRenderer;
import org.apache.poi.ss.formula.SharedFormula;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaError;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.SharedStringsTable;
import org.apache.poi.xssf.model.StylesTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellFormulaType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellType;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFCell implements Cell {
    private static final String FALSE_AS_STRING = "0";
    private static final String TRUE_AS_STRING = "1";
    private final CTCell _cell;
    private int _cellNum;
    private final XSSFRow _row;
    private SharedStringsTable _sharedStringSource;
    private StylesTable _stylesSource;

    public XSSFCell(XSSFRow xSSFRow, CTCell cTCell) {
        this._cell = cTCell;
        this._row = xSSFRow;
        if (cTCell.getR() != null) {
            this._cellNum = new CellReference(cTCell.getR()).getCol();
        }
        this._sharedStringSource = xSSFRow.getSheet().getWorkbook().getSharedStringSource();
        this._stylesSource = xSSFRow.getSheet().getWorkbook().getStylesSource();
    }

    private static void checkBounds(int i10) {
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL2007;
        int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
        if (i10 < 0 || i10 > lastColumnIndex) {
            StringBuilder sbG = f.g(i10, "Invalid column index (", ").  Allowable column range for ");
            sbG.append(spreadsheetVersion.name());
            sbG.append(" is (0..");
            sbG.append(lastColumnIndex);
            sbG.append(") or ('A'..'");
            sbG.append(spreadsheetVersion.getLastColumnName());
            sbG.append("')");
            throw new IllegalArgumentException(sbG.toString());
        }
    }

    private static void checkFormulaCachedValueType(int i10, int i11) {
        if (i11 != i10) {
            throw typeMismatch(i10, i11, true);
        }
    }

    private boolean convertCellValueToBoolean() {
        int cellType = getCellType();
        if (cellType == 2) {
            cellType = getBaseCellType(false);
        }
        if (cellType == 0) {
            return Double.parseDouble(this._cell.getV()) != 0.0d;
        }
        if (cellType == 1) {
            return Boolean.parseBoolean(new XSSFRichTextString(this._sharedStringSource.getEntryAt(Integer.parseInt(this._cell.getV()))).getString());
        }
        if (cellType != 3) {
            if (cellType == 4) {
                return "1".equals(this._cell.getV());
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
                return new XSSFRichTextString(this._sharedStringSource.getEntryAt(Integer.parseInt(this._cell.getV()))).getString();
            }
            if (cellType == 2) {
                int baseCellType = getBaseCellType(false);
                String v2 = this._cell.getV();
                if (baseCellType != 0 && baseCellType != 1) {
                    if (baseCellType == 4) {
                        if ("1".equals(v2)) {
                            return "TRUE";
                        }
                        if ("0".equals(v2)) {
                            return "FALSE";
                        }
                        throw new IllegalStateException(Q.e("Unexpected boolean cached formula value '", v2, "'."));
                    }
                    if (baseCellType != 5) {
                        throw new IllegalStateException(j.g(baseCellType, "Unexpected formula result type (", ")"));
                    }
                }
                return v2;
            }
            if (cellType == 3) {
                return "";
            }
            if (cellType == 4) {
                return "1".equals(this._cell.getV()) ? "TRUE" : "FALSE";
            }
            if (cellType != 5) {
                throw new IllegalStateException(j.g(cellType, "Unexpected cell type (", ")"));
            }
        }
        return this._cell.getV();
    }

    private String convertSharedFormula(int i10) {
        XSSFSheet sheet = getSheet();
        CTCellFormula sharedFormula = sheet.getSharedFormula(i10);
        if (sharedFormula == null) {
            throw new IllegalStateException(j.g(i10, "Master cell of a shared formula with sid=", " was not found"));
        }
        String stringValue = sharedFormula.getStringValue();
        CellRangeAddress cellRangeAddressValueOf = CellRangeAddress.valueOf(sharedFormula.getRef());
        int sheetIndex = sheet.getWorkbook().getSheetIndex(sheet);
        XSSFEvaluationWorkbook xSSFEvaluationWorkbookCreate = XSSFEvaluationWorkbook.create(sheet.getWorkbook());
        return FormulaRenderer.toFormulaString(xSSFEvaluationWorkbookCreate, new SharedFormula(SpreadsheetVersion.EXCEL2007).convertSharedFormulas(FormulaParser.parse(stringValue, xSSFEvaluationWorkbookCreate, 0, sheetIndex), getRowIndex() - cellRangeAddressValueOf.getFirstRow(), getColumnIndex() - cellRangeAddressValueOf.getFirstColumn()));
    }

    private int getBaseCellType(boolean z4) {
        switch (this._cell.getT().intValue()) {
            case 1:
                return 4;
            case 2:
                return (this._cell.isSetV() || !z4) ? 0 : 3;
            case 3:
                return 5;
            case 4:
            case 5:
            case 6:
                return 1;
            default:
                throw new IllegalStateException("Illegal cell type: " + this._cell.getT());
        }
    }

    private static String getCellTypeName(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? j.g(i10, "#unknown cell type (", ")#") : IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR : "boolean" : "blank" : "formula" : "text" : "numeric";
    }

    private void setBlank() {
        CTCell cTCellNewInstance = CTCell.Factory.newInstance();
        cTCellNewInstance.setR(this._cell.getR());
        if (this._cell.isSetS()) {
            cTCellNewInstance.setS(this._cell.getS());
        }
        this._cell.set(cTCellNewInstance);
    }

    private void setFormula(String str, int i10) {
        XSSFWorkbook workbook = this._row.getSheet().getWorkbook();
        if (str == null) {
            workbook.onDeleteFormula(this);
            if (this._cell.isSetF()) {
                this._cell.unsetF();
                return;
            }
            return;
        }
        FormulaParser.parse(str, XSSFEvaluationWorkbook.create(workbook), i10, workbook.getSheetIndex(getSheet()));
        CTCellFormula cTCellFormulaNewInstance = CTCellFormula.Factory.newInstance();
        cTCellFormulaNewInstance.setStringValue(str);
        this._cell.setF(cTCellFormulaNewInstance);
        if (this._cell.isSetV()) {
            this._cell.unsetV();
        }
    }

    private static RuntimeException typeMismatch(int i10, int i11, boolean z4) {
        StringBuilder sb2 = new StringBuilder("Cannot get a ");
        sb2.append(getCellTypeName(i10));
        sb2.append(" value from a ");
        sb2.append(getCellTypeName(i11));
        sb2.append(" ");
        return new IllegalStateException(W.h(sb2, z4 ? "formula " : "", "cell"));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public CellRangeAddress getArrayFormulaRange() {
        XSSFCell firstCellInArrayFormula = getSheet().getFirstCellInArrayFormula(this);
        if (firstCellInArrayFormula != null) {
            return CellRangeAddress.valueOf(firstCellInArrayFormula._cell.getF().getRef());
        }
        throw new IllegalStateException("Cell " + this._cell.getR() + " is not part of an array formula.");
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public boolean getBooleanCellValue() {
        int cellType = getCellType();
        if (cellType == 2) {
            return this._cell.isSetV() && "1".equals(this._cell.getV());
        }
        if (cellType == 3) {
            return false;
        }
        if (cellType == 4) {
            return this._cell.isSetV() && "1".equals(this._cell.getV());
        }
        throw typeMismatch(4, cellType, false);
    }

    @Internal
    public CTCell getCTCell() {
        return this._cell;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getCachedFormulaResultType() {
        if (this._cell.getF() != null) {
            return getBaseCellType(false);
        }
        throw new IllegalStateException("Only formula cells have cached results");
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public String getCellFormula() {
        int cellType = getCellType();
        if (cellType != 2) {
            throw typeMismatch(2, cellType, false);
        }
        CTCellFormula f10 = this._cell.getF();
        return (isPartOfArrayFormulaGroup() && f10 == null) ? getSheet().getFirstCellInArrayFormula(this).getCellFormula() : f10.getT() == STCellFormulaType.SHARED ? convertSharedFormula((int) f10.getSi()) : f10.getStringValue();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getCellType() {
        if (this._cell.getF() != null || getSheet().isCellInArrayFormulaContext(this)) {
            return 2;
        }
        return getBaseCellType(true);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getColumnIndex() {
        return this._cellNum;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public Date getDateCellValue() {
        if (getCellType() == 3) {
            return null;
        }
        return DateUtil.getJavaDate(getNumericCellValue(), getSheet().getWorkbook().isDate1904());
    }

    public String getErrorCellString() {
        int baseCellType = getBaseCellType(true);
        if (baseCellType == 5) {
            return this._cell.getV();
        }
        throw typeMismatch(5, baseCellType, false);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public byte getErrorCellValue() {
        String errorCellString = getErrorCellString();
        if (errorCellString == null) {
            return (byte) 0;
        }
        return FormulaError.forString(errorCellString).getCode();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public double getNumericCellValue() {
        int cellType = getCellType();
        if (cellType != 0 && cellType != 2) {
            if (cellType == 3) {
                return 0.0d;
            }
            throw typeMismatch(0, cellType, false);
        }
        if (!this._cell.isSetV()) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(this._cell.getV());
        } catch (NumberFormatException unused) {
            throw typeMismatch(0, 1, false);
        }
    }

    public String getRawValue() {
        return this._cell.getV();
    }

    public String getReference() {
        return this._cell.getR();
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public int getRowIndex() {
        return this._row.getRowNum();
    }

    public SharedStringsTable getSharedStringSource() {
        return this._sharedStringSource;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public String getStringCellValue() {
        XSSFRichTextString richStringCellValue = getRichStringCellValue();
        if (richStringCellValue == null) {
            return null;
        }
        return richStringCellValue.getString();
    }

    public StylesTable getStylesSource() {
        return this._stylesSource;
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public boolean isPartOfArrayFormulaGroup() {
        return getSheet().isCellInArrayFormulaContext(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void notifyArrayFormulaChanging(String str) {
        if (isPartOfArrayFormulaGroup()) {
            if (getArrayFormulaRange().getNumberOfCells() > 1) {
                throw new IllegalStateException(str);
            }
            getRow().getSheet().removeArrayFormula(this);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void removeCellComment() {
        if (getCellComment() != null) {
            String r10 = this._cell.getR();
            XSSFSheet sheet = getSheet();
            sheet.getCommentsTable(false).removeComment(r10);
            sheet.getVMLDrawing(false).removeCommentShape(getRowIndex(), getColumnIndex());
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setAsActiveCell() {
        getSheet().setActiveCell(this._cell.getR());
    }

    public void setCellArrayFormula(String str, CellRangeAddress cellRangeAddress) {
        setFormula(str, 2);
        CTCellFormula f10 = this._cell.getF();
        f10.setT(STCellFormulaType.ARRAY);
        f10.setRef(cellRangeAddress.formatAsString());
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellComment(Comment comment) {
        if (comment == null) {
            removeCellComment();
        } else {
            comment.setRow(getRowIndex());
            comment.setColumn(getColumnIndex());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellErrorValue(byte b) {
        setCellErrorValue(FormulaError.forInt(b));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellFormula(String str) {
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        setFormula(str, 0);
    }

    public void setCellNum(int i10) {
        checkBounds(i10);
        this._cellNum = i10;
        this._cell.setR(new CellReference(getRowIndex(), getColumnIndex()).formatAsString());
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellStyle(CellStyle cellStyle) {
        if (cellStyle == null) {
            if (this._cell.isSetS()) {
                this._cell.unsetS();
            }
        } else {
            ((XSSFCellStyle) cellStyle).verifyBelongsToStylesSource(this._stylesSource);
            this._cell.setS(this._stylesSource.putStyle(r3));
        }
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellType(int i10) {
        int cellType = getCellType();
        if (isPartOfArrayFormulaGroup()) {
            notifyArrayFormulaChanging();
        }
        if (cellType == 2 && i10 != 2) {
            getSheet().getWorkbook().onDeleteFormula(this);
        }
        if (i10 == 0) {
            this._cell.setT(STCellType.f27338N);
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    setBlank();
                } else if (i10 == 4) {
                    String str = convertCellValueToBoolean() ? "1" : "0";
                    this._cell.setT(STCellType.f27336B);
                    this._cell.setV(str);
                } else {
                    if (i10 != 5) {
                        throw new IllegalArgumentException(C0644w3.i("Illegal cell type: ", i10));
                    }
                    this._cell.setT(STCellType.f27337E);
                }
            } else if (!this._cell.isSetF()) {
                CTCellFormula cTCellFormulaNewInstance = CTCellFormula.Factory.newInstance();
                cTCellFormulaNewInstance.setStringValue("0");
                this._cell.setF(cTCellFormulaNewInstance);
                if (this._cell.isSetT()) {
                    this._cell.unsetT();
                }
            }
        } else {
            if (cellType != 1) {
                XSSFRichTextString xSSFRichTextString = new XSSFRichTextString(convertCellValueToString());
                xSSFRichTextString.setStylesTableReference(this._stylesSource);
                this._cell.setV(Integer.toString(this._sharedStringSource.addEntry(xSSFRichTextString.getCTRst())));
            }
            this._cell.setT(STCellType.f27339S);
        }
        if (i10 == 2 || !this._cell.isSetF()) {
            return;
        }
        this._cell.unsetF();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(boolean z4) {
        this._cell.setT(STCellType.f27336B);
        this._cell.setV(z4 ? "1" : "0");
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setHyperlink(Hyperlink hyperlink) {
        XSSFHyperlink xSSFHyperlink = (XSSFHyperlink) hyperlink;
        xSSFHyperlink.setCellReference(new CellReference(this._row.getRowNum(), this._cellNum).formatAsString());
        getSheet().addHyperlink(xSSFHyperlink);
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
    /* JADX DEBUG: Method merged with bridge method: getCellComment()Lorg/apache/poi/ss/usermodel/Comment; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFComment getCellComment() {
        return getSheet().getCellComment(this._row.getRowNum(), getColumnIndex());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCellStyle()Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFCellStyle getCellStyle() {
        if (this._stylesSource.getNumCellStyles() > 0) {
            return this._stylesSource.getStyleAt((int) (this._cell.isSetS() ? this._cell.getS() : 0L));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getHyperlink()Lorg/apache/poi/ss/usermodel/Hyperlink; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFHyperlink getHyperlink() {
        return getSheet().getHyperlink(this._row.getRowNum(), this._cellNum);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRichStringCellValue()Lorg/apache/poi/ss/usermodel/RichTextString; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFRichTextString getRichStringCellValue() {
        XSSFRichTextString xSSFRichTextString;
        int cellType = getCellType();
        if (cellType != 1) {
            if (cellType == 2) {
                checkFormulaCachedValueType(1, getBaseCellType(false));
                xSSFRichTextString = new XSSFRichTextString(this._cell.isSetV() ? this._cell.getV() : "");
            } else {
                if (cellType != 3) {
                    throw typeMismatch(1, cellType, false);
                }
                xSSFRichTextString = new XSSFRichTextString("");
            }
        } else if (this._cell.getT() == STCellType.INLINE_STR) {
            xSSFRichTextString = this._cell.isSetIs() ? new XSSFRichTextString(this._cell.getIs()) : this._cell.isSetV() ? new XSSFRichTextString(this._cell.getV()) : new XSSFRichTextString("");
        } else if (this._cell.getT() == STCellType.STR) {
            xSSFRichTextString = new XSSFRichTextString(this._cell.isSetV() ? this._cell.getV() : "");
        } else {
            xSSFRichTextString = this._cell.isSetV() ? new XSSFRichTextString(this._sharedStringSource.getEntryAt(Integer.parseInt(this._cell.getV()))) : new XSSFRichTextString("");
        }
        xSSFRichTextString.setStylesTableReference(this._stylesSource);
        return xSSFRichTextString;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRow()Lorg/apache/poi/ss/usermodel/Row; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFRow getRow() {
        return this._row;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheet()Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Cell
    public XSSFSheet getSheet() {
        return getRow().getSheet();
    }

    public void setCellErrorValue(FormulaError formulaError) {
        this._cell.setT(STCellType.f27337E);
        this._cell.setV(formulaError.getString());
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(double d) {
        if (Double.isInfinite(d)) {
            this._cell.setT(STCellType.f27337E);
            this._cell.setV(FormulaError.DIV0.getString());
        } else if (Double.isNaN(d)) {
            this._cell.setT(STCellType.f27337E);
            this._cell.setV(FormulaError.NUM.getString());
        } else {
            this._cell.setT(STCellType.f27338N);
            this._cell.setV(String.valueOf(d));
        }
    }

    public void notifyArrayFormulaChanging() {
        notifyArrayFormulaChanging("Cell " + new CellReference(this).formatAsString() + " is part of a multi-cell array formula. You cannot change part of an array.");
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(String str) {
        setCellValue(str == null ? null : new XSSFRichTextString(str));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(RichTextString richTextString) {
        if (richTextString != null && richTextString.getString() != null) {
            if (getCellType() != 2) {
                if (this._cell.getT() == STCellType.INLINE_STR) {
                    this._cell.setV(richTextString.getString());
                    return;
                }
                this._cell.setT(STCellType.f27339S);
                XSSFRichTextString xSSFRichTextString = (XSSFRichTextString) richTextString;
                xSSFRichTextString.setStylesTableReference(this._stylesSource);
                this._cell.setV(Integer.toString(this._sharedStringSource.addEntry(xSSFRichTextString.getCTRst())));
                return;
            }
            this._cell.setV(richTextString.getString());
            this._cell.setT(STCellType.STR);
            return;
        }
        setCellType(3);
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(Date date) {
        setCellValue(DateUtil.getExcelDate(date, getSheet().getWorkbook().isDate1904()));
    }

    @Override // org.apache.poi.ss.usermodel.Cell
    public void setCellValue(Calendar calendar) {
        setCellValue(DateUtil.getExcelDate(calendar, getSheet().getWorkbook().isDate1904()));
    }
}
