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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTStrVal extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTStrVal.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctstrval86cctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStrVal newInstance() {
            return (CTStrVal) XmlBeans.getContextTypeLoader().newInstance(CTStrVal.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStrVal.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStrVal parse(File file) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(file, CTStrVal.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStrVal newInstance(XmlOptions xmlOptions) {
            return (CTStrVal) XmlBeans.getContextTypeLoader().newInstance(CTStrVal.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStrVal.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStrVal parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(file, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(InputStream inputStream) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(inputStream, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(inputStream, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(Reader reader) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(reader, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(reader, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(String str) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(str, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(str, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(URL url) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(url, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(url, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStrVal.type, xmlOptions);
        }

        public static CTStrVal parse(Node node) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(node, CTStrVal.type, (XmlOptions) null);
        }

        public static CTStrVal parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal) XmlBeans.getContextTypeLoader().parse(node, CTStrVal.type, xmlOptions);
        }
    }

    long getIdx();

    String getV();

    void setIdx(long j10);

    void setV(String str);

    XmlUnsignedInt xgetIdx();

    STXstring xgetV();

    void xsetIdx(XmlUnsignedInt xmlUnsignedInt);

    void xsetV(STXstring sTXstring);
}
