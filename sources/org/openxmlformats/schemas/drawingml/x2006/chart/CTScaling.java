package org.openxmlformats.schemas.drawingml.x2006.chart;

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
public interface CTScaling extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTScaling.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctscaling1dfftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTScaling newInstance() {
            return (CTScaling) XmlBeans.getContextTypeLoader().newInstance(CTScaling.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTScaling.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTScaling parse(File file) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(file, CTScaling.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTScaling newInstance(XmlOptions xmlOptions) {
            return (CTScaling) XmlBeans.getContextTypeLoader().newInstance(CTScaling.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTScaling.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTScaling parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(file, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(InputStream inputStream) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(inputStream, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(inputStream, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(Reader reader) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(reader, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(reader, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(String str) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(str, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(str, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(URL url) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(url, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(url, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTScaling.type, xmlOptions);
        }

        public static CTScaling parse(Node node) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(node, CTScaling.type, (XmlOptions) null);
        }

        public static CTScaling parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling) XmlBeans.getContextTypeLoader().parse(node, CTScaling.type, xmlOptions);
        }
    }

    CTExtensionList addNewExtLst();

    CTLogBase addNewLogBase();

    CTDouble addNewMax();

    CTDouble addNewMin();

    CTOrientation addNewOrientation();

    CTExtensionList getExtLst();

    CTLogBase getLogBase();

    CTDouble getMax();

    CTDouble getMin();

    CTOrientation getOrientation();

    boolean isSetExtLst();

    boolean isSetLogBase();

    boolean isSetMax();

    boolean isSetMin();

    boolean isSetOrientation();

    void setExtLst(CTExtensionList cTExtensionList);

    void setLogBase(CTLogBase cTLogBase);

    void setMax(CTDouble cTDouble);

    void setMin(CTDouble cTDouble);

    void setOrientation(CTOrientation cTOrientation);

    void unsetExtLst();

    void unsetLogBase();

    void unsetMax();

    void unsetMin();

    void unsetOrientation();
}
