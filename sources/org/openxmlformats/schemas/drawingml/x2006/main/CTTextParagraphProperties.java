package org.openxmlformats.schemas.drawingml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAlignType;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTTextParagraphProperties extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTextParagraphProperties.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttextparagraphpropertiesdd05type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextParagraphProperties newInstance() {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().newInstance(CTTextParagraphProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextParagraphProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextParagraphProperties parse(File file) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(file, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextParagraphProperties newInstance(XmlOptions xmlOptions) {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().newInstance(CTTextParagraphProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextParagraphProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextParagraphProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(file, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(Reader reader) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(reader, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(reader, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(String str) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(str, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(str, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(URL url) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(url, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(url, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextParagraphProperties.type, xmlOptions);
        }

        public static CTTextParagraphProperties parse(Node node) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(node, CTTextParagraphProperties.type, (XmlOptions) null);
        }

        public static CTTextParagraphProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextParagraphProperties) XmlBeans.getContextTypeLoader().parse(node, CTTextParagraphProperties.type, xmlOptions);
        }
    }

    CTTextAutonumberBullet addNewBuAutoNum();

    CTTextBlipBullet addNewBuBlip();

    CTTextCharBullet addNewBuChar();

    CTColor addNewBuClr();

    CTTextBulletColorFollowText addNewBuClrTx();

    CTTextFont addNewBuFont();

    CTTextBulletTypefaceFollowText addNewBuFontTx();

    CTTextNoBullet addNewBuNone();

    CTTextBulletSizePercent addNewBuSzPct();

    CTTextBulletSizePoint addNewBuSzPts();

    CTTextBulletSizeFollowText addNewBuSzTx();

    CTTextCharacterProperties addNewDefRPr();

    CTOfficeArtExtensionList addNewExtLst();

    CTTextSpacing addNewLnSpc();

    CTTextSpacing addNewSpcAft();

    CTTextSpacing addNewSpcBef();

    CTTextTabStopList addNewTabLst();

    STTextAlignType.Enum getAlgn();

    CTTextAutonumberBullet getBuAutoNum();

    CTTextBlipBullet getBuBlip();

    CTTextCharBullet getBuChar();

    CTColor getBuClr();

    CTTextBulletColorFollowText getBuClrTx();

    CTTextFont getBuFont();

    CTTextBulletTypefaceFollowText getBuFontTx();

    CTTextNoBullet getBuNone();

    CTTextBulletSizePercent getBuSzPct();

    CTTextBulletSizePoint getBuSzPts();

    CTTextBulletSizeFollowText getBuSzTx();

    CTTextCharacterProperties getDefRPr();

    int getDefTabSz();

    boolean getEaLnBrk();

    CTOfficeArtExtensionList getExtLst();

    STTextFontAlignType$Enum getFontAlgn();

    boolean getHangingPunct();

    int getIndent();

    boolean getLatinLnBrk();

    CTTextSpacing getLnSpc();

    int getLvl();

    int getMarL();

    int getMarR();

    boolean getRtl();

    CTTextSpacing getSpcAft();

    CTTextSpacing getSpcBef();

    CTTextTabStopList getTabLst();

    boolean isSetAlgn();

    boolean isSetBuAutoNum();

    boolean isSetBuBlip();

    boolean isSetBuChar();

    boolean isSetBuClr();

    boolean isSetBuClrTx();

    boolean isSetBuFont();

    boolean isSetBuFontTx();

    boolean isSetBuNone();

    boolean isSetBuSzPct();

    boolean isSetBuSzPts();

    boolean isSetBuSzTx();

    boolean isSetDefRPr();

    boolean isSetDefTabSz();

    boolean isSetEaLnBrk();

    boolean isSetExtLst();

    boolean isSetFontAlgn();

    boolean isSetHangingPunct();

    boolean isSetIndent();

    boolean isSetLatinLnBrk();

    boolean isSetLnSpc();

    boolean isSetLvl();

    boolean isSetMarL();

    boolean isSetMarR();

    boolean isSetRtl();

    boolean isSetSpcAft();

    boolean isSetSpcBef();

    boolean isSetTabLst();

    void setAlgn(STTextAlignType.Enum r12);

    void setBuAutoNum(CTTextAutonumberBullet cTTextAutonumberBullet);

    void setBuBlip(CTTextBlipBullet cTTextBlipBullet);

    void setBuChar(CTTextCharBullet cTTextCharBullet);

    void setBuClr(CTColor cTColor);

    void setBuClrTx(CTTextBulletColorFollowText cTTextBulletColorFollowText);

    void setBuFont(CTTextFont cTTextFont);

    void setBuFontTx(CTTextBulletTypefaceFollowText cTTextBulletTypefaceFollowText);

    void setBuNone(CTTextNoBullet cTTextNoBullet);

    void setBuSzPct(CTTextBulletSizePercent cTTextBulletSizePercent);

    void setBuSzPts(CTTextBulletSizePoint cTTextBulletSizePoint);

    void setBuSzTx(CTTextBulletSizeFollowText cTTextBulletSizeFollowText);

    void setDefRPr(CTTextCharacterProperties cTTextCharacterProperties);

    void setDefTabSz(int i10);

    void setEaLnBrk(boolean z4);

    void setExtLst(CTOfficeArtExtensionList cTOfficeArtExtensionList);

    void setFontAlgn(STTextFontAlignType$Enum sTTextFontAlignType$Enum);

    void setHangingPunct(boolean z4);

    void setIndent(int i10);

    void setLatinLnBrk(boolean z4);

    void setLnSpc(CTTextSpacing cTTextSpacing);

    void setLvl(int i10);

    void setMarL(int i10);

    void setMarR(int i10);

    void setRtl(boolean z4);

    void setSpcAft(CTTextSpacing cTTextSpacing);

    void setSpcBef(CTTextSpacing cTTextSpacing);

    void setTabLst(CTTextTabStopList cTTextTabStopList);

    void unsetAlgn();

    void unsetBuAutoNum();

    void unsetBuBlip();

    void unsetBuChar();

    void unsetBuClr();

    void unsetBuClrTx();

    void unsetBuFont();

    void unsetBuFontTx();

    void unsetBuNone();

    void unsetBuSzPct();

    void unsetBuSzPts();

    void unsetBuSzTx();

    void unsetDefRPr();

    void unsetDefTabSz();

    void unsetEaLnBrk();

    void unsetExtLst();

    void unsetFontAlgn();

    void unsetHangingPunct();

    void unsetIndent();

    void unsetLatinLnBrk();

    void unsetLnSpc();

    void unsetLvl();

    void unsetMarL();

    void unsetMarR();

    void unsetRtl();

    void unsetSpcAft();

    void unsetSpcBef();

    void unsetTabLst();

    STTextAlignType xgetAlgn();

    STCoordinate32 xgetDefTabSz();

    XmlBoolean xgetEaLnBrk();

    STTextFontAlignType xgetFontAlgn();

    XmlBoolean xgetHangingPunct();

    STTextIndent xgetIndent();

    XmlBoolean xgetLatinLnBrk();

    STTextIndentLevelType xgetLvl();

    STTextMargin xgetMarL();

    STTextMargin xgetMarR();

    XmlBoolean xgetRtl();

    void xsetAlgn(STTextAlignType sTTextAlignType);

    void xsetDefTabSz(STCoordinate32 sTCoordinate32);

    void xsetEaLnBrk(XmlBoolean xmlBoolean);

    void xsetFontAlgn(STTextFontAlignType sTTextFontAlignType);

    void xsetHangingPunct(XmlBoolean xmlBoolean);

    void xsetIndent(STTextIndent sTTextIndent);

    void xsetLatinLnBrk(XmlBoolean xmlBoolean);

    void xsetLvl(STTextIndentLevelType sTTextIndentLevelType);

    void xsetMarL(STTextMargin sTTextMargin);

    void xsetMarR(STTextMargin sTTextMargin);

    void xsetRtl(XmlBoolean xmlBoolean);
}
