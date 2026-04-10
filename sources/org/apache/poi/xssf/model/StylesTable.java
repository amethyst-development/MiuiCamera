package org.apache.poi.xssf.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.ss.usermodel.FontFamily;
import org.apache.poi.ss.usermodel.FontScheme;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.extensions.XSSFCellBorder;
import org.apache.poi.xssf.usermodel.extensions.XSSFCellFill;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorders;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellStyleXfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellXfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFills;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFonts;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmts;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTStylesheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXf;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPatternType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.StyleSheetDocument;

/* JADX INFO: loaded from: classes7.dex */
public class StylesTable extends POIXMLDocumentPart {
    public static final int FIRST_CUSTOM_STYLE_ID = 165;
    private final List<XSSFCellBorder> borders;
    private StyleSheetDocument doc;
    private final List<CTDxf> dxfs;
    private final List<XSSFCellFill> fills;
    private final List<XSSFFont> fonts;
    private final Map<Integer, String> numberFormats;
    private final List<CTXf> styleXfs;
    private ThemesTable theme;
    private final List<CTXf> xfs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StylesTable() {
        this.numberFormats = new LinkedHashMap();
        this.fonts = new ArrayList();
        this.fills = new ArrayList();
        this.borders = new ArrayList();
        this.styleXfs = new ArrayList();
        this.xfs = new ArrayList();
        this.dxfs = new ArrayList();
        StyleSheetDocument styleSheetDocumentNewInstance = StyleSheetDocument.Factory.newInstance();
        this.doc = styleSheetDocumentNewInstance;
        styleSheetDocumentNewInstance.addNewStyleSheet();
        initialize();
    }

    private static CTBorder createDefaultBorder() {
        CTBorder cTBorderNewInstance = CTBorder.Factory.newInstance();
        cTBorderNewInstance.addNewBottom();
        cTBorderNewInstance.addNewTop();
        cTBorderNewInstance.addNewLeft();
        cTBorderNewInstance.addNewRight();
        cTBorderNewInstance.addNewDiagonal();
        return cTBorderNewInstance;
    }

    private static CTFill[] createDefaultFills() {
        CTFill[] cTFillArr = {CTFill.Factory.newInstance(), CTFill.Factory.newInstance()};
        cTFillArr[0].addNewPatternFill().setPatternType(STPatternType.NONE);
        cTFillArr[1].addNewPatternFill().setPatternType(STPatternType.DARK_GRAY);
        return cTFillArr;
    }

    private static XSSFFont createDefaultFont() {
        XSSFFont xSSFFont = new XSSFFont(CTFont.Factory.newInstance(), 0);
        xSSFFont.setFontHeightInPoints((short) 11);
        xSSFFont.setColor(XSSFFont.DEFAULT_FONT_COLOR);
        xSSFFont.setFontName(XSSFFont.DEFAULT_FONT_NAME);
        xSSFFont.setFamily(FontFamily.SWISS);
        xSSFFont.setScheme(FontScheme.MINOR);
        return xSSFFont;
    }

    private static CTXf createDefaultXf() {
        CTXf cTXfNewInstance = CTXf.Factory.newInstance();
        cTXfNewInstance.setNumFmtId(0L);
        cTXfNewInstance.setFontId(0L);
        cTXfNewInstance.setFillId(0L);
        cTXfNewInstance.setBorderId(0L);
        return cTXfNewInstance;
    }

    private void initialize() {
        this.fonts.add(createDefaultFont());
        CTFill[] cTFillArrCreateDefaultFills = createDefaultFills();
        this.fills.add(new XSSFCellFill(cTFillArrCreateDefaultFills[0]));
        this.fills.add(new XSSFCellFill(cTFillArrCreateDefaultFills[1]));
        this.borders.add(new XSSFCellBorder(createDefaultBorder()));
        this.styleXfs.add(createDefaultXf());
        CTXf cTXfCreateDefaultXf = createDefaultXf();
        cTXfCreateDefaultXf.setXfId(0L);
        this.xfs.add(cTXfCreateDefaultXf);
    }

