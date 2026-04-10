package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

/* JADX INFO: loaded from: classes7.dex */
public class DrawingTableRow {
    private final CTTableRow row;

    public DrawingTableRow(CTTableRow cTTableRow) {
        this.row = cTTableRow;
    }

    public DrawingTableCell[] getCells() {
        List<CTTableCell> tcList = this.row.getTcList();
        int size = tcList.size();
        DrawingTableCell[] drawingTableCellArr = new DrawingTableCell[size];
        for (int i10 = 0; i10 < size; i10++) {
            drawingTableCellArr[i10] = new DrawingTableCell(tcList.get(i10));
        }
        return drawingTableCellArr;
    }
}
