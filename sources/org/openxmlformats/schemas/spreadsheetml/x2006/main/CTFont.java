package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTFont extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTFont.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctfont14d8type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFont newInstance() {
            return (CTFont) XmlBeans.getContextTypeLoader().newInstance(CTFont.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFont.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFont parse(File file) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(file, CTFont.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFont newInstance(XmlOptions xmlOptions) {
            return (CTFont) XmlBeans.getContextTypeLoader().newInstance(CTFont.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFont.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFont parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(file, CTFont.type, xmlOptions);
        }

        public static CTFont parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(inputStream, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(inputStream, CTFont.type, xmlOptions);
        }

        public static CTFont parse(Reader reader) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(reader, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(reader, CTFont.type, xmlOptions);
        }

        public static CTFont parse(String str) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(str, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(str, CTFont.type, xmlOptions);
        }

        public static CTFont parse(URL url) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(url, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(url, CTFont.type, xmlOptions);
        }

        public static CTFont parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFont.type, xmlOptions);
        }

        public static CTFont parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFont.type, xmlOptions);
        }

        public static CTFont parse(Node node) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(node, CTFont.type, (XmlOptions) null);
        }

        public static CTFont parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFont) XmlBeans.getContextTypeLoader().parse(node, CTFont.type, xmlOptions);
        }
    }

    CTBooleanProperty addNewB();

    CTIntProperty addNewCharset();

    CTColor addNewColor();

    CTBooleanProperty addNewCondense();

    CTBooleanProperty addNewExtend();

    CTIntProperty addNewFamily();

    CTBooleanProperty addNewI();

    CTFontName addNewName();

    CTBooleanProperty addNewOutline();

    CTFontScheme addNewScheme();

    CTBooleanProperty addNewShadow();

    CTBooleanProperty addNewStrike();

    CTFontSize addNewSz();

    CTUnderlineProperty addNewU();

    CTVerticalAlignFontProperty addNewVertAlign();

    CTBooleanProperty getBArray(int i10);

    CTBooleanProperty[] getBArray();

    List<CTBooleanProperty> getBList();

    CTIntProperty getCharsetArray(int i10);

    CTIntProperty[] getCharsetArray();

    List<CTIntProperty> getCharsetList();

    CTColor getColorArray(int i10);

    CTColor[] getColorArray();

    List<CTColor> getColorList();

    CTBooleanProperty getCondenseArray(int i10);

    CTBooleanProperty[] getCondenseArray();

    List<CTBooleanProperty> getCondenseList();

    CTBooleanProperty getExtendArray(int i10);

    CTBooleanProperty[] getExtendArray();

    List<CTBooleanProperty> getExtendList();

    CTIntProperty getFamilyArray(int i10);

    CTIntProperty[] getFamilyArray();

    List<CTIntProperty> getFamilyList();

    CTBooleanProperty getIArray(int i10);

    CTBooleanProperty[] getIArray();

    List<CTBooleanProperty> getIList();

    CTFontName getNameArray(int i10);

    CTFontName[] getNameArray();

    List<CTFontName> getNameList();

    CTBooleanProperty getOutlineArray(int i10);

    CTBooleanProperty[] getOutlineArray();

    List<CTBooleanProperty> getOutlineList();

    CTFontScheme getSchemeArray(int i10);

    CTFontScheme[] getSchemeArray();

    List<CTFontScheme> getSchemeList();

    CTBooleanProperty getShadowArray(int i10);

    CTBooleanProperty[] getShadowArray();

    List<CTBooleanProperty> getShadowList();

    CTBooleanProperty getStrikeArray(int i10);

    CTBooleanProperty[] getStrikeArray();

    List<CTBooleanProperty> getStrikeList();

    CTFontSize getSzArray(int i10);

    CTFontSize[] getSzArray();

    List<CTFontSize> getSzList();

    CTUnderlineProperty getUArray(int i10);

    CTUnderlineProperty[] getUArray();

    List<CTUnderlineProperty> getUList();

    CTVerticalAlignFontProperty getVertAlignArray(int i10);

    CTVerticalAlignFontProperty[] getVertAlignArray();

    List<CTVerticalAlignFontProperty> getVertAlignList();

    CTBooleanProperty insertNewB(int i10);

    CTIntProperty insertNewCharset(int i10);

    CTColor insertNewColor(int i10);

    CTBooleanProperty insertNewCondense(int i10);

    CTBooleanProperty insertNewExtend(int i10);

    CTIntProperty insertNewFamily(int i10);

    CTBooleanProperty insertNewI(int i10);

    CTFontName insertNewName(int i10);

    CTBooleanProperty insertNewOutline(int i10);

    CTFontScheme insertNewScheme(int i10);

    CTBooleanProperty insertNewShadow(int i10);

    CTBooleanProperty insertNewStrike(int i10);

    CTFontSize insertNewSz(int i10);

    CTUnderlineProperty insertNewU(int i10);

    CTVerticalAlignFontProperty insertNewVertAlign(int i10);

    void removeB(int i10);

    void removeCharset(int i10);

    void removeColor(int i10);

    void removeCondense(int i10);

    void removeExtend(int i10);

    void removeFamily(int i10);

    void removeI(int i10);

    void removeName(int i10);

    void removeOutline(int i10);

    void removeScheme(int i10);

    void removeShadow(int i10);

    void removeStrike(int i10);

    void removeSz(int i10);

    void removeU(int i10);

    void removeVertAlign(int i10);

    void setBArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setBArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setCharsetArray(int i10, CTIntProperty cTIntProperty);

    void setCharsetArray(CTIntProperty[] cTIntPropertyArr);

    void setColorArray(int i10, CTColor cTColor);

    void setColorArray(CTColor[] cTColorArr);

    void setCondenseArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setCondenseArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setExtendArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setExtendArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setFamilyArray(int i10, CTIntProperty cTIntProperty);

    void setFamilyArray(CTIntProperty[] cTIntPropertyArr);

    void setIArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setIArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setNameArray(int i10, CTFontName cTFontName);

    void setNameArray(CTFontName[] cTFontNameArr);

    void setOutlineArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setOutlineArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setSchemeArray(int i10, CTFontScheme cTFontScheme);

    void setSchemeArray(CTFontScheme[] cTFontSchemeArr);

    void setShadowArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setShadowArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setStrikeArray(int i10, CTBooleanProperty cTBooleanProperty);

    void setStrikeArray(CTBooleanProperty[] cTBooleanPropertyArr);

    void setSzArray(int i10, CTFontSize cTFontSize);

    void setSzArray(CTFontSize[] cTFontSizeArr);

    void setUArray(int i10, CTUnderlineProperty cTUnderlineProperty);

    void setUArray(CTUnderlineProperty[] cTUnderlinePropertyArr);

    void setVertAlignArray(int i10, CTVerticalAlignFontProperty cTVerticalAlignFontProperty);

    void setVertAlignArray(CTVerticalAlignFontProperty[] cTVerticalAlignFontPropertyArr);

    int sizeOfBArray();

    int sizeOfCharsetArray();

    int sizeOfColorArray();

    int sizeOfCondenseArray();

    int sizeOfExtendArray();

    int sizeOfFamilyArray();

    int sizeOfIArray();

    int sizeOfNameArray();

    int sizeOfOutlineArray();

    int sizeOfSchemeArray();

    int sizeOfShadowArray();

    int sizeOfStrikeArray();

    int sizeOfSzArray();

    int sizeOfUArray();

    int sizeOfVertAlignArray();
}
