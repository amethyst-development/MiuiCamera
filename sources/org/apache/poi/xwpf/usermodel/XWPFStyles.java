package org.apache.poi.xwpf.usermodel;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocDefaults;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPrDefault;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyle;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyles;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.StylesDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XWPFStyles extends POIXMLDocumentPart {
    private CTStyles ctStyles;
    XWPFLatentStyles latentStyles;
    private List<XWPFStyle> listStyle;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XWPFStyles(PackagePart packagePart, PackageRelationship packageRelationship) throws OpenXML4JException, IOException {
        super(packagePart, packageRelationship);
        this.listStyle = new ArrayList();
    }

    public void addStyle(XWPFStyle xWPFStyle) {
        this.listStyle.add(xWPFStyle);
        this.ctStyles.addNewStyle();
        this.ctStyles.setStyleArray(this.ctStyles.getStyleList().size() - 1, xWPFStyle.getCTStyle());
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        if (this.ctStyles == null) {
            throw new IllegalStateException("Unable to write out styles that were never read in!");
        }
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setSaveSyntheticDocumentElement(new QName(CTStyles.type.getName().getNamespaceURI(), "styles"));
        HashMap map = new HashMap();
        map.put("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "r");
        map.put("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
        xmlOptions.setSaveSuggestedPrefixes(map);
        OutputStream outputStream = getPackagePart().getOutputStream();
        this.ctStyles.save(outputStream, xmlOptions);
        outputStream.close();
    }

    public XWPFLatentStyles getLatentStyles() {
        return this.latentStyles;
    }

    public XWPFStyle getStyle(String str) {
        for (XWPFStyle xWPFStyle : this.listStyle) {
            if (xWPFStyle.getStyleId().equals(str)) {
                return xWPFStyle;
            }
        }
        return null;
    }

    public XWPFStyle getStyleWithSameName(XWPFStyle xWPFStyle) {
        for (XWPFStyle xWPFStyle2 : this.listStyle) {
            if (xWPFStyle2.hasSameName(xWPFStyle)) {
                return xWPFStyle2;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<XWPFStyle> getUsedStyleList(XWPFStyle xWPFStyle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(xWPFStyle);
        return getUsedStyleList(xWPFStyle, arrayList);
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void onDocumentRead() throws IOException {
        try {
            CTStyles styles = StylesDocument.Factory.parse(getPackagePart().getInputStream()).getStyles();
            this.ctStyles = styles;
            this.latentStyles = new XWPFLatentStyles(styles.getLatentStyles(), this);
            Iterator<CTStyle> it = this.ctStyles.getStyleList().iterator();
            while (it.hasNext()) {
                this.listStyle.add(new XWPFStyle(it.next(), this));
            }
        } catch (XmlException e) {
            throw new POIXMLException("Unable to read styles", e);
        }
    }

    public void setDefaultFonts(CTFonts cTFonts) {
        CTRPr cTRPrAddNewRPr;
        CTDocDefaults cTDocDefaultsAddNewDocDefaults = null;
        rPr = null;
        CTRPr rPr = null;
        if (this.ctStyles.isSetDocDefaults()) {
            CTDocDefaults docDefaults = this.ctStyles.getDocDefaults();
            if (docDefaults.isSetRPrDefault()) {
                CTRPrDefault rPrDefault = docDefaults.getRPrDefault();
                if (rPrDefault.isSetRPr()) {
                    rPr = rPrDefault.getRPr();
                }
            }
            CTRPr cTRPr = rPr;
            cTDocDefaultsAddNewDocDefaults = docDefaults;
            cTRPrAddNewRPr = cTRPr;
        } else {
            cTRPrAddNewRPr = null;
        }
        if (cTDocDefaultsAddNewDocDefaults == null) {
            cTDocDefaultsAddNewDocDefaults = this.ctStyles.addNewDocDefaults();
        }
        if (cTRPrAddNewRPr == null) {
            cTRPrAddNewRPr = cTDocDefaultsAddNewDocDefaults.addNewRPrDefault().addNewRPr();
        }
        cTRPrAddNewRPr.setRFonts(cTFonts);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setEastAsia(String str) {
        CTLanguage cTLanguageAddNewLang;
        CTRPr cTRPrAddNewRPr;
        CTDocDefaults cTDocDefaultsAddNewDocDefaults = null;
        if (this.ctStyles.isSetDocDefaults()) {
            CTDocDefaults docDefaults = this.ctStyles.getDocDefaults();
            if (docDefaults.isSetRPrDefault()) {
                CTRPrDefault rPrDefault = docDefaults.getRPrDefault();
                if (rPrDefault.isSetRPr()) {
                    cTRPrAddNewRPr = rPrDefault.getRPr();
                    cTDocDefaultsAddNewDocDefaults = docDefaults;
                    cTLanguageAddNewLang = cTRPrAddNewRPr.isSetLang() ? cTRPrAddNewRPr.getLang() : null;
                } else {
                    cTRPrAddNewRPr = null;
                    cTDocDefaultsAddNewDocDefaults = docDefaults;
                    cTLanguageAddNewLang = null;
                }
            }
        } else {
            cTLanguageAddNewLang = null;
            cTRPrAddNewRPr = null;
        }
        if (cTDocDefaultsAddNewDocDefaults == null) {
            cTDocDefaultsAddNewDocDefaults = this.ctStyles.addNewDocDefaults();
        }
        if (cTRPrAddNewRPr == null) {
            cTRPrAddNewRPr = cTDocDefaultsAddNewDocDefaults.addNewRPrDefault().addNewRPr();
        }
        if (cTLanguageAddNewLang == null) {
            cTLanguageAddNewLang = cTRPrAddNewRPr.addNewLang();
        }
        cTLanguageAddNewLang.setEastAsia(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSpellingLanguage(String str) {
        CTLanguage cTLanguageAddNewLang;
        CTRPr cTRPrAddNewRPr;
        CTDocDefaults cTDocDefaultsAddNewDocDefaults = null;
        if (this.ctStyles.isSetDocDefaults()) {
            CTDocDefaults docDefaults = this.ctStyles.getDocDefaults();
            if (docDefaults.isSetRPrDefault()) {
                CTRPrDefault rPrDefault = docDefaults.getRPrDefault();
                if (rPrDefault.isSetRPr()) {
                    cTRPrAddNewRPr = rPrDefault.getRPr();
                    cTDocDefaultsAddNewDocDefaults = docDefaults;
                    cTLanguageAddNewLang = cTRPrAddNewRPr.isSetLang() ? cTRPrAddNewRPr.getLang() : null;
                } else {
                    cTRPrAddNewRPr = null;
                    cTDocDefaultsAddNewDocDefaults = docDefaults;
                    cTLanguageAddNewLang = null;
                }
            }
        } else {
            cTLanguageAddNewLang = null;
            cTRPrAddNewRPr = null;
        }
        if (cTDocDefaultsAddNewDocDefaults == null) {
            cTDocDefaultsAddNewDocDefaults = this.ctStyles.addNewDocDefaults();
        }
        if (cTRPrAddNewRPr == null) {
            cTRPrAddNewRPr = cTDocDefaultsAddNewDocDefaults.addNewRPrDefault().addNewRPr();
        }
        if (cTLanguageAddNewLang == null) {
            cTLanguageAddNewLang = cTRPrAddNewRPr.addNewLang();
        }
        cTLanguageAddNewLang.setVal(str);
        cTLanguageAddNewLang.setBidi(str);
    }

    public void setStyles(CTStyles cTStyles) {
        this.ctStyles = cTStyles;
    }

    public boolean styleExist(String str) {
        Iterator<XWPFStyle> it = this.listStyle.iterator();
        while (it.hasNext()) {
            if (it.next().getStyleId().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public XWPFStyles() {
        this.listStyle = new ArrayList();
    }

    private List<XWPFStyle> getUsedStyleList(XWPFStyle xWPFStyle, List<XWPFStyle> list) {
        XWPFStyle style = getStyle(xWPFStyle.getBasisStyleID());
        if (style != null && !list.contains(style)) {
            list.add(style);
            getUsedStyleList(style, list);
        }
        XWPFStyle style2 = getStyle(xWPFStyle.getLinkStyleID());
        if (style2 != null && !list.contains(style2)) {
            list.add(style2);
            getUsedStyleList(style2, list);
        }
        XWPFStyle style3 = getStyle(xWPFStyle.getNextStyleID());
        if (style3 != null && !list.contains(style3)) {
            list.add(style2);
            getUsedStyleList(style2, list);
        }
        return list;
    }
}