    public int _getDXfsSize() {
        return this.dxfs.size();
    }

    public int _getNumberFormatSize() {
        return this.numberFormats.size();
    }

    public int _getStyleXfsSize() {
        return this.styleXfs.size();
    }

    public int _getXfsSize() {
        return this.xfs.size();
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        writeTo(outputStream);
        outputStream.close();
    }

    public XSSFCellStyle createCellStyle() {
        CTXf cTXfNewInstance = CTXf.Factory.newInstance();
        cTXfNewInstance.setNumFmtId(0L);
        cTXfNewInstance.setFontId(0L);
        cTXfNewInstance.setFillId(0L);
        cTXfNewInstance.setBorderId(0L);
        cTXfNewInstance.setXfId(0L);
        return new XSSFCellStyle(putCellXf(cTXfNewInstance) - 1, this.styleXfs.size() - 1, this, this.theme);
    }

    public XSSFFont findFont(short s9, short s10, short s11, String str, boolean z4, boolean z7, short s12, byte b) {
        for (XSSFFont xSSFFont : this.fonts) {
            if (xSSFFont.getBoldweight() == s9 && xSSFFont.getColor() == s10 && xSSFFont.getFontHeight() == s11 && xSSFFont.getFontName().equals(str) && xSSFFont.getItalic() == z4 && xSSFFont.getStrikeout() == z7 && xSSFFont.getTypeOffset() == s12 && xSSFFont.getUnderline() == b) {
                return xSSFFont;
            }
        }
        return null;
    }

    public XSSFCellBorder getBorderAt(int i10) {
        return this.borders.get(i10);
    }

    public List<XSSFCellBorder> getBorders() {
        return this.borders;
    }

    public CTStylesheet getCTStylesheet() {
        return this.doc.getStyleSheet();
    }

    public CTXf getCellStyleXfAt(int i10) {
        return this.styleXfs.get(i10);
    }

    public CTXf getCellXfAt(int i10) {
        return this.xfs.get(i10);
    }

    public CTDxf getDxfAt(int i10) {
        return this.dxfs.get(i10);
    }

    public XSSFCellFill getFillAt(int i10) {
        return this.fills.get(i10);
    }

    public List<XSSFCellFill> getFills() {
        return this.fills;
    }

    public XSSFFont getFontAt(int i10) {
        return this.fonts.get(i10);
    }

    public List<XSSFFont> getFonts() {
        return this.fonts;
    }

    public int getNumCellStyles() {
        return this.xfs.size();
    }

    public String getNumberFormatAt(int i10) {
        return this.numberFormats.get(Integer.valueOf(i10));
    }

    public Map<Integer, String> getNumberFormats() {
        return this.numberFormats;
    }

    public XSSFCellStyle getStyleAt(int i10) {
        return new XSSFCellStyle(i10, this.xfs.get(i10).getXfId() > 0 ? (int) this.xfs.get(i10).getXfId() : 0, this, this.theme);
    }

    public ThemesTable getTheme() {
        return this.theme;
    }

    public int putBorder(XSSFCellBorder xSSFCellBorder) {
        int iIndexOf = this.borders.indexOf(xSSFCellBorder);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        this.borders.add(xSSFCellBorder);
        xSSFCellBorder.setThemesTable(this.theme);
        return this.borders.size() - 1;
    }

    public int putCellStyleXf(CTXf cTXf) {
        this.styleXfs.add(cTXf);
        return this.styleXfs.size();
    }

    public int putCellXf(CTXf cTXf) {
        this.xfs.add(cTXf);
        return this.xfs.size();
    }

    public int putDxf(CTDxf cTDxf) {
        this.dxfs.add(cTDxf);
        return this.dxfs.size();
    }

