package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
public interface STDataValidationErrorStyle extends XmlString {
    public static final int INT_INFORMATION = 3;
    public static final int INT_STOP = 1;
    public static final int INT_WARNING = 2;
    public static final SchemaType type = (SchemaType) M.i(STDataValidationErrorStyle.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stdatavalidationerrorstyleca85type");
    public static final Enum STOP = Enum.forString("stop");
    public static final Enum WARNING = Enum.forString("warning");
    public static final Enum INFORMATION = Enum.forString(TtmlNode.TAG_INFORMATION);

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_INFORMATION = 3;
        static final int INT_STOP = 1;
        static final int INT_WARNING = 2;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("stop", 1), new Enum("warning", 2), new Enum(TtmlNode.TAG_INFORMATION, 3)});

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
        public static STDataValidationErrorStyle newInstance() {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().newInstance(STDataValidationErrorStyle.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STDataValidationErrorStyle.type, null);
        }

        public static STDataValidationErrorStyle newValue(Object obj) {
            return (STDataValidationErrorStyle) STDataValidationErrorStyle.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STDataValidationErrorStyle parse(File file) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(file, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STDataValidationErrorStyle newInstance(XmlOptions xmlOptions) {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().newInstance(STDataValidationErrorStyle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STDataValidationErrorStyle.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STDataValidationErrorStyle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(file, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(InputStream inputStream) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(inputStream, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(inputStream, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(Reader reader) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(reader, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(reader, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(String str) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(str, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(str, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(URL url) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(url, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(url, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STDataValidationErrorStyle.type, xmlOptions);
        }

        public static STDataValidationErrorStyle parse(Node node) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(node, STDataValidationErrorStyle.type, (XmlOptions) null);
        }

        public static STDataValidationErrorStyle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STDataValidationErrorStyle) XmlBeans.getContextTypeLoader().parse(node, STDataValidationErrorStyle.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
