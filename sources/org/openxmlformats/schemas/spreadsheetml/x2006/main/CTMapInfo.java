package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTMapInfo extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTMapInfo.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctmapinfo1a09type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTMapInfo newInstance() {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().newInstance(CTMapInfo.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTMapInfo.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTMapInfo parse(File file) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(file, CTMapInfo.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTMapInfo newInstance(XmlOptions xmlOptions) {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().newInstance(CTMapInfo.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTMapInfo.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTMapInfo parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(file, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(InputStream inputStream) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(inputStream, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(inputStream, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(Reader reader) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(reader, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(reader, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(String str) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(str, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(str, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(URL url) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(url, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(url, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTMapInfo.type, xmlOptions);
        }

        public static CTMapInfo parse(Node node) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(node, CTMapInfo.type, (XmlOptions) null);
        }

        public static CTMapInfo parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo) XmlBeans.getContextTypeLoader().parse(node, CTMapInfo.type, xmlOptions);
        }
    }

    CTMap addNewMap();

    CTSchema addNewSchema();

    CTMap getMapArray(int i10);

    CTMap[] getMapArray();

    List<CTMap> getMapList();

    CTSchema getSchemaArray(int i10);

    CTSchema[] getSchemaArray();

    List<CTSchema> getSchemaList();

    String getSelectionNamespaces();

    CTMap insertNewMap(int i10);

    CTSchema insertNewSchema(int i10);

    void removeMap(int i10);

    void removeSchema(int i10);

    void setMapArray(int i10, CTMap cTMap);

    void setMapArray(CTMap[] cTMapArr);

    void setSchemaArray(int i10, CTSchema cTSchema);

    void setSchemaArray(CTSchema[] cTSchemaArr);

    void setSelectionNamespaces(String str);

    int sizeOfMapArray();

    int sizeOfSchemaArray();

    XmlString xgetSelectionNamespaces();

    void xsetSelectionNamespaces(XmlString xmlString);
}
