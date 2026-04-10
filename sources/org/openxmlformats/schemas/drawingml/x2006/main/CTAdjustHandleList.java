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
public interface CTAdjustHandleList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAdjustHandleList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctadjusthandlelistfdb0type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAdjustHandleList newInstance() {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().newInstance(CTAdjustHandleList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAdjustHandleList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAdjustHandleList parse(File file) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(file, CTAdjustHandleList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAdjustHandleList newInstance(XmlOptions xmlOptions) {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().newInstance(CTAdjustHandleList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAdjustHandleList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAdjustHandleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(file, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(inputStream, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(inputStream, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(Reader reader) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(reader, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(reader, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(String str) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(str, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(str, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(URL url) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(url, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(url, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAdjustHandleList.type, xmlOptions);
        }

        public static CTAdjustHandleList parse(Node node) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(node, CTAdjustHandleList.type, (XmlOptions) null);
        }

        public static CTAdjustHandleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList) XmlBeans.getContextTypeLoader().parse(node, CTAdjustHandleList.type, xmlOptions);
        }
    }

    CTPolarAdjustHandle addNewAhPolar();

    CTXYAdjustHandle addNewAhXY();

    CTPolarAdjustHandle getAhPolarArray(int i10);

    CTPolarAdjustHandle[] getAhPolarArray();

    List<CTPolarAdjustHandle> getAhPolarList();

    CTXYAdjustHandle getAhXYArray(int i10);

    CTXYAdjustHandle[] getAhXYArray();

    List<CTXYAdjustHandle> getAhXYList();

    CTPolarAdjustHandle insertNewAhPolar(int i10);

    CTXYAdjustHandle insertNewAhXY(int i10);

    void removeAhPolar(int i10);

    void removeAhXY(int i10);

    void setAhPolarArray(int i10, CTPolarAdjustHandle cTPolarAdjustHandle);

    void setAhPolarArray(CTPolarAdjustHandle[] cTPolarAdjustHandleArr);

    void setAhXYArray(int i10, CTXYAdjustHandle cTXYAdjustHandle);

    void setAhXYArray(CTXYAdjustHandle[] cTXYAdjustHandleArr);

    int sizeOfAhPolarArray();

    int sizeOfAhXYArray();
}
