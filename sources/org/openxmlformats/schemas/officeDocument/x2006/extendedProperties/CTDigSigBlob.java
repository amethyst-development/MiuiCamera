package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface CTDigSigBlob extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTDigSigBlob.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctdigsigblob73c9type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTDigSigBlob newInstance() {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().newInstance(CTDigSigBlob.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTDigSigBlob.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTDigSigBlob parse(File file) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(file, CTDigSigBlob.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTDigSigBlob newInstance(XmlOptions xmlOptions) {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().newInstance(CTDigSigBlob.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTDigSigBlob.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTDigSigBlob parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(file, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(InputStream inputStream) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(inputStream, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(inputStream, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(Reader reader) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(reader, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(reader, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(String str) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(str, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(str, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(URL url) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(url, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(url, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTDigSigBlob.type, xmlOptions);
        }

        public static CTDigSigBlob parse(Node node) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(node, CTDigSigBlob.type, (XmlOptions) null);
        }

        public static CTDigSigBlob parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob) XmlBeans.getContextTypeLoader().parse(node, CTDigSigBlob.type, xmlOptions);
        }
    }

    byte[] getBlob();

    void setBlob(byte[] bArr);

    XmlBase64Binary xgetBlob();

    void xsetBlob(XmlBase64Binary xmlBase64Binary);
}
