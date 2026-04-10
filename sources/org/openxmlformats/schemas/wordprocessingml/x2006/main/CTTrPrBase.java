package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
public interface CTTrPrBase extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTrPrBase.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttrprbase5d77type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTrPrBase newInstance() {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().newInstance(CTTrPrBase.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTrPrBase.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTrPrBase parse(File file) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(file, CTTrPrBase.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTrPrBase newInstance(XmlOptions xmlOptions) {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().newInstance(CTTrPrBase.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTrPrBase.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTrPrBase parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(file, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(inputStream, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(inputStream, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(Reader reader) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(reader, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(reader, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(String str) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(str, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(str, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(URL url) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(url, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(url, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTrPrBase.type, xmlOptions);
        }

        public static CTTrPrBase parse(Node node) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(node, CTTrPrBase.type, (XmlOptions) null);
        }

        public static CTTrPrBase parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTrPrBase) XmlBeans.getContextTypeLoader().parse(node, CTTrPrBase.type, xmlOptions);
        }
    }

    CTOnOff addNewCantSplit();

    CTCnf addNewCnfStyle();

    CTDecimalNumber addNewDivId();

    CTDecimalNumber addNewGridAfter();

    CTDecimalNumber addNewGridBefore();

    CTOnOff addNewHidden();

    CTJc addNewJc();

    CTTblWidth addNewTblCellSpacing();

    CTOnOff addNewTblHeader();

    CTHeight addNewTrHeight();

    CTTblWidth addNewWAfter();

    CTTblWidth addNewWBefore();

    CTOnOff getCantSplitArray(int i10);

    CTOnOff[] getCantSplitArray();

    List<CTOnOff> getCantSplitList();

    CTCnf getCnfStyleArray(int i10);

    CTCnf[] getCnfStyleArray();

    List<CTCnf> getCnfStyleList();

    CTDecimalNumber getDivIdArray(int i10);

    CTDecimalNumber[] getDivIdArray();

    List<CTDecimalNumber> getDivIdList();

    CTDecimalNumber getGridAfterArray(int i10);

    CTDecimalNumber[] getGridAfterArray();

    List<CTDecimalNumber> getGridAfterList();

    CTDecimalNumber getGridBeforeArray(int i10);

    CTDecimalNumber[] getGridBeforeArray();

    List<CTDecimalNumber> getGridBeforeList();

    CTOnOff getHiddenArray(int i10);

    CTOnOff[] getHiddenArray();

    List<CTOnOff> getHiddenList();

    CTJc getJcArray(int i10);

    CTJc[] getJcArray();

    List<CTJc> getJcList();

    CTTblWidth getTblCellSpacingArray(int i10);

    CTTblWidth[] getTblCellSpacingArray();

    List<CTTblWidth> getTblCellSpacingList();

    CTOnOff getTblHeaderArray(int i10);

    CTOnOff[] getTblHeaderArray();

    List<CTOnOff> getTblHeaderList();

    CTHeight getTrHeightArray(int i10);

    CTHeight[] getTrHeightArray();

    List<CTHeight> getTrHeightList();

    CTTblWidth getWAfterArray(int i10);

    CTTblWidth[] getWAfterArray();

    List<CTTblWidth> getWAfterList();

    CTTblWidth getWBeforeArray(int i10);

    CTTblWidth[] getWBeforeArray();

    List<CTTblWidth> getWBeforeList();

    CTOnOff insertNewCantSplit(int i10);

    CTCnf insertNewCnfStyle(int i10);

    CTDecimalNumber insertNewDivId(int i10);

    CTDecimalNumber insertNewGridAfter(int i10);

    CTDecimalNumber insertNewGridBefore(int i10);

    CTOnOff insertNewHidden(int i10);

    CTJc insertNewJc(int i10);

    CTTblWidth insertNewTblCellSpacing(int i10);

    CTOnOff insertNewTblHeader(int i10);

    CTHeight insertNewTrHeight(int i10);

    CTTblWidth insertNewWAfter(int i10);

    CTTblWidth insertNewWBefore(int i10);

    void removeCantSplit(int i10);

    void removeCnfStyle(int i10);

    void removeDivId(int i10);

    void removeGridAfter(int i10);

    void removeGridBefore(int i10);

    void removeHidden(int i10);

    void removeJc(int i10);

    void removeTblCellSpacing(int i10);

    void removeTblHeader(int i10);

    void removeTrHeight(int i10);

    void removeWAfter(int i10);

    void removeWBefore(int i10);

    void setCantSplitArray(int i10, CTOnOff cTOnOff);

    void setCantSplitArray(CTOnOff[] cTOnOffArr);

    void setCnfStyleArray(int i10, CTCnf cTCnf);

    void setCnfStyleArray(CTCnf[] cTCnfArr);

    void setDivIdArray(int i10, CTDecimalNumber cTDecimalNumber);

    void setDivIdArray(CTDecimalNumber[] cTDecimalNumberArr);

    void setGridAfterArray(int i10, CTDecimalNumber cTDecimalNumber);

    void setGridAfterArray(CTDecimalNumber[] cTDecimalNumberArr);

    void setGridBeforeArray(int i10, CTDecimalNumber cTDecimalNumber);

    void setGridBeforeArray(CTDecimalNumber[] cTDecimalNumberArr);

    void setHiddenArray(int i10, CTOnOff cTOnOff);

    void setHiddenArray(CTOnOff[] cTOnOffArr);

    void setJcArray(int i10, CTJc cTJc);

    void setJcArray(CTJc[] cTJcArr);

    void setTblCellSpacingArray(int i10, CTTblWidth cTTblWidth);

    void setTblCellSpacingArray(CTTblWidth[] cTTblWidthArr);

    void setTblHeaderArray(int i10, CTOnOff cTOnOff);

    void setTblHeaderArray(CTOnOff[] cTOnOffArr);

    void setTrHeightArray(int i10, CTHeight cTHeight);

    void setTrHeightArray(CTHeight[] cTHeightArr);

    void setWAfterArray(int i10, CTTblWidth cTTblWidth);

    void setWAfterArray(CTTblWidth[] cTTblWidthArr);

    void setWBeforeArray(int i10, CTTblWidth cTTblWidth);

    void setWBeforeArray(CTTblWidth[] cTTblWidthArr);

    int sizeOfCantSplitArray();

    int sizeOfCnfStyleArray();

    int sizeOfDivIdArray();

    int sizeOfGridAfterArray();

    int sizeOfGridBeforeArray();

    int sizeOfHiddenArray();

    int sizeOfJcArray();

    int sizeOfTblCellSpacingArray();

    int sizeOfTblHeaderArray();

    int sizeOfTrHeightArray();

    int sizeOfWAfterArray();

    int sizeOfWBeforeArray();
}
