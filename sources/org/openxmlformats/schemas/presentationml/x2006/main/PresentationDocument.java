package org.openxmlformats.schemas.presentationml.x2006.main;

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

/* JADX INFO: loaded from: classes7.dex */
public interface PresentationDocument extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(PresentationDocument.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "presentation02f7doctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PresentationDocument newInstance() {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().newInstance(PresentationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, PresentationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PresentationDocument parse(File file) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(file, PresentationDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PresentationDocument newInstance(XmlOptions xmlOptions) {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().newInstance(PresentationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, PresentationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PresentationDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(file, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(Reader reader) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(reader, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(reader, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(String str) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(str, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(str, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(URL url) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(url, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(url, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, PresentationDocument.type, xmlOptions);
        }

        public static PresentationDocument parse(Node node) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(node, PresentationDocument.type, (XmlOptions) null);
        }

        public static PresentationDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (PresentationDocument) XmlBeans.getContextTypeLoader().parse(node, PresentationDocument.type, xmlOptions);
        }
    }

    CTPresentation addNewPresentation();

    CTPresentation getPresentation();

    void setPresentation(CTPresentation cTPresentation);
}
