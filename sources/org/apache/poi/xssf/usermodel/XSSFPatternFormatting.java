package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.usermodel.PatternFormatting;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPatternType;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFPatternFormatting implements PatternFormatting {
    CTFill _fill;

    public XSSFPatternFormatting(CTFill cTFill) {
        this._fill = cTFill;
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public short getFillBackgroundColor() {
        if (this._fill.isSetPatternFill()) {
            return (short) this._fill.getPatternFill().getBgColor().getIndexed();
        }
        return (short) 0;
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public short getFillForegroundColor() {
        if (this._fill.isSetPatternFill() && this._fill.getPatternFill().isSetFgColor()) {
            return (short) this._fill.getPatternFill().getFgColor().getIndexed();
        }
        return (short) 0;
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public short getFillPattern() {
        if (this._fill.isSetPatternFill() && this._fill.getPatternFill().isSetPatternType()) {
            return (short) (this._fill.getPatternFill().getPatternType().intValue() - 1);
        }
        return (short) 0;
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public void setFillBackgroundColor(short s9) {
        boolean zIsSetPatternFill = this._fill.isSetPatternFill();
        CTFill cTFill = this._fill;
        CTPatternFill patternFill = zIsSetPatternFill ? cTFill.getPatternFill() : cTFill.addNewPatternFill();
        CTColor cTColorNewInstance = CTColor.Factory.newInstance();
        cTColorNewInstance.setIndexed(s9);
        patternFill.setBgColor(cTColorNewInstance);
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public void setFillForegroundColor(short s9) {
        boolean zIsSetPatternFill = this._fill.isSetPatternFill();
        CTFill cTFill = this._fill;
        CTPatternFill patternFill = zIsSetPatternFill ? cTFill.getPatternFill() : cTFill.addNewPatternFill();
        CTColor cTColorNewInstance = CTColor.Factory.newInstance();
        cTColorNewInstance.setIndexed(s9);
        patternFill.setFgColor(cTColorNewInstance);
    }

    @Override // org.apache.poi.ss.usermodel.PatternFormatting
    public void setFillPattern(short s9) {
        boolean zIsSetPatternFill = this._fill.isSetPatternFill();
        CTFill cTFill = this._fill;
        CTPatternFill patternFill = zIsSetPatternFill ? cTFill.getPatternFill() : cTFill.addNewPatternFill();
        if (s9 == 0) {
            patternFill.unsetPatternType();
        } else {
            patternFill.setPatternType(STPatternType.Enum.forInt(s9 + 1));
        }
    }
}
