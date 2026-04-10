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
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface STTabJc extends XmlString {
    public static final int INT_BAR = 6;
    public static final int INT_CENTER = 3;
    public static final int INT_CLEAR = 1;
    public static final int INT_DECIMAL = 5;
    public static final int INT_LEFT = 2;
    public static final int INT_NUM = 7;
    public static final int INT_RIGHT = 4;
    public static final SchemaType type = (SchemaType) M.i(STTabJc.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "sttabjc10f4type");
    public static final Enum CLEAR = Enum.forString("clear");
    public static final Enum LEFT = Enum.forString(TtmlNode.LEFT);
    public static final Enum CENTER = Enum.forString(TtmlNode.CENTER);
    public static final Enum RIGHT = Enum.forString(TtmlNode.RIGHT);
    public static final Enum DECIMAL = Enum.forString(XmlErrorCodes.DECIMAL);
    public static final Enum BAR = Enum.forString("bar");
    public static final Enum NUM = Enum.forString("num");

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_BAR = 6;
        static final int INT_CENTER = 3;
        static final int INT_CLEAR = 1;
        static final int INT_DECIMAL = 5;
        static final int INT_LEFT = 2;
        static final int INT_NUM = 7;
        static final int INT_RIGHT = 4;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("clear", 1), new Enum(TtmlNode.LEFT, 2), new Enum(TtmlNode.CENTER, 3), new Enum(TtmlNode.RIGHT, 4), new Enum(XmlErrorCodes.DECIMAL, 5), new Enum("bar", 6), new Enum("num", 7)});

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
        public static STTabJc newInstance() {
            return (STTabJc) XmlBeans.getContextTypeLoader().newInstance(STTabJc.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTabJc.type, null);
        }

        public static STTabJc newValue(Object obj) {
            return (STTabJc) STTabJc.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTabJc parse(File file) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(file, STTabJc.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTabJc newInstance(XmlOptions xmlOptions) {
            return (STTabJc) XmlBeans.getContextTypeLoader().newInstance(STTabJc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTabJc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTabJc parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(file, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(InputStream inputStream) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(inputStream, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(inputStream, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(Reader reader) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(reader, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(reader, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(String str) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(str, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(str, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(URL url) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(url, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(url, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTabJc.type, xmlOptions);
        }

        public static STTabJc parse(Node node) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(node, STTabJc.type, (XmlOptions) null);
        }

        public static STTabJc parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTabJc) XmlBeans.getContextTypeLoader().parse(node, STTabJc.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
