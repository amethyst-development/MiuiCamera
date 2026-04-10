package org.openxmlformats.schemas.drawingml.x2006.chart;

import A.M;
import com.xiaomi.onetrack.b.e;
import com.xiaomi.onetrack.h.d.a;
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
public interface STLegendPos extends XmlString {
    public static final int INT_B = 1;
    public static final int INT_L = 3;
    public static final int INT_R = 4;
    public static final int INT_T = 5;
    public static final int INT_TR = 2;
    public static final SchemaType type = (SchemaType) M.i(STLegendPos.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stlegendposc14ftype");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Enum f27330B = Enum.forString("b");
    public static final Enum TR = Enum.forString(a.e);
    public static final Enum L = Enum.forString(e.f19985a);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Enum f27331R = Enum.forString("r");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Enum f27332T = Enum.forString("t");

    public static final class Enum extends StringEnumAbstractBase {
        static final int INT_B = 1;
        static final int INT_L = 3;
        static final int INT_R = 4;
        static final int INT_T = 5;
        static final int INT_TR = 2;
        private static final long serialVersionUID = 1;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("b", 1), new Enum(a.e, 2), new Enum(e.f19985a, 3), new Enum("r", 4), new Enum("t", 5)});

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
        public static STLegendPos newInstance() {
            return (STLegendPos) XmlBeans.getContextTypeLoader().newInstance(STLegendPos.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STLegendPos.type, null);
        }

        public static STLegendPos newValue(Object obj) {
            return (STLegendPos) STLegendPos.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static STLegendPos parse(File file) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(file, STLegendPos.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STLegendPos newInstance(XmlOptions xmlOptions) {
            return (STLegendPos) XmlBeans.getContextTypeLoader().newInstance(STLegendPos.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, STLegendPos.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static STLegendPos parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(file, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(InputStream inputStream) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(inputStream, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(inputStream, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(Reader reader) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(reader, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(reader, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(String str) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(str, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(str, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(URL url) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(url, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(url, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(xMLInputStream, STLegendPos.type, xmlOptions);
        }

        public static STLegendPos parse(Node node) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(node, STLegendPos.type, (XmlOptions) null);
        }

        public static STLegendPos parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos) XmlBeans.getContextTypeLoader().parse(node, STLegendPos.type, xmlOptions);
        }
    }

    StringEnumAbstractBase enumValue();

    void set(StringEnumAbstractBase stringEnumAbstractBase);
}
