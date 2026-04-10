package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

/* JADX INFO: loaded from: classes8.dex */
public interface CTString extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTString.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctstring9c37type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTString newInstance() {
            return (CTString) XmlBeans.getContextTypeLoader().newInstance(CTString.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTString.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTString parse(File file) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(file, CTString.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTString newInstance(XmlOptions xmlOptions) {
            return (CTString) XmlBeans.getContextTypeLoader().newInstance(CTString.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTString.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTString parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(file, CTString.type, xmlOptions);
        }

        public static CTString parse(InputStream inputStream) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(inputStream, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(inputStream, CTString.type, xmlOptions);
        }

        public static CTString parse(Reader reader) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(reader, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(reader, CTString.type, xmlOptions);
        }

        public static CTString parse(String str) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(str, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(str, CTString.type, xmlOptions);
        }

        public static CTString parse(URL url) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(url, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(url, CTString.type, xmlOptions);
        }

        public static CTString parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTString.type, xmlOptions);
        }

        public static CTString parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTString.type, xmlOptions);
        }

        public static CTString parse(Node node) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(node, CTString.type, (XmlOptions) null);
        }

        public static CTString parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTString) XmlBeans.getContextTypeLoader().parse(node, CTString.type, xmlOptions);
        }
    }

    String getVal();

    void setVal(String str);

    STString xgetVal();

    void xsetVal(STString sTString);
}
