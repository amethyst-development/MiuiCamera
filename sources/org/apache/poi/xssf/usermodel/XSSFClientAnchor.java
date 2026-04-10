package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFClientAnchor extends XSSFAnchor implements ClientAnchor {
    private int anchorType;
    private CTMarker cell1;
    private CTMarker cell2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFClientAnchor() {
        CTMarker cTMarkerNewInstance = CTMarker.Factory.newInstance();
        this.cell1 = cTMarkerNewInstance;
        cTMarkerNewInstance.setCol(0);
        this.cell1.setColOff(0L);
        this.cell1.setRow(0);
        this.cell1.setRowOff(0L);
        CTMarker cTMarkerNewInstance2 = CTMarker.Factory.newInstance();
        this.cell2 = cTMarkerNewInstance2;
        cTMarkerNewInstance2.setCol(0);
        this.cell2.setColOff(0L);
        this.cell2.setRow(0);
        this.cell2.setRowOff(0L);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof XSSFClientAnchor)) {
            return false;
        }
        XSSFClientAnchor xSSFClientAnchor = (XSSFClientAnchor) obj;
        return getDx1() == xSSFClientAnchor.getDx1() && getDx2() == xSSFClientAnchor.getDx2() && getDy1() == xSSFClientAnchor.getDy1() && getDy2() == xSSFClientAnchor.getDy2() && getCol1() == xSSFClientAnchor.getCol1() && getCol2() == xSSFClientAnchor.getCol2() && getRow1() == xSSFClientAnchor.getRow1() && getRow2() == xSSFClientAnchor.getRow2();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getAnchorType() {
        return this.anchorType;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public short getCol1() {
        return (short) this.cell1.getCol();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public short getCol2() {
        return (short) this.cell2.getCol();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDx1() {
        return (int) this.cell1.getColOff();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDx2() {
        return (int) this.cell2.getColOff();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDy1() {
        return (int) this.cell1.getRowOff();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDy2() {
        return (int) this.cell2.getRowOff();
    }

    @Internal
    public CTMarker getFrom() {
        return this.cell1;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getRow1() {
        return this.cell1.getRow();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getRow2() {
        return this.cell2.getRow();
    }

    @Internal
    public CTMarker getTo() {
        return this.cell2;
    }

    public boolean isSet() {
        return (this.cell1.getCol() == 0 && this.cell2.getCol() == 0 && this.cell1.getRow() == 0 && this.cell2.getRow() == 0) ? false : true;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setAnchorType(int i10) {
        this.anchorType = i10;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setCol1(int i10) {
        this.cell1.setCol(i10);
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setCol2(int i10) {
        this.cell2.setCol(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDx1(int i10) {
        this.cell1.setColOff(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDx2(int i10) {
        this.cell2.setColOff(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDy1(int i10) {
        this.cell1.setRowOff(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDy2(int i10) {
        this.cell2.setRowOff(i10);
    }

    public void setFrom(CTMarker cTMarker) {
        this.cell1 = cTMarker;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setRow1(int i10) {
        this.cell1.setRow(i10);
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setRow2(int i10) {
        this.cell2.setRow(i10);
    }

    public void setTo(CTMarker cTMarker) {
        this.cell2 = cTMarker;
    }

    public String toString() {
        return "from : " + this.cell1.toString() + "; to: " + this.cell2.toString();
    }

    public XSSFClientAnchor(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this();
        this.cell1.setCol(i14);
        this.cell1.setColOff(i10);
        this.cell1.setRow(i15);
        this.cell1.setRowOff(i11);
        this.cell2.setCol(i16);
        this.cell2.setColOff(i12);
        this.cell2.setRow(i17);
        this.cell2.setRowOff(i13);
    }

    public XSSFClientAnchor(CTMarker cTMarker, CTMarker cTMarker2) {
        this.cell1 = cTMarker;
        this.cell2 = cTMarker2;
    }
}
