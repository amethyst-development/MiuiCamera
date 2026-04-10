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
import org.apache.xmlbeans.impl.xb.xsdschema.DerivationControl;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleDerivationSet extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SimpleDerivationSet$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2$Item;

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
        public static SimpleDerivationSet newInstance() {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().newInstance(SimpleDerivationSet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleDerivationSet.type, null);
        }

        public static SimpleDerivationSet newValue(Object obj) {
            return (SimpleDerivationSet) SimpleDerivationSet.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SimpleDerivationSet parse(String str) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(str, SimpleDerivationSet.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleDerivationSet newInstance(XmlOptions xmlOptions) {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().newInstance(SimpleDerivationSet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleDerivationSet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleDerivationSet parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(str, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(File file) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(file, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(file, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(URL url) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(url, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(url, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(InputStream inputStream) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(Reader reader) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(reader, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(reader, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(Node node) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(node, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(node, SimpleDerivationSet.type, xmlOptions);
        }

        public static SimpleDerivationSet parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleDerivationSet.type, (XmlOptions) null);
        }

        public static SimpleDerivationSet parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SimpleDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleDerivationSet.type, xmlOptions);
        }
    }

    public interface Member extends XmlToken {
        public static final Enum ALL;
        public static final int INT_ALL = 1;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_ALL = 1;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("#all", 1)});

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
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleDerivationSet$Member");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon38c7type");
            ALL = Enum.forString("#all");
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

        public interface Item extends DerivationControl {
            public static final int INT_LIST = 4;
            public static final int INT_RESTRICTION = 3;
            public static final int INT_UNION = 5;
            public static final DerivationControl.Enum LIST;
            public static final DerivationControl.Enum RESTRICTION;
            public static final DerivationControl.Enum UNION;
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

            static {
                Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2$Item;
                if (clsClass$ == null) {
                    clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleDerivationSet$Member2$Item");
                    AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2$Item = clsClass$;
                }
                type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anonf38etype");
                LIST = DerivationControl.LIST;
                UNION = DerivationControl.UNION;
                RESTRICTION = DerivationControl.RESTRICTION;
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleDerivationSet$Member2");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet$Member2 = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon8ba6type");
        }

        List getListValue();

        List listValue();

        void set(List list);

        void setListValue(List list);

        List xgetListValue();

        List xlistValue();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleDerivationSet");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleDerivationSet = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "simplederivationsetf70ctype");
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
