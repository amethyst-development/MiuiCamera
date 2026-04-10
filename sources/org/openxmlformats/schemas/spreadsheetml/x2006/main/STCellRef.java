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
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface STCellRef extends XmlString {
    public static final SchemaType type = (SchemaType) M.i(STCellRef.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stcellrefe4e0type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STCellRef newInstance() {
            return (STCellRef) XmlBeans.getContextTypeLoader().newInstance(STCellRef.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STCellRef.type, null);
        }

        public static STCellRef newValue(Object obj) {
            return (STCellRef) STCellRef.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STCellRef parse(File file) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(file, STCellRef.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STCellRef newInstance(XmlOptions xmlOptions) {
            return (STCellRef) XmlBeans.getContextTypeLoader().newInstance(STCellRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STCellRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STCellRef parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(file, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(InputStream inputStream) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(inputStream, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(inputStream, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(Reader reader) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(reader, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(reader, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(String str) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(str, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(str, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(URL url) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(url, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(url, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STCellRef.type, xmlOptions);
        }

        public static STCellRef parse(Node node) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(node, STCellRef.type, (XmlOptions) null);
        }

        public static STCellRef parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STCellRef) XmlBeans.getContextTypeLoader().parse(node, STCellRef.type, xmlOptions);
        }
    }
}
