package org.apache.poi.hssf.usermodel;

import org.apache.poi.ddf.EscherClientAnchorRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ss.usermodel.ClientAnchor;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFClientAnchor extends HSSFAnchor implements ClientAnchor {
    private EscherClientAnchorRecord _escherClientAnchor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFClientAnchor(EscherClientAnchorRecord escherClientAnchorRecord) {
        this._escherClientAnchor = escherClientAnchorRecord;
    }

    private void checkRange(int i10, int i11, int i12, String str) {
        if (i10 < i11 || i10 > i12) {
            throw new IllegalArgumentException(str + " must be between " + i11 + " and " + i12);
        }
    }

    private float getRowHeightInPoints(HSSFSheet hSSFSheet, int i10) {
        HSSFRow row = hSSFSheet.getRow(i10);
        return row == null ? hSSFSheet.getDefaultRowHeightInPoints() : row.getHeightInPoints();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void createEscherAnchor() {
        this._escherClientAnchor = new EscherClientAnchorRecord();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != HSSFClientAnchor.class) {
            return false;
        }
        HSSFClientAnchor hSSFClientAnchor = (HSSFClientAnchor) obj;
        return hSSFClientAnchor.getCol1() == getCol1() && hSSFClientAnchor.getCol2() == getCol2() && hSSFClientAnchor.getDx1() == getDx1() && hSSFClientAnchor.getDx2() == getDx2() && hSSFClientAnchor.getDy1() == getDy1() && hSSFClientAnchor.getDy2() == getDy2() && hSSFClientAnchor.getRow1() == getRow1() && hSSFClientAnchor.getRow2() == getRow2() && hSSFClientAnchor.getAnchorType() == getAnchorType();
    }

    public float getAnchorHeightInPoints(HSSFSheet hSSFSheet) {
        int dy1 = getDy1();
        int dy2 = getDy2();
        int iMin = Math.min(getRow1(), getRow2());
        int iMax = Math.max(getRow1(), getRow2());
        if (iMin == iMax) {
            return ((dy2 - dy1) / 256.0f) * getRowHeightInPoints(hSSFSheet, iMax);
        }
        float rowHeightInPoints = ((256.0f - dy1) / 256.0f) * getRowHeightInPoints(hSSFSheet, iMin);
        float rowHeightInPoints2 = 0.0f;
        while (true) {
            rowHeightInPoints += rowHeightInPoints2;
            iMin++;
            if (iMin >= iMax) {
                return rowHeightInPoints + ((dy2 / 256.0f) * getRowHeightInPoints(hSSFSheet, iMax));
            }
            rowHeightInPoints2 = getRowHeightInPoints(hSSFSheet, iMin);
        }
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getAnchorType() {
        return this._escherClientAnchor.getFlag();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public short getCol1() {
        return this._escherClientAnchor.getCol1();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public short getCol2() {
        return this._escherClientAnchor.getCol2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDx1() {
        return this._escherClientAnchor.getDx1();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDx2() {
        return this._escherClientAnchor.getDx2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDy1() {
        return this._escherClientAnchor.getDy1();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDy2() {
        return this._escherClientAnchor.getDy2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public EscherRecord getEscherAnchor() {
        return this._escherClientAnchor;
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getRow1() {
        return this._escherClientAnchor.getRow1();
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public int getRow2() {
        return this._escherClientAnchor.getRow2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public boolean isHorizontallyFlipped() {
        return this._isHorizontallyFlipped;
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public boolean isVerticallyFlipped() {
        return this._isVerticallyFlipped;
    }

    public void setAnchor(short s9, int i10, int i11, int i12, short s10, int i13, int i14, int i15) {
        checkRange(getDx1(), 0, 1023, "dx1");
        checkRange(getDx2(), 0, 1023, "dx2");
        checkRange(getDy1(), 0, 255, "dy1");
        checkRange(getDy2(), 0, 255, "dy2");
        checkRange(getCol1(), 0, 255, "col1");
        checkRange(getCol2(), 0, 255, "col2");
        checkRange(getRow1(), 0, 65280, "row1");
        checkRange(getRow2(), 0, 65280, "row2");
        setCol1(s9);
        setRow1(i10);
        setDx1(i11);
        setDy1(i12);
        setCol2(s10);
        setRow2(i13);
        setDx2(i14);
        setDy2(i15);
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setAnchorType(int i10) {
        this._escherClientAnchor.setFlag(Integer.valueOf(i10).shortValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCol1(short s9) {
        checkRange(s9, 0, 255, "col1");
        this._escherClientAnchor.setCol1(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCol2(short s9) {
        checkRange(s9, 0, 255, "col2");
        this._escherClientAnchor.setCol2(s9);
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDx1(int i10) {
        this._escherClientAnchor.setDx1(Integer.valueOf(i10).shortValue());
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDx2(int i10) {
        this._escherClientAnchor.setDx2(Integer.valueOf(i10).shortValue());
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDy1(int i10) {
        this._escherClientAnchor.setDy1(Integer.valueOf(i10).shortValue());
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDy2(int i10) {
        this._escherClientAnchor.setDy2(Integer.valueOf(i10).shortValue());
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setRow1(int i10) {
        checkRange(i10, 0, 65536, "row1");
        this._escherClientAnchor.setRow1(Integer.valueOf(i10).shortValue());
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setRow2(int i10) {
        checkRange(i10, 0, 65536, "row2");
        this._escherClientAnchor.setRow2(Integer.valueOf(i10).shortValue());
    }

    public HSSFClientAnchor() {
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setCol1(int i10) {
        setCol1((short) i10);
    }

    @Override // org.apache.poi.ss.usermodel.ClientAnchor
    public void setCol2(int i10) {
        setCol2((short) i10);
    }

    public HSSFClientAnchor(int i10, int i11, int i12, int i13, short s9, int i14, short s10, int i15) {
        super(i10, i11, i12, i13);
        checkRange(i10, 0, 1023, "dx1");
        checkRange(i12, 0, 1023, "dx2");
        checkRange(i11, 0, 255, "dy1");
        checkRange(i13, 0, 255, "dy2");
        checkRange(s9, 0, 255, "col1");
        checkRange(s10, 0, 255, "col2");
        checkRange(i14, 0, 65280, "row1");
        checkRange(i15, 0, 65280, "row2");
        setCol1((short) Math.min((int) s9, (int) s10));
        setCol2((short) Math.max((int) s9, (int) s10));
        setRow1((short) Math.min(i14, i15));
        setRow2((short) Math.max(i14, i15));
        if (s9 > s10) {
            this._isHorizontallyFlipped = true;
        }
        if (i14 > i15) {
            this._isVerticallyFlipped = true;
        }
    }
}
