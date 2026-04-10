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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface WhiteSpaceDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace$Value;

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
        public static WhiteSpaceDocument newInstance() {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().newInstance(WhiteSpaceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, WhiteSpaceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static WhiteSpaceDocument parse(String str) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(str, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static WhiteSpaceDocument newInstance(XmlOptions xmlOptions) {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().newInstance(WhiteSpaceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, WhiteSpaceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static WhiteSpaceDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(str, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(File file) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(file, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(file, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(URL url) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(url, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(url, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(Reader reader) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(reader, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(reader, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(Node node) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(node, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(node, WhiteSpaceDocument.type, xmlOptions);
        }

        public static WhiteSpaceDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, WhiteSpaceDocument.type, (XmlOptions) null);
        }

        public static WhiteSpaceDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (WhiteSpaceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, WhiteSpaceDocument.type, xmlOptions);
        }
    }

    public interface WhiteSpace extends Facet {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static WhiteSpace newInstance() {
                return (WhiteSpace) XmlBeans.getContextTypeLoader().newInstance(WhiteSpace.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static WhiteSpace newInstance(XmlOptions xmlOptions) {
                return (WhiteSpace) XmlBeans.getContextTypeLoader().newInstance(WhiteSpace.type, xmlOptions);
            }
        }

        public interface Value extends XmlNMTOKEN {
            public static final Enum COLLAPSE;
            public static final int INT_COLLAPSE = 3;
            public static final int INT_PRESERVE = 1;
            public static final int INT_REPLACE = 2;
            public static final Enum PRESERVE;
            public static final Enum REPLACE;
            public static final SchemaType type;

            public static final class Enum extends StringEnumAbstractBase {
                static final int INT_COLLAPSE = 3;
                static final int INT_PRESERVE = 1;
                static final int INT_REPLACE = 2;
                private static final long serialVersionUID = 1;
                public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("preserve", 1), new Enum("replace", 2), new Enum("collapse", 3)});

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
                public static Value newInstance() {
                    return (Value) XmlBeans.getContextTypeLoader().newInstance(Value.type, null);
                }

                public static Value newValue(Object obj) {
                    return (Value) Value.type.newValue(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                public static Value newInstance(XmlOptions xmlOptions) {
                    return (Value) XmlBeans.getContextTypeLoader().newInstance(Value.type, xmlOptions);
                }
            }

            static {
                Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace$Value;
                if (clsClass$ == null) {
                    clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument$WhiteSpace$Value");
                    AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace$Value = clsClass$;
                }
                type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "value8186attrtype");
                PRESERVE = Enum.forString("preserve");
                REPLACE = Enum.forString("replace");
                COLLAPSE = Enum.forString("collapse");
            }

            StringEnumAbstractBase enumValue();

            void set(StringEnumAbstractBase stringEnumAbstractBase);
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument$WhiteSpace");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument$WhiteSpace = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "whitespace97ffelemtype");
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$WhiteSpaceDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "whitespaced2c6doctype");
    }

    WhiteSpace addNewWhiteSpace();

    WhiteSpace getWhiteSpace();

    void setWhiteSpace(WhiteSpace whiteSpace);
}
