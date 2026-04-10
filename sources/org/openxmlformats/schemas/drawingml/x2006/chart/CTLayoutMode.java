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
import org.openxmlformats.schemas.drawingml.x2006.chart.STLayoutMode;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTLayoutMode extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTLayoutMode.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctlayoutmode53eftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTLayoutMode newInstance() {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().newInstance(CTLayoutMode.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTLayoutMode.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTLayoutMode parse(File file) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(file, CTLayoutMode.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTLayoutMode newInstance(XmlOptions xmlOptions) {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().newInstance(CTLayoutMode.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTLayoutMode.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTLayoutMode parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(file, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(inputStream, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(inputStream, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(Reader reader) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(reader, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(reader, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(String str) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(str, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(str, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(URL url) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(url, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(url, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTLayoutMode.type, xmlOptions);
        }

        public static CTLayoutMode parse(Node node) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(node, CTLayoutMode.type, (XmlOptions) null);
        }

        public static CTLayoutMode parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutMode) XmlBeans.getContextTypeLoader().parse(node, CTLayoutMode.type, xmlOptions);
        }
    }

    STLayoutMode.Enum getVal();

    boolean isSetVal();

    void setVal(STLayoutMode.Enum r12);

    void unsetVal();

    STLayoutMode xgetVal();

    void xsetVal(STLayoutMode sTLayoutMode);
}
