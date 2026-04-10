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
public interface FullDerivationSet extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.FullDerivationSet$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member2;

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
        public static FullDerivationSet newInstance() {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().newInstance(FullDerivationSet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, FullDerivationSet.type, null);
        }

        public static FullDerivationSet newValue(Object obj) {
            return (FullDerivationSet) FullDerivationSet.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static FullDerivationSet parse(String str) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(str, FullDerivationSet.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static FullDerivationSet newInstance(XmlOptions xmlOptions) {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().newInstance(FullDerivationSet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, FullDerivationSet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static FullDerivationSet parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(str, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(File file) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(file, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(file, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(URL url) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(url, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(url, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(InputStream inputStream) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(inputStream, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(inputStream, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(Reader reader) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(reader, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(reader, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(Node node) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(node, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(node, FullDerivationSet.type, xmlOptions);
        }

        public static FullDerivationSet parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, FullDerivationSet.type, (XmlOptions) null);
        }

        public static FullDerivationSet parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (FullDerivationSet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, FullDerivationSet.type, xmlOptions);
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
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.FullDerivationSet$Member");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon47e4type");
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

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member2;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.FullDerivationSet$Member2");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet$Member2 = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anonc683type");
        }

        List getListValue();

        List listValue();

        void set(List list);

        void setListValue(List list);

        List xgetListValue();

        List xlistValue();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.FullDerivationSet");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$FullDerivationSet = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "fullderivationsetd369type");
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
