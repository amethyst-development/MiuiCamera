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
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlNMTOKEN;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface AllNNI extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AllNNI$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI$Member;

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
        public static AllNNI newInstance() {
            return (AllNNI) XmlBeans.getContextTypeLoader().newInstance(AllNNI.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AllNNI.type, null);
        }

        public static AllNNI newValue(Object obj) {
            return (AllNNI) AllNNI.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AllNNI parse(String str) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(str, AllNNI.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AllNNI newInstance(XmlOptions xmlOptions) {
            return (AllNNI) XmlBeans.getContextTypeLoader().newInstance(AllNNI.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AllNNI.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AllNNI parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(str, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(File file) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(file, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(file, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(URL url) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(url, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(url, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(InputStream inputStream) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(inputStream, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(inputStream, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(Reader reader) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(reader, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(reader, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(Node node) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(node, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(node, AllNNI.type, xmlOptions);
        }

        public static AllNNI parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AllNNI.type, (XmlOptions) null);
        }

        public static AllNNI parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AllNNI) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AllNNI.type, xmlOptions);
        }
    }

    public interface Member extends XmlNMTOKEN {
        public static final int INT_UNBOUNDED = 1;
        public static final Enum UNBOUNDED;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_UNBOUNDED = 1;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("unbounded", 1)});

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
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI$Member;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AllNNI$Member");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI$Member = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anon0330type");
            UNBOUNDED = Enum.forString("unbounded");
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AllNNI");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllNNI = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "allnni78cbtype");
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
