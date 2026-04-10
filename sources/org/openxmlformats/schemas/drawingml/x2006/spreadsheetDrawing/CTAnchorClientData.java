package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTAnchorClientData extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAnchorClientData.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctanchorclientdata02betype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAnchorClientData newInstance() {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().newInstance(CTAnchorClientData.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAnchorClientData.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAnchorClientData parse(File file) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(file, CTAnchorClientData.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAnchorClientData newInstance(XmlOptions xmlOptions) {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().newInstance(CTAnchorClientData.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAnchorClientData.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAnchorClientData parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(file, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(inputStream, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(inputStream, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(Reader reader) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(reader, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(reader, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(String str) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(str, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(str, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(URL url) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(url, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(url, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAnchorClientData.type, xmlOptions);
        }

        public static CTAnchorClientData parse(Node node) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(node, CTAnchorClientData.type, (XmlOptions) null);
        }

        public static CTAnchorClientData parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData) XmlBeans.getContextTypeLoader().parse(node, CTAnchorClientData.type, xmlOptions);
        }
    }

    boolean getFLocksWithSheet();

    boolean getFPrintsWithSheet();

    boolean isSetFLocksWithSheet();

    boolean isSetFPrintsWithSheet();

    void setFLocksWithSheet(boolean z4);

    void setFPrintsWithSheet(boolean z4);

    void unsetFLocksWithSheet();

    void unsetFPrintsWithSheet();

    XmlBoolean xgetFLocksWithSheet();

    XmlBoolean xgetFPrintsWithSheet();

    void xsetFLocksWithSheet(XmlBoolean xmlBoolean);

    void xsetFPrintsWithSheet(XmlBoolean xmlBoolean);
}
