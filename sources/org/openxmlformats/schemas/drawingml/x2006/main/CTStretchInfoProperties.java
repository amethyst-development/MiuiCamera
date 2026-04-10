package org.openxmlformats.schemas.drawingml.x2006.main;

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

/* JADX INFO: loaded from: classes6.dex */
public interface CTStretchInfoProperties extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTStretchInfoProperties.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctstretchinfopropertiesde57type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStretchInfoProperties newInstance() {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().newInstance(CTStretchInfoProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStretchInfoProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTStretchInfoProperties parse(File file) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(file, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStretchInfoProperties newInstance(XmlOptions xmlOptions) {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().newInstance(CTStretchInfoProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTStretchInfoProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTStretchInfoProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(file, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(Reader reader) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(reader, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(reader, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(String str) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(str, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(str, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(URL url) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(url, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(url, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTStretchInfoProperties.type, xmlOptions);
        }

        public static CTStretchInfoProperties parse(Node node) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(node, CTStretchInfoProperties.type, (XmlOptions) null);
        }

        public static CTStretchInfoProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTStretchInfoProperties) XmlBeans.getContextTypeLoader().parse(node, CTStretchInfoProperties.type, xmlOptions);
        }
    }

    CTRelativeRect addNewFillRect();

    CTRelativeRect getFillRect();

    boolean isSetFillRect();

    void setFillRect(CTRelativeRect cTRelativeRect);

    void unsetFillRect();
}
