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
public interface CTTextTabStopList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTextTabStopList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttexttabstoplistf539type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextTabStopList newInstance() {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().newInstance(CTTextTabStopList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextTabStopList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextTabStopList parse(File file) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(file, CTTextTabStopList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextTabStopList newInstance(XmlOptions xmlOptions) {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().newInstance(CTTextTabStopList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextTabStopList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextTabStopList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(file, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(Reader reader) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(reader, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(reader, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(String str) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(str, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(str, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(URL url) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(url, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(url, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextTabStopList.type, xmlOptions);
        }

        public static CTTextTabStopList parse(Node node) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(node, CTTextTabStopList.type, (XmlOptions) null);
        }

        public static CTTextTabStopList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStopList) XmlBeans.getContextTypeLoader().parse(node, CTTextTabStopList.type, xmlOptions);
        }
    }

    CTTextTabStop addNewTab();

    CTTextTabStop getTabArray(int i10);

    CTTextTabStop[] getTabArray();

    List<CTTextTabStop> getTabList();

    CTTextTabStop insertNewTab(int i10);

    void removeTab(int i10);

    void setTabArray(int i10, CTTextTabStop cTTextTabStop);

    void setTabArray(CTTextTabStop[] cTTextTabStopArr);

    int sizeOfTabArray();
}
