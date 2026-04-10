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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface STTextLanguageID extends XmlString {
    public static final SchemaType type = (SchemaType) M.i(STTextLanguageID.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "sttextlanguageid806btype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTextLanguageID newInstance() {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().newInstance(STTextLanguageID.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTextLanguageID.type, null);
        }

        public static STTextLanguageID newValue(Object obj) {
            return (STTextLanguageID) STTextLanguageID.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTextLanguageID parse(File file) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(file, STTextLanguageID.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTextLanguageID newInstance(XmlOptions xmlOptions) {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().newInstance(STTextLanguageID.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTextLanguageID.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTextLanguageID parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(file, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(InputStream inputStream) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(inputStream, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(inputStream, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(Reader reader) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(reader, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(reader, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(String str) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(str, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(str, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(URL url) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(url, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(url, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTextLanguageID.type, xmlOptions);
        }

        public static STTextLanguageID parse(Node node) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(node, STTextLanguageID.type, (XmlOptions) null);
        }

        public static STTextLanguageID parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTextLanguageID) XmlBeans.getContextTypeLoader().parse(node, STTextLanguageID.type, xmlOptions);
        }
    }
}
