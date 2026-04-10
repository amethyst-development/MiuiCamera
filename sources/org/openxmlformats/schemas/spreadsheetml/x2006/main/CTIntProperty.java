package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTIntProperty extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTIntProperty.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctintproperty32c3type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTIntProperty newInstance() {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().newInstance(CTIntProperty.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTIntProperty.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTIntProperty parse(File file) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(file, CTIntProperty.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTIntProperty newInstance(XmlOptions xmlOptions) {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().newInstance(CTIntProperty.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTIntProperty.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTIntProperty parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(file, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(InputStream inputStream) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(inputStream, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(inputStream, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(Reader reader) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(reader, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(reader, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(String str) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(str, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(str, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(URL url) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(url, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(url, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTIntProperty.type, xmlOptions);
        }

        public static CTIntProperty parse(Node node) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(node, CTIntProperty.type, (XmlOptions) null);
        }

        public static CTIntProperty parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTIntProperty) XmlBeans.getContextTypeLoader().parse(node, CTIntProperty.type, xmlOptions);
        }
    }

    int getVal();

    void setVal(int i10);

    XmlInt xgetVal();

    void xsetVal(XmlInt xmlInt);
}
