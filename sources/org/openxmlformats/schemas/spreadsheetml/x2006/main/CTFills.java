package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTFills extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTFills.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctfills2c6ftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFills newInstance() {
            return (CTFills) XmlBeans.getContextTypeLoader().newInstance(CTFills.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFills.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFills parse(File file) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(file, CTFills.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFills newInstance(XmlOptions xmlOptions) {
            return (CTFills) XmlBeans.getContextTypeLoader().newInstance(CTFills.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFills.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFills parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(file, CTFills.type, xmlOptions);
        }

        public static CTFills parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(inputStream, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(inputStream, CTFills.type, xmlOptions);
        }

        public static CTFills parse(Reader reader) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(reader, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(reader, CTFills.type, xmlOptions);
        }

        public static CTFills parse(String str) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(str, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(str, CTFills.type, xmlOptions);
        }

        public static CTFills parse(URL url) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(url, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(url, CTFills.type, xmlOptions);
        }

        public static CTFills parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFills.type, xmlOptions);
        }

        public static CTFills parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFills.type, xmlOptions);
        }

        public static CTFills parse(Node node) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(node, CTFills.type, (XmlOptions) null);
        }

        public static CTFills parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFills) XmlBeans.getContextTypeLoader().parse(node, CTFills.type, xmlOptions);
        }
    }

    CTFill addNewFill();

    long getCount();

    CTFill getFillArray(int i10);

    CTFill[] getFillArray();

    List<CTFill> getFillList();

    CTFill insertNewFill(int i10);

    boolean isSetCount();

    void removeFill(int i10);

    void setCount(long j10);

    void setFillArray(int i10, CTFill cTFill);

    void setFillArray(CTFill[] cTFillArr);

    int sizeOfFillArray();

    void unsetCount();

    XmlUnsignedInt xgetCount();

    void xsetCount(XmlUnsignedInt xmlUnsignedInt);
}
