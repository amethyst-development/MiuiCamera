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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface STAngle extends XmlInt {
    public static final SchemaType type = (SchemaType) M.i(STAngle.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stangle8074type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STAngle newInstance() {
            return (STAngle) XmlBeans.getContextTypeLoader().newInstance(STAngle.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STAngle.type, null);
        }

        public static STAngle newValue(Object obj) {
            return (STAngle) STAngle.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STAngle parse(File file) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(file, STAngle.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STAngle newInstance(XmlOptions xmlOptions) {
            return (STAngle) XmlBeans.getContextTypeLoader().newInstance(STAngle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STAngle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STAngle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(file, STAngle.type, xmlOptions);
        }

        public static STAngle parse(InputStream inputStream) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(inputStream, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(inputStream, STAngle.type, xmlOptions);
        }

        public static STAngle parse(Reader reader) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(reader, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(reader, STAngle.type, xmlOptions);
        }

        public static STAngle parse(String str) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(str, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(str, STAngle.type, xmlOptions);
        }

        public static STAngle parse(URL url) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(url, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(url, STAngle.type, xmlOptions);
        }

        public static STAngle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STAngle.type, xmlOptions);
        }

        public static STAngle parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STAngle.type, xmlOptions);
        }

        public static STAngle parse(Node node) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(node, STAngle.type, (XmlOptions) null);
        }

        public static STAngle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STAngle) XmlBeans.getContextTypeLoader().parse(node, STAngle.type, xmlOptions);
        }
    }
}
