package org.openxmlformats.schemas.presentationml.x2006.main;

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

/* JADX INFO: loaded from: classes7.dex */
public interface CTCommentAuthorList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTCommentAuthorList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctcommentauthorlisteb07type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTCommentAuthorList newInstance() {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().newInstance(CTCommentAuthorList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTCommentAuthorList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTCommentAuthorList parse(File file) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(file, CTCommentAuthorList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTCommentAuthorList newInstance(XmlOptions xmlOptions) {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().newInstance(CTCommentAuthorList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTCommentAuthorList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTCommentAuthorList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(file, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(inputStream, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(inputStream, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(Reader reader) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(reader, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(reader, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(String str) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(str, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(str, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(URL url) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(url, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(url, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTCommentAuthorList.type, xmlOptions);
        }

        public static CTCommentAuthorList parse(Node node) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(node, CTCommentAuthorList.type, (XmlOptions) null);
        }

        public static CTCommentAuthorList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList) XmlBeans.getContextTypeLoader().parse(node, CTCommentAuthorList.type, xmlOptions);
        }
    }

    CTCommentAuthor addNewCmAuthor();

    CTCommentAuthor getCmAuthorArray(int i10);

    CTCommentAuthor[] getCmAuthorArray();

    List<CTCommentAuthor> getCmAuthorList();

    CTCommentAuthor insertNewCmAuthor(int i10);

    void removeCmAuthor(int i10);

    void setCmAuthorArray(int i10, CTCommentAuthor cTCommentAuthor);

    void setCmAuthorArray(CTCommentAuthor[] cTCommentAuthorArr);

    int sizeOfCmAuthorArray();
}
