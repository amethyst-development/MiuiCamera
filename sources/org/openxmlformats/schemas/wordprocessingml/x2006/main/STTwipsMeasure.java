package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

/* JADX INFO: loaded from: classes8.dex */
public interface STTwipsMeasure extends STUnsignedDecimalNumber {
    public static final SchemaType type = (SchemaType) M.i(STTwipsMeasure.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "sttwipsmeasure1e23type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTwipsMeasure newInstance() {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().newInstance(STTwipsMeasure.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTwipsMeasure.type, null);
        }

        public static STTwipsMeasure newValue(Object obj) {
            return (STTwipsMeasure) STTwipsMeasure.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTwipsMeasure parse(File file) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(file, STTwipsMeasure.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTwipsMeasure newInstance(XmlOptions xmlOptions) {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().newInstance(STTwipsMeasure.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTwipsMeasure.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTwipsMeasure parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(file, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(InputStream inputStream) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(inputStream, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(inputStream, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(Reader reader) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(reader, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(reader, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(String str) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(str, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(str, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(URL url) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(url, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(url, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTwipsMeasure.type, xmlOptions);
        }

        public static STTwipsMeasure parse(Node node) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(node, STTwipsMeasure.type, (XmlOptions) null);
        }

        public static STTwipsMeasure parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTwipsMeasure) XmlBeans.getContextTypeLoader().parse(node, STTwipsMeasure.type, xmlOptions);
        }
    }
}
