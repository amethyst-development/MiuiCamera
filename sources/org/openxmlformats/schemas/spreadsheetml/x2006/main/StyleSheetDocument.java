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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface StyleSheetDocument extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(StyleSheetDocument.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stylesheet5d8bdoctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static StyleSheetDocument newInstance() {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().newInstance(StyleSheetDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, StyleSheetDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static StyleSheetDocument parse(File file) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(file, StyleSheetDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static StyleSheetDocument newInstance(XmlOptions xmlOptions) {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().newInstance(StyleSheetDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, StyleSheetDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static StyleSheetDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(file, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(inputStream, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(inputStream, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(Reader reader) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(reader, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(reader, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(String str) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(str, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(str, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(URL url) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(url, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(url, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, StyleSheetDocument.type, xmlOptions);
        }

        public static StyleSheetDocument parse(Node node) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(node, StyleSheetDocument.type, (XmlOptions) null);
        }

        public static StyleSheetDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument) XmlBeans.getContextTypeLoader().parse(node, StyleSheetDocument.type, xmlOptions);
        }
    }

    CTStylesheet addNewStyleSheet();

    CTStylesheet getStyleSheet();

    void setStyleSheet(CTStylesheet cTStylesheet);
}
