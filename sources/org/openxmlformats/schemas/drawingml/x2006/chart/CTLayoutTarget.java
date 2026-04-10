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
import org.openxmlformats.schemas.drawingml.x2006.chart.STLayoutTarget;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTLayoutTarget extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTLayoutTarget.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctlayouttarget1001type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTLayoutTarget newInstance() {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().newInstance(CTLayoutTarget.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTLayoutTarget.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTLayoutTarget parse(File file) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(file, CTLayoutTarget.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTLayoutTarget newInstance(XmlOptions xmlOptions) {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().newInstance(CTLayoutTarget.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTLayoutTarget.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTLayoutTarget parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(file, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(inputStream, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(inputStream, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(Reader reader) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(reader, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(reader, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(String str) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(str, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(str, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(URL url) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(url, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(url, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTLayoutTarget.type, xmlOptions);
        }

        public static CTLayoutTarget parse(Node node) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(node, CTLayoutTarget.type, (XmlOptions) null);
        }

        public static CTLayoutTarget parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLayoutTarget) XmlBeans.getContextTypeLoader().parse(node, CTLayoutTarget.type, xmlOptions);
        }
    }

    STLayoutTarget.Enum getVal();

    boolean isSetVal();

    void setVal(STLayoutTarget.Enum r12);

    void unsetVal();

    STLayoutTarget xgetVal();

    void xsetVal(STLayoutTarget sTLayoutTarget);
}
