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
public interface CTSingleXmlCells extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSingleXmlCells.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsinglexmlcells5a6btype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSingleXmlCells newInstance() {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().newInstance(CTSingleXmlCells.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSingleXmlCells.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSingleXmlCells parse(File file) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(file, CTSingleXmlCells.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSingleXmlCells newInstance(XmlOptions xmlOptions) {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().newInstance(CTSingleXmlCells.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSingleXmlCells.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSingleXmlCells parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(file, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(inputStream, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(inputStream, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(Reader reader) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(reader, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(reader, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(String str) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(str, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(str, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(URL url) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(url, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(url, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSingleXmlCells.type, xmlOptions);
        }

        public static CTSingleXmlCells parse(Node node) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(node, CTSingleXmlCells.type, (XmlOptions) null);
        }

        public static CTSingleXmlCells parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSingleXmlCells) XmlBeans.getContextTypeLoader().parse(node, CTSingleXmlCells.type, xmlOptions);
        }
    }

    CTSingleXmlCell addNewSingleXmlCell();

    CTSingleXmlCell getSingleXmlCellArray(int i10);

    CTSingleXmlCell[] getSingleXmlCellArray();

    List<CTSingleXmlCell> getSingleXmlCellList();

    CTSingleXmlCell insertNewSingleXmlCell(int i10);

    void removeSingleXmlCell(int i10);

    void setSingleXmlCellArray(int i10, CTSingleXmlCell cTSingleXmlCell);

    void setSingleXmlCellArray(CTSingleXmlCell[] cTSingleXmlCellArr);

    int sizeOfSingleXmlCellArray();
}
