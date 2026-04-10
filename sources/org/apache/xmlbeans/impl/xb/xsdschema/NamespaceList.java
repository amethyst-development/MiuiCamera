package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface NamespaceList extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item$Member;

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
        public static NamespaceList newInstance() {
            return (NamespaceList) XmlBeans.getContextTypeLoader().newInstance(NamespaceList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NamespaceList.type, null);
        }

        public static NamespaceList newValue(Object obj) {
            return (NamespaceList) NamespaceList.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static NamespaceList parse(String str) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(str, NamespaceList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NamespaceList newInstance(XmlOptions xmlOptions) {
            return (NamespaceList) XmlBeans.getContextTypeLoader().newInstance(NamespaceList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NamespaceList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NamespaceList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(str, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(File file) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(file, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(file, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(URL url) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(url, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(url, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(InputStream inputStream) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(inputStream, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(inputStream, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(Reader reader) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(reader, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(reader, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(Node node) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(node, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(node, NamespaceList.type, xmlOptions);
        }

        public static NamespaceList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NamespaceList.type, (XmlOptions) null);
        }

        public static NamespaceList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (NamespaceList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NamespaceList.type, xmlOptions);
        }
    }

    public interface Member extends XmlToken {
        public static final Enum ANY;
        public static final int INT_ANY = 1;
        public static final int INT_OTHER = 2;
        public static final Enum OTHER;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_ANY = 1;
            static final int INT_OTHER = 2;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("##any", 1), new Enum("##other", 2)});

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
            public static Member newInstance() {
                return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, null);
            }

            public static Member newValue(Object obj) {
                return (Member) Member.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Member newInstance(XmlOptions xmlOptions) {
                return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList$Member");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anonfac7type");
            ANY = Enum.forString("##any");
            OTHER = Enum.forString("##other");
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    public interface Member2 extends XmlAnySimpleType {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Member2 newInstance() {
                return (Member2) XmlBeans.getContextTypeLoader().newInstance(Member2.type, null);
            }

            public static Member2 newValue(Object obj) {
                return (Member2) Member2.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Member2 newInstance(XmlOptions xmlOptions) {
                return (Member2) XmlBeans.getContextTypeLoader().newInstance(Member2.type, xmlOptions);
            }
        }

        public interface Item extends XmlAnySimpleType {
            public static final SchemaType type;

            public static final class Factory {
                private Factory() {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public static Item newInstance() {
                    return (Item) XmlBeans.getContextTypeLoader().newInstance(Item.type, null);
                }

                public static Item newValue(Object obj) {
                    return (Item) Item.type.newValue(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                public static Item newInstance(XmlOptions xmlOptions) {
                    return (Item) XmlBeans.getContextTypeLoader().newInstance(Item.type, xmlOptions);
                }
            }

            public interface Member extends XmlToken {
                public static final int INT_LOCAL = 2;
                public static final int INT_TARGET_NAMESPACE = 1;
                public static final Enum LOCAL;
                public static final Enum TARGET_NAMESPACE;
                public static final SchemaType type;

                public static final class Enum extends StringEnumAbstractBase {
                    static final int INT_LOCAL = 2;
                    static final int INT_TARGET_NAMESPACE = 1;
                    private static final long serialVersionUID = 1;
                    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("##targetNamespace", 1), new Enum("##local", 2)});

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
                    public static Member newInstance() {
                        return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, null);
                    }

                    public static Member newValue(Object obj) {
                        return (Member) Member.type.newValue(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                    public static Member newInstance(XmlOptions xmlOptions) {
                        return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, xmlOptions);
                    }
                }

                static {
                    Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item$Member;
                    if (clsClass$ == null) {
                        clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList$Member2$Item$Member");
                        AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item$Member = clsClass$;
                    }
                    type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon0c73type");
                    TARGET_NAMESPACE = Enum.forString("##targetNamespace");
                    LOCAL = Enum.forString("##local");
                }

                StringEnumAbstractBase enumValue();

                void set(StringEnumAbstractBase stringEnumAbstractBase);
            }

            static {
                Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item;
                if (clsClass$ == null) {
                    clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList$Member2$Item");
                    AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2$Item = clsClass$;
                }
                type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon16cetype");
            }

            Object getObjectValue();

            SchemaType instanceType();

            void objectSet(Object obj);

            Object objectValue();

            void setObjectValue(Object obj);
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList$Member2");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList$Member2 = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anona0e6type");
        }

        List getListValue();

        List listValue();

        void set(List list);

        void setListValue(List list);

        List xgetListValue();

        List xlistValue();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NamespaceList = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "namespacelist10cctype");
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
