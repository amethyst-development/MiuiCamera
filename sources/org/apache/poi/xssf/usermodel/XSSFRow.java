package org.apache.poi.xssf.usermodel;

import A.C0542c0;
import A.X;
import java.util.Iterator;
import java.util.TreeMap;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.xssf.model.CalculationChain;
import org.apache.poi.xssf.model.StylesTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRow;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFRow implements Row, Comparable<XSSFRow> {
    private static final POILogger _logger = POILogFactory.getLogger(XSSFRow.class);
    private final TreeMap<Integer, XSSFCell> _cells = new TreeMap<>();
    private final CTRow _row;
    private final XSSFSheet _sheet;

    public XSSFRow(CTRow cTRow, XSSFSheet xSSFSheet) {
        this._row = cTRow;
        this._sheet = xSSFSheet;
        for (CTCell cTCell : cTRow.getCArray()) {
            XSSFCell xSSFCell = new XSSFCell(this, cTCell);
            this._cells.put(Integer.valueOf(xSSFCell.getColumnIndex()), xSSFCell);
            xSSFSheet.onReadCell(xSSFCell);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public Iterator<Cell> cellIterator() {
        return this._cells.values().iterator();
    }

    @Internal
    public CTRow getCTRow() {
        return this._row;
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getFirstCellNum() {
        return (short) (this._cells.size() == 0 ? -1 : this._cells.firstKey().intValue());
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getHeight() {
        return (short) (getHeightInPoints() * 20.0f);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public float getHeightInPoints() {
        return this._row.isSetHt() ? (float) this._row.getHt() : this._sheet.getDefaultRowHeightInPoints();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public short getLastCellNum() {
        return (short) (this._cells.size() == 0 ? -1 : this._cells.lastKey().intValue() + 1);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getPhysicalNumberOfCells() {
        return this._cells.size();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public int getRowNum() {
        return (int) (this._row.getR() - 1);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean getZeroHeight() {
        return this._row.getHidden();
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public boolean isFormatted() {
        return this._row.isSetS();
    }

    @Override // java.lang.Iterable
    public Iterator<Cell> iterator() {
        return cellIterator();
    }

    public void onDocumentWrite() {
        int i10 = 0;
        if (this._row.sizeOfCArray() == this._cells.size()) {
            Iterator<XSSFCell> it = this._cells.values().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                CTCell cTCell = it.next().getCTCell();
                int i12 = i11 + 1;
                CTCell cArray = this._row.getCArray(i11);
                String r10 = cTCell.getR();
                String r11 = cArray.getR();
                if (r10 == null) {
                    if (r11 == null) {
                        i11 = i12;
                    }
                } else if (r10.equals(r11)) {
                    i11 = i12;
                }
            }
            return;
        }
        CTCell[] cTCellArr = new CTCell[this._cells.size()];
        Iterator<XSSFCell> it2 = this._cells.values().iterator();
        while (it2.hasNext()) {
            cTCellArr[i10] = it2.next().getCTCell();
            i10++;
        }
        this._row.setCArray(cTCellArr);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void removeCell(Cell cell) {
        if (cell.getRow() != this) {
            throw new IllegalArgumentException("Specified cell does not belong to this row");
        }
        XSSFCell xSSFCell = (XSSFCell) cell;
        if (xSSFCell.isPartOfArrayFormulaGroup()) {
            xSSFCell.notifyArrayFormulaChanging();
        }
        if (cell.getCellType() == 2) {
            this._sheet.getWorkbook().onDeleteFormula(xSSFCell);
        }
        this._cells.remove(Integer.valueOf(cell.getColumnIndex()));
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeight(short s9) {
        if (s9 != -1) {
            this._row.setHt(((double) s9) / 20.0d);
            this._row.setCustomHeight(true);
            return;
        }
        if (this._row.isSetHt()) {
            this._row.unsetHt();
        }
        if (this._row.isSetCustomHeight()) {
            this._row.unsetCustomHeight();
        }
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setHeightInPoints(float f10) {
        setHeight((short) (f10 != -1.0f ? 20.0f * f10 : -1.0f));
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowNum(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL2007.getLastRowIndex();
        if (i10 < 0 || i10 > lastRowIndex) {
            throw new IllegalArgumentException(X.g(i10, lastRowIndex, "Invalid row number (", ") outside allowable range (0..", ")"));
        }
        this._row.setR(i10 + 1);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setRowStyle(CellStyle cellStyle) {
        if (cellStyle == null) {
            if (this._row.isSetS()) {
                this._row.unsetS();
                this._row.unsetCustomFormat();
                return;
            }
            return;
        }
        XSSFCellStyle xSSFCellStyle = (XSSFCellStyle) cellStyle;
        xSSFCellStyle.verifyBelongsToStylesSource(getSheet().getWorkbook().getStylesSource());
        this._row.setS(r0.putStyle(xSSFCellStyle));
        this._row.setCustomFormat(true);
    }

    @Override // org.apache.poi.ss.usermodel.Row
    public void setZeroHeight(boolean z4) {
        this._row.setHidden(z4);
    }

    public void shift(int i10) {
        int rowNum = getRowNum() + i10;
        CalculationChain calculationChain = this._sheet.getWorkbook().getCalculationChain();
        int sheetId = (int) this._sheet.sheet.getSheetId();
        String str = "Row[rownum=" + getRowNum() + "] contains cell(s) included in a multi-cell array formula. You cannot change part of an array.";
        Iterator<Cell> it = iterator();
        while (it.hasNext()) {
            XSSFCell xSSFCell = (XSSFCell) it.next();
            if (xSSFCell.isPartOfArrayFormulaGroup()) {
                xSSFCell.notifyArrayFormulaChanging(str);
            }
            if (calculationChain != null) {
                calculationChain.removeItem(sheetId, xSSFCell.getReference());
            }
            xSSFCell.getCTCell().setR(new CellReference(rowNum, xSSFCell.getColumnIndex()).formatAsString());
        }
        setRowNum(rowNum);
    }

    public String toString() {
        return this._row.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    public int compareTo(XSSFRow xSSFRow) {
        int rowNum = getRowNum();
        if (xSSFRow.getSheet() != getSheet()) {
            throw new IllegalArgumentException("The compared rows must belong to the same XSSFSheet");
        }
        int rowNum2 = xSSFRow.getRowNum();
        if (rowNum < rowNum2) {
            return -1;
        }
        return rowNum == rowNum2 ? 0 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getRowStyle()Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFCellStyle getRowStyle() {
        if (!isFormatted()) {
            return null;
        }
        StylesTable stylesSource = getSheet().getWorkbook().getStylesSource();
        if (stylesSource.getNumCellStyles() > 0) {
            return stylesSource.getStyleAt((int) this._row.getS());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheet()Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFSheet getSheet() {
        return this._sheet;
    }

    /* JADX DEBUG: Method merged with bridge method: createCell(I)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFCell createCell(int i10) {
        return createCell(i10, 3);
    }

    /* JADX DEBUG: Method merged with bridge method: getCell(I)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFCell getCell(int i10) {
        return getCell(i10, this._sheet.getWorkbook().getMissingCellPolicy());
    }

    /* JADX DEBUG: Method merged with bridge method: createCell(II)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFCell createCell(int i10, int i11) {
        CTCell cTCellAddNewC;
        XSSFCell xSSFCell = this._cells.get(Integer.valueOf(i10));
        if (xSSFCell != null) {
            cTCellAddNewC = xSSFCell.getCTCell();
            cTCellAddNewC.set(CTCell.Factory.newInstance());
        } else {
            cTCellAddNewC = this._row.addNewC();
        }
        XSSFCell xSSFCell2 = new XSSFCell(this, cTCellAddNewC);
        xSSFCell2.setCellNum(i10);
        if (i11 != 3) {
            xSSFCell2.setCellType(i11);
        }
        this._cells.put(Integer.valueOf(i10), xSSFCell2);
        return xSSFCell2;
    }

    /* JADX DEBUG: Method merged with bridge method: getCell(ILorg/apache/poi/ss/usermodel/Row$MissingCellPolicy;)Lorg/apache/poi/ss/usermodel/Cell; */
    @Override // org.apache.poi.ss.usermodel.Row
    public XSSFCell getCell(int i10, Row.MissingCellPolicy missingCellPolicy) {
        if (i10 >= 0) {
            XSSFCell xSSFCell = this._cells.get(Integer.valueOf(i10));
            if (missingCellPolicy == Row.RETURN_NULL_AND_BLANK) {
                return xSSFCell;
            }
            if (missingCellPolicy == Row.RETURN_BLANK_AS_NULL) {
                if (xSSFCell != null && xSSFCell.getCellType() == 3) {
                    return null;
                }
                return xSSFCell;
            }
            if (missingCellPolicy == Row.CREATE_NULL_AS_BLANK) {
                return xSSFCell == null ? createCell((int) ((short) i10), 3) : xSSFCell;
            }
            StringBuilder sb2 = new StringBuilder("Illegal policy ");
            sb2.append(missingCellPolicy);
            sb2.append(" (");
            throw new IllegalArgumentException(C0542c0.k(sb2, ")", missingCellPolicy.f27292id));
        }
        throw new IllegalArgumentException("Cell index must be >= 0");
    }
}
