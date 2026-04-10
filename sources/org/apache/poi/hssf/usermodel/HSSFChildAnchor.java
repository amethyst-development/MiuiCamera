package org.apache.poi.hssf.usermodel;

import org.apache.poi.ddf.EscherChildAnchorRecord;
import org.apache.poi.ddf.EscherRecord;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFChildAnchor extends HSSFAnchor {
    private EscherChildAnchorRecord _escherChildAnchor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFChildAnchor(EscherChildAnchorRecord escherChildAnchorRecord) {
        this._escherChildAnchor = escherChildAnchorRecord;
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void createEscherAnchor() {
        this._escherChildAnchor = new EscherChildAnchorRecord();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != HSSFChildAnchor.class) {
            return false;
        }
        HSSFChildAnchor hSSFChildAnchor = (HSSFChildAnchor) obj;
        return hSSFChildAnchor.getDx1() == getDx1() && hSSFChildAnchor.getDx2() == getDx2() && hSSFChildAnchor.getDy1() == getDy1() && hSSFChildAnchor.getDy2() == getDy2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDx1() {
        return this._escherChildAnchor.getDx1();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDx2() {
        return this._escherChildAnchor.getDx2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDy1() {
        return this._escherChildAnchor.getDy1();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public int getDy2() {
        return this._escherChildAnchor.getDy2();
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public EscherRecord getEscherAnchor() {
        return this._escherChildAnchor;
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public boolean isHorizontallyFlipped() {
        return this._isHorizontallyFlipped;
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public boolean isVerticallyFlipped() {
        return this._isVerticallyFlipped;
    }

    public void setAnchor(int i10, int i11, int i12, int i13) {
        setDx1(Math.min(i10, i12));
        setDy1(Math.min(i11, i13));
        setDx2(Math.max(i10, i12));
        setDy2(Math.max(i11, i13));
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDx1(int i10) {
        this._escherChildAnchor.setDx1(i10);
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDx2(int i10) {
        this._escherChildAnchor.setDx2(i10);
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDy1(int i10) {
        this._escherChildAnchor.setDy1(i10);
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFAnchor
    public void setDy2(int i10) {
        this._escherChildAnchor.setDy2(i10);
    }

    public HSSFChildAnchor() {
        this._escherChildAnchor = new EscherChildAnchorRecord();
    }

    public HSSFChildAnchor(int i10, int i11, int i12, int i13) {
        super(Math.min(i10, i12), Math.min(i11, i13), Math.max(i10, i12), Math.max(i11, i13));
        if (i10 > i12) {
            this._isHorizontallyFlipped = true;
        }
        if (i11 > i13) {
            this._isVerticallyFlipped = true;
        }
    }
}
