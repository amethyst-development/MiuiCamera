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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTRPrDefault extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTRPrDefault.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctrprdefault5ebbtype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTRPrDefault newInstance() {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().newInstance(CTRPrDefault.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTRPrDefault.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTRPrDefault parse(File file) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(file, CTRPrDefault.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTRPrDefault newInstance(XmlOptions xmlOptions) {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().newInstance(CTRPrDefault.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTRPrDefault.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTRPrDefault parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(file, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(InputStream inputStream) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(inputStream, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(inputStream, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(Reader reader) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(reader, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(reader, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(String str) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(str, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(str, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(URL url) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(url, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(url, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTRPrDefault.type, xmlOptions);
        }

        public static CTRPrDefault parse(Node node) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(node, CTRPrDefault.type, (XmlOptions) null);
        }

        public static CTRPrDefault parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTRPrDefault) XmlBeans.getContextTypeLoader().parse(node, CTRPrDefault.type, xmlOptions);
        }
    }

    CTRPr addNewRPr();

    CTRPr getRPr();

    boolean isSetRPr();

    void setRPr(CTRPr cTRPr);

    void unsetRPr();
}
