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
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface STPositiveCoordinate extends XmlLong {
    public static final SchemaType type = (SchemaType) M.i(STPositiveCoordinate.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stpositivecoordinatecbfctype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STPositiveCoordinate newInstance() {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().newInstance(STPositiveCoordinate.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STPositiveCoordinate.type, null);
        }

        public static STPositiveCoordinate newValue(Object obj) {
            return (STPositiveCoordinate) STPositiveCoordinate.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STPositiveCoordinate parse(File file) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(file, STPositiveCoordinate.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STPositiveCoordinate newInstance(XmlOptions xmlOptions) {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().newInstance(STPositiveCoordinate.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STPositiveCoordinate.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STPositiveCoordinate parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(file, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(InputStream inputStream) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(inputStream, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(inputStream, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(Reader reader) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(reader, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(reader, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(String str) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(str, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(str, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(URL url) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(url, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(url, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STPositiveCoordinate.type, xmlOptions);
        }

        public static STPositiveCoordinate parse(Node node) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(node, STPositiveCoordinate.type, (XmlOptions) null);
        }

        public static STPositiveCoordinate parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveCoordinate) XmlBeans.getContextTypeLoader().parse(node, STPositiveCoordinate.type, xmlOptions);
        }
    }
}
