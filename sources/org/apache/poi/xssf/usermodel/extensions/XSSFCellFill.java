package org.apache.poi.xssf.usermodel.extensions;

import org.apache.poi.util.Internal;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPatternType;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFCellFill {
    private CTFill _fill;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFCellFill(CTFill cTFill) {
        this._fill = cTFill;
    }

    private CTPatternFill ensureCTPatternFill() {
        CTPatternFill patternFill = this._fill.getPatternFill();
        return patternFill == null ? this._fill.addNewPatternFill() : patternFill;
    }

    public boolean equals(Object obj) {
        if (obj instanceof XSSFCellFill) {
            return this._fill.toString().equals(((XSSFCellFill) obj).getCTFill().toString());
        }
        return false;
    }

    @Internal
    public CTFill getCTFill() {
        return this._fill;
    }

    public XSSFColor getFillBackgroundColor() {
        CTColor bgColor;
        CTPatternFill patternFill = this._fill.getPatternFill();
        if (patternFill == null || (bgColor = patternFill.getBgColor()) == null) {
            return null;
        }
        return new XSSFColor(bgColor);
    }

    public XSSFColor getFillForegroundColor() {
        CTColor fgColor;
        CTPatternFill patternFill = this._fill.getPatternFill();
        if (patternFill == null || (fgColor = patternFill.getFgColor()) == null) {
            return null;
        }
        return new XSSFColor(fgColor);
    }

    public STPatternType.Enum getPatternType() {
        CTPatternFill patternFill = this._fill.getPatternFill();
        if (patternFill == null) {
            return null;
        }
        return patternFill.getPatternType();
    }

    public int hashCode() {
        return this._fill.toString().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFillBackgroundColor(int i10) {
        CTPatternFill cTPatternFillEnsureCTPatternFill = ensureCTPatternFill();
        (cTPatternFillEnsureCTPatternFill.isSetBgColor() ? cTPatternFillEnsureCTPatternFill.getBgColor() : cTPatternFillEnsureCTPatternFill.addNewBgColor()).setIndexed(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFillForegroundColor(int i10) {
        CTPatternFill cTPatternFillEnsureCTPatternFill = ensureCTPatternFill();
        (cTPatternFillEnsureCTPatternFill.isSetFgColor() ? cTPatternFillEnsureCTPatternFill.getFgColor() : cTPatternFillEnsureCTPatternFill.addNewFgColor()).setIndexed(i10);
    }

    public void setPatternType(STPatternType.Enum r12) {
        ensureCTPatternFill().setPatternType(r12);
    }

    public XSSFCellFill() {
        this._fill = CTFill.Factory.newInstance();
    }

    public void setFillBackgroundColor(XSSFColor xSSFColor) {
        ensureCTPatternFill().setBgColor(xSSFColor.getCTColor());
    }

    public void setFillForegroundColor(XSSFColor xSSFColor) {
        ensureCTPatternFill().setFgColor(xSSFColor.getCTColor());
    }
}
