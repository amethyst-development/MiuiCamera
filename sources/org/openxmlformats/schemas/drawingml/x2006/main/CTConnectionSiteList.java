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
public interface CTConnectionSiteList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTConnectionSiteList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctconnectionsitelistab9etype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTConnectionSiteList newInstance() {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().newInstance(CTConnectionSiteList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTConnectionSiteList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTConnectionSiteList parse(File file) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(file, CTConnectionSiteList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTConnectionSiteList newInstance(XmlOptions xmlOptions) {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().newInstance(CTConnectionSiteList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTConnectionSiteList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTConnectionSiteList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(file, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(inputStream, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(inputStream, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(Reader reader) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(reader, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(reader, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(String str) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(str, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(str, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(URL url) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(url, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(url, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTConnectionSiteList.type, xmlOptions);
        }

        public static CTConnectionSiteList parse(Node node) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(node, CTConnectionSiteList.type, (XmlOptions) null);
        }

        public static CTConnectionSiteList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList) XmlBeans.getContextTypeLoader().parse(node, CTConnectionSiteList.type, xmlOptions);
        }
    }

    CTConnectionSite addNewCxn();

    CTConnectionSite getCxnArray(int i10);

    CTConnectionSite[] getCxnArray();

    List<CTConnectionSite> getCxnList();

    CTConnectionSite insertNewCxn(int i10);

    void removeCxn(int i10);

    void setCxnArray(int i10, CTConnectionSite cTConnectionSite);

    void setCxnArray(CTConnectionSite[] cTConnectionSiteArr);

    int sizeOfCxnArray();
}
