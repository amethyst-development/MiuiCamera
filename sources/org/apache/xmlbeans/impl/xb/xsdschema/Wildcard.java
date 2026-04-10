package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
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
import org.apache.xmlbeans.XmlNMTOKEN;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Wildcard extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Wildcard$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard$ProcessContents;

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
        public static Wildcard newInstance() {
            return (Wildcard) XmlBeans.getContextTypeLoader().newInstance(Wildcard.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Wildcard.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Wildcard parse(String str) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(str, Wildcard.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Wildcard newInstance(XmlOptions xmlOptions) {
            return (Wildcard) XmlBeans.getContextTypeLoader().newInstance(Wildcard.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Wildcard.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Wildcard parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(str, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(File file) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(file, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(file, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(URL url) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(url, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(url, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(InputStream inputStream) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(inputStream, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(inputStream, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(Reader reader) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(reader, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(reader, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(Node node) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(node, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(node, Wildcard.type, xmlOptions);
        }

        public static Wildcard parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Wildcard.type, (XmlOptions) null);
        }

        public static Wildcard parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Wildcard) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Wildcard.type, xmlOptions);
        }
    }

    public interface ProcessContents extends XmlNMTOKEN {
        public static final int INT_LAX = 2;
        public static final int INT_SKIP = 1;
        public static final int INT_STRICT = 3;
        public static final Enum LAX;
        public static final Enum SKIP;
        public static final Enum STRICT;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_LAX = 2;
            static final int INT_SKIP = 1;
            static final int INT_STRICT = 3;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("skip", 1), new Enum("lax", 2), new Enum("strict", 3)});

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
            public static ProcessContents newInstance() {
                return (ProcessContents) XmlBeans.getContextTypeLoader().newInstance(ProcessContents.type, null);
            }

            public static ProcessContents newValue(Object obj) {
                return (ProcessContents) ProcessContents.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static ProcessContents newInstance(XmlOptions xmlOptions) {
                return (ProcessContents) XmlBeans.getContextTypeLoader().newInstance(ProcessContents.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard$ProcessContents;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Wildcard$ProcessContents");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard$ProcessContents = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "processcontents864aattrtype");
            SKIP = Enum.forString("skip");
            LAX = Enum.forString("lax");
            STRICT = Enum.forString("strict");
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Wildcard");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Wildcard = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "wildcarde0b9type");
    }

    Object getNamespace();

    ProcessContents.Enum getProcessContents();

    boolean isSetNamespace();

    boolean isSetProcessContents();

    void setNamespace(Object obj);

    void setProcessContents(ProcessContents.Enum r12);

    void unsetNamespace();

    void unsetProcessContents();

    NamespaceList xgetNamespace();

    ProcessContents xgetProcessContents();

    void xsetNamespace(NamespaceList namespaceList);

    void xsetProcessContents(ProcessContents processContents);
}
