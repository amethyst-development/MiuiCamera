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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTTableCell extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTableCell.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttablecell3ac1type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTableCell newInstance() {
            return (CTTableCell) XmlBeans.getContextTypeLoader().newInstance(CTTableCell.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTableCell.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTableCell parse(File file) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(file, CTTableCell.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTableCell newInstance(XmlOptions xmlOptions) {
            return (CTTableCell) XmlBeans.getContextTypeLoader().newInstance(CTTableCell.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTableCell.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTableCell parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(file, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(inputStream, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(inputStream, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(Reader reader) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(reader, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(reader, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(String str) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(str, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(str, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(URL url) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(url, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(url, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTableCell.type, xmlOptions);
        }

        public static CTTableCell parse(Node node) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(node, CTTableCell.type, (XmlOptions) null);
        }

        public static CTTableCell parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCell) XmlBeans.getContextTypeLoader().parse(node, CTTableCell.type, xmlOptions);
        }
    }

    CTOfficeArtExtensionList addNewExtLst();

    CTTableCellProperties addNewTcPr();

    CTTextBody addNewTxBody();

    CTOfficeArtExtensionList getExtLst();

    int getGridSpan();

    boolean getHMerge();

    int getRowSpan();

    CTTableCellProperties getTcPr();

    CTTextBody getTxBody();

    boolean getVMerge();

    boolean isSetExtLst();

    boolean isSetGridSpan();

    boolean isSetHMerge();

    boolean isSetRowSpan();

    boolean isSetTcPr();

    boolean isSetTxBody();

    boolean isSetVMerge();

    void setExtLst(CTOfficeArtExtensionList cTOfficeArtExtensionList);

    void setGridSpan(int i10);

    void setHMerge(boolean z4);

    void setRowSpan(int i10);

    void setTcPr(CTTableCellProperties cTTableCellProperties);

    void setTxBody(CTTextBody cTTextBody);

    void setVMerge(boolean z4);

    void unsetExtLst();

    void unsetGridSpan();

    void unsetHMerge();

    void unsetRowSpan();

    void unsetTcPr();

    void unsetTxBody();

    void unsetVMerge();

    XmlInt xgetGridSpan();

    XmlBoolean xgetHMerge();

    XmlInt xgetRowSpan();

    XmlBoolean xgetVMerge();

    void xsetGridSpan(XmlInt xmlInt);

    void xsetHMerge(XmlBoolean xmlBoolean);

    void xsetRowSpan(XmlInt xmlInt);

    void xsetVMerge(XmlBoolean xmlBoolean);
}
