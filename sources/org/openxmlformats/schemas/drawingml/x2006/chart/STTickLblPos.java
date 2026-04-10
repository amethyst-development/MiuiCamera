package org.openxmlformats.schemas.drawingml.x2006.chart;

import A.M;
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

/* JADX INFO: loaded from: classes6.dex */
public interface STTickLblPos extends XmlString {
    public static final int INT_HIGH = 1;
    public static final int INT_LOW = 2;
    public static final int INT_NEXT_TO = 3;
    public static final int INT_NONE = 4;
    public static final SchemaType type = (SchemaType) M.i(STTickLblPos.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stticklblposc551type");
    public static final Enum HIGH = Enum.forString("high");
    public static final Enum LOW = Enum.forString("low");
    public static final Enum NEXT_TO = Enum.forString("nextTo");
    public static final Enum NONE = Enum.forString("none");

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_HIGH = 1;
        static final int INT_LOW = 2;
        static final int INT_NEXT_TO = 3;
        static final int INT_NONE = 4;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("high", 1), new Enum("low", 2), new Enum("nextTo", 3), new Enum("none", 4)});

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
        public static STTickLblPos newInstance() {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().newInstance(STTickLblPos.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTickLblPos.type, null);
        }

        public static STTickLblPos newValue(Object obj) {
            return (STTickLblPos) STTickLblPos.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STTickLblPos parse(File file) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(file, STTickLblPos.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTickLblPos newInstance(XmlOptions xmlOptions) {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().newInstance(STTickLblPos.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STTickLblPos.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STTickLblPos parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(file, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(InputStream inputStream) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(inputStream, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(inputStream, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(Reader reader) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(reader, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(reader, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(String str) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(str, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(str, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(URL url) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(url, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(url, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STTickLblPos.type, xmlOptions);
        }

        public static STTickLblPos parse(Node node) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(node, STTickLblPos.type, (XmlOptions) null);
        }

        public static STTickLblPos parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTickLblPos) XmlBeans.getContextTypeLoader().parse(node, STTickLblPos.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
