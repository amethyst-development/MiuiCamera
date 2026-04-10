package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTable;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

/* JADX INFO: loaded from: classes7.dex */
public class DrawingTable {
    private final CTTable table;

    public DrawingTable(CTTable cTTable) {
        this.table = cTTable;
    }

    public DrawingTableRow[] getRows() {
        List<CTTableRow> trList = this.table.getTrList();
        int size = trList.size();
        DrawingTableRow[] drawingTableRowArr = new DrawingTableRow[size];
        for (int i10 = 0; i10 < size; i10++) {
            drawingTableRowArr[i10] = new DrawingTableRow(trList.get(i10));
        }
        return drawingTableRowArr;
    }
}
