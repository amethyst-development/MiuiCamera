package org.openxmlformats.schemas.drawingml.x2006.chart;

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

/* JADX INFO: loaded from: classes6.dex */
public interface CTPieChart extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTPieChart.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctpiechartd34atype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPieChart newInstance() {
            return (CTPieChart) XmlBeans.getContextTypeLoader().newInstance(CTPieChart.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPieChart.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPieChart parse(File file) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(file, CTPieChart.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPieChart newInstance(XmlOptions xmlOptions) {
            return (CTPieChart) XmlBeans.getContextTypeLoader().newInstance(CTPieChart.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPieChart.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPieChart parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(file, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(inputStream, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(inputStream, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(Reader reader) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(reader, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(reader, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(String str) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(str, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(str, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(URL url) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(url, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(url, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPieChart.type, xmlOptions);
        }

        public static CTPieChart parse(Node node) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(node, CTPieChart.type, (XmlOptions) null);
        }

        public static CTPieChart parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart) XmlBeans.getContextTypeLoader().parse(node, CTPieChart.type, xmlOptions);
        }
    }

    CTDLbls addNewDLbls();

    CTExtensionList addNewExtLst();

    CTFirstSliceAng addNewFirstSliceAng();

    CTPieSer addNewSer();

    CTBoolean addNewVaryColors();

    CTDLbls getDLbls();

    CTExtensionList getExtLst();

    CTFirstSliceAng getFirstSliceAng();

    CTPieSer getSerArray(int i10);

    CTPieSer[] getSerArray();

    List<CTPieSer> getSerList();

    CTBoolean getVaryColors();

    CTPieSer insertNewSer(int i10);

    boolean isSetDLbls();

    boolean isSetExtLst();

    boolean isSetFirstSliceAng();

    boolean isSetVaryColors();

    void removeSer(int i10);

    void setDLbls(CTDLbls cTDLbls);

    void setExtLst(CTExtensionList cTExtensionList);

    void setFirstSliceAng(CTFirstSliceAng cTFirstSliceAng);

    void setSerArray(int i10, CTPieSer cTPieSer);

    void setSerArray(CTPieSer[] cTPieSerArr);

    void setVaryColors(CTBoolean cTBoolean);

    int sizeOfSerArray();

    void unsetDLbls();

    void unsetExtLst();

    void unsetFirstSliceAng();

    void unsetVaryColors();
}
