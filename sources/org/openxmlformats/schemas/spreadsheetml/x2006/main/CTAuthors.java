package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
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
public interface CTAuthors extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAuthors.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctauthorsb8a7type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAuthors newInstance() {
            return (CTAuthors) XmlBeans.getContextTypeLoader().newInstance(CTAuthors.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAuthors.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAuthors parse(File file) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(file, CTAuthors.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAuthors newInstance(XmlOptions xmlOptions) {
            return (CTAuthors) XmlBeans.getContextTypeLoader().newInstance(CTAuthors.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAuthors.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAuthors parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(file, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(inputStream, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(inputStream, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(Reader reader) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(reader, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(reader, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(String str) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(str, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(str, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(URL url) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(url, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(url, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAuthors.type, xmlOptions);
        }

        public static CTAuthors parse(Node node) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(node, CTAuthors.type, (XmlOptions) null);
        }

        public static CTAuthors parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAuthors) XmlBeans.getContextTypeLoader().parse(node, CTAuthors.type, xmlOptions);
        }
    }

    void addAuthor(String str);

    STXstring addNewAuthor();

    String getAuthorArray(int i10);

    String[] getAuthorArray();

    List<String> getAuthorList();

    void insertAuthor(int i10, String str);

    STXstring insertNewAuthor(int i10);

    void removeAuthor(int i10);

    void setAuthorArray(int i10, String str);

    void setAuthorArray(String[] strArr);

    int sizeOfAuthorArray();

    STXstring xgetAuthorArray(int i10);

    STXstring[] xgetAuthorArray();

    List<STXstring> xgetAuthorList();

    void xsetAuthorArray(int i10, STXstring sTXstring);

    void xsetAuthorArray(STXstring[] sTXstringArr);
}