    public int putFill(XSSFCellFill xSSFCellFill) {
        int iIndexOf = this.fills.indexOf(xSSFCellFill);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        this.fills.add(xSSFCellFill);
        return this.fills.size() - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int putFont(XSSFFont xSSFFont, boolean z4) {
        int iIndexOf = !z4 ? this.fonts.indexOf(xSSFFont) : -1;
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.fonts.size();
        this.fonts.add(xSSFFont);
        return size;
    }

    public int putNumberFormat(String str) {
        if (!this.numberFormats.containsValue(str)) {
            int i10 = 165;
            while (this.numberFormats.containsKey(Integer.valueOf(i10))) {
                i10++;
            }
            this.numberFormats.put(Integer.valueOf(i10), str);
            return i10;
        }
        for (Integer num : this.numberFormats.keySet()) {
            if (this.numberFormats.get(num).equals(str)) {
                return num.intValue();
            }
        }
        throw new IllegalStateException("Found the format, but couldn't figure out where - should never happen!");
    }

    public int putStyle(XSSFCellStyle xSSFCellStyle) {
        CTXf coreXf = xSSFCellStyle.getCoreXf();
        if (!this.xfs.contains(coreXf)) {
            this.xfs.add(coreXf);
        }
        return this.xfs.indexOf(coreXf);
    }

    public void readFrom(InputStream inputStream) throws IOException {
        try {
            StyleSheetDocument styleSheetDocument = StyleSheetDocument.Factory.parse(inputStream);
            this.doc = styleSheetDocument;
            CTStylesheet styleSheet = styleSheetDocument.getStyleSheet();
            CTNumFmts numFmts = styleSheet.getNumFmts();
            if (numFmts != null) {
                for (CTNumFmt cTNumFmt : numFmts.getNumFmtArray()) {
                    this.numberFormats.put(Integer.valueOf((int) cTNumFmt.getNumFmtId()), cTNumFmt.getFormatCode());
                }
            }
            CTFonts fonts = styleSheet.getFonts();
            if (fonts != null) {
                int i10 = 0;
                for (CTFont cTFont : fonts.getFontArray()) {
                    this.fonts.add(new XSSFFont(cTFont, i10));
                    i10++;
                }
            }
            CTFills fills = styleSheet.getFills();
            if (fills != null) {
                for (CTFill cTFill : fills.getFillArray()) {
                    this.fills.add(new XSSFCellFill(cTFill));
                }
            }
            CTBorders borders = styleSheet.getBorders();
            if (borders != null) {
                for (CTBorder cTBorder : borders.getBorderArray()) {
                    this.borders.add(new XSSFCellBorder(cTBorder));
                }
            }
            CTCellXfs cellXfs = styleSheet.getCellXfs();
            if (cellXfs != null) {
                this.xfs.addAll(Arrays.asList(cellXfs.getXfArray()));
            }
            CTCellStyleXfs cellStyleXfs = styleSheet.getCellStyleXfs();
            if (cellStyleXfs != null) {
                this.styleXfs.addAll(Arrays.asList(cellStyleXfs.getXfArray()));
            }
            CTDxfs dxfs = styleSheet.getDxfs();
            if (dxfs != null) {
                this.dxfs.addAll(Arrays.asList(dxfs.getDxfArray()));
            }
        } catch (XmlException e) {
            throw new IOException(e.getLocalizedMessage());
        }
    }

    public void replaceCellStyleXfAt(int i10, CTXf cTXf) {
        this.styleXfs.set(i10, cTXf);
    }

    public void replaceCellXfAt(int i10, CTXf cTXf) {
        this.xfs.set(i10, cTXf);
    }

    public void setTheme(ThemesTable themesTable) {
        this.theme = themesTable;
        Iterator<XSSFFont> it = this.fonts.iterator();
        while (it.hasNext()) {
            it.next().setThemesTable(themesTable);
        }
        Iterator<XSSFCellBorder> it2 = this.borders.iterator();
        while (it2.hasNext()) {
            it2.next().setThemesTable(themesTable);
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        CTStylesheet styleSheet = this.doc.getStyleSheet();
        CTNumFmts cTNumFmtsNewInstance = CTNumFmts.Factory.newInstance();
        cTNumFmtsNewInstance.setCount(this.numberFormats.size());
        for (Map.Entry<Integer, String> entry : this.numberFormats.entrySet()) {
            CTNumFmt cTNumFmtAddNewNumFmt = cTNumFmtsNewInstance.addNewNumFmt();
            cTNumFmtAddNewNumFmt.setNumFmtId(entry.getKey().intValue());
            cTNumFmtAddNewNumFmt.setFormatCode(entry.getValue());
        }
        styleSheet.setNumFmts(cTNumFmtsNewInstance);
        CTFonts cTFontsNewInstance = CTFonts.Factory.newInstance();
        cTFontsNewInstance.setCount(this.fonts.size());
        CTFont[] cTFontArr = new CTFont[this.fonts.size()];
        Iterator<XSSFFont> it = this.fonts.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            cTFontArr[i11] = it.next().getCTFont();
            i11++;
        }
        cTFontsNewInstance.setFontArray(cTFontArr);
        styleSheet.setFonts(cTFontsNewInstance);
        CTFills cTFillsNewInstance = CTFills.Factory.newInstance();
        cTFillsNewInstance.setCount(this.fills.size());
        CTFill[] cTFillArr = new CTFill[this.fills.size()];
        Iterator<XSSFCellFill> it2 = this.fills.iterator();
        int i12 = 0;
        while (it2.hasNext()) {
            cTFillArr[i12] = it2.next().getCTFill();
            i12++;
        }
        cTFillsNewInstance.setFillArray(cTFillArr);
        styleSheet.setFills(cTFillsNewInstance);
        CTBorders cTBordersNewInstance = CTBorders.Factory.newInstance();
        cTBordersNewInstance.setCount(this.borders.size());
        CTBorder[] cTBorderArr = new CTBorder[this.borders.size()];
        Iterator<XSSFCellBorder> it3 = this.borders.iterator();
        while (it3.hasNext()) {
            cTBorderArr[i10] = it3.next().getCTBorder();
            i10++;
        }
        cTBordersNewInstance.setBorderArray(cTBorderArr);
        styleSheet.setBorders(cTBordersNewInstance);
        if (this.xfs.size() > 0) {
            CTCellXfs cTCellXfsNewInstance = CTCellXfs.Factory.newInstance();
            cTCellXfsNewInstance.setCount(this.xfs.size());
            List<CTXf> list = this.xfs;
            cTCellXfsNewInstance.setXfArray((CTXf[]) list.toArray(new CTXf[list.size()]));
            styleSheet.setCellXfs(cTCellXfsNewInstance);
        }
        if (this.styleXfs.size() > 0) {
            CTCellStyleXfs cTCellStyleXfsNewInstance = CTCellStyleXfs.Factory.newInstance();
            cTCellStyleXfsNewInstance.setCount(this.styleXfs.size());
            List<CTXf> list2 = this.styleXfs;
            cTCellStyleXfsNewInstance.setXfArray((CTXf[]) list2.toArray(new CTXf[list2.size()]));
            styleSheet.setCellStyleXfs(cTCellStyleXfsNewInstance);
        }
        if (this.dxfs.size() > 0) {
            CTDxfs cTDxfsNewInstance = CTDxfs.Factory.newInstance();
            cTDxfsNewInstance.setCount(this.dxfs.size());
            List<CTDxf> list3 = this.dxfs;
            cTDxfsNewInstance.setDxfArray((CTDxf[]) list3.toArray(new CTDxf[list3.size()]));
            styleSheet.setDxfs(cTDxfsNewInstance);
        }
        this.doc.save(outputStream, xmlOptions);
    }

    public int putFont(XSSFFont xSSFFont) {
        return putFont(xSSFFont, false);
    }

    public StylesTable(PackagePart packagePart, PackageRelationship packageRelationship) throws IOException {
        super(packagePart, packageRelationship);
        this.numberFormats = new LinkedHashMap();
        this.fonts = new ArrayList();
        this.fills = new ArrayList();
        this.borders = new ArrayList();
        this.styleXfs = new ArrayList();
        this.xfs = new ArrayList();
        this.dxfs = new ArrayList();
        readFrom(packagePart.getInputStream());
    }
}
