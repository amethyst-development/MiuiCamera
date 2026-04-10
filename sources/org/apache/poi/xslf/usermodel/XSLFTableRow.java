package org.apache.poi.xslf.usermodel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.util.Units;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTableRow implements Iterable<XSLFTableCell> {
    private List<XSLFTableCell> _cells;
    private CTTableRow _row;
    private XSLFTable _table;

    public XSLFTableRow(CTTableRow cTTableRow, XSLFTable xSLFTable) {
        this._row = cTTableRow;
        this._table = xSLFTable;
        this._cells = new ArrayList(this._row.sizeOfTcArray());
        Iterator<CTTableCell> it = this._row.getTcList().iterator();
        while (it.hasNext()) {
            this._cells.add(new XSLFTableCell(it.next(), xSLFTable.getSheet()));
        }
    }

    public XSLFTableCell addCell() {
        CTTableCell cTTableCellAddNewTc = this._row.addNewTc();
        cTTableCellAddNewTc.set(XSLFTableCell.prototype());
        XSLFTableCell xSLFTableCell = new XSLFTableCell(cTTableCellAddNewTc, this._table.getSheet());
        this._cells.add(xSLFTableCell);
        if (this._table.getNumberOfColumns() < this._row.sizeOfTcArray()) {
            this._table.getCTTable().getTblGrid().addNewGridCol().setW(Units.toEMU(100.0d));
        }
        return xSLFTableCell;
    }

    public List<XSLFTableCell> getCells() {
        return Collections.unmodifiableList(this._cells);
    }

    public double getHeight() {
        return Units.toPoints(this._row.getH());
    }

    public CTTableRow getXmlObject() {
        return this._row;
    }

    @Override // java.lang.Iterable
    public Iterator<XSLFTableCell> iterator() {
        return this._cells.iterator();
    }

    public void setHeight(double d) {
        this._row.setH(Units.toEMU(d));
    }
}
