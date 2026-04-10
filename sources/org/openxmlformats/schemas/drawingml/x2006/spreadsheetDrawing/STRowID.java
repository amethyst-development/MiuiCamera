package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface STRowID extends XmlInt {
    public static final SchemaType type = (SchemaType) M.i(STRowID.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "strowidf4cftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STRowID newInstance() {
            return (STRowID) XmlBeans.getContextTypeLoader().newInstance(STRowID.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STRowID.type, null);
        }

        public static STRowID newValue(Object obj) {
            return (STRowID) STRowID.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STRowID parse(File file) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(file, STRowID.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STRowID newInstance(XmlOptions xmlOptions) {
            return (STRowID) XmlBeans.getContextTypeLoader().newInstance(STRowID.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STRowID.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STRowID parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(file, STRowID.type, xmlOptions);
        }

        public static STRowID parse(InputStream inputStream) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(inputStream, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(inputStream, STRowID.type, xmlOptions);
        }

        public static STRowID parse(Reader reader) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(reader, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(reader, STRowID.type, xmlOptions);
        }

        public static STRowID parse(String str) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(str, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(str, STRowID.type, xmlOptions);
        }

        public static STRowID parse(URL url) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(url, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(url, STRowID.type, xmlOptions);
        }

        public static STRowID parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STRowID.type, xmlOptions);
        }

        public static STRowID parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STRowID.type, xmlOptions);
        }

        public static STRowID parse(Node node) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(node, STRowID.type, (XmlOptions) null);
        }

        public static STRowID parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STRowID) XmlBeans.getContextTypeLoader().parse(node, STRowID.type, xmlOptions);
        }
    }
}
