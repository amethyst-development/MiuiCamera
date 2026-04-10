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
public interface CTGeomGuideList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTGeomGuideList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctgeomguidelist364ftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGeomGuideList newInstance() {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().newInstance(CTGeomGuideList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGeomGuideList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGeomGuideList parse(File file) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(file, CTGeomGuideList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGeomGuideList newInstance(XmlOptions xmlOptions) {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().newInstance(CTGeomGuideList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGeomGuideList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGeomGuideList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(file, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(inputStream, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(inputStream, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(Reader reader) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(reader, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(reader, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(String str) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(str, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(str, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(URL url) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(url, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(url, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGeomGuideList.type, xmlOptions);
        }

        public static CTGeomGuideList parse(Node node) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(node, CTGeomGuideList.type, (XmlOptions) null);
        }

        public static CTGeomGuideList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTGeomGuideList) XmlBeans.getContextTypeLoader().parse(node, CTGeomGuideList.type, xmlOptions);
        }
    }

    CTGeomGuide addNewGd();

    CTGeomGuide getGdArray(int i10);

    CTGeomGuide[] getGdArray();

    List<CTGeomGuide> getGdList();

    CTGeomGuide insertNewGd(int i10);

    void removeGd(int i10);

    void setGdArray(int i10, CTGeomGuide cTGeomGuide);

    void setGdArray(CTGeomGuide[] cTGeomGuideArr);

    int sizeOfGdArray();
}
