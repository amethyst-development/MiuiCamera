package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface STLang extends XmlAnySimpleType {
    public static final SchemaType type = (SchemaType) M.i(STLang.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stlanga02atype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STLang newInstance() {
            return (STLang) XmlBeans.getContextTypeLoader().newInstance(STLang.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STLang.type, null);
        }

        public static STLang newValue(Object obj) {
            return (STLang) STLang.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STLang parse(File file) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(file, STLang.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STLang newInstance(XmlOptions xmlOptions) {
            return (STLang) XmlBeans.getContextTypeLoader().newInstance(STLang.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STLang.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STLang parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(file, STLang.type, xmlOptions);
        }

        public static STLang parse(InputStream inputStream) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(inputStream, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(inputStream, STLang.type, xmlOptions);
        }

        public static STLang parse(Reader reader) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(reader, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(reader, STLang.type, xmlOptions);
        }

        public static STLang parse(String str) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(str, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(str, STLang.type, xmlOptions);
        }

        public static STLang parse(URL url) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(url, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(url, STLang.type, xmlOptions);
        }

        public static STLang parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STLang.type, xmlOptions);
        }

        public static STLang parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STLang.type, xmlOptions);
        }

        public static STLang parse(Node node) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(node, STLang.type, (XmlOptions) null);
        }

        public static STLang parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STLang) XmlBeans.getContextTypeLoader().parse(node, STLang.type, xmlOptions);
        }
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
