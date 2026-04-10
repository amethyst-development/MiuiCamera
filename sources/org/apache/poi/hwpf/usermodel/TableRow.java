package org.apache.poi.hwpf.usermodel;

import A3.H2;
import java.util.ArrayList;
import org.apache.poi.hwpf.sprm.SprmBuffer;
import org.apache.poi.hwpf.sprm.TableSprmUncompressor;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class TableRow extends Range {
    private static final short SPRM_DXAGAPHALF = -27134;
    private static final short SPRM_DYAROWHEIGHT = -27641;
    private static final short SPRM_FCANTSPLIT = 13315;
    private static final short SPRM_FTABLEHEADER = 13316;
    private static final short SPRM_TJC = 21504;
    private static final char TABLE_CELL_MARK = 7;
    private static final POILogger logger = POILogFactory.getLogger(TableRow.class);
    private TableCell[] _cells;
    private boolean _cellsFound;
    int _levelNum;
    private SprmBuffer _papx;
    private TableProperties _tprops;

    public TableRow(int i10, int i11, Table table, int i12) {
        super(i10, i11, table);
        this._cellsFound = false;
        SprmBuffer sprmBuffer = getParagraph(numParagraphs() - 1)._papx;
        this._papx = sprmBuffer;
        this._tprops = TableSprmUncompressor.uncompressTAP(sprmBuffer);
        this._levelNum = i12;
        initCells();
    }

    private void initCells() {
        if (this._cellsFound) {
            return;
        }
        short itcMac = this._tprops.getItcMac();
        ArrayList arrayList = new ArrayList(itcMac + 1);
        int i10 = 0;
        for (int i11 = 0; i11 < numParagraphs(); i11++) {
            Paragraph paragraph = getParagraph(i11);
            String strText = paragraph.text();
            if (((strText.length() > 0 && strText.charAt(strText.length() - 1) == 7) || paragraph.isEmbeddedCellMark()) && paragraph.getTableLevel() == this._levelNum) {
                TableCellDescriptor tableCellDescriptor = (this._tprops.getRgtc() == null || this._tprops.getRgtc().length <= arrayList.size()) ? new TableCellDescriptor() : this._tprops.getRgtc()[arrayList.size()];
                short s9 = (this._tprops.getRgdxaCenter() == null || this._tprops.getRgdxaCenter().length <= arrayList.size()) ? (short) 0 : this._tprops.getRgdxaCenter()[arrayList.size()];
                arrayList.add(new TableCell(getParagraph(i10).getStartOffset(), getParagraph(i11).getEndOffset(), this, this._levelNum, tableCellDescriptor, s9, ((this._tprops.getRgdxaCenter() == null || this._tprops.getRgdxaCenter().length <= arrayList.size() + 1) ? (short) 0 : this._tprops.getRgdxaCenter()[arrayList.size() + 1]) - s9));
                i10 = i11 + 1;
            }
        }
        if (i10 < numParagraphs() - 1) {
            TableCellDescriptor tableCellDescriptor2 = (this._tprops.getRgtc() == null || this._tprops.getRgtc().length <= arrayList.size()) ? new TableCellDescriptor() : this._tprops.getRgtc()[arrayList.size()];
            short s10 = (this._tprops.getRgdxaCenter() == null || this._tprops.getRgdxaCenter().length <= arrayList.size()) ? (short) 0 : this._tprops.getRgdxaCenter()[arrayList.size()];
            arrayList.add(new TableCell(i10, numParagraphs() - 1, this, this._levelNum, tableCellDescriptor2, s10, ((this._tprops.getRgdxaCenter() == null || this._tprops.getRgdxaCenter().length <= arrayList.size() + 1) ? (short) 0 : this._tprops.getRgdxaCenter()[arrayList.size() + 1]) - s10));
        }
        if (!arrayList.isEmpty()) {
            TableCell tableCell = (TableCell) H2.f(1, arrayList);
            if (tableCell.numParagraphs() == 1 && tableCell.getParagraph(0).isTableRowEnd()) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        if (arrayList.size() != itcMac) {
            logger.log(5, "Number of found table cells (" + arrayList.size() + ") for table row [" + getStartOffset() + "c; " + getEndOffset() + "c] not equals to stored property value " + ((int) itcMac));
            this._tprops.setItcMac((short) arrayList.size());
        }
        this._cells = (TableCell[]) arrayList.toArray(new TableCell[arrayList.size()]);
        this._cellsFound = true;
    }

    public boolean cantSplit() {
        return this._tprops.getFCantSplit();
    }

    public BorderCode getBarBorder() {
        throw new UnsupportedOperationException("not applicable for TableRow");
    }

    public BorderCode getBottomBorder() {
        return this._tprops.getBrcBottom();
    }

    public TableCell getCell(int i10) {
        initCells();
        return this._cells[i10];
    }

    public int getGapHalf() {
        return this._tprops.getDxaGapHalf();
    }

    public BorderCode getHorizontalBorder() {
        return this._tprops.getBrcHorizontal();
    }

    public BorderCode getLeftBorder() {
        return this._tprops.getBrcLeft();
    }

    public BorderCode getRightBorder() {
        return this._tprops.getBrcRight();
    }

    public int getRowHeight() {
        return this._tprops.getDyaRowHeight();
    }

    public int getRowJustification() {
        return this._tprops.getJc();
    }

    public BorderCode getTopBorder() {
        return this._tprops.getBrcTop();
    }

    public BorderCode getVerticalBorder() {
        return this._tprops.getBrcVertical();
    }

    public boolean isTableHeader() {
        return this._tprops.getFTableHeader();
    }

    public int numCells() {
        initCells();
        return this._cells.length;
    }

    @Override // org.apache.poi.hwpf.usermodel.Range
    public void reset() {
        this._cellsFound = false;
    }

    public void setCantSplit(boolean z4) {
        this._tprops.setFCantSplit(z4);
        this._papx.updateSprm(SPRM_FCANTSPLIT, z4 ? (byte) 1 : (byte) 0);
    }

    public void setGapHalf(int i10) {
        this._tprops.setDxaGapHalf(i10);
        this._papx.updateSprm(SPRM_DXAGAPHALF, (short) i10);
    }

    public void setRowHeight(int i10) {
        this._tprops.setDyaRowHeight(i10);
        this._papx.updateSprm(SPRM_DYAROWHEIGHT, (short) i10);
    }

    public void setRowJustification(int i10) {
        short s9 = (short) i10;
        this._tprops.setJc(s9);
        this._papx.updateSprm(SPRM_TJC, s9);
    }

    public void setTableHeader(boolean z4) {
        this._tprops.setFTableHeader(z4);
        this._papx.updateSprm(SPRM_FTABLEHEADER, z4 ? (byte) 1 : (byte) 0);
    }
}
