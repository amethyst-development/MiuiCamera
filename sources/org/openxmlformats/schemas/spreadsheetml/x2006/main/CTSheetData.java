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
public interface CTSheetData extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSheetData.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsheetdata8408type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSheetData newInstance() {
            return (CTSheetData) XmlBeans.getContextTypeLoader().newInstance(CTSheetData.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSheetData.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSheetData parse(File file) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(file, CTSheetData.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSheetData newInstance(XmlOptions xmlOptions) {
            return (CTSheetData) XmlBeans.getContextTypeLoader().newInstance(CTSheetData.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSheetData.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSheetData parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(file, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(inputStream, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(inputStream, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(Reader reader) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(reader, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(reader, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(String str) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(str, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(str, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(URL url) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(url, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(url, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSheetData.type, xmlOptions);
        }

        public static CTSheetData parse(Node node) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(node, CTSheetData.type, (XmlOptions) null);
        }

        public static CTSheetData parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetData) XmlBeans.getContextTypeLoader().parse(node, CTSheetData.type, xmlOptions);
        }
    }

    CTRow addNewRow();

    CTRow getRowArray(int i10);

    CTRow[] getRowArray();

    List<CTRow> getRowList();

    CTRow insertNewRow(int i10);

    void removeRow(int i10);

    void setRowArray(int i10, CTRow cTRow);

    void setRowArray(CTRow[] cTRowArr);

    int sizeOfRowArray();
}
