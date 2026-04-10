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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STConditionalFormattingOperator;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTCfRule extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTCfRule.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctcfrule3548type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTCfRule newInstance() {
            return (CTCfRule) XmlBeans.getContextTypeLoader().newInstance(CTCfRule.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTCfRule.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTCfRule parse(File file) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(file, CTCfRule.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTCfRule newInstance(XmlOptions xmlOptions) {
            return (CTCfRule) XmlBeans.getContextTypeLoader().newInstance(CTCfRule.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTCfRule.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTCfRule parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(file, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(inputStream, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(inputStream, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(Reader reader) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(reader, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(reader, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(String str) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(str, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(str, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(URL url) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(url, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(url, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTCfRule.type, xmlOptions);
        }

        public static CTCfRule parse(Node node) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(node, CTCfRule.type, (XmlOptions) null);
        }

        public static CTCfRule parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCfRule) XmlBeans.getContextTypeLoader().parse(node, CTCfRule.type, xmlOptions);
        }
    }

    void addFormula(String str);

    CTColorScale addNewColorScale();

    CTDataBar addNewDataBar();

    CTExtensionList addNewExtLst();

    STFormula addNewFormula();

    CTIconSet addNewIconSet();

    boolean getAboveAverage();

    boolean getBottom();

    CTColorScale getColorScale();

    CTDataBar getDataBar();

    long getDxfId();

    boolean getEqualAverage();

    CTExtensionList getExtLst();

    String getFormulaArray(int i10);

    String[] getFormulaArray();

    List<String> getFormulaList();

    CTIconSet getIconSet();

    STConditionalFormattingOperator.Enum getOperator();

    boolean getPercent();

    int getPriority();

    long getRank();

    int getStdDev();

    boolean getStopIfTrue();

    String getText();

    STTimePeriod$Enum getTimePeriod();

    STCfType.Enum getType();

    void insertFormula(int i10, String str);

    STFormula insertNewFormula(int i10);

    boolean isSetAboveAverage();

    boolean isSetBottom();

    boolean isSetColorScale();

    boolean isSetDataBar();

    boolean isSetDxfId();

    boolean isSetEqualAverage();

    boolean isSetExtLst();

    boolean isSetIconSet();

    boolean isSetOperator();

    boolean isSetPercent();

    boolean isSetRank();

    boolean isSetStdDev();

    boolean isSetStopIfTrue();

    boolean isSetText();

    boolean isSetTimePeriod();

    boolean isSetType();

    void removeFormula(int i10);

    void setAboveAverage(boolean z4);

    void setBottom(boolean z4);

    void setColorScale(CTColorScale cTColorScale);

    void setDataBar(CTDataBar cTDataBar);

    void setDxfId(long j10);

    void setEqualAverage(boolean z4);

    void setExtLst(CTExtensionList cTExtensionList);

    void setFormulaArray(int i10, String str);

    void setFormulaArray(String[] strArr);

    void setIconSet(CTIconSet cTIconSet);

    void setOperator(STConditionalFormattingOperator.Enum r12);

    void setPercent(boolean z4);

    void setPriority(int i10);

    void setRank(long j10);

    void setStdDev(int i10);

    void setStopIfTrue(boolean z4);

    void setText(String str);

    void setTimePeriod(STTimePeriod$Enum sTTimePeriod$Enum);

    void setType(STCfType.Enum r12);

    int sizeOfFormulaArray();

    void unsetAboveAverage();

    void unsetBottom();

    void unsetColorScale();

    void unsetDataBar();

    void unsetDxfId();

    void unsetEqualAverage();

    void unsetExtLst();

    void unsetIconSet();

    void unsetOperator();

    void unsetPercent();

    void unsetRank();

    void unsetStdDev();

    void unsetStopIfTrue();

    void unsetText();

    void unsetTimePeriod();

    void unsetType();

    XmlBoolean xgetAboveAverage();

    XmlBoolean xgetBottom();

    STDxfId xgetDxfId();

    XmlBoolean xgetEqualAverage();

    STFormula xgetFormulaArray(int i10);

    STFormula[] xgetFormulaArray();

    List<STFormula> xgetFormulaList();

    STConditionalFormattingOperator xgetOperator();

    XmlBoolean xgetPercent();

    XmlInt xgetPriority();

    XmlUnsignedInt xgetRank();

    XmlInt xgetStdDev();

    XmlBoolean xgetStopIfTrue();

    XmlString xgetText();

    STTimePeriod xgetTimePeriod();

    STCfType xgetType();

    void xsetAboveAverage(XmlBoolean xmlBoolean);

    void xsetBottom(XmlBoolean xmlBoolean);

    void xsetDxfId(STDxfId sTDxfId);

    void xsetEqualAverage(XmlBoolean xmlBoolean);

    void xsetFormulaArray(int i10, STFormula sTFormula);

    void xsetFormulaArray(STFormula[] sTFormulaArr);

    void xsetOperator(STConditionalFormattingOperator sTConditionalFormattingOperator);

    void xsetPercent(XmlBoolean xmlBoolean);

    void xsetPriority(XmlInt xmlInt);

    void xsetRank(XmlUnsignedInt xmlUnsignedInt);

    void xsetStdDev(XmlInt xmlInt);

    void xsetStopIfTrue(XmlBoolean xmlBoolean);

    void xsetText(XmlString xmlString);

    void xsetTimePeriod(STTimePeriod sTTimePeriod);

    void xsetType(STCfType sTCfType);
}
