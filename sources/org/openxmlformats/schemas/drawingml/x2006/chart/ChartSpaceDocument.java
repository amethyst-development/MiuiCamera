package org.openxmlformats.schemas.drawingml.x2006.chart;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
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
public interface ChartSpaceDocument extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(ChartSpaceDocument.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "chartspace36e0doctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ChartSpaceDocument newInstance() {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().newInstance(ChartSpaceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ChartSpaceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ChartSpaceDocument parse(File file) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(file, ChartSpaceDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ChartSpaceDocument newInstance(XmlOptions xmlOptions) {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().newInstance(ChartSpaceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ChartSpaceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ChartSpaceDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(file, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(Reader reader) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(reader, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(reader, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(String str) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(str, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(str, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(URL url) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(url, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(url, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ChartSpaceDocument.type, xmlOptions);
        }

        public static ChartSpaceDocument parse(Node node) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(node, ChartSpaceDocument.type, (XmlOptions) null);
        }

        public static ChartSpaceDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ChartSpaceDocument) XmlBeans.getContextTypeLoader().parse(node, ChartSpaceDocument.type, xmlOptions);
        }
    }

    CTChartSpace addNewChartSpace();

    CTChartSpace getChartSpace();

    void setChartSpace(CTChartSpace cTChartSpace);
}
