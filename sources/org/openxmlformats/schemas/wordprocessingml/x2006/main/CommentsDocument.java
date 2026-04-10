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
public interface CommentsDocument extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CommentsDocument.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "comments3da0doctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CommentsDocument newInstance() {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().newInstance(CommentsDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CommentsDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CommentsDocument parse(File file) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(file, CommentsDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CommentsDocument newInstance(XmlOptions xmlOptions) {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().newInstance(CommentsDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CommentsDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CommentsDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(file, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(inputStream, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(inputStream, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(Reader reader) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(reader, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(reader, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(String str) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(str, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(str, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(URL url) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(url, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(url, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CommentsDocument.type, xmlOptions);
        }

        public static CommentsDocument parse(Node node) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(node, CommentsDocument.type, (XmlOptions) null);
        }

        public static CommentsDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CommentsDocument) XmlBeans.getContextTypeLoader().parse(node, CommentsDocument.type, xmlOptions);
        }
    }

    CTComments addNewComments();

    CTComments getComments();

    void setComments(CTComments cTComments);
}
