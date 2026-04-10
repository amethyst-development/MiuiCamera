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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTAutoFilter extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAutoFilter.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctautofiltera8d0type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAutoFilter newInstance() {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().newInstance(CTAutoFilter.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAutoFilter.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAutoFilter parse(File file) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(file, CTAutoFilter.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAutoFilter newInstance(XmlOptions xmlOptions) {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().newInstance(CTAutoFilter.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAutoFilter.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAutoFilter parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(file, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(inputStream, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(inputStream, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(Reader reader) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(reader, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(reader, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(String str) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(str, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(str, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(URL url) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(url, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(url, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAutoFilter.type, xmlOptions);
        }

        public static CTAutoFilter parse(Node node) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(node, CTAutoFilter.type, (XmlOptions) null);
        }

        public static CTAutoFilter parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter) XmlBeans.getContextTypeLoader().parse(node, CTAutoFilter.type, xmlOptions);
        }
    }

    CTExtensionList addNewExtLst();

    CTFilterColumn addNewFilterColumn();

    CTSortState addNewSortState();

    CTExtensionList getExtLst();

    CTFilterColumn getFilterColumnArray(int i10);

    CTFilterColumn[] getFilterColumnArray();

    List<CTFilterColumn> getFilterColumnList();

    String getRef();

    CTSortState getSortState();

    CTFilterColumn insertNewFilterColumn(int i10);

    boolean isSetExtLst();

    boolean isSetRef();

    boolean isSetSortState();

    void removeFilterColumn(int i10);

    void setExtLst(CTExtensionList cTExtensionList);

    void setFilterColumnArray(int i10, CTFilterColumn cTFilterColumn);

    void setFilterColumnArray(CTFilterColumn[] cTFilterColumnArr);

    void setRef(String str);

    void setSortState(CTSortState cTSortState);

    int sizeOfFilterColumnArray();

    void unsetExtLst();

    void unsetRef();

    void unsetSortState();

    STRef xgetRef();

    void xsetRef(STRef sTRef);
}
