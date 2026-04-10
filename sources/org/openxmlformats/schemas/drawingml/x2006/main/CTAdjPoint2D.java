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
public interface CTAdjPoint2D extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAdjPoint2D.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctadjpoint2d1656type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAdjPoint2D newInstance() {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().newInstance(CTAdjPoint2D.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAdjPoint2D.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAdjPoint2D parse(File file) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(file, CTAdjPoint2D.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAdjPoint2D newInstance(XmlOptions xmlOptions) {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().newInstance(CTAdjPoint2D.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAdjPoint2D.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAdjPoint2D parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(file, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(inputStream, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(inputStream, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(Reader reader) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(reader, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(reader, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(String str) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(str, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(str, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(URL url) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(url, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(url, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAdjPoint2D.type, xmlOptions);
        }

        public static CTAdjPoint2D parse(Node node) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(node, CTAdjPoint2D.type, (XmlOptions) null);
        }

        public static CTAdjPoint2D parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjPoint2D) XmlBeans.getContextTypeLoader().parse(node, CTAdjPoint2D.type, xmlOptions);
        }
    }

    Object getX();

    Object getY();

    void setX(Object obj);

    void setY(Object obj);

    STAdjCoordinate xgetX();

    STAdjCoordinate xgetY();

    void xsetX(STAdjCoordinate sTAdjCoordinate);

    void xsetY(STAdjCoordinate sTAdjCoordinate);
}
