package org.apache.poi.xssf.usermodel;

import A.C0644w3;
import org.apache.poi.POIXMLException;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FontCharset;
import org.apache.poi.ss.usermodel.FontFamily;
import org.apache.poi.ss.usermodel.FontScheme;
import org.apache.poi.ss.usermodel.FontUnderline;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBooleanProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIntProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTUnderlineProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnderlineValues;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STVerticalAlignRun;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFFont implements Font {
    public static final short DEFAULT_FONT_COLOR = IndexedColors.BLACK.getIndex();
    public static final String DEFAULT_FONT_NAME = "Calibri";
    public static final short DEFAULT_FONT_SIZE = 11;
    private CTFont _ctFont;
    private short _index;
    private ThemesTable _themes;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFFont(CTFont cTFont) {
        this._ctFont = cTFont;
        this._index = (short) 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof XSSFFont) {
            return this._ctFont.toString().equals(((XSSFFont) obj).getCTFont().toString());
        }
        return false;
    }

    public boolean getBold() {
        CTBooleanProperty bArray = this._ctFont.sizeOfBArray() == 0 ? null : this._ctFont.getBArray(0);
        return bArray != null && bArray.getVal();
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getBoldweight() {
        return getBold() ? (short) 700 : (short) 400;
    }

    @Internal
    public CTFont getCTFont() {
        return this._ctFont;
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public int getCharSet() {
        CTIntProperty charsetArray = this._ctFont.sizeOfCharsetArray() == 0 ? null : this._ctFont.getCharsetArray(0);
        return (charsetArray == null ? FontCharset.ANSI : FontCharset.valueOf(charsetArray.getVal())).getValue();
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getColor() {
        CTColor colorArray = this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0);
        if (colorArray == null) {
            return IndexedColors.BLACK.getIndex();
        }
        long indexed = colorArray.getIndexed();
        if (indexed == DEFAULT_FONT_COLOR) {
            return IndexedColors.BLACK.getIndex();
        }
        IndexedColors indexedColors = IndexedColors.RED;
        return indexed == ((long) indexedColors.getIndex()) ? indexedColors.getIndex() : (short) indexed;
    }

    public int getFamily() {
        int iSizeOfFamilyArray = this._ctFont.sizeOfFamilyArray();
        CTFont cTFont = this._ctFont;
        CTIntProperty cTIntPropertyAddNewFamily = iSizeOfFamilyArray == 0 ? cTFont.addNewFamily() : cTFont.getFamilyArray(0);
        return (cTIntPropertyAddNewFamily == null ? FontFamily.NOT_APPLICABLE : FontFamily.valueOf(cTIntPropertyAddNewFamily.getVal())).getValue();
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getFontHeight() {
        if ((this._ctFont.sizeOfSzArray() == 0 ? null : this._ctFont.getSzArray(0)) != null) {
            return (short) (r4.getVal() * 20.0d);
        }
        return (short) 220;
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getFontHeightInPoints() {
        return (short) (getFontHeight() / 20);
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public String getFontName() {
        CTFontName nameArray = this._ctFont.sizeOfNameArray() == 0 ? null : this._ctFont.getNameArray(0);
        return nameArray == null ? DEFAULT_FONT_NAME : nameArray.getVal();
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getIndex() {
        return this._index;
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public boolean getItalic() {
        CTBooleanProperty iArray = this._ctFont.sizeOfIArray() == 0 ? null : this._ctFont.getIArray(0);
        return iArray != null && iArray.getVal();
    }

    public FontScheme getScheme() {
        CTFontScheme schemeArray = this._ctFont.sizeOfSchemeArray() == 0 ? null : this._ctFont.getSchemeArray(0);
        return schemeArray == null ? FontScheme.NONE : FontScheme.valueOf(schemeArray.getVal().intValue());
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public boolean getStrikeout() {
        CTBooleanProperty strikeArray = this._ctFont.sizeOfStrikeArray() == 0 ? null : this._ctFont.getStrikeArray(0);
        return strikeArray != null && strikeArray.getVal();
    }

    public short getThemeColor() {
        return (short) ((this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0)) == null ? 0L : r2.getTheme());
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public short getTypeOffset() {
        int iIntValue;
        CTVerticalAlignFontProperty vertAlignArray = this._ctFont.sizeOfVertAlignArray() == 0 ? null : this._ctFont.getVertAlignArray(0);
        if (vertAlignArray == null || (iIntValue = vertAlignArray.getVal().intValue()) == 1) {
            return (short) 0;
        }
        if (iIntValue == 2) {
            return (short) 1;
        }
        if (iIntValue == 3) {
            return (short) 2;
        }
        throw new POIXMLException(C0644w3.i("Wrong offset value ", iIntValue));
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public byte getUnderline() {
        CTUnderlineProperty uArray = this._ctFont.sizeOfUArray() == 0 ? null : this._ctFont.getUArray(0);
        if (uArray != null) {
            return FontUnderline.valueOf(uArray.getVal().intValue()).getByteValue();
        }
        return (byte) 0;
    }

    public XSSFColor getXSSFColor() {
        XSSFColor xSSFColor = null;
        CTColor colorArray = this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0);
        if (colorArray != null) {
            xSSFColor = new XSSFColor(colorArray);
            ThemesTable themesTable = this._themes;
            if (themesTable != null) {
                themesTable.inheritFromThemeAsRequired(xSSFColor);
            }
        }
        return xSSFColor;
    }

    public int hashCode() {
        return this._ctFont.toString().hashCode();
    }

    public long registerTo(StylesTable stylesTable) {
        this._themes = stylesTable.getTheme();
        short sPutFont = (short) stylesTable.putFont(this, true);
        this._index = sPutFont;
        return sPutFont;
    }

    public void setBold(boolean z4) {
        if (!z4) {
            this._ctFont.setBArray(null);
            return;
        }
        int iSizeOfBArray = this._ctFont.sizeOfBArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfBArray == 0 ? cTFont.addNewB() : cTFont.getBArray(0)).setVal(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setBoldweight(short s9) {
        setBold(s9 == 700);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Font
    public void setCharSet(byte b) {
        int i10 = b;
        if (b < 0) {
            i10 = b + 256;
        }
        setCharSet(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Font
    public void setColor(short s9) {
        int iSizeOfColorArray = this._ctFont.sizeOfColorArray();
        CTFont cTFont = this._ctFont;
        CTColor cTColorAddNewColor = iSizeOfColorArray == 0 ? cTFont.addNewColor() : cTFont.getColorArray(0);
        if (s9 == 10) {
            cTColorAddNewColor.setIndexed(IndexedColors.RED.getIndex());
        } else if (s9 != Short.MAX_VALUE) {
            cTColorAddNewColor.setIndexed(s9);
        } else {
            cTColorAddNewColor.setIndexed(DEFAULT_FONT_COLOR);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFamily(int i10) {
        int iSizeOfFamilyArray = this._ctFont.sizeOfFamilyArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfFamilyArray == 0 ? cTFont.addNewFamily() : cTFont.getFamilyArray(0)).setVal(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Font
    public void setFontHeight(short s9) {
        setFontHeight(((double) s9) / 20.0d);
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setFontHeightInPoints(short s9) {
        setFontHeight(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setFontName(String str) {
        int iSizeOfNameArray = this._ctFont.sizeOfNameArray();
        CTFont cTFont = this._ctFont;
        CTFontName cTFontNameAddNewName = iSizeOfNameArray == 0 ? cTFont.addNewName() : cTFont.getNameArray(0);
        if (str == null) {
            str = DEFAULT_FONT_NAME;
        }
        cTFontNameAddNewName.setVal(str);
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setItalic(boolean z4) {
        if (!z4) {
            this._ctFont.setIArray(null);
            return;
        }
        int iSizeOfIArray = this._ctFont.sizeOfIArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfIArray == 0 ? cTFont.addNewI() : cTFont.getIArray(0)).setVal(z4);
    }

    public void setScheme(FontScheme fontScheme) {
        int iSizeOfSchemeArray = this._ctFont.sizeOfSchemeArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfSchemeArray == 0 ? cTFont.addNewScheme() : cTFont.getSchemeArray(0)).setVal(STFontScheme.Enum.forInt(fontScheme.getValue()));
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setStrikeout(boolean z4) {
        if (!z4) {
            this._ctFont.setStrikeArray(null);
            return;
        }
        int iSizeOfStrikeArray = this._ctFont.sizeOfStrikeArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfStrikeArray == 0 ? cTFont.addNewStrike() : cTFont.getStrikeArray(0)).setVal(z4);
    }

    public void setThemeColor(short s9) {
        int iSizeOfColorArray = this._ctFont.sizeOfColorArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfColorArray == 0 ? cTFont.addNewColor() : cTFont.getColorArray(0)).setTheme(s9);
    }

    public void setThemesTable(ThemesTable themesTable) {
        this._themes = themesTable;
    }

    @Override // org.apache.poi.ss.usermodel.Font
    public void setTypeOffset(short s9) {
        if (s9 == 0) {
            this._ctFont.setVertAlignArray(null);
            return;
        }
        int iSizeOfVertAlignArray = this._ctFont.sizeOfVertAlignArray();
        CTFont cTFont = this._ctFont;
        CTVerticalAlignFontProperty cTVerticalAlignFontPropertyAddNewVertAlign = iSizeOfVertAlignArray == 0 ? cTFont.addNewVertAlign() : cTFont.getVertAlignArray(0);
        if (s9 == 0) {
            cTVerticalAlignFontPropertyAddNewVertAlign.setVal(STVerticalAlignRun.BASELINE);
        } else if (s9 == 1) {
            cTVerticalAlignFontPropertyAddNewVertAlign.setVal(STVerticalAlignRun.SUPERSCRIPT);
        } else {
            if (s9 != 2) {
                return;
            }
            cTVerticalAlignFontPropertyAddNewVertAlign.setVal(STVerticalAlignRun.SUBSCRIPT);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Font
    public void setUnderline(byte b) {
        setUnderline(FontUnderline.valueOf(b));
    }

    public String toString() {
        return this._ctFont.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Font
    public void setCharSet(int i10) {
        FontCharset fontCharsetValueOf = FontCharset.valueOf(i10);
        if (fontCharsetValueOf == null) {
            throw new POIXMLException("Attention: an attempt to set a type of unknow charset and charset");
        }
        setCharSet(fontCharsetValueOf);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setFontHeight(double d) {
        int iSizeOfSzArray = this._ctFont.sizeOfSzArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfSzArray == 0 ? cTFont.addNewSz() : cTFont.getSzArray(0)).setVal(d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setUnderline(FontUnderline fontUnderline) {
        if (fontUnderline == FontUnderline.NONE && this._ctFont.sizeOfUArray() > 0) {
            this._ctFont.setUArray(null);
            return;
        }
        int iSizeOfUArray = this._ctFont.sizeOfUArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfUArray == 0 ? cTFont.addNewU() : cTFont.getUArray(0)).setVal(STUnderlineValues.Enum.forInt(fontUnderline.getValue()));
    }

    public void setFamily(FontFamily fontFamily) {
        setFamily(fontFamily.getValue());
    }

    public XSSFFont(CTFont cTFont, int i10) {
        this._ctFont = cTFont;
        this._index = (short) i10;
    }

    public void setCharSet(FontCharset fontCharset) {
        CTIntProperty charsetArray;
        if (this._ctFont.sizeOfCharsetArray() == 0) {
            charsetArray = this._ctFont.addNewCharset();
        } else {
            charsetArray = this._ctFont.getCharsetArray(0);
        }
        charsetArray.setVal(fontCharset.getValue());
    }

    public void setColor(XSSFColor xSSFColor) {
        if (xSSFColor == null) {
            this._ctFont.setColorArray(null);
            return;
        }
        int iSizeOfColorArray = this._ctFont.sizeOfColorArray();
        CTFont cTFont = this._ctFont;
        (iSizeOfColorArray == 0 ? cTFont.addNewColor() : cTFont.getColorArray(0)).setRgb(xSSFColor.getRgb());
    }

    public XSSFFont() {
        this._ctFont = CTFont.Factory.newInstance();
        setFontName(DEFAULT_FONT_NAME);
        setFontHeight(11.0d);
    }
}
