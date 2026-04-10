package org.apache.poi.xssf.usermodel;

import A.C0594m2;
import A.C0644w3;
import A.Q;
import A3.H2;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.util.ab;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.hssf.record.PasswordRecord;
import org.apache.poi.hssf.util.PaneInformation;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.PartAlreadyExistsException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.PackageRelationshipCollection;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.FormulaShifter;
import org.apache.poi.ss.formula.SheetNameFormatter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellRange;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Footer;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.ss.util.SSCellRange;
import org.apache.poi.ss.util.SheetUtil;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.xssf.model.CommentsTable;
import org.apache.poi.xssf.usermodel.helpers.ColumnHelper;
import org.apache.poi.xssf.usermodel.helpers.XSSFRowShifter;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAutoFilter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBreak;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCols;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidation;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidations;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLegacyDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMergeCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMergeCells;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOutlinePr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageBreak;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetUpPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPane;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPrintOptions;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRow;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSelection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetView;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTablePart;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCalcMode;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellFormulaType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPane;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPaneState;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnsignedShortHex;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.WorksheetDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFSheet extends POIXMLDocumentPart implements Sheet {
    private static final POILogger logger = POILogFactory.getLogger(XSSFSheet.class);
    private TreeMap<Integer, XSSFRow> _rows;
    private List<CellRangeAddress> arrayFormulas;
    private ColumnHelper columnHelper;
    private XSSFDataValidationHelper dataValidationHelper;
    private List<XSSFHyperlink> hyperlinks;
    private Map<Integer, CTCellFormula> sharedFormulas;
    protected CTSheet sheet;
    private CommentsTable sheetComments;
    private TreeMap<String, XSSFTable> tables;
    protected CTWorksheet worksheet;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFSheet() {
        this.dataValidationHelper = new XSSFDataValidationHelper(this);
        onDocumentCreate();
    }

    private void collapseColumn(int i10) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        int indexOfColumn = this.columnHelper.getIndexOfColumn(colsArray, this.columnHelper.getColumn(i10, false));
        if (indexOfColumn == -1) {
            return;
        }
        int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(indexOfColumn);
        setColumn(setGroupHidden(iFindStartOfColumnOutlineGroup, colsArray.getColArray(iFindStartOfColumnOutlineGroup).getOutlineLevel(), true) + 1, null, 0, null, null, Boolean.TRUE);
    }

    private void collapseRow(int i10) {
        XSSFRow row = getRow(i10);
        if (row != null) {
            int iWriteHidden = writeHidden(row, findStartOfRowOutlineGroup(i10), true);
            if (getRow(iWriteHidden) != null) {
                getRow(iWriteHidden).getCTRow().setCollapsed(true);
            } else {
                createRow(iWriteHidden).getCTRow().setCollapsed(true);
            }
        }
    }

    private boolean containsColumn(CTCol cTCol, int i10) {
        long j10 = i10;
        return cTCol.getMin() <= j10 && j10 <= cTCol.getMax();
    }

    private void createProtectionFieldIfNotPresent() {
        if (this.worksheet.getSheetProtection() == null) {
            this.worksheet.setSheetProtection(CTSheetProtection.Factory.newInstance());
        }
    }

    private CTOutlinePr ensureOutlinePr() {
        boolean zIsSetSheetPr = this.worksheet.isSetSheetPr();
        CTWorksheet cTWorksheet = this.worksheet;
        CTSheetPr sheetPr = zIsSetSheetPr ? cTWorksheet.getSheetPr() : cTWorksheet.addNewSheetPr();
        return sheetPr.isSetOutlinePr() ? sheetPr.getOutlinePr() : sheetPr.addNewOutlinePr();
    }

    private void expandColumn(int i10) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        CTCol column = this.columnHelper.getColumn(i10, false);
        int iFindColInfoIdx = findColInfoIdx((int) column.getMax(), this.columnHelper.getIndexOfColumn(colsArray, column));
        if (iFindColInfoIdx != -1 && isColumnGroupCollapsed(iFindColInfoIdx)) {
            int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(iFindColInfoIdx);
            CTCol colArray = colsArray.getColArray(iFindEndOfColumnOutlineGroup);
            if (!isColumnGroupHiddenByParent(iFindColInfoIdx)) {
                short outlineLevel = colArray.getOutlineLevel();
                boolean z4 = false;
                for (int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(iFindColInfoIdx); iFindStartOfColumnOutlineGroup <= iFindEndOfColumnOutlineGroup; iFindStartOfColumnOutlineGroup++) {
                    CTCol colArray2 = colsArray.getColArray(iFindStartOfColumnOutlineGroup);
                    if (outlineLevel == colArray2.getOutlineLevel()) {
                        colArray2.unsetHidden();
                        if (z4) {
                            colArray2.setCollapsed(true);
                            z4 = false;
                        }
                    } else {
                        z4 = true;
                    }
                }
            }
            int max = ((int) colArray.getMax()) + 1;
            Boolean bool = Boolean.FALSE;
            setColumn(max, null, null, null, bool, bool);
        }
    }

    private void expandRow(int i10) {
        if (i10 == -1) {
            return;
        }
        XSSFRow row = getRow(i10);
        if (row.getCTRow().isSetHidden()) {
            int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10);
            if (!isRowGroupHiddenByParent(i10)) {
                for (int iFindStartOfRowOutlineGroup = findStartOfRowOutlineGroup(i10); iFindStartOfRowOutlineGroup < iFindEndOfRowOutlineGroup; iFindStartOfRowOutlineGroup++) {
                    if (row.getCTRow().getOutlineLevel() == getRow(iFindStartOfRowOutlineGroup).getCTRow().getOutlineLevel()) {
                        getRow(iFindStartOfRowOutlineGroup).getCTRow().unsetHidden();
                    } else if (!isRowGroupCollapsed(iFindStartOfRowOutlineGroup)) {
                        getRow(iFindStartOfRowOutlineGroup).getCTRow().unsetHidden();
                    }
                }
            }
            getRow(iFindEndOfRowOutlineGroup).getCTRow().unsetCollapsed();
        }
    }

    private int findColInfoIdx(int i10, int i11) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        if (i10 < 0) {
            throw new IllegalArgumentException(C0644w3.i("column parameter out of range: ", i10));
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(C0644w3.i("fromIdx parameter out of range: ", i11));
        }
        for (int i12 = i11; i12 < colsArray.sizeOfColArray(); i12++) {
            CTCol colArray = colsArray.getColArray(i12);
            if (containsColumn(colArray, i10)) {
                return i12;
            }
            if (colArray.getMin() > i11) {
                return -1;
            }
        }
        return -1;
    }

    private int findEndOfColumnOutlineGroup(int i10) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        CTCol colArray = colsArray.getColArray(i10);
        short outlineLevel = colArray.getOutlineLevel();
        while (i10 < colsArray.sizeOfColArray() - 1) {
            int i11 = i10 + 1;
            CTCol colArray2 = colsArray.getColArray(i11);
            if (!isAdjacentBefore(colArray, colArray2) || colArray2.getOutlineLevel() < outlineLevel) {
                break;
            }
            i10 = i11;
            colArray = colArray2;
        }
        return i10;
    }

    private int findStartOfColumnOutlineGroup(int i10) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        CTCol colArray = colsArray.getColArray(i10);
        short outlineLevel = colArray.getOutlineLevel();
        while (i10 != 0) {
            CTCol colArray2 = colsArray.getColArray(i10 - 1);
            if (!isAdjacentBefore(colArray2, colArray) || colArray2.getOutlineLevel() < outlineLevel) {
                break;
            }
            i10--;
            colArray = colArray2;
        }
        return i10;
    }

    private int findStartOfRowOutlineGroup(int i10) {
        short outlineLevel = getRow(i10).getCTRow().getOutlineLevel();
        while (getRow(i10) != null) {
            if (getRow(i10).getCTRow().getOutlineLevel() < outlineLevel) {
                return i10 + 1;
            }
            i10--;
        }
        return i10;
    }

    private CellRange<XSSFCell> getCellRange(CellRangeAddress cellRangeAddress) {
        int firstRow = cellRangeAddress.getFirstRow();
        int firstColumn = cellRangeAddress.getFirstColumn();
        int lastRow = cellRangeAddress.getLastRow();
        int lastColumn = cellRangeAddress.getLastColumn();
        int i10 = (lastRow - firstRow) + 1;
        int i11 = (lastColumn - firstColumn) + 1;
        ArrayList arrayList = new ArrayList(i10 * i11);
        for (int i12 = firstRow; i12 <= lastRow; i12++) {
            for (int i13 = firstColumn; i13 <= lastColumn; i13++) {
                XSSFRow row = getRow(i12);
                if (row == null) {
                    row = createRow(i12);
                }
                XSSFCell cell = row.getCell(i13);
                if (cell == null) {
                    cell = row.createCell(i13);
                }
                arrayList.add(cell);
            }
        }
        return SSCellRange.create(firstRow, firstColumn, i10, i11, arrayList, XSSFCell.class);
    }

    private CTSheetView getDefaultSheetView() {
        CTSheetViews sheetTypeSheetViews = getSheetTypeSheetViews();
        int iSizeOfSheetViewArray = sheetTypeSheetViews == null ? 0 : sheetTypeSheetViews.sizeOfSheetViewArray();
        if (iSizeOfSheetViewArray == 0) {
            return null;
        }
        return sheetTypeSheetViews.getSheetViewArray(iSizeOfSheetViewArray - 1);
    }

    private short getMaxOutlineLevelCols() {
        short outlineLevel = 0;
        for (CTCol cTCol : this.worksheet.getColsArray(0).getColArray()) {
            if (cTCol.getOutlineLevel() > outlineLevel) {
                outlineLevel = cTCol.getOutlineLevel();
            }
        }
        return outlineLevel;
    }

    private short getMaxOutlineLevelRows() {
        short outlineLevel = 0;
        for (XSSFRow xSSFRow : this._rows.values()) {
            if (xSSFRow.getCTRow().getOutlineLevel() > outlineLevel) {
                outlineLevel = xSSFRow.getCTRow().getOutlineLevel();
            }
        }
        return outlineLevel;
    }

    private CTPane getPane() {
        if (getDefaultSheetView().getPane() == null) {
            getDefaultSheetView().addNewPane();
        }
        return getDefaultSheetView().getPane();
    }

    private static String getReferenceBuiltInRecord(String str, int i10, int i11, int i12, int i13) {
        String string;
        int i14;
        CellReference cellReference = new CellReference(str, 0, i10, true, true);
        CellReference cellReference2 = new CellReference(str, 0, i11, true, true);
        CellReference cellReference3 = new CellReference(str, i12, 0, true, true);
        CellReference cellReference4 = new CellReference(str, i13, 0, true, true);
        String str2 = SheetNameFormatter.format(str);
        String string2 = "";
        if (i10 == -1 && i11 == -1) {
            i14 = i12;
            string = "";
        } else {
            StringBuilder sbI = H2.i(str2, "!$");
            sbI.append(cellReference.getCellRefParts()[2]);
            sbI.append(":$");
            sbI.append(cellReference2.getCellRefParts()[2]);
            string = sbI.toString();
            i14 = i12;
        }
        if ((i14 != -1 || i13 != -1) && !cellReference3.getCellRefParts()[1].equals(SessionDescription.SUPPORTED_SDP_VERSION) && !cellReference4.getCellRefParts()[1].equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            StringBuilder sbI2 = H2.i(str2, "!$");
            sbI2.append(cellReference3.getCellRefParts()[1]);
            sbI2.append(":$");
            sbI2.append(cellReference4.getCellRefParts()[1]);
            string2 = sbI2.toString();
        }
        StringBuffer stringBufferJ = C0594m2.j(string);
        if (stringBufferJ.length() > 0 && string2.length() > 0) {
            stringBufferJ.append(',');
        }
        stringBufferJ.append(string2);
        return stringBufferJ.toString();
    }

    private CellRangeAddress getRepeatingRowsOrColums(boolean z4) {
        String refersToFormula;
        XSSFName builtInName = getWorkbook().getBuiltInName(XSSFName.BUILTIN_PRINT_TITLE, getWorkbook().getSheetIndex(this));
        if (builtInName == null || (refersToFormula = builtInName.getRefersToFormula()) == null) {
            return null;
        }
        String[] strArrSplit = refersToFormula.split(ab.b);
        SpreadsheetVersion spreadsheetVersion = SpreadsheetVersion.EXCEL2007;
        int lastRowIndex = spreadsheetVersion.getLastRowIndex();
        int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
        for (String str : strArrSplit) {
            CellRangeAddress cellRangeAddressValueOf = CellRangeAddress.valueOf(str);
            if ((cellRangeAddressValueOf.getFirstColumn() == 0 && cellRangeAddressValueOf.getLastColumn() == lastColumnIndex) || (cellRangeAddressValueOf.getFirstColumn() == -1 && cellRangeAddressValueOf.getLastColumn() == -1)) {
                if (z4) {
                    return cellRangeAddressValueOf;
                }
            } else if (((cellRangeAddressValueOf.getFirstRow() == 0 && cellRangeAddressValueOf.getLastRow() == lastRowIndex) || (cellRangeAddressValueOf.getFirstRow() == -1 && cellRangeAddressValueOf.getLastRow() == -1)) && !z4) {
                return cellRangeAddressValueOf;
            }
        }
        return null;
    }

    private CTHeaderFooter getSheetTypeHeaderFooter() {
        if (this.worksheet.getHeaderFooter() == null) {
            this.worksheet.setHeaderFooter(CTHeaderFooter.Factory.newInstance());
        }
        return this.worksheet.getHeaderFooter();
    }

    private CTPageSetUpPr getSheetTypePageSetUpPr() {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        return sheetTypeSheetPr.isSetPageSetUpPr() ? sheetTypeSheetPr.getPageSetUpPr() : sheetTypeSheetPr.addNewPageSetUpPr();
    }

    private CTSelection getSheetTypeSelection() {
        if (getSheetTypeSheetView().sizeOfSelectionArray() == 0) {
            getSheetTypeSheetView().insertNewSelection(0);
        }
        return getSheetTypeSheetView().getSelectionArray(0);
    }

    private CTSheetFormatPr getSheetTypeSheetFormatPr() {
        boolean zIsSetSheetFormatPr = this.worksheet.isSetSheetFormatPr();
        CTWorksheet cTWorksheet = this.worksheet;
        return zIsSetSheetFormatPr ? cTWorksheet.getSheetFormatPr() : cTWorksheet.addNewSheetFormatPr();
    }

    private CTSheetPr getSheetTypeSheetPr() {
        if (this.worksheet.getSheetPr() == null) {
            this.worksheet.setSheetPr(CTSheetPr.Factory.newInstance());
        }
        return this.worksheet.getSheetPr();
    }

    private CTSheetView getSheetTypeSheetView() {
        if (getDefaultSheetView() == null) {
            getSheetTypeSheetViews().setSheetViewArray(0, CTSheetView.Factory.newInstance());
        }
        return getDefaultSheetView();
    }

    private CTSheetViews getSheetTypeSheetViews() {
        if (this.worksheet.getSheetViews() == null) {
            this.worksheet.setSheetViews(CTSheetViews.Factory.newInstance());
            this.worksheet.getSheetViews().addNewSheetView();
        }
        return this.worksheet.getSheetViews();
    }

    private void groupColumn1Based(int i10, int i11) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        CTCol cTColNewInstance = CTCol.Factory.newInstance();
        cTColNewInstance.setMin(i10);
        cTColNewInstance.setMax(i11);
        this.columnHelper.addCleanColIntoCols(colsArray, cTColNewInstance);
        while (i10 <= i11) {
            CTCol column1Based = this.columnHelper.getColumn1Based(i10, false);
            column1Based.setOutlineLevel((short) (column1Based.getOutlineLevel() + 1));
            i10 = ((int) column1Based.getMax()) + 1;
        }
        this.worksheet.setColsArray(0, colsArray);
        setSheetFormatPrOutlineLevelCol();
    }

    private void initHyperlinks() {
        this.hyperlinks = new ArrayList();
        if (this.worksheet.isSetHyperlinks()) {
            try {
                PackageRelationshipCollection relationshipsByType = getPackagePart().getRelationshipsByType(XSSFRelation.SHEET_HYPERLINKS.getRelation());
                for (CTHyperlink cTHyperlink : this.worksheet.getHyperlinks().getHyperlinkArray()) {
                    this.hyperlinks.add(new XSSFHyperlink(cTHyperlink, cTHyperlink.getId() != null ? relationshipsByType.getRelationshipByID(cTHyperlink.getId()) : null));
                }
            } catch (InvalidFormatException e) {
                throw new POIXMLException(e);
            }
        }
    }

    private void initRows(CTWorksheet cTWorksheet) {
        this._rows = new TreeMap<>();
        this.tables = new TreeMap<>();
        this.sharedFormulas = new HashMap();
        this.arrayFormulas = new ArrayList();
        for (CTRow cTRow : cTWorksheet.getSheetData().getRowArray()) {
            XSSFRow xSSFRow = new XSSFRow(cTRow, this);
            this._rows.put(Integer.valueOf(xSSFRow.getRowNum()), xSSFRow);
        }
    }

    private boolean isAdjacentBefore(CTCol cTCol, CTCol cTCol2) {
        return cTCol.getMax() == cTCol2.getMin() - 1;
    }

    private boolean isColumnGroupCollapsed(int i10) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(i10);
        int i11 = iFindEndOfColumnOutlineGroup + 1;
        if (i11 >= colsArray.sizeOfColArray()) {
            return false;
        }
        CTCol colArray = colsArray.getColArray(i11);
        if (isAdjacentBefore(colsArray.getColArray(iFindEndOfColumnOutlineGroup), colArray)) {
            return colArray.getCollapsed();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isColumnGroupHiddenByParent(int i10) {
        short outlineLevel;
        boolean hidden;
        boolean hidden2;
        short outlineLevel2 = 0;
        CTCols colsArray = this.worksheet.getColsArray(0);
        int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(i10);
        if (iFindEndOfColumnOutlineGroup < colsArray.sizeOfColArray()) {
            CTCol colArray = colsArray.getColArray(iFindEndOfColumnOutlineGroup + 1);
            if (isAdjacentBefore(colsArray.getColArray(iFindEndOfColumnOutlineGroup), colArray)) {
                outlineLevel = colArray.getOutlineLevel();
                hidden = colArray.getHidden();
            } else {
                outlineLevel = 0;
                hidden = false;
            }
        }
        int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(i10);
        if (iFindStartOfColumnOutlineGroup > 0) {
            CTCol colArray2 = colsArray.getColArray(iFindStartOfColumnOutlineGroup - 1);
            if (isAdjacentBefore(colArray2, colsArray.getColArray(iFindStartOfColumnOutlineGroup))) {
                outlineLevel2 = colArray2.getOutlineLevel();
                hidden2 = colArray2.getHidden();
            } else {
                hidden2 = false;
            }
        }
        return outlineLevel > outlineLevel2 ? hidden : hidden2;
    }

    private boolean isRowGroupCollapsed(int i10) {
        int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10) + 1;
        if (getRow(iFindEndOfRowOutlineGroup) == null) {
            return false;
        }
        return getRow(iFindEndOfRowOutlineGroup).getCTRow().getCollapsed();
    }

    private boolean isRowGroupHiddenByParent(int i10) {
        short outlineLevel;
        boolean hidden;
        boolean hidden2;
        int iFindEndOfRowOutlineGroup = findEndOfRowOutlineGroup(i10);
        short outlineLevel2 = 0;
        if (getRow(iFindEndOfRowOutlineGroup) == null) {
            hidden = false;
            outlineLevel = 0;
        } else {
            outlineLevel = getRow(iFindEndOfRowOutlineGroup).getCTRow().getOutlineLevel();
            hidden = getRow(iFindEndOfRowOutlineGroup).getCTRow().getHidden();
        }
        int iFindStartOfRowOutlineGroup = findStartOfRowOutlineGroup(i10);
        if (iFindStartOfRowOutlineGroup < 0 || getRow(iFindStartOfRowOutlineGroup) == null) {
            hidden2 = false;
        } else {
            outlineLevel2 = getRow(iFindStartOfRowOutlineGroup).getCTRow().getOutlineLevel();
            hidden2 = getRow(iFindStartOfRowOutlineGroup).getCTRow().getHidden();
        }
        return outlineLevel > outlineLevel2 ? hidden : hidden2;
    }

    private static CTWorksheet newSheet() {
        CTWorksheet cTWorksheetNewInstance = CTWorksheet.Factory.newInstance();
        cTWorksheetNewInstance.addNewSheetFormatPr().setDefaultRowHeight(15.0d);
        cTWorksheetNewInstance.addNewSheetViews().addNewSheetView().setWorkbookViewId(0L);
        cTWorksheetNewInstance.addNewDimension().setRef("A1");
        cTWorksheetNewInstance.addNewSheetData();
        CTPageMargins cTPageMarginsAddNewPageMargins = cTWorksheetNewInstance.addNewPageMargins();
        cTPageMarginsAddNewPageMargins.setBottom(0.75d);
        cTPageMarginsAddNewPageMargins.setFooter(0.3d);
        cTPageMarginsAddNewPageMargins.setHeader(0.3d);
        cTPageMarginsAddNewPageMargins.setLeft(0.7d);
        cTPageMarginsAddNewPageMargins.setRight(0.7d);
        cTPageMarginsAddNewPageMargins.setTop(0.75d);
        return cTWorksheetNewInstance;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean removeRow(int i10, int i11, int i12, int i13) {
        if (i13 < i10 + i12 || i13 > i11 + i12) {
            return false;
        }
        if (i12 <= 0 || i13 <= i11) {
            return i12 < 0 && i13 < i10;
        }
        return true;
    }

    @Deprecated
    public static void setCellComment(String str, XSSFComment xSSFComment) {
        CellReference cellReference = new CellReference(str);
        xSSFComment.setRow(cellReference.getRow());
        xSSFComment.setColumn(cellReference.getCol());
    }

    private void setColumn(int i10, Short sh2, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        CTCol colArray;
        boolean z4 = false;
        CTCols colsArray = this.worksheet.getColsArray(0);
        for (int i11 = 0; i11 < colsArray.sizeOfColArray(); i11++) {
            colArray = colsArray.getColArray(i11);
            long j10 = i10;
            if (colArray.getMin() >= j10 && colArray.getMax() <= j10) {
                break;
            } else {
                if (colArray.getMin() > j10) {
                    break;
                }
            }
        }
        colArray = null;
        if (colArray == null) {
            CTCol cTColNewInstance = CTCol.Factory.newInstance();
            long j11 = i10;
            cTColNewInstance.setMin(j11);
            cTColNewInstance.setMax(j11);
            unsetCollapsed(bool2.booleanValue(), cTColNewInstance);
            this.columnHelper.addCleanColIntoCols(colsArray, cTColNewInstance);
            return;
        }
        boolean z7 = (num == null || colArray.getStyle() == ((long) num.intValue())) ? false : true;
        boolean z10 = (num2 == null || colArray.getOutlineLevel() == num2.intValue()) ? false : true;
        boolean z11 = (bool == null || colArray.getHidden() == bool.booleanValue()) ? false : true;
        if (bool2 != null && colArray.getCollapsed() != bool2.booleanValue()) {
            z4 = true;
        }
        if (z10 || z11 || z4 || z7) {
            long j12 = i10;
            if (colArray.getMin() == j12 && colArray.getMax() == j12) {
                unsetCollapsed(bool2.booleanValue(), colArray);
                return;
            }
            if (colArray.getMin() == j12 || colArray.getMax() == j12) {
                if (colArray.getMin() == j12) {
                    colArray.setMin(i10 + 1);
                } else {
                    colArray.setMax(i10 - 1);
                }
                CTCol cTColCloneCol = this.columnHelper.cloneCol(colsArray, colArray);
                cTColCloneCol.setMin(j12);
                unsetCollapsed(bool2.booleanValue(), cTColCloneCol);
                this.columnHelper.addCleanColIntoCols(colsArray, cTColCloneCol);
                return;
            }
            CTCol cTColCloneCol2 = this.columnHelper.cloneCol(colsArray, colArray);
            CTCol cTColCloneCol3 = this.columnHelper.cloneCol(colsArray, colArray);
            int max = (int) colArray.getMax();
            colArray.setMax(i10 - 1);
            cTColCloneCol2.setMin(j12);
            cTColCloneCol2.setMax(j12);
            unsetCollapsed(bool2.booleanValue(), cTColCloneCol2);
            this.columnHelper.addCleanColIntoCols(colsArray, cTColCloneCol2);
            cTColCloneCol3.setMin(i10 + 1);
            cTColCloneCol3.setMax(max);
            this.columnHelper.addCleanColIntoCols(colsArray, cTColCloneCol3);
        }
    }

    private int setGroupHidden(int i10, int i11, boolean z4) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        CTCol colArray = colsArray.getColArray(i10);
        while (i10 < colsArray.sizeOfColArray()) {
            colArray.setHidden(z4);
            i10++;
            if (i10 < colsArray.sizeOfColArray()) {
                CTCol colArray2 = colsArray.getColArray(i10);
                if (!isAdjacentBefore(colArray, colArray2) || colArray2.getOutlineLevel() < i11) {
                    break;
                }
                colArray = colArray2;
            }
        }
        return (int) colArray.getMax();
    }

    private void setRepeatingRowsAndColumns(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        int firstRow;
        int lastRow;
        int lastColumn;
        int i10 = -1;
        if (cellRangeAddress != null) {
            firstRow = cellRangeAddress.getFirstRow();
            lastRow = cellRangeAddress.getLastRow();
            if ((firstRow == -1 && lastRow != -1) || firstRow < -1 || lastRow < -1 || firstRow > lastRow) {
                throw new IllegalArgumentException("Invalid row range specification");
            }
        } else {
            firstRow = -1;
            lastRow = -1;
        }
        if (cellRangeAddress2 != null) {
            int firstColumn = cellRangeAddress2.getFirstColumn();
            lastColumn = cellRangeAddress2.getLastColumn();
            if ((firstColumn == -1 && lastColumn != -1) || firstColumn < -1 || lastColumn < -1 || firstColumn > lastColumn) {
                throw new IllegalArgumentException("Invalid column range specification");
            }
            i10 = firstColumn;
        } else {
            lastColumn = -1;
        }
        int sheetIndex = getWorkbook().getSheetIndex(this);
        boolean z4 = cellRangeAddress == null && cellRangeAddress2 == null;
        XSSFName builtInName = getWorkbook().getBuiltInName(XSSFName.BUILTIN_PRINT_TITLE, sheetIndex);
        if (z4) {
            if (builtInName != null) {
                getWorkbook().removeName(builtInName);
                return;
            }
            return;
        }
        if (builtInName == null) {
            builtInName = getWorkbook().createBuiltInName(XSSFName.BUILTIN_PRINT_TITLE, sheetIndex);
        }
        builtInName.setRefersToFormula(getReferenceBuiltInRecord(builtInName.getSheetName(), i10, lastColumn, firstRow, lastRow));
        if (this.worksheet.isSetPageSetup() && this.worksheet.isSetPageMargins()) {
            return;
        }
        getPrintSetup().setValidSettings(false);
    }

    private void setSheetFormatPrOutlineLevelCol() {
        getSheetTypeSheetFormatPr().setOutlineLevelCol(getMaxOutlineLevelCols());
    }

    private void setSheetFormatPrOutlineLevelRow() {
        getSheetTypeSheetFormatPr().setOutlineLevelRow(getMaxOutlineLevelRows());
    }

    private boolean sheetProtectionEnabled() {
        return this.worksheet.getSheetProtection().getSheet();
    }

    private STUnsignedShortHex stringToExcelPassword(String str) {
        STUnsignedShortHex sTUnsignedShortHexNewInstance = STUnsignedShortHex.Factory.newInstance();
        sTUnsignedShortHexNewInstance.setStringValue(String.valueOf(HexDump.shortToHex(PasswordRecord.hashPassword(str))).substring(2));
        return sTUnsignedShortHexNewInstance;
    }

    private void unsetCollapsed(boolean z4, CTCol cTCol) {
        if (z4) {
            cTCol.setCollapsed(z4);
        } else {
            cTCol.unsetCollapsed();
        }
    }

    private void validateArrayFormulas(CellRangeAddress cellRangeAddress) {
        XSSFCell cell;
        int firstColumn = cellRangeAddress.getFirstColumn();
        int lastRow = cellRangeAddress.getLastRow();
        int lastColumn = cellRangeAddress.getLastColumn();
        for (int firstRow = cellRangeAddress.getFirstRow(); firstRow <= lastRow; firstRow++) {
            for (int i10 = firstColumn; i10 <= lastColumn; i10++) {
                XSSFRow row = getRow(firstRow);
                if (row != null && (cell = row.getCell(i10)) != null && cell.isPartOfArrayFormulaGroup()) {
                    CellRangeAddress arrayFormulaRange = cell.getArrayFormulaRange();
                    if (arrayFormulaRange.getNumberOfCells() > 1 && (arrayFormulaRange.isInRange(cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn()) || arrayFormulaRange.isInRange(cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn()))) {
                        throw new IllegalStateException("The range " + cellRangeAddress.formatAsString() + " intersects with a multi-cell array formula. You cannot merge cells of an array.");
                    }
                }
            }
        }
    }

    private int writeHidden(XSSFRow xSSFRow, int i10, boolean z4) {
        short outlineLevel = xSSFRow.getCTRow().getOutlineLevel();
        Iterator<Row> itRowIterator = rowIterator();
        while (itRowIterator.hasNext()) {
            XSSFRow xSSFRow2 = (XSSFRow) itRowIterator.next();
            if (xSSFRow2.getCTRow().getOutlineLevel() >= outlineLevel) {
                xSSFRow2.getCTRow().setHidden(z4);
                i10++;
            }
        }
        return i10;
    }

    @Internal
    public void addHyperlink(XSSFHyperlink xSSFHyperlink) {
        this.hyperlinks.add(xSSFHyperlink);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int addMergedRegion(CellRangeAddress cellRangeAddress) {
        cellRangeAddress.validate(SpreadsheetVersion.EXCEL2007);
        validateArrayFormulas(cellRangeAddress);
        boolean zIsSetMergeCells = this.worksheet.isSetMergeCells();
        CTWorksheet cTWorksheet = this.worksheet;
        CTMergeCells mergeCells = zIsSetMergeCells ? cTWorksheet.getMergeCells() : cTWorksheet.addNewMergeCells();
        mergeCells.addNewMergeCell().setRef(cellRangeAddress.formatAsString());
        return mergeCells.sizeOfMergeCellArray();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void addValidationData(DataValidation dataValidation) {
        XSSFDataValidation xSSFDataValidation = (XSSFDataValidation) dataValidation;
        CTDataValidations dataValidations = this.worksheet.getDataValidations();
        if (dataValidations == null) {
            dataValidations = this.worksheet.addNewDataValidations();
        }
        int iSizeOfDataValidationArray = dataValidations.sizeOfDataValidationArray();
        dataValidations.addNewDataValidation().set(xSSFDataValidation.getCtDdataValidation());
        dataValidations.setCount(iSizeOfDataValidationArray + 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void autoSizeColumn(int i10) {
        autoSizeColumn(i10, false);
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        write(outputStream);
        outputStream.close();
    }

    @Deprecated
    public XSSFComment createComment() {
        return createDrawingPatriarch().createCellComment((ClientAnchor) new XSSFClientAnchor());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11) {
        createFreezePane(i10, i11, i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createSplitPane(int i10, int i11, int i12, int i13, int i14) {
        createFreezePane(i10, i11, i12, i13);
        getPane().setState(STPaneState.SPLIT);
        getPane().setActivePane(STPane.Enum.forInt(i14));
    }

    public XSSFTable createTable() {
        if (!this.worksheet.isSetTableParts()) {
            this.worksheet.addNewTableParts();
        }
        CTTablePart cTTablePartAddNewTablePart = this.worksheet.getTableParts().addNewTablePart();
        OPCPackage oPCPackage = getPackagePart().getPackage();
        XSSFRelation xSSFRelation = XSSFRelation.TABLE;
        XSSFTable xSSFTable = (XSSFTable) createRelationship(xSSFRelation, XSSFFactory.getInstance(), oPCPackage.getPartsByContentType(xSSFRelation.getContentType()).size() + 1);
        cTTablePartAddNewTablePart.setId(xSSFTable.getPackageRelationship().getId());
        this.tables.put(cTTablePartAddNewTablePart.getId(), xSSFTable);
        return xSSFTable;
    }

    public void disableLocking() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setSheet(false);
    }

    public void enableLocking() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setSheet(true);
    }

    public int findEndOfRowOutlineGroup(int i10) {
        short outlineLevel = getRow(i10).getCTRow().getOutlineLevel();
        while (i10 < getLastRowNum() && getRow(i10) != null && getRow(i10).getCTRow().getOutlineLevel() >= outlineLevel) {
            i10++;
        }
        return i10;
    }

    public String getActiveCell() {
        return getSheetTypeSelection().getActiveCell();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getAutobreaks() {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        return ((sheetTypeSheetPr == null || !sheetTypeSheetPr.isSetPageSetUpPr()) ? CTPageSetUpPr.Factory.newInstance() : sheetTypeSheetPr.getPageSetUpPr()).getAutoPageBreaks();
    }

    public CTDrawing getCTDrawing() {
        return this.worksheet.getDrawing();
    }

    public CTLegacyDrawing getCTLegacyDrawing() {
        return this.worksheet.getLegacyDrawing();
    }

    @Internal
    public CTWorksheet getCTWorksheet() {
        return this.worksheet;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getColumnBreaks() {
        if (!this.worksheet.isSetColBreaks() || this.worksheet.getColBreaks().sizeOfBrkArray() == 0) {
            return new int[0];
        }
        CTBreak[] brkArray = this.worksheet.getColBreaks().getBrkArray();
        int[] iArr = new int[brkArray.length];
        for (int i10 = 0; i10 < brkArray.length; i10++) {
            iArr[i10] = ((int) brkArray[i10].getId()) - 1;
        }
        return iArr;
    }

    public ColumnHelper getColumnHelper() {
        return this.columnHelper;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellStyle getColumnStyle(int i10) {
        int colDefaultStyle = this.columnHelper.getColDefaultStyle(i10);
        XSSFWorkbook workbook = getWorkbook();
        if (colDefaultStyle == -1) {
            colDefaultStyle = 0;
        }
        return workbook.getCellStyleAt((short) colDefaultStyle);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getColumnWidth(int i10) {
        CTCol column = this.columnHelper.getColumn(i10, false);
        return (int) (((column == null || !column.isSetWidth()) ? getDefaultColumnWidth() : column.getWidth()) * 256.0d);
    }

    public CommentsTable getCommentsTable(boolean z4) {
        if (this.sheetComments == null && z4) {
            try {
                this.sheetComments = (CommentsTable) createRelationship(XSSFRelation.SHEET_COMMENTS, XSSFFactory.getInstance(), (int) this.sheet.getSheetId());
            } catch (PartAlreadyExistsException unused) {
                this.sheetComments = (CommentsTable) createRelationship(XSSFRelation.SHEET_COMMENTS, XSSFFactory.getInstance(), -1);
            }
        }
        return this.sheetComments;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public DataValidationHelper getDataValidationHelper() {
        return this.dataValidationHelper;
    }

    public List<XSSFDataValidation> getDataValidations() {
        ArrayList arrayList = new ArrayList();
        CTDataValidations dataValidations = this.worksheet.getDataValidations();
        if (dataValidations != null && dataValidations.getCount() > 0) {
            for (CTDataValidation cTDataValidation : dataValidations.getDataValidationArray()) {
                CellRangeAddressList cellRangeAddressList = new CellRangeAddressList();
                Iterator it = cTDataValidation.getSqref().iterator();
                while (it.hasNext()) {
                    for (String str : ((String) it.next()).split(" ")) {
                        String[] strArrSplit = str.split(":");
                        CellReference cellReference = new CellReference(strArrSplit[0]);
                        CellReference cellReference2 = strArrSplit.length > 1 ? new CellReference(strArrSplit[1]) : cellReference;
                        cellRangeAddressList.addCellRangeAddress(new CellRangeAddress(cellReference.getRow(), cellReference2.getRow(), cellReference.getCol(), cellReference2.getCol()));
                    }
                }
                arrayList.add(new XSSFDataValidation(cellRangeAddressList, cTDataValidation));
            }
        }
        return arrayList;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getDefaultColumnWidth() {
        CTSheetFormatPr sheetFormatPr = this.worksheet.getSheetFormatPr();
        if (sheetFormatPr == null) {
            return 8;
        }
        return (int) sheetFormatPr.getBaseColWidth();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getDefaultRowHeight() {
        return (short) (getDefaultRowHeightInPoints() * 20.0f);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public float getDefaultRowHeightInPoints() {
        CTSheetFormatPr sheetFormatPr = this.worksheet.getSheetFormatPr();
        return (float) (sheetFormatPr == null ? 0.0d : sheetFormatPr.getDefaultRowHeight());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getDisplayGuts() {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        return (sheetTypeSheetPr.getOutlinePr() == null ? CTOutlinePr.Factory.newInstance() : sheetTypeSheetPr.getOutlinePr()).getShowOutlineSymbols();
    }

    public Footer getEvenFooter() {
        return new XSSFEvenFooter(getSheetTypeHeaderFooter());
    }

    public Header getEvenHeader() {
        return new XSSFEvenHeader(getSheetTypeHeaderFooter());
    }

    public XSSFCell getFirstCellInArrayFormula(XSSFCell xSSFCell) {
        for (CellRangeAddress cellRangeAddress : this.arrayFormulas) {
            if (cellRangeAddress.isInRange(xSSFCell.getRowIndex(), xSSFCell.getColumnIndex())) {
                return getRow(cellRangeAddress.getFirstRow()).getCell(cellRangeAddress.getFirstColumn());
            }
        }
        return null;
    }

    public Footer getFirstFooter() {
        return new XSSFFirstFooter(getSheetTypeHeaderFooter());
    }

    public Header getFirstHeader() {
        return new XSSFFirstHeader(getSheetTypeHeaderFooter());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getFirstRowNum() {
        if (this._rows.size() == 0) {
            return 0;
        }
        return this._rows.firstKey().intValue();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getFitToPage() {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        return ((sheetTypeSheetPr == null || !sheetTypeSheetPr.isSetPageSetUpPr()) ? CTPageSetUpPr.Factory.newInstance() : sheetTypeSheetPr.getPageSetUpPr()).getFitToPage();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Footer getFooter() {
        return getOddFooter();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getForceFormulaRecalculation() {
        if (this.worksheet.isSetSheetCalcPr()) {
            return this.worksheet.getSheetCalcPr().getFullCalcOnLoad();
        }
        return false;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Header getHeader() {
        return getOddHeader();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getHorizontallyCenter() {
        CTPrintOptions printOptions = this.worksheet.getPrintOptions();
        return printOptions != null && printOptions.getHorizontalCentered();
    }

    public XSSFHyperlink getHyperlink(int i10, int i11) {
        String asString = new CellReference(i10, i11).formatAsString();
        for (XSSFHyperlink xSSFHyperlink : this.hyperlinks) {
            if (xSSFHyperlink.getCellRef().equals(asString)) {
                return xSSFHyperlink;
            }
        }
        return null;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getLastRowNum() {
        if (this._rows.size() == 0) {
            return 0;
        }
        return this._rows.lastKey().intValue();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getLeftCol() {
        return new CellReference(this.worksheet.getSheetViews().getSheetViewArray(0).getTopLeftCell()).getCol();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public double getMargin(short s9) {
        if (!this.worksheet.isSetPageMargins()) {
            return 0.0d;
        }
        CTPageMargins pageMargins = this.worksheet.getPageMargins();
        if (s9 == 0) {
            return pageMargins.getLeft();
        }
        if (s9 == 1) {
            return pageMargins.getRight();
        }
        if (s9 == 2) {
            return pageMargins.getTop();
        }
        if (s9 == 3) {
            return pageMargins.getBottom();
        }
        if (s9 == 4) {
            return pageMargins.getHeader();
        }
        if (s9 == 5) {
            return pageMargins.getFooter();
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown margin constant:  ", s9));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getMergedRegion(int i10) {
        CTMergeCells mergeCells = this.worksheet.getMergeCells();
        if (mergeCells != null) {
            return CellRangeAddress.valueOf(mergeCells.getMergeCellArray(i10).getRef());
        }
        throw new IllegalStateException("This worksheet does not contain merged regions");
    }

    public int getNumHyperlinks() {
        return this.hyperlinks.size();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getNumMergedRegions() {
        CTMergeCells mergeCells = this.worksheet.getMergeCells();
        if (mergeCells == null) {
            return 0;
        }
        return mergeCells.sizeOfMergeCellArray();
    }

    public int getNumberOfComments() {
        CommentsTable commentsTable = this.sheetComments;
        if (commentsTable == null) {
            return 0;
        }
        return commentsTable.getNumberOfComments();
    }

    public Footer getOddFooter() {
        return new XSSFOddFooter(getSheetTypeHeaderFooter());
    }

    public Header getOddHeader() {
        return new XSSFOddHeader(getSheetTypeHeaderFooter());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public PaneInformation getPaneInformation() {
        CTPane pane = getDefaultSheetView().getPane();
        if (pane == null) {
            return null;
        }
        CellReference cellReference = pane.isSetTopLeftCell() ? new CellReference(pane.getTopLeftCell()) : null;
        return new PaneInformation((short) pane.getXSplit(), (short) pane.getYSplit(), (short) (cellReference == null ? 0 : cellReference.getRow()), cellReference == null ? (short) 0 : cellReference.getCol(), (byte) (pane.getActivePane().intValue() - 1), pane.getState() == STPaneState.FROZEN);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int getPhysicalNumberOfRows() {
        return this._rows.size();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getProtect() {
        return this.worksheet.isSetSheetProtection() && sheetProtectionEnabled();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingColumns() {
        return getRepeatingRowsOrColums(false);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRangeAddress getRepeatingRows() {
        return getRepeatingRowsOrColums(true);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public int[] getRowBreaks() {
        if (!this.worksheet.isSetRowBreaks() || this.worksheet.getRowBreaks().sizeOfBrkArray() == 0) {
            return new int[0];
        }
        CTBreak[] brkArray = this.worksheet.getRowBreaks().getBrkArray();
        int[] iArr = new int[brkArray.length];
        for (int i10 = 0; i10 < brkArray.length; i10++) {
            iArr[i10] = ((int) brkArray[i10].getId()) - 1;
        }
        return iArr;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsBelow() {
        CTSheetPr sheetPr = this.worksheet.getSheetPr();
        CTOutlinePr outlinePr = (sheetPr == null || !sheetPr.isSetOutlinePr()) ? null : sheetPr.getOutlinePr();
        return outlinePr == null || outlinePr.getSummaryBelow();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getRowSumsRight() {
        CTSheetPr sheetPr = this.worksheet.getSheetPr();
        return ((sheetPr == null || !sheetPr.isSetOutlinePr()) ? CTOutlinePr.Factory.newInstance() : sheetPr.getOutlinePr()).getSummaryRight();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getScenarioProtect() {
        return this.worksheet.isSetSheetProtection() && this.worksheet.getSheetProtection().getScenarios();
    }

    public CTCellFormula getSharedFormula(int i10) {
        return this.sharedFormulas.get(Integer.valueOf(i10));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public String getSheetName() {
        return this.sheet.getName();
    }

    public List<XSSFTable> getTables() {
        return new ArrayList(this.tables.values());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public short getTopRow() {
        return (short) new CellReference(getSheetTypeSheetView().getTopLeftCell()).getRow();
    }

    public XSSFVMLDrawing getVMLDrawing(boolean z4) {
        CTLegacyDrawing cTLegacyDrawing = getCTLegacyDrawing();
        XSSFVMLDrawing xSSFVMLDrawing = null;
        if (cTLegacyDrawing == null) {
            if (!z4) {
                return null;
            }
            OPCPackage oPCPackage = getPackagePart().getPackage();
            XSSFRelation xSSFRelation = XSSFRelation.VML_DRAWINGS;
            XSSFVMLDrawing xSSFVMLDrawing2 = (XSSFVMLDrawing) createRelationship(xSSFRelation, XSSFFactory.getInstance(), oPCPackage.getPartsByContentType(xSSFRelation.getContentType()).size() + 1);
            this.worksheet.addNewLegacyDrawing().setId(xSSFVMLDrawing2.getPackageRelationship().getId());
            return xSSFVMLDrawing2;
        }
        Iterator<POIXMLDocumentPart> it = getRelations().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            POIXMLDocumentPart next = it.next();
            if (next instanceof XSSFVMLDrawing) {
                XSSFVMLDrawing xSSFVMLDrawing3 = (XSSFVMLDrawing) next;
                if (xSSFVMLDrawing3.getPackageRelationship().getId().equals(cTLegacyDrawing.getId())) {
                    xSSFVMLDrawing = xSSFVMLDrawing3;
                }
            }
        }
        if (xSSFVMLDrawing != null) {
            return xSSFVMLDrawing;
        }
        logger.log(7, "Can't find VML drawing with id=" + cTLegacyDrawing.getId() + " in the list of the sheet's relationships");
        return xSSFVMLDrawing;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean getVerticallyCenter() {
        CTPrintOptions printOptions = this.worksheet.getPrintOptions();
        return printOptions != null && printOptions.getVerticalCentered();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupColumn(int i10, int i11) {
        groupColumn1Based(i10 + 1, i11 + 1);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void groupRow(int i10, int i11) {
        while (i10 <= i11) {
            XSSFRow row = getRow(i10);
            if (row == null) {
                row = createRow(i10);
            }
            CTRow cTRow = row.getCTRow();
            cTRow.setOutlineLevel((short) (cTRow.getOutlineLevel() + 1));
            i10++;
        }
        setSheetFormatPrOutlineLevelRow();
    }

    public boolean hasComments() {
        CommentsTable commentsTable = this.sheetComments;
        return commentsTable != null && commentsTable.getNumberOfComments() > 0;
    }

    public boolean isAutoFilterLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getAutoFilter();
    }

    public boolean isCellInArrayFormulaContext(XSSFCell xSSFCell) {
        Iterator<CellRangeAddress> it = this.arrayFormulas.iterator();
        while (it.hasNext()) {
            if (it.next().isInRange(xSSFCell.getRowIndex(), xSSFCell.getColumnIndex())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnBroken(int i10) {
        for (int i11 : getColumnBreaks()) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isColumnHidden(int i10) {
        CTCol column = this.columnHelper.getColumn(i10, false);
        return column != null && column.getHidden();
    }

    public boolean isDeleteColumnsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getDeleteColumns();
    }

    public boolean isDeleteRowsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getDeleteRows();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayFormulas() {
        return getSheetTypeSheetView().getShowFormulas();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayGridlines() {
        return getSheetTypeSheetView().getShowGridLines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayRowColHeadings() {
        return getSheetTypeSheetView().getShowRowColHeaders();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isDisplayZeros() {
        CTSheetView defaultSheetView = getDefaultSheetView();
        if (defaultSheetView == null) {
            return true;
        }
        return defaultSheetView.getShowZeros();
    }

    public boolean isFormatCellsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getFormatCells();
    }

    public boolean isFormatColumnsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getFormatColumns();
    }

    public boolean isFormatRowsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getFormatRows();
    }

    public boolean isInsertColumnsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getInsertColumns();
    }

    public boolean isInsertHyperlinksLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getInsertHyperlinks();
    }

    public boolean isInsertRowsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getInsertRows();
    }

    public boolean isObjectsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getObjects();
    }

    public boolean isPivotTablesLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getPivotTables();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isPrintGridlines() {
        CTPrintOptions printOptions = this.worksheet.getPrintOptions();
        return printOptions != null && printOptions.getGridLines();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRightToLeft() {
        CTSheetView defaultSheetView = getDefaultSheetView();
        if (defaultSheetView == null) {
            return false;
        }
        return defaultSheetView.getRightToLeft();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isRowBroken(int i10) {
        for (int i11 : getRowBreaks()) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean isScenariosLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getScenarios();
    }

    public boolean isSelectLockedCellsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getSelectLockedCells();
    }

    public boolean isSelectUnlockedCellsLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getSelectUnlockedCells();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public boolean isSelected() {
        CTSheetView defaultSheetView = getDefaultSheetView();
        return defaultSheetView != null && defaultSheetView.getTabSelected();
    }

    public boolean isSheetLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getSheet();
    }

    public boolean isSortLocked() {
        createProtectionFieldIfNotPresent();
        return sheetProtectionEnabled() && this.worksheet.getSheetProtection().getSort();
    }

    @Override // java.lang.Iterable
    public Iterator<Row> iterator() {
        return rowIterator();
    }

    public void lockAutoFilter() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setAutoFilter(true);
    }

    public void lockDeleteColumns() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setDeleteColumns(true);
    }

    public void lockDeleteRows() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setDeleteRows(true);
    }

    public void lockFormatCells() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setDeleteColumns(true);
    }

    public void lockFormatColumns() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setFormatColumns(true);
    }

    public void lockFormatRows() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setFormatRows(true);
    }

    public void lockInsertColumns() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setInsertColumns(true);
    }

    public void lockInsertHyperlinks() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setInsertHyperlinks(true);
    }

    public void lockInsertRows() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setInsertRows(true);
    }

    public void lockObjects() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setObjects(true);
    }

    public void lockPivotTables() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setPivotTables(true);
    }

    public void lockScenarios() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setScenarios(true);
    }

    public void lockSelectLockedCells() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setSelectLockedCells(true);
    }

    public void lockSelectUnlockedCells() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setSelectUnlockedCells(true);
    }

    public void lockSort() {
        createProtectionFieldIfNotPresent();
        this.worksheet.getSheetProtection().setSort(true);
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void onDocumentCreate() {
        CTWorksheet cTWorksheetNewSheet = newSheet();
        this.worksheet = cTWorksheetNewSheet;
        initRows(cTWorksheetNewSheet);
        this.columnHelper = new ColumnHelper(this.worksheet);
        this.hyperlinks = new ArrayList();
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void onDocumentRead() {
        try {
            read(getPackagePart().getInputStream());
        } catch (IOException e) {
            throw new POIXMLException(e);
        }
    }

    public void onReadCell(XSSFCell xSSFCell) {
        CTCellFormula f10 = xSSFCell.getCTCell().getF();
        if (f10 != null && f10.getT() == STCellFormulaType.SHARED && f10.isSetRef() && f10.getStringValue() != null) {
            CTCellFormula cTCellFormula = (CTCellFormula) f10.copy();
            CellRangeAddress cellRangeAddressValueOf = CellRangeAddress.valueOf(cTCellFormula.getRef());
            CellReference cellReference = new CellReference(xSSFCell);
            if (cellReference.getCol() > cellRangeAddressValueOf.getFirstColumn() || cellReference.getRow() > cellRangeAddressValueOf.getFirstRow()) {
                cTCellFormula.setRef(new CellRangeAddress(Math.max(cellReference.getRow(), cellRangeAddressValueOf.getFirstRow()), cellRangeAddressValueOf.getLastRow(), Math.max((int) cellReference.getCol(), cellRangeAddressValueOf.getFirstColumn()), cellRangeAddressValueOf.getLastColumn()).formatAsString());
            }
            this.sharedFormulas.put(Integer.valueOf((int) f10.getSi()), cTCellFormula);
        }
        if (f10 == null || f10.getT() != STCellFormulaType.ARRAY || f10.getRef() == null) {
            return;
        }
        this.arrayFormulas.add(CellRangeAddress.valueOf(f10.getRef()));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void protectSheet(String str) {
        if (str == null) {
            this.worksheet.unsetSheetProtection();
            return;
        }
        CTSheetProtection cTSheetProtectionAddNewSheetProtection = this.worksheet.addNewSheetProtection();
        cTSheetProtectionAddNewSheetProtection.xsetPassword(stringToExcelPassword(str));
        cTSheetProtectionAddNewSheetProtection.setSheet(true);
        cTSheetProtectionAddNewSheetProtection.setScenarios(true);
        cTSheetProtectionAddNewSheetProtection.setObjects(true);
    }

    public void read(InputStream inputStream) throws IOException {
        try {
            CTWorksheet worksheet = WorksheetDocument.Factory.parse(inputStream).getWorksheet();
            this.worksheet = worksheet;
            initRows(worksheet);
            this.columnHelper = new ColumnHelper(this.worksheet);
            Iterator<POIXMLDocumentPart> it = getRelations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                POIXMLDocumentPart next = it.next();
                if (next instanceof CommentsTable) {
                    this.sheetComments = (CommentsTable) next;
                    break;
                } else if (next instanceof XSSFTable) {
                    this.tables.put(next.getPackageRelationship().getId(), (XSSFTable) next);
                }
            }
            initHyperlinks();
        } catch (XmlException e) {
            throw new POIXMLException(e);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<XSSFCell> removeArrayFormula(Cell cell) {
        if (cell.getSheet() != this) {
            throw new IllegalArgumentException("Specified cell does not belong to this sheet.");
        }
        for (CellRangeAddress cellRangeAddress : this.arrayFormulas) {
            if (cellRangeAddress.isInRange(cell.getRowIndex(), cell.getColumnIndex())) {
                this.arrayFormulas.remove(cellRangeAddress);
                CellRange<XSSFCell> cellRange = getCellRange(cellRangeAddress);
                Iterator<C> it = cellRange.iterator();
                while (it.hasNext()) {
                    ((XSSFCell) it.next()).setCellType(3);
                }
                return cellRange;
            }
        }
        throw new IllegalArgumentException(Q.e("Cell ", ((XSSFCell) cell).getCTCell().getR(), " is not part of an array formula."));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeColumnBreak(int i10) {
        if (this.worksheet.isSetColBreaks()) {
            CTPageBreak colBreaks = this.worksheet.getColBreaks();
            CTBreak[] brkArray = colBreaks.getBrkArray();
            for (int i11 = 0; i11 < brkArray.length; i11++) {
                if (brkArray[i11].getId() == i10 + 1) {
                    colBreaks.removeBrk(i11);
                }
            }
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeMergedRegion(int i10) {
        CTMergeCells mergeCells = this.worksheet.getMergeCells();
        int iSizeOfMergeCellArray = mergeCells.sizeOfMergeCellArray() - 1;
        CTMergeCell[] cTMergeCellArr = new CTMergeCell[iSizeOfMergeCellArray];
        for (int i11 = 0; i11 < mergeCells.sizeOfMergeCellArray(); i11++) {
            if (i11 < i10) {
                cTMergeCellArr[i11] = mergeCells.getMergeCellArray(i11);
            } else if (i11 > i10) {
                cTMergeCellArr[i11 - 1] = mergeCells.getMergeCellArray(i11);
            }
        }
        if (iSizeOfMergeCellArray > 0) {
            mergeCells.setMergeCellArray(cTMergeCellArr);
        } else {
            this.worksheet.unsetMergeCells();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRowBreak(int i10) {
        if (this.worksheet.isSetRowBreaks()) {
            CTPageBreak rowBreaks = this.worksheet.getRowBreaks();
            CTBreak[] brkArray = rowBreaks.getBrkArray();
            for (int i11 = 0; i11 < brkArray.length; i11++) {
                if (brkArray[i11].getId() == i10 + 1) {
                    rowBreaks.removeBrk(i11);
                }
            }
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public Iterator<Row> rowIterator() {
        return this._rows.values().iterator();
    }

    public void setActiveCell(String str) {
        CTSelection sheetTypeSelection = getSheetTypeSelection();
        sheetTypeSelection.setActiveCell(str);
        sheetTypeSelection.setSqref(Arrays.asList(str));
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public CellRange<XSSFCell> setArrayFormula(String str, CellRangeAddress cellRangeAddress) {
        CellRange<XSSFCell> cellRange = getCellRange(cellRangeAddress);
        ((XSSFCell) cellRange.getTopLeftCell()).setCellArrayFormula(str, cellRangeAddress);
        this.arrayFormulas.add(cellRangeAddress);
        return cellRange;
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setAutobreaks(boolean z4) {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        (sheetTypeSheetPr.isSetPageSetUpPr() ? sheetTypeSheetPr.getPageSetUpPr() : sheetTypeSheetPr.addNewPageSetUpPr()).setAutoPageBreaks(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnBreak(int i10) {
        if (isColumnBroken(i10)) {
            return;
        }
        boolean zIsSetColBreaks = this.worksheet.isSetColBreaks();
        CTWorksheet cTWorksheet = this.worksheet;
        CTPageBreak colBreaks = zIsSetColBreaks ? cTWorksheet.getColBreaks() : cTWorksheet.addNewColBreaks();
        CTBreak cTBreakAddNewBrk = colBreaks.addNewBrk();
        cTBreakAddNewBrk.setId(i10 + 1);
        cTBreakAddNewBrk.setMan(true);
        cTBreakAddNewBrk.setMax(SpreadsheetVersion.EXCEL2007.getLastRowIndex());
        colBreaks.setCount(colBreaks.sizeOfBrkArray());
        colBreaks.setManualBreakCount(colBreaks.sizeOfBrkArray());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnGroupCollapsed(int i10, boolean z4) {
        if (z4) {
            collapseColumn(i10);
        } else {
            expandColumn(i10);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnHidden(int i10, boolean z4) {
        this.columnHelper.setColHidden(i10, z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setColumnWidth(int i10, int i11) {
        if (i11 > 65280) {
            throw new IllegalArgumentException("The maximum column width for an individual cell is 255 characters.");
        }
        long j10 = i10;
        this.columnHelper.setColWidth(j10, ((double) i11) / 256.0d);
        this.columnHelper.setCustomWidth(j10, true);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnStyle(int i10, CellStyle cellStyle) {
        this.columnHelper.setColDefaultStyle(i10, cellStyle);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultColumnWidth(int i10) {
        getSheetTypeSheetFormatPr().setBaseColWidth(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeight(short s9) {
        setDefaultRowHeightInPoints(s9 / 20.0f);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDefaultRowHeightInPoints(float f10) {
        CTSheetFormatPr sheetTypeSheetFormatPr = getSheetTypeSheetFormatPr();
        sheetTypeSheetFormatPr.setDefaultRowHeight(f10);
        sheetTypeSheetFormatPr.setCustomHeight(true);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayFormulas(boolean z4) {
        getSheetTypeSheetView().setShowFormulas(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGridlines(boolean z4) {
        getSheetTypeSheetView().setShowGridLines(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayGuts(boolean z4) {
        CTSheetPr sheetTypeSheetPr = getSheetTypeSheetPr();
        (sheetTypeSheetPr.getOutlinePr() == null ? sheetTypeSheetPr.addNewOutlinePr() : sheetTypeSheetPr.getOutlinePr()).setShowOutlineSymbols(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayRowColHeadings(boolean z4) {
        getSheetTypeSheetView().setShowRowColHeaders(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setDisplayZeros(boolean z4) {
        getSheetTypeSheetView().setShowZeros(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setFitToPage(boolean z4) {
        getSheetTypePageSetUpPr().setFitToPage(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setForceFormulaRecalculation(boolean z4) {
        CTCalcPr calcPr = getWorkbook().getCTWorkbook().getCalcPr();
        if (this.worksheet.isSetSheetCalcPr()) {
            this.worksheet.getSheetCalcPr().setFullCalcOnLoad(z4);
        } else if (z4) {
            this.worksheet.addNewSheetCalcPr().setFullCalcOnLoad(z4);
        }
        if (z4 && calcPr != null && calcPr.getCalcMode() == STCalcMode.MANUAL) {
            calcPr.setCalcMode(STCalcMode.AUTO);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setHorizontallyCenter(boolean z4) {
        boolean zIsSetPrintOptions = this.worksheet.isSetPrintOptions();
        CTWorksheet cTWorksheet = this.worksheet;
        (zIsSetPrintOptions ? cTWorksheet.getPrintOptions() : cTWorksheet.addNewPrintOptions()).setHorizontalCentered(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setMargin(short s9, double d) {
        boolean zIsSetPageMargins = this.worksheet.isSetPageMargins();
        CTWorksheet cTWorksheet = this.worksheet;
        CTPageMargins pageMargins = zIsSetPageMargins ? cTWorksheet.getPageMargins() : cTWorksheet.addNewPageMargins();
        if (s9 == 0) {
            pageMargins.setLeft(d);
            return;
        }
        if (s9 == 1) {
            pageMargins.setRight(d);
            return;
        }
        if (s9 == 2) {
            pageMargins.setTop(d);
            return;
        }
        if (s9 == 3) {
            pageMargins.setBottom(d);
        } else if (s9 == 4) {
            pageMargins.setHeader(d);
        } else {
            if (s9 != 5) {
                throw new IllegalArgumentException(C0644w3.i("Unknown margin constant:  ", s9));
            }
            pageMargins.setFooter(d);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setPrintGridlines(boolean z4) {
        boolean zIsSetPrintOptions = this.worksheet.isSetPrintOptions();
        CTWorksheet cTWorksheet = this.worksheet;
        (zIsSetPrintOptions ? cTWorksheet.getPrintOptions() : cTWorksheet.addNewPrintOptions()).setGridLines(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingColumns(CellRangeAddress cellRangeAddress) {
        setRepeatingRowsAndColumns(getRepeatingRows(), cellRangeAddress);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRepeatingRows(CellRangeAddress cellRangeAddress) {
        setRepeatingRowsAndColumns(cellRangeAddress, getRepeatingColumns());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRightToLeft(boolean z4) {
        getDefaultSheetView().setRightToLeft(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowBreak(int i10) {
        CTPageBreak rowBreaks = this.worksheet.isSetRowBreaks() ? this.worksheet.getRowBreaks() : this.worksheet.addNewRowBreaks();
        if (isRowBroken(i10)) {
            return;
        }
        CTBreak cTBreakAddNewBrk = rowBreaks.addNewBrk();
        cTBreakAddNewBrk.setId(i10 + 1);
        cTBreakAddNewBrk.setMan(true);
        cTBreakAddNewBrk.setMax(SpreadsheetVersion.EXCEL2007.getLastColumnIndex());
        rowBreaks.setCount(rowBreaks.sizeOfBrkArray());
        rowBreaks.setManualBreakCount(rowBreaks.sizeOfBrkArray());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowGroupCollapsed(int i10, boolean z4) {
        if (z4) {
            collapseRow(i10);
        } else {
            expandRow(i10);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsBelow(boolean z4) {
        ensureOutlinePr().setSummaryBelow(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setRowSumsRight(boolean z4) {
        ensureOutlinePr().setSummaryRight(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setSelected(boolean z4) {
        for (CTSheetView cTSheetView : getSheetTypeSheetViews().getSheetViewArray()) {
            cTSheetView.setTabSelected(z4);
        }
    }

    public void setTabColor(int i10) {
        CTSheetPr sheetPr = this.worksheet.getSheetPr();
        if (sheetPr == null) {
            sheetPr = this.worksheet.addNewSheetPr();
        }
        CTColor cTColorNewInstance = CTColor.Factory.newInstance();
        cTColorNewInstance.setIndexed(i10);
        sheetPr.setTabColor(cTColorNewInstance);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setVerticallyCenter(boolean z4) {
        boolean zIsSetPrintOptions = this.worksheet.isSetPrintOptions();
        CTWorksheet cTWorksheet = this.worksheet;
        (zIsSetPrintOptions ? cTWorksheet.getPrintOptions() : cTWorksheet.addNewPrintOptions()).setVerticalCentered(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void setZoom(int i10, int i11) {
        setZoom((i10 * 100) / i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12) {
        shiftRows(i10, i11, i12, false, false);
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void showInPane(short s9, short s10) {
        getPane().setTopLeftCell(new CellReference((int) s9, s10).formatAsString());
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupColumn(int i10, int i11) {
        CTCols colsArray = this.worksheet.getColsArray(0);
        while (i10 <= i11) {
            CTCol column = this.columnHelper.getColumn(i10, false);
            if (column != null) {
                column.setOutlineLevel((short) (column.getOutlineLevel() - 1));
                i10 = (int) column.getMax();
                if (column.getOutlineLevel() <= 0) {
                    this.worksheet.getColsArray(0).removeCol(this.columnHelper.getIndexOfColumn(colsArray, column));
                }
            }
            i10++;
        }
        this.worksheet.setColsArray(0, colsArray);
        setSheetFormatPrOutlineLevelCol();
    }

    @Override // org.apache.poi.ss.usermodel.Sheet
    public void ungroupRow(int i10, int i11) {
        while (i10 <= i11) {
            XSSFRow row = getRow(i10);
            if (row != null) {
                CTRow cTRow = row.getCTRow();
                cTRow.setOutlineLevel((short) (cTRow.getOutlineLevel() - 1));
                if (cTRow.getOutlineLevel() == 0 && row.getFirstCellNum() == -1) {
                    removeRow(row);
                }
            }
            i10++;
        }
        setSheetFormatPrOutlineLevelRow();
    }

    public void write(OutputStream outputStream) throws IOException {
        if (this.worksheet.sizeOfColsArray() == 1 && this.worksheet.getColsArray(0).sizeOfColArray() == 0) {
            this.worksheet.setColsArray(null);
        }
        if (this.hyperlinks.size() > 0) {
            if (this.worksheet.getHyperlinks() == null) {
                this.worksheet.addNewHyperlinks();
            }
            int size = this.hyperlinks.size();
            CTHyperlink[] cTHyperlinkArr = new CTHyperlink[size];
            for (int i10 = 0; i10 < size; i10++) {
                XSSFHyperlink xSSFHyperlink = this.hyperlinks.get(i10);
                xSSFHyperlink.generateRelationIfNeeded(getPackagePart());
                cTHyperlinkArr[i10] = xSSFHyperlink.getCTHyperlink();
            }
            this.worksheet.getHyperlinks().setHyperlinkArray(cTHyperlinkArr);
        }
        Iterator<XSSFRow> it = this._rows.values().iterator();
        while (it.hasNext()) {
            it.next().onDocumentWrite();
        }
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setSaveSyntheticDocumentElement(new QName(CTWorksheet.type.getName().getNamespaceURI(), "worksheet"));
        HashMap map = new HashMap();
        map.put(STRelationshipId.type.getName().getNamespaceURI(), "r");
        xmlOptions.setSaveSuggestedPrefixes(map);
        this.worksheet.save(outputStream, xmlOptions);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void autoSizeColumn(int i10, boolean z4) {
        double columnWidth = SheetUtil.getColumnWidth(this, i10, z4);
        if (columnWidth != -1.0d) {
            double d = columnWidth * 256.0d;
            double d10 = 65280;
            if (d > d10) {
                d = d10;
            }
            setColumnWidth(i10, (int) d);
            this.columnHelper.setColBestFit(i10, true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createDrawingPatriarch()Lorg/apache/poi/ss/usermodel/Drawing; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFDrawing createDrawingPatriarch() {
        XSSFDrawing xSSFDrawing;
        CTDrawing cTDrawing = getCTDrawing();
        if (cTDrawing == null) {
            OPCPackage oPCPackage = getPackagePart().getPackage();
            XSSFRelation xSSFRelation = XSSFRelation.DRAWINGS;
            XSSFDrawing xSSFDrawing2 = (XSSFDrawing) createRelationship(xSSFRelation, XSSFFactory.getInstance(), oPCPackage.getPartsByContentType(xSSFRelation.getContentType()).size() + 1);
            this.worksheet.addNewDrawing().setId(xSSFDrawing2.getPackageRelationship().getId());
            return xSSFDrawing2;
        }
        Iterator<POIXMLDocumentPart> it = getRelations().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            POIXMLDocumentPart next = it.next();
            if (next instanceof XSSFDrawing) {
                XSSFDrawing xSSFDrawing3 = (XSSFDrawing) next;
                xSSFDrawing = xSSFDrawing3.getPackageRelationship().getId().equals(cTDrawing.getId()) ? xSSFDrawing3 : null;
            }
        }
        if (xSSFDrawing == null) {
            logger.log(7, "Can't find drawing with id=" + cTDrawing.getId() + " in the list of the sheet's relationships");
        }
        return xSSFDrawing;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void createFreezePane(int i10, int i11, int i12, int i13) {
        CTSheetView defaultSheetView = getDefaultSheetView();
        if (i10 == 0 && i11 == 0) {
            if (defaultSheetView.isSetPane()) {
                defaultSheetView.unsetPane();
            }
            defaultSheetView.setSelectionArray(null);
            return;
        }
        if (!defaultSheetView.isSetPane()) {
            defaultSheetView.addNewPane();
        }
        CTPane pane = defaultSheetView.getPane();
        if (i10 > 0) {
            pane.setXSplit(i10);
        } else if (pane.isSetXSplit()) {
            pane.unsetXSplit();
        }
        if (i11 > 0) {
            pane.setYSplit(i11);
        } else if (pane.isSetYSplit()) {
            pane.unsetYSplit();
        }
        pane.setState(STPaneState.FROZEN);
        if (i11 == 0) {
            pane.setTopLeftCell(new CellReference(0, i12).formatAsString());
            pane.setActivePane(STPane.TOP_RIGHT);
        } else if (i10 == 0) {
            pane.setTopLeftCell(new CellReference(i13, 0).formatAsString());
            pane.setActivePane(STPane.BOTTOM_LEFT);
        } else {
            pane.setTopLeftCell(new CellReference(i13, i12).formatAsString());
            pane.setActivePane(STPane.BOTTOM_RIGHT);
        }
        defaultSheetView.setSelectionArray(null);
        defaultSheetView.addNewSelection().setPane(pane.getActivePane());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createRow(I)Lorg/apache/poi/ss/usermodel/Row; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFRow createRow(int i10) {
        CTRow cTRowAddNewRow;
        XSSFRow xSSFRow = this._rows.get(Integer.valueOf(i10));
        if (xSSFRow != null) {
            cTRowAddNewRow = xSSFRow.getCTRow();
            cTRowAddNewRow.set(CTRow.Factory.newInstance());
        } else if (this._rows.isEmpty() || i10 > this._rows.lastKey().intValue()) {
            cTRowAddNewRow = this.worksheet.getSheetData().addNewRow();
        } else {
            cTRowAddNewRow = this.worksheet.getSheetData().insertNewRow(this._rows.headMap(Integer.valueOf(i10)).size());
        }
        XSSFRow xSSFRow2 = new XSSFRow(cTRowAddNewRow, this);
        xSSFRow2.setRowNum(i10);
        this._rows.put(Integer.valueOf(i10), xSSFRow2);
        return xSSFRow2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCellComment(II)Lorg/apache/poi/ss/usermodel/Comment; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFComment getCellComment(int i10, int i11) {
        if (this.sheetComments == null) {
            return null;
        }
        CTComment cTComment = this.sheetComments.getCTComment(new CellReference(i10, i11).formatAsString());
        if (cTComment == null) {
            return null;
        }
        XSSFVMLDrawing vMLDrawing = getVMLDrawing(false);
        return new XSSFComment(this.sheetComments, cTComment, vMLDrawing != null ? vMLDrawing.findCommentShape(i10, i11) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPrintSetup()Lorg/apache/poi/ss/usermodel/PrintSetup; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFPrintSetup getPrintSetup() {
        return new XSSFPrintSetup(this.worksheet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRow(I)Lorg/apache/poi/ss/usermodel/Row; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFRow getRow(int i10) {
        return this._rows.get(Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheetConditionalFormatting()Lorg/apache/poi/ss/usermodel/SheetConditionalFormatting; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFSheetConditionalFormatting getSheetConditionalFormatting() {
        return new XSSFSheetConditionalFormatting(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getWorkbook()Lorg/apache/poi/ss/usermodel/Workbook; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFWorkbook getWorkbook() {
        return (XSSFWorkbook) getParent();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void removeRow(Row row) {
        if (row.getSheet() != this) {
            throw new IllegalArgumentException("Specified row does not belong to this sheet");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Cell> it = row.iterator();
        while (it.hasNext()) {
            arrayList.add((XSSFCell) it.next());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            row.removeCell((XSSFCell) it2.next());
        }
        int size = this._rows.headMap(Integer.valueOf(row.getRowNum())).size();
        this._rows.remove(Integer.valueOf(row.getRowNum()));
        this.worksheet.getSheetData().removeRow(size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: setAutoFilter(Lorg/apache/poi/ss/util/CellRangeAddress;)Lorg/apache/poi/ss/usermodel/AutoFilter; */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public XSSFAutoFilter setAutoFilter(CellRangeAddress cellRangeAddress) {
        CTAutoFilter autoFilter = this.worksheet.getAutoFilter();
        if (autoFilter == null) {
            autoFilter = this.worksheet.addNewAutoFilter();
        }
        autoFilter.setRef(new CellRangeAddress(cellRangeAddress.getFirstRow(), cellRangeAddress.getLastRow(), cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastColumn()).formatAsString());
        XSSFWorkbook workbook = getWorkbook();
        int sheetIndex = getWorkbook().getSheetIndex(this);
        if (workbook.getBuiltInName(XSSFName.BUILTIN_FILTER_DB, sheetIndex) == null) {
            XSSFName xSSFNameCreateBuiltInName = workbook.createBuiltInName(XSSFName.BUILTIN_FILTER_DB, sheetIndex);
            xSSFNameCreateBuiltInName.getCTName().setHidden(true);
            xSSFNameCreateBuiltInName.setRefersToFormula(new CellReference(getSheetName(), cellRangeAddress.getFirstRow(), cellRangeAddress.getFirstColumn(), true, true).formatAsString() + ":" + new CellReference(null, cellRangeAddress.getLastRow(), cellRangeAddress.getLastColumn(), true, true).formatAsString());
        }
        return new XSSFAutoFilter(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Sheet
    public void shiftRows(int i10, int i11, int i12, boolean z4, boolean z7) {
        Iterator<Row> itRowIterator = rowIterator();
        while (itRowIterator.hasNext()) {
            XSSFRow xSSFRow = (XSSFRow) itRowIterator.next();
            int rowNum = xSSFRow.getRowNum();
            if (rowNum >= i10) {
                if (!z4) {
                    xSSFRow.setHeight((short) -1);
                }
                if (removeRow(i10, i11, i12, rowNum)) {
                    this.worksheet.getSheetData().removeRow(this._rows.headMap(Integer.valueOf(xSSFRow.getRowNum())).size());
                    itRowIterator.remove();
                } else if (rowNum >= i10 && rowNum <= i11) {
                    xSSFRow.shift(i12);
                }
                CommentsTable commentsTable = this.sheetComments;
                if (commentsTable != null) {
                    for (CTComment cTComment : commentsTable.getCTComments().getCommentList().getCommentArray()) {
                        CellReference cellReference = new CellReference(cTComment.getRef());
                        if (cellReference.getRow() == rowNum) {
                            cTComment.setRef(new CellReference(rowNum + i12, cellReference.getCol()).formatAsString());
                        }
                    }
                }
            }
        }
        XSSFRowShifter xSSFRowShifter = new XSSFRowShifter(this);
        FormulaShifter formulaShifterCreateForRowShift = FormulaShifter.createForRowShift(getWorkbook().getSheetIndex(this), i10, i11, i12);
        xSSFRowShifter.updateNamedRanges(formulaShifterCreateForRowShift);
        xSSFRowShifter.updateFormulas(formulaShifterCreateForRowShift);
        xSSFRowShifter.shiftMerged(i10, i11, i12);
        xSSFRowShifter.updateConditionalFormatting(formulaShifterCreateForRowShift);
        TreeMap<Integer, XSSFRow> treeMap = new TreeMap<>();
        for (XSSFRow xSSFRow2 : this._rows.values()) {
            treeMap.put(Integer.valueOf(xSSFRow2.getRowNum()), xSSFRow2);
        }
        this._rows = treeMap;
    }

    public void setZoom(int i10) {
        if (i10 >= 10 && i10 <= 400) {
            getSheetTypeSheetView().setZoomScale(i10);
            return;
        }
        throw new IllegalArgumentException("Valid scale values range from 10 to 400");
    }

    public XSSFSheet(PackagePart packagePart, PackageRelationship packageRelationship) {
        super(packagePart, packageRelationship);
        this.dataValidationHelper = new XSSFDataValidationHelper(this);
    }
}
