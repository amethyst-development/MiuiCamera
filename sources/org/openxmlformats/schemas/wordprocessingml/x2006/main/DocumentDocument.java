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
public interface DocumentDocument extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(DocumentDocument.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "document2bd9doctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DocumentDocument newInstance() {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().newInstance(DocumentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DocumentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DocumentDocument parse(File file) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(file, DocumentDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DocumentDocument newInstance(XmlOptions xmlOptions) {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().newInstance(DocumentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DocumentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DocumentDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(file, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(Reader reader) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(reader, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(reader, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(String str) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(str, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(str, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(URL url) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(url, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(url, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DocumentDocument.type, xmlOptions);
        }

        public static DocumentDocument parse(Node node) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(node, DocumentDocument.type, (XmlOptions) null);
        }

        public static DocumentDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument) XmlBeans.getContextTypeLoader().parse(node, DocumentDocument.type, xmlOptions);
        }
    }

    CTDocument1 addNewDocument();

    CTDocument1 getDocument();

    void setDocument(CTDocument1 cTDocument1);
}
