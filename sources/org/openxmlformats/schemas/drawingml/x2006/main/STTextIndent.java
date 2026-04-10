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
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface STTextIndent extends STCoordinate32 {
    public static final SchemaType type = (SchemaType) M.i(STTextIndent.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "sttextindent16e4type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTextIndent newInstance() {
            return (STTextIndent) XmlBeans.getContextTypeLoader().newInstance(STTextIndent.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTextIndent.type, null);
        }

        public static STTextIndent newValue(Object obj) {
            return (STTextIndent) STTextIndent.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTextIndent parse(File file) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(file, STTextIndent.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTextIndent newInstance(XmlOptions xmlOptions) {
            return (STTextIndent) XmlBeans.getContextTypeLoader().newInstance(STTextIndent.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTextIndent.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTextIndent parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(file, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(InputStream inputStream) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(inputStream, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(inputStream, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(Reader reader) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(reader, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(reader, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(String str) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(str, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(str, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(URL url) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(url, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(url, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTextIndent.type, xmlOptions);
        }

        public static STTextIndent parse(Node node) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(node, STTextIndent.type, (XmlOptions) null);
        }

        public static STTextIndent parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndent) XmlBeans.getContextTypeLoader().parse(node, STTextIndent.type, xmlOptions);
        }
    }
}
