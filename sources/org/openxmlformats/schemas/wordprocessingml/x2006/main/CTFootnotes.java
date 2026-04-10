package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTFootnotes extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTFootnotes.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctfootnotes691ftype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFootnotes newInstance() {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().newInstance(CTFootnotes.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFootnotes.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFootnotes parse(File file) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(file, CTFootnotes.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFootnotes newInstance(XmlOptions xmlOptions) {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().newInstance(CTFootnotes.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFootnotes.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFootnotes parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(file, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(inputStream, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(inputStream, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(Reader reader) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(reader, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(reader, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(String str) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(str, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(str, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(URL url) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(url, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(url, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFootnotes.type, xmlOptions);
        }

        public static CTFootnotes parse(Node node) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(node, CTFootnotes.type, (XmlOptions) null);
        }

        public static CTFootnotes parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFootnotes) XmlBeans.getContextTypeLoader().parse(node, CTFootnotes.type, xmlOptions);
        }
    }

    CTFtnEdn addNewFootnote();

    CTFtnEdn getFootnoteArray(int i10);

    CTFtnEdn[] getFootnoteArray();

    List<CTFtnEdn> getFootnoteList();

    CTFtnEdn insertNewFootnote(int i10);

    void removeFootnote(int i10);

    void setFootnoteArray(int i10, CTFtnEdn cTFtnEdn);

    void setFootnoteArray(CTFtnEdn[] cTFtnEdnArr);

    int sizeOfFootnoteArray();
}
