package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTSheetProtection extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSheetProtection.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsheetprotection22f7type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSheetProtection newInstance() {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().newInstance(CTSheetProtection.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSheetProtection.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSheetProtection parse(File file) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(file, CTSheetProtection.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSheetProtection newInstance(XmlOptions xmlOptions) {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().newInstance(CTSheetProtection.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSheetProtection.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSheetProtection parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(file, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(inputStream, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(inputStream, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(Reader reader) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(reader, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(reader, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(String str) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(str, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(str, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(URL url) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(url, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(url, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSheetProtection.type, xmlOptions);
        }

        public static CTSheetProtection parse(Node node) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(node, CTSheetProtection.type, (XmlOptions) null);
        }

        public static CTSheetProtection parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetProtection) XmlBeans.getContextTypeLoader().parse(node, CTSheetProtection.type, xmlOptions);
        }
    }

    boolean getAutoFilter();

    boolean getDeleteColumns();

    boolean getDeleteRows();

    boolean getFormatCells();

    boolean getFormatColumns();

    boolean getFormatRows();

    boolean getInsertColumns();

    boolean getInsertHyperlinks();

    boolean getInsertRows();

    boolean getObjects();

    byte[] getPassword();

    boolean getPivotTables();

    boolean getScenarios();

    boolean getSelectLockedCells();

    boolean getSelectUnlockedCells();

    boolean getSheet();

    boolean getSort();

    boolean isSetAutoFilter();

    boolean isSetDeleteColumns();

    boolean isSetDeleteRows();

    boolean isSetFormatCells();

    boolean isSetFormatColumns();

    boolean isSetFormatRows();

    boolean isSetInsertColumns();

    boolean isSetInsertHyperlinks();

    boolean isSetInsertRows();

    boolean isSetObjects();

    boolean isSetPassword();

    boolean isSetPivotTables();

    boolean isSetScenarios();

    boolean isSetSelectLockedCells();

    boolean isSetSelectUnlockedCells();

    boolean isSetSheet();

    boolean isSetSort();

    void setAutoFilter(boolean z4);

    void setDeleteColumns(boolean z4);

    void setDeleteRows(boolean z4);

    void setFormatCells(boolean z4);

    void setFormatColumns(boolean z4);

    void setFormatRows(boolean z4);

    void setInsertColumns(boolean z4);

    void setInsertHyperlinks(boolean z4);

    void setInsertRows(boolean z4);

    void setObjects(boolean z4);

    void setPassword(byte[] bArr);

    void setPivotTables(boolean z4);

    void setScenarios(boolean z4);

    void setSelectLockedCells(boolean z4);

    void setSelectUnlockedCells(boolean z4);

    void setSheet(boolean z4);

    void setSort(boolean z4);

    void unsetAutoFilter();

    void unsetDeleteColumns();

    void unsetDeleteRows();

    void unsetFormatCells();

    void unsetFormatColumns();

    void unsetFormatRows();

    void unsetInsertColumns();

    void unsetInsertHyperlinks();

    void unsetInsertRows();

    void unsetObjects();

    void unsetPassword();

    void unsetPivotTables();

    void unsetScenarios();

    void unsetSelectLockedCells();

    void unsetSelectUnlockedCells();

    void unsetSheet();

    void unsetSort();

    XmlBoolean xgetAutoFilter();

    XmlBoolean xgetDeleteColumns();

    XmlBoolean xgetDeleteRows();

    XmlBoolean xgetFormatCells();

    XmlBoolean xgetFormatColumns();

    XmlBoolean xgetFormatRows();

    XmlBoolean xgetInsertColumns();

    XmlBoolean xgetInsertHyperlinks();

    XmlBoolean xgetInsertRows();

    XmlBoolean xgetObjects();

    STUnsignedShortHex xgetPassword();

    XmlBoolean xgetPivotTables();

    XmlBoolean xgetScenarios();

    XmlBoolean xgetSelectLockedCells();

    XmlBoolean xgetSelectUnlockedCells();

    XmlBoolean xgetSheet();

    XmlBoolean xgetSort();

    void xsetAutoFilter(XmlBoolean xmlBoolean);

    void xsetDeleteColumns(XmlBoolean xmlBoolean);

    void xsetDeleteRows(XmlBoolean xmlBoolean);

    void xsetFormatCells(XmlBoolean xmlBoolean);

    void xsetFormatColumns(XmlBoolean xmlBoolean);

    void xsetFormatRows(XmlBoolean xmlBoolean);

    void xsetInsertColumns(XmlBoolean xmlBoolean);

    void xsetInsertHyperlinks(XmlBoolean xmlBoolean);

    void xsetInsertRows(XmlBoolean xmlBoolean);

    void xsetObjects(XmlBoolean xmlBoolean);

    void xsetPassword(STUnsignedShortHex sTUnsignedShortHex);

    void xsetPivotTables(XmlBoolean xmlBoolean);

    void xsetScenarios(XmlBoolean xmlBoolean);

    void xsetSelectLockedCells(XmlBoolean xmlBoolean);

    void xsetSelectUnlockedCells(XmlBoolean xmlBoolean);

    void xsetSheet(XmlBoolean xmlBoolean);

    void xsetSort(XmlBoolean xmlBoolean);
}
