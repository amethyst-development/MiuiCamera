package org.apache.poi.xssf.usermodel;

import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFChildAnchor extends XSSFAnchor {
    private CTTransform2D t2d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFChildAnchor(int i10, int i11, int i12, int i13) {
        CTTransform2D cTTransform2DNewInstance = CTTransform2D.Factory.newInstance();
        this.t2d = cTTransform2DNewInstance;
        CTPoint2D cTPoint2DAddNewOff = cTTransform2DNewInstance.addNewOff();
        CTPositiveSize2D cTPositiveSize2DAddNewExt = this.t2d.addNewExt();
        cTPoint2DAddNewOff.setX(i10);
        cTPoint2DAddNewOff.setY(i11);
        cTPositiveSize2DAddNewExt.setCx(Math.abs(i12 - i10));
        cTPositiveSize2DAddNewExt.setCy(Math.abs(i13 - i11));
        if (i10 > i12) {
            this.t2d.setFlipH(true);
        }
        if (i11 > i13) {
            this.t2d.setFlipV(true);
        }
    }

    @Internal
    public CTTransform2D getCTTransform2D() {
        return this.t2d;
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDx1() {
        return (int) this.t2d.getOff().getX();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDx2() {
        return (int) (this.t2d.getExt().getCx() + ((long) getDx1()));
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDy1() {
        return (int) this.t2d.getOff().getY();
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public int getDy2() {
        return (int) (this.t2d.getExt().getCy() + ((long) getDy1()));
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDx1(int i10) {
        this.t2d.getOff().setX(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDx2(int i10) {
        this.t2d.getExt().setCx(i10 - getDx1());
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDy1(int i10) {
        this.t2d.getOff().setY(i10);
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFAnchor
    public void setDy2(int i10) {
        this.t2d.getExt().setCy(i10 - getDy1());
    }

    public XSSFChildAnchor(CTTransform2D cTTransform2D) {
        this.t2d = cTTransform2D;
    }
}
