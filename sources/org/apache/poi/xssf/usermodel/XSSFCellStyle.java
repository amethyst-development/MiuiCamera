package org.apache.poi.xssf.usermodel;

import org.apache.poi.POIXMLException;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.apache.poi.xssf.usermodel.extensions.XSSFCellAlignment;
import org.apache.poi.xssf.usermodel.extensions.XSSFCellBorder;
import org.apache.poi.xssf.usermodel.extensions.XSSFCellFill;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorderPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellAlignment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXf;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STBorderStyle;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPatternType;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFCellStyle implements CellStyle {
    private XSSFCellAlignment _cellAlignment;
    private CTXf _cellStyleXf;
    private CTXf _cellXf;
    private int _cellXfId;
    private XSSFFont _font;
    private StylesTable _stylesSource;
    private ThemesTable _theme;

    /* JADX INFO: renamed from: org.apache.poi.xssf.usermodel.XSSFCellStyle$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide;

        static {
            int[] iArr = new int[XSSFCellBorder.BorderSide.values().length];
            $SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide = iArr;
            try {
                iArr[XSSFCellBorder.BorderSide.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide[XSSFCellBorder.BorderSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide[XSSFCellBorder.BorderSide.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide[XSSFCellBorder.BorderSide.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFCellStyle(int i10, int i11, StylesTable stylesTable, ThemesTable themesTable) {
        this._cellXfId = i10;
        this._stylesSource = stylesTable;
        this._cellXf = stylesTable.getCellXfAt(i10);
        this._cellStyleXf = i11 == -1 ? null : stylesTable.getCellStyleXfAt(i11);
        this._theme = themesTable;
    }

    private CTBorder getCTBorder() {
        if (!this._cellXf.getApplyBorder()) {
            return CTBorder.Factory.newInstance();
        }
        return (CTBorder) this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getCTBorder().copy();
    }

    private CTCellAlignment getCTCellAlignment() {
        if (this._cellXf.getAlignment() == null) {
            this._cellXf.setAlignment(CTCellAlignment.Factory.newInstance());
        }
        return this._cellXf.getAlignment();
    }

    private CTFill getCTFill() {
        if (!this._cellXf.getApplyFill()) {
            return CTFill.Factory.newInstance();
        }
        return (CTFill) this._stylesSource.getFillAt((int) this._cellXf.getFillId()).getCTFill().copy();
    }

    private int getFontId() {
        return (int) (this._cellXf.isSetFontId() ? this._cellXf.getFontId() : this._cellStyleXf.getFontId());
    }

    public Object clone() {
        return new XSSFCellStyle(this._stylesSource.putCellXf((CTXf) this._cellXf.copy()) - 1, this._stylesSource._getStyleXfsSize() - 1, this._stylesSource, this._theme);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void cloneStyleFrom(CellStyle cellStyle) {
        if (!(cellStyle instanceof XSSFCellStyle)) {
            throw new IllegalArgumentException("Can only clone from one XSSFCellStyle to another, not between HSSFCellStyle and XSSFCellStyle");
        }
        XSSFCellStyle xSSFCellStyle = (XSSFCellStyle) cellStyle;
        if (xSSFCellStyle._stylesSource == this._stylesSource) {
            this._cellXf.set(xSSFCellStyle.getCoreXf());
            this._cellStyleXf.set(xSSFCellStyle.getStyleXf());
        } else {
            try {
                if (this._cellXf.isSetAlignment()) {
                    this._cellXf.unsetAlignment();
                }
                if (this._cellXf.isSetExtLst()) {
                    this._cellXf.unsetExtLst();
                }
                CTXf cTXf = CTXf.Factory.parse(xSSFCellStyle.getCoreXf().toString());
                this._cellXf = cTXf;
                this._stylesSource.replaceCellXfAt(this._cellXfId, cTXf);
                setDataFormat(new XSSFDataFormat(this._stylesSource).getFormat(xSSFCellStyle.getDataFormatString()));
                try {
                    XSSFFont xSSFFont = new XSSFFont(CTFont.Factory.parse(xSSFCellStyle.getFont().getCTFont().toString()));
                    xSSFFont.registerTo(this._stylesSource);
                    setFont(xSSFFont);
                } catch (XmlException e) {
                    throw new POIXMLException(e);
                }
            } catch (XmlException e2) {
                throw new POIXMLException(e2);
            }
        }
        this._font = null;
        this._cellAlignment = null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof XSSFCellStyle)) {
            return false;
        }
        return this._cellXf.toString().equals(((XSSFCellStyle) obj).getCoreXf().toString());
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getAlignment() {
        return (short) getAlignmentEnum().ordinal();
    }

    public HorizontalAlignment getAlignmentEnum() {
        CTCellAlignment alignment = this._cellXf.getAlignment();
        return (alignment == null || !alignment.isSetHorizontal()) ? HorizontalAlignment.GENERAL : HorizontalAlignment.values()[alignment.getHorizontal().intValue() - 1];
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getBorderBottom() {
        if (!this._cellXf.getApplyBorder()) {
            return (short) 0;
        }
        CTBorder cTBorder = this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getCTBorder();
        if ((cTBorder.isSetBottom() ? cTBorder.getBottom().getStyle() : null) == null) {
            return (short) 0;
        }
        return (short) (r4.intValue() - 1);
    }

    public BorderStyle getBorderBottomEnum() {
        return BorderStyle.values()[getBorderBottom()];
    }

    public XSSFColor getBorderColor(XSSFCellBorder.BorderSide borderSide) {
        int i10 = AnonymousClass1.$SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide[borderSide.ordinal()];
        if (i10 == 1) {
            return getBottomBorderXSSFColor();
        }
        if (i10 == 2) {
            return getRightBorderXSSFColor();
        }
        if (i10 == 3) {
            return getTopBorderXSSFColor();
        }
        if (i10 == 4) {
            return getLeftBorderXSSFColor();
        }
        throw new IllegalArgumentException("Unknown border: " + borderSide);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getBorderLeft() {
        if (!this._cellXf.getApplyBorder()) {
            return (short) 0;
        }
        CTBorder cTBorder = this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getCTBorder();
        if ((cTBorder.isSetLeft() ? cTBorder.getLeft().getStyle() : null) == null) {
            return (short) 0;
        }
        return (short) (r4.intValue() - 1);
    }

    public BorderStyle getBorderLeftEnum() {
        return BorderStyle.values()[getBorderLeft()];
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getBorderRight() {
        if (!this._cellXf.getApplyBorder()) {
            return (short) 0;
        }
        CTBorder cTBorder = this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getCTBorder();
        if ((cTBorder.isSetRight() ? cTBorder.getRight().getStyle() : null) == null) {
            return (short) 0;
        }
        return (short) (r4.intValue() - 1);
    }

    public BorderStyle getBorderRightEnum() {
        return BorderStyle.values()[getBorderRight()];
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getBorderTop() {
        if (!this._cellXf.getApplyBorder()) {
            return (short) 0;
        }
        CTBorder cTBorder = this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getCTBorder();
        if ((cTBorder.isSetTop() ? cTBorder.getTop().getStyle() : null) == null) {
            return (short) 0;
        }
        return (short) (r4.intValue() - 1);
    }

    public BorderStyle getBorderTopEnum() {
        return BorderStyle.values()[getBorderTop()];
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getBottomBorderColor() {
        XSSFColor bottomBorderXSSFColor = getBottomBorderXSSFColor();
        return bottomBorderXSSFColor == null ? IndexedColors.BLACK.getIndex() : bottomBorderXSSFColor.getIndexed();
    }

    public XSSFColor getBottomBorderXSSFColor() {
        if (!this._cellXf.getApplyBorder()) {
            return null;
        }
        return this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getBorderColor(XSSFCellBorder.BorderSide.BOTTOM);
    }

    public XSSFCellAlignment getCellAlignment() {
        if (this._cellAlignment == null) {
            this._cellAlignment = new XSSFCellAlignment(getCTCellAlignment());
        }
        return this._cellAlignment;
    }

    @Internal
    public CTXf getCoreXf() {
        return this._cellXf;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getDataFormat() {
        return (short) this._cellXf.getNumFmtId();
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public String getDataFormatString() {
        return new XSSFDataFormat(this._stylesSource).getFormat(getDataFormat());
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getFillBackgroundColor() {
        XSSFColor fillBackgroundXSSFColor = getFillBackgroundXSSFColor();
        return fillBackgroundXSSFColor == null ? IndexedColors.AUTOMATIC.getIndex() : fillBackgroundXSSFColor.getIndexed();
    }

    public XSSFColor getFillBackgroundXSSFColor() {
        ThemesTable themesTable;
        if (!this._cellXf.getApplyFill()) {
            return null;
        }
        XSSFColor fillBackgroundColor = this._stylesSource.getFillAt((int) this._cellXf.getFillId()).getFillBackgroundColor();
        if (fillBackgroundColor != null && (themesTable = this._theme) != null) {
            themesTable.inheritFromThemeAsRequired(fillBackgroundColor);
        }
        return fillBackgroundColor;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getFillForegroundColor() {
        XSSFColor fillForegroundXSSFColor = getFillForegroundXSSFColor();
        return fillForegroundXSSFColor == null ? IndexedColors.AUTOMATIC.getIndex() : fillForegroundXSSFColor.getIndexed();
    }

    public XSSFColor getFillForegroundXSSFColor() {
        ThemesTable themesTable;
        if (!this._cellXf.getApplyFill()) {
            return null;
        }
        XSSFColor fillForegroundColor = this._stylesSource.getFillAt((int) this._cellXf.getFillId()).getFillForegroundColor();
        if (fillForegroundColor != null && (themesTable = this._theme) != null) {
            themesTable.inheritFromThemeAsRequired(fillForegroundColor);
        }
        return fillForegroundColor;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getFillPattern() {
        if (!this._cellXf.getApplyFill()) {
            return (short) 0;
        }
        if (this._stylesSource.getFillAt((int) this._cellXf.getFillId()).getPatternType() == null) {
            return (short) 0;
        }
        return (short) (r4.intValue() - 1);
    }

    public FillPatternType getFillPatternEnum() {
        return FillPatternType.values()[getFillPattern()];
    }

    public XSSFFont getFont() {
        if (this._font == null) {
            this._font = this._stylesSource.getFontAt(getFontId());
        }
        return this._font;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getFontIndex() {
        return (short) getFontId();
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public boolean getHidden() {
        if (this._cellXf.isSetProtection() && this._cellXf.getProtection().isSetHidden()) {
            return this._cellXf.getProtection().getHidden();
        }
        return false;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getIndention() {
        return (short) (this._cellXf.getAlignment() == null ? 0L : r2.getIndent());
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getIndex() {
        return (short) this._cellXfId;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getLeftBorderColor() {
        XSSFColor leftBorderXSSFColor = getLeftBorderXSSFColor();
        return leftBorderXSSFColor == null ? IndexedColors.BLACK.getIndex() : leftBorderXSSFColor.getIndexed();
    }

    public XSSFColor getLeftBorderXSSFColor() {
        if (!this._cellXf.getApplyBorder()) {
            return null;
        }
        return this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getBorderColor(XSSFCellBorder.BorderSide.LEFT);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public boolean getLocked() {
        if (this._cellXf.isSetProtection() && this._cellXf.getProtection().isSetLocked()) {
            return this._cellXf.getProtection().getLocked();
        }
        return true;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getRightBorderColor() {
        XSSFColor rightBorderXSSFColor = getRightBorderXSSFColor();
        return rightBorderXSSFColor == null ? IndexedColors.BLACK.getIndex() : rightBorderXSSFColor.getIndexed();
    }

    public XSSFColor getRightBorderXSSFColor() {
        if (!this._cellXf.getApplyBorder()) {
            return null;
        }
        return this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getBorderColor(XSSFCellBorder.BorderSide.RIGHT);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getRotation() {
        return (short) (this._cellXf.getAlignment() == null ? 0L : r2.getTextRotation());
    }

    @Internal
    public CTXf getStyleXf() {
        return this._cellStyleXf;
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getTopBorderColor() {
        XSSFColor topBorderXSSFColor = getTopBorderXSSFColor();
        return topBorderXSSFColor == null ? IndexedColors.BLACK.getIndex() : topBorderXSSFColor.getIndexed();
    }

    public XSSFColor getTopBorderXSSFColor() {
        if (!this._cellXf.getApplyBorder()) {
            return null;
        }
        return this._stylesSource.getBorderAt((int) this._cellXf.getBorderId()).getBorderColor(XSSFCellBorder.BorderSide.TOP);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public short getVerticalAlignment() {
        return (short) getVerticalAlignmentEnum().ordinal();
    }

    public VerticalAlignment getVerticalAlignmentEnum() {
        CTCellAlignment alignment = this._cellXf.getAlignment();
        return (alignment == null || !alignment.isSetVertical()) ? VerticalAlignment.BOTTOM : VerticalAlignment.values()[alignment.getVertical().intValue() - 1];
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public boolean getWrapText() {
        CTCellAlignment alignment = this._cellXf.getAlignment();
        return alignment != null && alignment.getWrapText();
    }

    public int hashCode() {
        return this._cellXf.toString().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setAlignment(short s9) {
        getCellAlignment().setHorizontal(HorizontalAlignment.values()[s9]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setBorderBottom(short s9) {
        CTBorder cTBorder = getCTBorder();
        CTBorderPr bottom = cTBorder.isSetBottom() ? cTBorder.getBottom() : cTBorder.addNewBottom();
        if (s9 == 0) {
            cTBorder.unsetBottom();
        } else {
            bottom.setStyle(STBorderStyle.Enum.forInt(s9 + 1));
        }
        this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
        this._cellXf.setApplyBorder(true);
    }

    public void setBorderColor(XSSFCellBorder.BorderSide borderSide, XSSFColor xSSFColor) {
        int i10 = AnonymousClass1.$SwitchMap$org$apache$poi$xssf$usermodel$extensions$XSSFCellBorder$BorderSide[borderSide.ordinal()];
        if (i10 == 1) {
            setBottomBorderColor(xSSFColor);
            return;
        }
        if (i10 == 2) {
            setRightBorderColor(xSSFColor);
        } else if (i10 == 3) {
            setTopBorderColor(xSSFColor);
        } else {
            if (i10 != 4) {
                return;
            }
            setLeftBorderColor(xSSFColor);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setBorderLeft(short s9) {
        CTBorder cTBorder = getCTBorder();
        CTBorderPr left = cTBorder.isSetLeft() ? cTBorder.getLeft() : cTBorder.addNewLeft();
        if (s9 == 0) {
            cTBorder.unsetLeft();
        } else {
            left.setStyle(STBorderStyle.Enum.forInt(s9 + 1));
        }
        this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
        this._cellXf.setApplyBorder(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setBorderRight(short s9) {
        CTBorder cTBorder = getCTBorder();
        CTBorderPr right = cTBorder.isSetRight() ? cTBorder.getRight() : cTBorder.addNewRight();
        if (s9 == 0) {
            cTBorder.unsetRight();
        } else {
            right.setStyle(STBorderStyle.Enum.forInt(s9 + 1));
        }
        this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
        this._cellXf.setApplyBorder(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setBorderTop(short s9) {
        CTBorder cTBorder = getCTBorder();
        CTBorderPr top = cTBorder.isSetTop() ? cTBorder.getTop() : cTBorder.addNewTop();
        if (s9 == 0) {
            cTBorder.unsetTop();
        } else {
            top.setStyle(STBorderStyle.Enum.forInt(s9 + 1));
        }
        this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
        this._cellXf.setApplyBorder(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setBottomBorderColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setBottomBorderColor(xSSFColor);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setDataFormat(short s9) {
        this._cellXf.setApplyNumberFormat(true);
        this._cellXf.setNumFmtId(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFillBackgroundColor(XSSFColor xSSFColor) {
        CTFill cTFill = getCTFill();
        CTPatternFill patternFill = cTFill.getPatternFill();
        if (xSSFColor != null) {
            if (patternFill == null) {
                patternFill = cTFill.addNewPatternFill();
            }
            patternFill.setBgColor(xSSFColor.getCTColor());
        } else if (patternFill != null) {
            patternFill.unsetBgColor();
        }
        this._cellXf.setFillId(this._stylesSource.putFill(new XSSFCellFill(cTFill)));
        this._cellXf.setApplyFill(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFillForegroundColor(XSSFColor xSSFColor) {
        CTFill cTFill = getCTFill();
        CTPatternFill patternFill = cTFill.getPatternFill();
        if (xSSFColor != null) {
            if (patternFill == null) {
                patternFill = cTFill.addNewPatternFill();
            }
            patternFill.setFgColor(xSSFColor.getCTColor());
        } else if (patternFill != null) {
            patternFill.unsetFgColor();
        }
        this._cellXf.setFillId(this._stylesSource.putFill(new XSSFCellFill(cTFill)));
        this._cellXf.setApplyFill(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setFillPattern(short s9) {
        CTFill cTFill = getCTFill();
        CTPatternFill patternFill = cTFill.isSetPatternFill() ? cTFill.getPatternFill() : cTFill.addNewPatternFill();
        if (s9 == 0 && patternFill.isSetPatternType()) {
            patternFill.unsetPatternType();
        } else {
            patternFill.setPatternType(STPatternType.Enum.forInt(s9 + 1));
        }
        this._cellXf.setFillId(this._stylesSource.putFill(new XSSFCellFill(cTFill)));
        this._cellXf.setApplyFill(true);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setFont(Font font) {
        if (font == null) {
            this._cellXf.setApplyFont(false);
            return;
        }
        this._cellXf.setFontId(font.getIndex());
        this._cellXf.setApplyFont(true);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setHidden(boolean z4) {
        if (!this._cellXf.isSetProtection()) {
            this._cellXf.addNewProtection();
        }
        this._cellXf.getProtection().setHidden(z4);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setIndention(short s9) {
        getCellAlignment().setIndent(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setLeftBorderColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setLeftBorderColor(xSSFColor);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setLocked(boolean z4) {
        if (!this._cellXf.isSetProtection()) {
            this._cellXf.addNewProtection();
        }
        this._cellXf.getProtection().setLocked(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setRightBorderColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setRightBorderColor(xSSFColor);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setRotation(short s9) {
        getCellAlignment().setTextRotation(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setTopBorderColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setTopBorderColor(xSSFColor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setVerticalAlignment(short s9) {
        getCellAlignment().setVertical(VerticalAlignment.values()[s9]);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setWrapText(boolean z4) {
        getCellAlignment().setWrapText(z4);
    }

    public void verifyBelongsToStylesSource(StylesTable stylesTable) {
        if (this._stylesSource != stylesTable) {
            throw new IllegalArgumentException("This Style does not belong to the supplied Workbook Stlyes Source. Are you trying to assign a style from one workbook to the cell of a differnt workbook?");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFillBackgroundColorColor()Lorg/apache/poi/ss/usermodel/Color; */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public XSSFColor getFillBackgroundColorColor() {
        return getFillBackgroundXSSFColor();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFillForegroundColorColor()Lorg/apache/poi/ss/usermodel/Color; */
    @Override // org.apache.poi.ss.usermodel.CellStyle
    public XSSFColor getFillForegroundColorColor() {
        return getFillForegroundXSSFColor();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setAlignment(HorizontalAlignment horizontalAlignment) {
        setAlignment((short) horizontalAlignment.ordinal());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setVerticalAlignment(VerticalAlignment verticalAlignment) {
        getCellAlignment().setVertical(verticalAlignment);
    }

    public void setBottomBorderColor(XSSFColor xSSFColor) {
        CTBorder cTBorder = getCTBorder();
        if (xSSFColor != null || cTBorder.isSetBottom()) {
            CTBorderPr bottom = cTBorder.isSetBottom() ? cTBorder.getBottom() : cTBorder.addNewBottom();
            if (xSSFColor != null) {
                bottom.setColor(xSSFColor.getCTColor());
            } else {
                bottom.unsetColor();
            }
            this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
            this._cellXf.setApplyBorder(true);
        }
    }

    public void setLeftBorderColor(XSSFColor xSSFColor) {
        CTBorder cTBorder = getCTBorder();
        if (xSSFColor != null || cTBorder.isSetLeft()) {
            CTBorderPr left = cTBorder.isSetLeft() ? cTBorder.getLeft() : cTBorder.addNewLeft();
            if (xSSFColor != null) {
                left.setColor(xSSFColor.getCTColor());
            } else {
                left.unsetColor();
            }
            this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
            this._cellXf.setApplyBorder(true);
        }
    }

    public void setRightBorderColor(XSSFColor xSSFColor) {
        CTBorder cTBorder = getCTBorder();
        if (xSSFColor != null || cTBorder.isSetRight()) {
            CTBorderPr right = cTBorder.isSetRight() ? cTBorder.getRight() : cTBorder.addNewRight();
            if (xSSFColor != null) {
                right.setColor(xSSFColor.getCTColor());
            } else {
                right.unsetColor();
            }
            this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
            this._cellXf.setApplyBorder(true);
        }
    }

    public void setTopBorderColor(XSSFColor xSSFColor) {
        CTBorder cTBorder = getCTBorder();
        if (xSSFColor != null || cTBorder.isSetTop()) {
            CTBorderPr top = cTBorder.isSetTop() ? cTBorder.getTop() : cTBorder.addNewTop();
            if (xSSFColor != null) {
                top.setColor(xSSFColor.getCTColor());
            } else {
                top.unsetColor();
            }
            this._cellXf.setBorderId(this._stylesSource.putBorder(new XSSFCellBorder(cTBorder, this._theme)));
            this._cellXf.setApplyBorder(true);
        }
    }

    public XSSFCellStyle(StylesTable stylesTable) {
        this._stylesSource = stylesTable;
        this._cellXf = CTXf.Factory.newInstance();
        this._cellStyleXf = null;
    }

    public void setBorderBottom(BorderStyle borderStyle) {
        setBorderBottom((short) borderStyle.ordinal());
    }

    public void setBorderLeft(BorderStyle borderStyle) {
        setBorderLeft((short) borderStyle.ordinal());
    }

    public void setBorderRight(BorderStyle borderStyle) {
        setBorderRight((short) borderStyle.ordinal());
    }

    public void setBorderTop(BorderStyle borderStyle) {
        setBorderTop((short) borderStyle.ordinal());
    }

    public void setFillPattern(FillPatternType fillPatternType) {
        setFillPattern((short) fillPatternType.ordinal());
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setFillBackgroundColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setFillBackgroundColor(xSSFColor);
    }

    @Override // org.apache.poi.ss.usermodel.CellStyle
    public void setFillForegroundColor(short s9) {
        XSSFColor xSSFColor = new XSSFColor();
        xSSFColor.setIndexed(s9);
        setFillForegroundColor(xSSFColor);
    }
}
