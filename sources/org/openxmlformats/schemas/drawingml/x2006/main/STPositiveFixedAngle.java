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
public interface STPositiveFixedAngle extends STAngle {
    public static final SchemaType type = (SchemaType) M.i(STPositiveFixedAngle.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stpositivefixedangle2503type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STPositiveFixedAngle newInstance() {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().newInstance(STPositiveFixedAngle.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STPositiveFixedAngle.type, null);
        }

        public static STPositiveFixedAngle newValue(Object obj) {
            return (STPositiveFixedAngle) STPositiveFixedAngle.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STPositiveFixedAngle parse(File file) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(file, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STPositiveFixedAngle newInstance(XmlOptions xmlOptions) {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().newInstance(STPositiveFixedAngle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STPositiveFixedAngle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STPositiveFixedAngle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(file, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(InputStream inputStream) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(inputStream, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(inputStream, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(Reader reader) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(reader, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(reader, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(String str) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(str, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(str, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(URL url) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(url, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(url, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STPositiveFixedAngle.type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(Node node) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(node, STPositiveFixedAngle.type, (XmlOptions) null);
        }

        public static STPositiveFixedAngle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle) XmlBeans.getContextTypeLoader().parse(node, STPositiveFixedAngle.type, xmlOptions);
        }
    }
}
