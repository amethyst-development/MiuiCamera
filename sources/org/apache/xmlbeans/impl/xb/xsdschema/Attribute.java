package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlNMTOKEN;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Attribute extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Attribute$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute$Use;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Attribute newInstance() {
            return (Attribute) XmlBeans.getContextTypeLoader().newInstance(Attribute.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Attribute.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Attribute parse(String str) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(str, Attribute.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Attribute newInstance(XmlOptions xmlOptions) {
            return (Attribute) XmlBeans.getContextTypeLoader().newInstance(Attribute.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Attribute.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Attribute parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(str, Attribute.type, xmlOptions);
        }

        public static Attribute parse(File file) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(file, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(file, Attribute.type, xmlOptions);
        }

        public static Attribute parse(URL url) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(url, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(url, Attribute.type, xmlOptions);
        }

        public static Attribute parse(InputStream inputStream) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(inputStream, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(inputStream, Attribute.type, xmlOptions);
        }

        public static Attribute parse(Reader reader) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(reader, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(reader, Attribute.type, xmlOptions);
        }

        public static Attribute parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Attribute.type, xmlOptions);
        }

        public static Attribute parse(Node node) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(node, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(node, Attribute.type, xmlOptions);
        }

        public static Attribute parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Attribute.type, (XmlOptions) null);
        }

        public static Attribute parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Attribute) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Attribute.type, xmlOptions);
        }
    }

    public interface Use extends XmlNMTOKEN {
        public static final int INT_OPTIONAL = 2;
        public static final int INT_PROHIBITED = 1;
        public static final int INT_REQUIRED = 3;
        public static final Enum OPTIONAL;
        public static final Enum PROHIBITED;
        public static final Enum REQUIRED;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_OPTIONAL = 2;
            static final int INT_PROHIBITED = 1;
            static final int INT_REQUIRED = 3;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("prohibited", 1), new Enum("optional", 2), new Enum("required", 3)});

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
            public static Use newInstance() {
                return (Use) XmlBeans.getContextTypeLoader().newInstance(Use.type, null);
            }

            public static Use newValue(Object obj) {
                return (Use) Use.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Use newInstance(XmlOptions xmlOptions) {
                return (Use) XmlBeans.getContextTypeLoader().newInstance(Use.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute$Use;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Attribute$Use");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute$Use = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "usea41aattrtype");
            PROHIBITED = Enum.forString("prohibited");
            OPTIONAL = Enum.forString("optional");
            REQUIRED = Enum.forString("required");
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Attribute");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Attribute = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "attribute83a9type");
    }

    LocalSimpleType addNewSimpleType();

    String getDefault();

    String getFixed();

    FormChoice.Enum getForm();

    String getName();

    QName getRef();

    LocalSimpleType getSimpleType();

    QName getType();

    Use.Enum getUse();

    boolean isSetDefault();

    boolean isSetFixed();

    boolean isSetForm();

    boolean isSetName();

    boolean isSetRef();

    boolean isSetSimpleType();

    boolean isSetType();

    boolean isSetUse();

    void setDefault(String str);

    void setFixed(String str);

    void setForm(FormChoice.Enum r12);

    void setName(String str);

    void setRef(QName qName);

    void setSimpleType(LocalSimpleType localSimpleType);

    void setType(QName qName);

    void setUse(Use.Enum r12);

    void unsetDefault();

    void unsetFixed();

    void unsetForm();

    void unsetName();

    void unsetRef();

    void unsetSimpleType();

    void unsetType();

    void unsetUse();

    XmlString xgetDefault();

    XmlString xgetFixed();

    FormChoice xgetForm();

    XmlNCName xgetName();

    XmlQName xgetRef();

    XmlQName xgetType();

    Use xgetUse();

    void xsetDefault(XmlString xmlString);

    void xsetFixed(XmlString xmlString);

    void xsetForm(FormChoice formChoice);

    void xsetName(XmlNCName xmlNCName);

    void xsetRef(XmlQName xmlQName);

    void xsetType(XmlQName xmlQName);

    void xsetUse(Use use);
}
