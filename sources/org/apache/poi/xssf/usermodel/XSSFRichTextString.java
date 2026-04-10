package org.apache.poi.xssf.usermodel;

import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.apache.xmlbeans.XmlCursor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRElt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRPrElt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFRichTextString implements RichTextString {
    private static final Pattern utfPtrn = Pattern.compile("_x([0-9A-F]{4})_");
    private CTRst st;
    private StylesTable styles;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFRichTextString(String str) {
        CTRst cTRstNewInstance = CTRst.Factory.newInstance();
        this.st = cTRstNewInstance;
        cTRstNewInstance.setT(str);
        preserveSpaces(this.st.xgetT());
    }

    private ThemesTable getThemesTable() {
        StylesTable stylesTable = this.styles;
        if (stylesTable == null) {
            return null;
        }
        return stylesTable.getTheme();
    }

    public static void preserveSpaces(STXstring sTXstring) {
        String stringValue = sTXstring.getStringValue();
        if (stringValue == null || stringValue.length() <= 0) {
            return;
        }
        char cCharAt = stringValue.charAt(0);
        char cCharAt2 = stringValue.charAt(stringValue.length() - 1);
        if (Character.isWhitespace(cCharAt) || Character.isWhitespace(cCharAt2)) {
            XmlCursor xmlCursorNewCursor = sTXstring.newCursor();
            xmlCursorNewCursor.toNextToken();
            xmlCursorNewCursor.insertAttributeWithValue(new QName("http://www.w3.org/XML/1998/namespace", "space"), "preserve");
            xmlCursorNewCursor.dispose();
        }
    }

    private void setRunAttributes(CTFont cTFont, CTRPrElt cTRPrElt) {
        if (cTFont.sizeOfBArray() > 0) {
            cTRPrElt.addNewB().setVal(cTFont.getBArray(0).getVal());
        }
        if (cTFont.sizeOfUArray() > 0) {
            cTRPrElt.addNewU().setVal(cTFont.getUArray(0).getVal());
        }
        if (cTFont.sizeOfIArray() > 0) {
            cTRPrElt.addNewI().setVal(cTFont.getIArray(0).getVal());
        }
        if (cTFont.sizeOfColorArray() > 0) {
            CTColor colorArray = cTFont.getColorArray(0);
            CTColor cTColorAddNewColor = cTRPrElt.addNewColor();
            if (colorArray.isSetAuto()) {
                cTColorAddNewColor.setAuto(colorArray.getAuto());
            }
            if (colorArray.isSetIndexed()) {
                cTColorAddNewColor.setIndexed(colorArray.getIndexed());
            }
            if (colorArray.isSetRgb()) {
                cTColorAddNewColor.setRgb(colorArray.getRgb());
            }
            if (colorArray.isSetTheme()) {
                cTColorAddNewColor.setTheme(colorArray.getTheme());
            }
            if (colorArray.isSetTint()) {
                cTColorAddNewColor.setTint(colorArray.getTint());
            }
        }
        if (cTFont.sizeOfSzArray() > 0) {
            cTRPrElt.addNewSz().setVal(cTFont.getSzArray(0).getVal());
        }
        if (cTFont.sizeOfNameArray() > 0) {
            cTRPrElt.addNewRFont().setVal(cTFont.getNameArray(0).getVal());
        }
        if (cTFont.sizeOfFamilyArray() > 0) {
            cTRPrElt.addNewFamily().setVal(cTFont.getFamilyArray(0).getVal());
        }
        if (cTFont.sizeOfSchemeArray() > 0) {
            cTRPrElt.addNewScheme().setVal(cTFont.getSchemeArray(0).getVal());
        }
        if (cTFont.sizeOfCharsetArray() > 0) {
            cTRPrElt.addNewCharset().setVal(cTFont.getCharsetArray(0).getVal());
        }
        if (cTFont.sizeOfCondenseArray() > 0) {
            cTRPrElt.addNewCondense().setVal(cTFont.getCondenseArray(0).getVal());
        }
        if (cTFont.sizeOfExtendArray() > 0) {
            cTRPrElt.addNewExtend().setVal(cTFont.getExtendArray(0).getVal());
        }
        if (cTFont.sizeOfVertAlignArray() > 0) {
            cTRPrElt.addNewVertAlign().setVal(cTFont.getVertAlignArray(0).getVal());
        }
        if (cTFont.sizeOfOutlineArray() > 0) {
            cTRPrElt.addNewOutline().setVal(cTFont.getOutlineArray(0).getVal());
        }
        if (cTFont.sizeOfShadowArray() > 0) {
            cTRPrElt.addNewShadow().setVal(cTFont.getShadowArray(0).getVal());
        }
        if (cTFont.sizeOfStrikeArray() > 0) {
            cTRPrElt.addNewStrike().setVal(cTFont.getStrikeArray(0).getVal());
        }
    }

    public static CTFont toCTFont(CTRPrElt cTRPrElt) {
        CTFont cTFontNewInstance = CTFont.Factory.newInstance();
        if (cTRPrElt.sizeOfBArray() > 0) {
            cTFontNewInstance.addNewB().setVal(cTRPrElt.getBArray(0).getVal());
        }
        if (cTRPrElt.sizeOfUArray() > 0) {
            cTFontNewInstance.addNewU().setVal(cTRPrElt.getUArray(0).getVal());
        }
        if (cTRPrElt.sizeOfIArray() > 0) {
            cTFontNewInstance.addNewI().setVal(cTRPrElt.getIArray(0).getVal());
        }
        if (cTRPrElt.sizeOfColorArray() > 0) {
            CTColor colorArray = cTRPrElt.getColorArray(0);
            CTColor cTColorAddNewColor = cTFontNewInstance.addNewColor();
            if (colorArray.isSetAuto()) {
                cTColorAddNewColor.setAuto(colorArray.getAuto());
            }
            if (colorArray.isSetIndexed()) {
                cTColorAddNewColor.setIndexed(colorArray.getIndexed());
            }
            if (colorArray.isSetRgb()) {
                cTColorAddNewColor.setRgb(colorArray.getRgb());
            }
            if (colorArray.isSetTheme()) {
                cTColorAddNewColor.setTheme(colorArray.getTheme());
            }
            if (colorArray.isSetTint()) {
                cTColorAddNewColor.setTint(colorArray.getTint());
            }
        }
        if (cTRPrElt.sizeOfSzArray() > 0) {
            cTFontNewInstance.addNewSz().setVal(cTRPrElt.getSzArray(0).getVal());
        }
        if (cTRPrElt.sizeOfRFontArray() > 0) {
            cTFontNewInstance.addNewName().setVal(cTRPrElt.getRFontArray(0).getVal());
        }
        if (cTRPrElt.sizeOfFamilyArray() > 0) {
            cTFontNewInstance.addNewFamily().setVal(cTRPrElt.getFamilyArray(0).getVal());
        }
        if (cTRPrElt.sizeOfSchemeArray() > 0) {
            cTFontNewInstance.addNewScheme().setVal(cTRPrElt.getSchemeArray(0).getVal());
        }
        if (cTRPrElt.sizeOfCharsetArray() > 0) {
            cTFontNewInstance.addNewCharset().setVal(cTRPrElt.getCharsetArray(0).getVal());
        }
        if (cTRPrElt.sizeOfCondenseArray() > 0) {
            cTFontNewInstance.addNewCondense().setVal(cTRPrElt.getCondenseArray(0).getVal());
        }
        if (cTRPrElt.sizeOfExtendArray() > 0) {
            cTFontNewInstance.addNewExtend().setVal(cTRPrElt.getExtendArray(0).getVal());
        }
        if (cTRPrElt.sizeOfVertAlignArray() > 0) {
            cTFontNewInstance.addNewVertAlign().setVal(cTRPrElt.getVertAlignArray(0).getVal());
        }
        if (cTRPrElt.sizeOfOutlineArray() > 0) {
            cTFontNewInstance.addNewOutline().setVal(cTRPrElt.getOutlineArray(0).getVal());
        }
        if (cTRPrElt.sizeOfShadowArray() > 0) {
            cTFontNewInstance.addNewShadow().setVal(cTRPrElt.getShadowArray(0).getVal());
        }
        if (cTRPrElt.sizeOfStrikeArray() > 0) {
            cTFontNewInstance.addNewStrike().setVal(cTRPrElt.getStrikeArray(0).getVal());
        }
        return cTFontNewInstance;
    }

    public static String utfDecode(String str) {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = utfPtrn.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            int iStart = matcher.start();
            if (iStart > iEnd) {
                stringBuffer.append(str.substring(iEnd, iStart));
            }
            stringBuffer.append((char) Integer.decode("0x" + matcher.group(1)).intValue());
            iEnd = matcher.end();
        }
        stringBuffer.append(str.substring(iEnd));
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void append(String str, XSSFFont xSSFFont) {
        if (this.st.sizeOfRArray() == 0 && this.st.isSetT()) {
            CTRElt cTREltAddNewR = this.st.addNewR();
            cTREltAddNewR.setT(this.st.getT());
            preserveSpaces(cTREltAddNewR.xgetT());
            this.st.unsetT();
        }
        CTRElt cTREltAddNewR2 = this.st.addNewR();
        cTREltAddNewR2.setT(str);
        preserveSpaces(cTREltAddNewR2.xgetT());
        CTRPrElt cTRPrEltAddNewRPr = cTREltAddNewR2.addNewRPr();
        if (xSSFFont != null) {
            setRunAttributes(xSSFFont.getCTFont(), cTRPrEltAddNewRPr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.RichTextString
    public void applyFont(int i10, int i11, short s9) {
        XSSFFont fontAt;
        StylesTable stylesTable = this.styles;
        if (stylesTable == null) {
            fontAt = new XSSFFont();
            fontAt.setFontName("#" + ((int) s9));
        } else {
            fontAt = stylesTable.getFontAt(s9);
        }
        applyFont(i10, i11, fontAt);
    }

    public CTRst buildCTRst(String str, TreeMap<Integer, CTRPrElt> treeMap) {
        if (str.length() != treeMap.lastKey().intValue()) {
            throw new IllegalArgumentException("Text length was " + str.length() + " but the last format index was " + treeMap.lastKey());
        }
        CTRst cTRstNewInstance = CTRst.Factory.newInstance();
        int i10 = 0;
        for (Integer num : treeMap.keySet()) {
            int iIntValue = num.intValue();
            CTRElt cTREltAddNewR = cTRstNewInstance.addNewR();
            cTREltAddNewR.setT(str.substring(i10, iIntValue));
            preserveSpaces(cTREltAddNewR.xgetT());
            CTRPrElt cTRPrElt = treeMap.get(num);
            if (cTRPrElt != null) {
                cTREltAddNewR.setRPr(cTRPrElt);
            }
            i10 = iIntValue;
        }
        return cTRstNewInstance;
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public void clearFormatting() {
        String string = getString();
        this.st.setRArray(null);
        this.st.setT(string);
    }

    @Internal
    public CTRst getCTRst() {
        return this.st;
    }

    public XSSFFont getFontAtIndex(int i10) {
        if (this.st.sizeOfRArray() == 0) {
            return null;
        }
        int length = 0;
        for (int i11 = 0; i11 < this.st.sizeOfRArray(); i11++) {
            CTRElt rArray = this.st.getRArray(i11);
            if (i10 >= length && i10 < rArray.getT().length() + length) {
                XSSFFont xSSFFont = new XSSFFont(toCTFont(rArray.getRPr()));
                xSSFFont.setThemesTable(getThemesTable());
                return xSSFFont;
            }
            length += rArray.getT().length();
        }
        return null;
    }

    public XSSFFont getFontOfFormattingRun(int i10) {
        if (this.st.sizeOfRArray() == 0) {
            return null;
        }
        for (int i11 = 0; i11 < this.st.sizeOfRArray(); i11++) {
            CTRElt rArray = this.st.getRArray(i11);
            if (i11 == i10) {
                XSSFFont xSSFFont = new XSSFFont(toCTFont(rArray.getRPr()));
                xSSFFont.setThemesTable(getThemesTable());
                return xSSFFont;
            }
        }
        return null;
    }

    public TreeMap<Integer, CTRPrElt> getFormatMap(CTRst cTRst) {
        TreeMap<Integer, CTRPrElt> treeMap = new TreeMap<>();
        int length = 0;
        for (CTRElt cTRElt : cTRst.getRArray()) {
            String t10 = cTRElt.getT();
            CTRPrElt rPr = cTRElt.getRPr();
            length += t10.length();
            treeMap.put(Integer.valueOf(length), rPr);
        }
        return treeMap;
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public int getIndexOfFormattingRun(int i10) {
        if (this.st.sizeOfRArray() == 0) {
            return 0;
        }
        int length = 0;
        for (int i11 = 0; i11 < this.st.sizeOfRArray(); i11++) {
            CTRElt rArray = this.st.getRArray(i11);
            if (i11 == i10) {
                return length;
            }
            length += rArray.getT().length();
        }
        return -1;
    }

    public int getLengthOfFormattingRun(int i10) {
        if (this.st.sizeOfRArray() == 0) {
            return length();
        }
        for (int i11 = 0; i11 < this.st.sizeOfRArray(); i11++) {
            CTRElt rArray = this.st.getRArray(i11);
            if (i11 == i10) {
                return rArray.getT().length();
            }
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public String getString() {
        if (this.st.sizeOfRArray() == 0) {
            return utfDecode(this.st.getT());
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (CTRElt cTRElt : this.st.getRArray()) {
            stringBuffer.append(cTRElt.getT());
        }
        return utfDecode(stringBuffer.toString());
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public int length() {
        return getString().length();
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public int numFormattingRuns() {
        return this.st.sizeOfRArray();
    }

    public void setString(String str) {
        clearFormatting();
        this.st.setT(str);
        preserveSpaces(this.st.xgetT());
    }

    public void setStylesTableReference(StylesTable stylesTable) {
        this.styles = stylesTable;
        if (this.st.sizeOfRArray() > 0) {
            for (CTRElt cTRElt : this.st.getRArray()) {
                CTRPrElt rPr = cTRElt.getRPr();
                if (rPr != null && rPr.sizeOfRFontArray() > 0) {
                    String val = rPr.getRFontArray(0).getVal();
                    if (val.startsWith("#")) {
                        XSSFFont fontAt = this.styles.getFontAt(Integer.parseInt(val.substring(1)));
                        rPr.removeRFont(0);
                        setRunAttributes(fontAt.getCTFont(), rPr);
                    }
                }
            }
        }
    }

    public String toString() {
        return getString();
    }

    public XSSFRichTextString() {
        this.st = CTRst.Factory.newInstance();
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public void applyFont(int i10, int i11, Font font) {
        if (i10 <= i11) {
            if (i10 < 0 || i11 > length()) {
                throw new IllegalArgumentException("Start and end index not in range.");
            }
            if (i10 == i11) {
                return;
            }
            if (this.st.sizeOfRArray() == 0 && this.st.isSetT()) {
                this.st.addNewR().setT(this.st.getT());
                this.st.unsetT();
            }
            String string = getString();
            TreeMap<Integer, CTRPrElt> formatMap = getFormatMap(this.st);
            CTRPrElt cTRPrEltNewInstance = CTRPrElt.Factory.newInstance();
            setRunAttributes(((XSSFFont) font).getCTFont(), cTRPrEltNewInstance);
            applyFont(formatMap, i10, i11, cTRPrEltNewInstance);
            this.st.set(buildCTRst(string, formatMap));
            return;
        }
        throw new IllegalArgumentException("Start index must be less than end index.");
    }

    public XSSFRichTextString(CTRst cTRst) {
        this.st = cTRst;
    }

    public void append(String str) {
        append(str, null);
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public void applyFont(Font font) {
        applyFont(0, getString().length(), font);
    }

    @Override // org.apache.poi.ss.usermodel.RichTextString
    public void applyFont(short s9) {
        XSSFFont fontAt;
        StylesTable stylesTable = this.styles;
        if (stylesTable == null) {
            fontAt = new XSSFFont();
            fontAt.setFontName("#" + ((int) s9));
        } else {
            fontAt = stylesTable.getFontAt(s9);
        }
        applyFont(0, getString().length(), fontAt);
    }

    public void applyFont(TreeMap<Integer, CTRPrElt> treeMap, int i10, int i11, CTRPrElt cTRPrElt) {
        Iterator<Integer> it = treeMap.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (i12 >= i10 && iIntValue < i11) {
                it.remove();
            }
            i12 = iIntValue;
        }
        if (i10 > 0 && !treeMap.containsKey(Integer.valueOf(i10))) {
            Iterator<Map.Entry<Integer, CTRPrElt>> it2 = treeMap.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<Integer, CTRPrElt> next = it2.next();
                if (next.getKey().intValue() > i10) {
                    treeMap.put(Integer.valueOf(i10), next.getValue());
                    break;
                }
            }
        }
        treeMap.put(Integer.valueOf(i11), cTRPrElt);
        SortedMap<Integer, CTRPrElt> sortedMapSubMap = treeMap.subMap(Integer.valueOf(i10), Integer.valueOf(i11));
        while (sortedMapSubMap.size() > 1) {
            sortedMapSubMap.remove(sortedMapSubMap.lastKey());
        }
    }
}
