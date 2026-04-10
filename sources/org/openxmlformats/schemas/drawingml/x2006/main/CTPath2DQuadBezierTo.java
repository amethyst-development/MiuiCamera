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
public interface CTPath2DQuadBezierTo extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTPath2DQuadBezierTo.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctpath2dquadbezierto3f53type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPath2DQuadBezierTo newInstance() {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().newInstance(CTPath2DQuadBezierTo.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPath2DQuadBezierTo.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPath2DQuadBezierTo parse(File file) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(file, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPath2DQuadBezierTo newInstance(XmlOptions xmlOptions) {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().newInstance(CTPath2DQuadBezierTo.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPath2DQuadBezierTo parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(file, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(inputStream, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(inputStream, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(Reader reader) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(reader, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(reader, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(String str) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(str, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(str, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(URL url) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(url, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(url, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPath2DQuadBezierTo.type, xmlOptions);
        }

        public static CTPath2DQuadBezierTo parse(Node node) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(node, CTPath2DQuadBezierTo.type, (XmlOptions) null);
        }

        public static CTPath2DQuadBezierTo parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DQuadBezierTo) XmlBeans.getContextTypeLoader().parse(node, CTPath2DQuadBezierTo.type, xmlOptions);
        }
    }

    CTAdjPoint2D addNewPt();

    CTAdjPoint2D getPtArray(int i10);

    CTAdjPoint2D[] getPtArray();

    List<CTAdjPoint2D> getPtList();

    CTAdjPoint2D insertNewPt(int i10);

    void removePt(int i10);

    void setPtArray(int i10, CTAdjPoint2D cTAdjPoint2D);

    void setPtArray(CTAdjPoint2D[] cTAdjPoint2DArr);

    int sizeOfPtArray();
}
