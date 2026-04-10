package org.openxmlformats.schemas.drawingml.x2006.main;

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

/* JADX INFO: loaded from: classes6.dex */
public interface CTTextBody extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTextBody.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttextbodya3catype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextBody newInstance() {
            return (CTTextBody) XmlBeans.getContextTypeLoader().newInstance(CTTextBody.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextBody.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextBody parse(File file) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(file, CTTextBody.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextBody newInstance(XmlOptions xmlOptions) {
            return (CTTextBody) XmlBeans.getContextTypeLoader().newInstance(CTTextBody.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextBody.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextBody parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(file, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(Reader reader) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(reader, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(reader, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(String str) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(str, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(str, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(URL url) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(url, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(url, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextBody.type, xmlOptions);
        }

        public static CTTextBody parse(Node node) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(node, CTTextBody.type, (XmlOptions) null);
        }

        public static CTTextBody parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBody) XmlBeans.getContextTypeLoader().parse(node, CTTextBody.type, xmlOptions);
        }
    }

    CTTextBodyProperties addNewBodyPr();

    CTTextListStyle addNewLstStyle();

    CTTextParagraph addNewP();

    CTTextBodyProperties getBodyPr();

    CTTextListStyle getLstStyle();

    CTTextParagraph getPArray(int i10);

    CTTextParagraph[] getPArray();

    List<CTTextParagraph> getPList();

    CTTextParagraph insertNewP(int i10);

    boolean isSetLstStyle();

    void removeP(int i10);

    void setBodyPr(CTTextBodyProperties cTTextBodyProperties);

    void setLstStyle(CTTextListStyle cTTextListStyle);

    void setPArray(int i10, CTTextParagraph cTTextParagraph);

    void setPArray(CTTextParagraph[] cTTextParagraphArr);

    int sizeOfPArray();

    void unsetLstStyle();
}
