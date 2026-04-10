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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTTextNoBullet extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTextNoBullet.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttextnobulleta08btype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextNoBullet newInstance() {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().newInstance(CTTextNoBullet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextNoBullet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTextNoBullet parse(File file) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(file, CTTextNoBullet.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextNoBullet newInstance(XmlOptions xmlOptions) {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().newInstance(CTTextNoBullet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTextNoBullet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTextNoBullet parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(file, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(inputStream, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(Reader reader) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(reader, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(reader, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(String str) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(str, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(str, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(URL url) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(url, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(url, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTextNoBullet.type, xmlOptions);
        }

        public static CTTextNoBullet parse(Node node) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(node, CTTextNoBullet.type, (XmlOptions) null);
        }

        public static CTTextNoBullet parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNoBullet) XmlBeans.getContextTypeLoader().parse(node, CTTextNoBullet.type, xmlOptions);
        }
    }
}
