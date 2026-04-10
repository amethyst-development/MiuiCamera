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
public interface STCoordinate extends XmlLong {
    public static final SchemaType type = (SchemaType) M.i(STCoordinate.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stcoordinatefae3type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STCoordinate newInstance() {
            return (STCoordinate) XmlBeans.getContextTypeLoader().newInstance(STCoordinate.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STCoordinate.type, null);
        }

        public static STCoordinate newValue(Object obj) {
            return (STCoordinate) STCoordinate.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STCoordinate parse(File file) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(file, STCoordinate.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STCoordinate newInstance(XmlOptions xmlOptions) {
            return (STCoordinate) XmlBeans.getContextTypeLoader().newInstance(STCoordinate.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STCoordinate.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STCoordinate parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(file, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(InputStream inputStream) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(inputStream, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(inputStream, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(Reader reader) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(reader, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(reader, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(String str) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(str, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(str, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(URL url) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(url, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(url, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STCoordinate.type, xmlOptions);
        }

        public static STCoordinate parse(Node node) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(node, STCoordinate.type, (XmlOptions) null);
        }

        public static STCoordinate parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate) XmlBeans.getContextTypeLoader().parse(node, STCoordinate.type, xmlOptions);
        }
    }
}
