package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STOnOff;

/* JADX INFO: loaded from: classes7.dex */
public class XWPFTableRow {
    private CTRow ctRow;
    private XWPFTable table;
    private List<XWPFTableCell> tableCells;

    public XWPFTableRow(CTRow cTRow, XWPFTable xWPFTable) {
        this.table = xWPFTable;
        this.ctRow = cTRow;
        getTableCells();
    }

    private CTTrPr getTrPr() {
        boolean zIsSetTrPr = this.ctRow.isSetTrPr();
        CTRow cTRow = this.ctRow;
        return zIsSetTrPr ? cTRow.getTrPr() : cTRow.addNewTrPr();
    }

    public XWPFTableCell addNewTableCell() {
        XWPFTableCell xWPFTableCell = new XWPFTableCell(this.ctRow.addNewTc(), this, this.table.getBody());
        this.tableCells.add(xWPFTableCell);
        return xWPFTableCell;
    }

    public XWPFTableCell createCell() {
        XWPFTableCell xWPFTableCell = new XWPFTableCell(this.ctRow.addNewTc(), this, this.table.getBody());
        this.tableCells.add(xWPFTableCell);
        return xWPFTableCell;
    }

    public XWPFTableCell getCell(int i10) {
        if (i10 < 0 || i10 >= this.ctRow.sizeOfTcArray()) {
            return null;
        }
        return getTableCells().get(i10);
    }

    @Internal
    public CTRow getCtRow() {
        return this.ctRow;
    }

    public int getHeight() {
        CTTrPr trPr = getTrPr();
        if (trPr.sizeOfTrHeightArray() == 0) {
            return 0;
        }
        return trPr.getTrHeightArray(0).getVal().intValue();
    }

    public XWPFTable getTable() {
        return this.table;
    }

    public XWPFTableCell getTableCell(CTTc cTTc) {
        for (int i10 = 0; i10 < this.tableCells.size(); i10++) {
            if (this.tableCells.get(i10).getCTTc() == cTTc) {
                return this.tableCells.get(i10);
            }
        }
        return null;
    }

    public List<XWPFTableCell> getTableCells() {
        if (this.tableCells == null) {
            ArrayList arrayList = new ArrayList();
            Iterator<CTTc> it = this.ctRow.getTcList().iterator();
            while (it.hasNext()) {
                arrayList.add(new XWPFTableCell(it.next(), this, this.table.getBody()));
            }
            this.tableCells = arrayList;
        }
        return this.tableCells;
    }

    public boolean isCantSplitRow() {
        CTTrPr trPr = getTrPr();
        if (trPr.sizeOfCantSplitArray() > 0) {
            return trPr.getCantSplitList().get(0).getVal().equals(STOnOff.ON);
        }
        return false;
    }

    public boolean isRepeatHeader() {
        CTTrPr trPr = getTrPr();
        if (trPr.sizeOfTblHeaderArray() > 0) {
            return trPr.getTblHeaderList().get(0).getVal().equals(STOnOff.ON);
        }
        return false;
    }

    public void removeCell(int i10) {
        if (i10 < 0 || i10 >= this.ctRow.sizeOfTcArray()) {
            return;
        }
        this.tableCells.remove(i10);
    }

    public void setCantSplitRow(boolean z4) {
        getTrPr().addNewCantSplit().setVal(z4 ? STOnOff.ON : STOnOff.OFF);
    }

    public void setHeight(int i10) {
        CTTrPr trPr = getTrPr();
        (trPr.sizeOfTrHeightArray() == 0 ? trPr.addNewTrHeight() : trPr.getTrHeightArray(0)).setVal(new BigInteger(C0644w3.i("", i10)));
    }

    public void setRepeatHeader(boolean z4) {
        getTrPr().addNewTblHeader().setVal(z4 ? STOnOff.ON : STOnOff.OFF);
    }
}
