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
public interface CTEmpty extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTEmpty.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctempty3fa5type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTEmpty newInstance() {
            return (CTEmpty) XmlBeans.getContextTypeLoader().newInstance(CTEmpty.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTEmpty.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTEmpty parse(File file) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(file, CTEmpty.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTEmpty newInstance(XmlOptions xmlOptions) {
            return (CTEmpty) XmlBeans.getContextTypeLoader().newInstance(CTEmpty.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTEmpty.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTEmpty parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(file, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(InputStream inputStream) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(inputStream, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(inputStream, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(Reader reader) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(reader, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(reader, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(String str) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(str, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(str, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(URL url) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(url, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(url, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTEmpty.type, xmlOptions);
        }

        public static CTEmpty parse(Node node) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(node, CTEmpty.type, (XmlOptions) null);
        }

        public static CTEmpty parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTEmpty) XmlBeans.getContextTypeLoader().parse(node, CTEmpty.type, xmlOptions);
        }
    }
}
