package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
public interface CTStyles extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTStyles.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctstyles8506type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStyles newInstance() {
            return (CTStyles) XmlBeans.getContextTypeLoader().newInstance(CTStyles.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStyles.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStyles parse(File file) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(file, CTStyles.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStyles newInstance(XmlOptions xmlOptions) {
            return (CTStyles) XmlBeans.getContextTypeLoader().newInstance(CTStyles.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStyles.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStyles parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(file, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(InputStream inputStream) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(inputStream, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(inputStream, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(Reader reader) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(reader, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(reader, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(String str) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(str, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(str, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(URL url) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(url, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(url, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStyles.type, xmlOptions);
        }

        public static CTStyles parse(Node node) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(node, CTStyles.type, (XmlOptions) null);
        }

        public static CTStyles parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTStyles) XmlBeans.getContextTypeLoader().parse(node, CTStyles.type, xmlOptions);
        }
    }

    CTDocDefaults addNewDocDefaults();

    CTLatentStyles addNewLatentStyles();

    CTStyle addNewStyle();

    CTDocDefaults getDocDefaults();

    CTLatentStyles getLatentStyles();

    CTStyle getStyleArray(int i10);

    CTStyle[] getStyleArray();

    List<CTStyle> getStyleList();

    CTStyle insertNewStyle(int i10);

    boolean isSetDocDefaults();

    boolean isSetLatentStyles();

    void removeStyle(int i10);

    void setDocDefaults(CTDocDefaults cTDocDefaults);

    void setLatentStyles(CTLatentStyles cTLatentStyles);

    void setStyleArray(int i10, CTStyle cTStyle);

    void setStyleArray(CTStyle[] cTStyleArr);

    int sizeOfStyleArray();

    void unsetDocDefaults();

    void unsetLatentStyles();
}
