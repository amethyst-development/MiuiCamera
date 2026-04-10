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
public interface STBrClear extends XmlString {
    public static final int INT_ALL = 4;
    public static final int INT_LEFT = 2;
    public static final int INT_NONE = 1;
    public static final int INT_RIGHT = 3;
    public static final SchemaType type = (SchemaType) M.i(STBrClear.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stbrclearb1e5type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum LEFT = Enum.forString(TtmlNode.LEFT);
    public static final Enum RIGHT = Enum.forString(TtmlNode.RIGHT);
    public static final Enum ALL = Enum.forString(TtmlNode.COMBINE_ALL);

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_ALL = 4;
        static final int INT_LEFT = 2;
        static final int INT_NONE = 1;
        static final int INT_RIGHT = 3;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("none", 1), new Enum(TtmlNode.LEFT, 2), new Enum(TtmlNode.RIGHT, 3), new Enum(TtmlNode.COMBINE_ALL, 4)});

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
        public static STBrClear newInstance() {
            return (STBrClear) XmlBeans.getContextTypeLoader().newInstance(STBrClear.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STBrClear.type, null);
        }

        public static STBrClear newValue(Object obj) {
            return (STBrClear) STBrClear.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STBrClear parse(File file) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(file, STBrClear.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STBrClear newInstance(XmlOptions xmlOptions) {
            return (STBrClear) XmlBeans.getContextTypeLoader().newInstance(STBrClear.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STBrClear.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STBrClear parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(file, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(InputStream inputStream) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(inputStream, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(inputStream, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(Reader reader) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(reader, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(reader, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(String str) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(str, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(str, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(URL url) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(url, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(url, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STBrClear.type, xmlOptions);
        }

        public static STBrClear parse(Node node) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(node, STBrClear.type, (XmlOptions) null);
        }

        public static STBrClear parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STBrClear) XmlBeans.getContextTypeLoader().parse(node, STBrClear.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
