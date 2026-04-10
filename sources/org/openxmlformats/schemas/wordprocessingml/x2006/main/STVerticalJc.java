package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import A.M;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface STVerticalJc extends XmlString {
    public static final int INT_BOTH = 3;
    public static final int INT_BOTTOM = 4;
    public static final int INT_CENTER = 2;
    public static final int INT_TOP = 1;
    public static final SchemaType type = (SchemaType) M.i(STVerticalJc.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stverticaljc3629type");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString(TtmlNode.CENTER);
    public static final Enum BOTH = Enum.forString("both");
    public static final Enum BOTTOM = Enum.forString("bottom");

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_BOTH = 3;
        static final int INT_BOTTOM = 4;
        static final int INT_CENTER = 2;
        static final int INT_TOP = 1;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("top", 1), new Enum(TtmlNode.CENTER, 2), new Enum("both", 3), new Enum("bottom", 4)});

        private Enum(String str, int i10) {
            super(str, i10);
        }

        public static Enum forInt(int i10) {
            return (Enum) table.forInt(i10);
        }

        public static Enum forString(String str) {
            return (Enum) table.forString(str);
        }

        private Object readResolve() {
            return forInt(intValue());
        }
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STVerticalJc newInstance() {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().newInstance(STVerticalJc.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STVerticalJc.type, null);
        }

        public static STVerticalJc newValue(Object obj) {
            return (STVerticalJc) STVerticalJc.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STVerticalJc parse(File file) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(file, STVerticalJc.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STVerticalJc newInstance(XmlOptions xmlOptions) {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().newInstance(STVerticalJc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STVerticalJc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STVerticalJc parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(file, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(InputStream inputStream) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(inputStream, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(inputStream, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(Reader reader) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(reader, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(reader, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(String str) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(str, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(str, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(URL url) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(url, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(url, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STVerticalJc.type, xmlOptions);
        }

        public static STVerticalJc parse(Node node) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(node, STVerticalJc.type, (XmlOptions) null);
        }

        public static STVerticalJc parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalJc) XmlBeans.getContextTypeLoader().parse(node, STVerticalJc.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
