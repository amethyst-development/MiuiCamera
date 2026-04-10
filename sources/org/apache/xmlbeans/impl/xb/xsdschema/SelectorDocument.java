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
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface SelectorDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector$Xpath;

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
        public static SelectorDocument newInstance() {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().newInstance(SelectorDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SelectorDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SelectorDocument parse(String str) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(str, SelectorDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SelectorDocument newInstance(XmlOptions xmlOptions) {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().newInstance(SelectorDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SelectorDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SelectorDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(str, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(File file) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(file, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(file, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(URL url) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(url, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(url, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(Reader reader) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(reader, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(reader, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(Node node) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(node, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(node, SelectorDocument.type, xmlOptions);
        }

        public static SelectorDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SelectorDocument.type, (XmlOptions) null);
        }

        public static SelectorDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SelectorDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SelectorDocument.type, xmlOptions);
        }
    }

    public interface Selector extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Selector newInstance() {
                return (Selector) XmlBeans.getContextTypeLoader().newInstance(Selector.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Selector newInstance(XmlOptions xmlOptions) {
                return (Selector) XmlBeans.getContextTypeLoader().newInstance(Selector.type, xmlOptions);
            }
        }

        public interface Xpath extends XmlToken {
            public static final SchemaType type;

            public static final class Factory {
                private Factory() {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public static Xpath newInstance() {
                    return (Xpath) XmlBeans.getContextTypeLoader().newInstance(Xpath.type, null);
                }

                public static Xpath newValue(Object obj) {
                    return (Xpath) Xpath.type.newValue(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                public static Xpath newInstance(XmlOptions xmlOptions) {
                    return (Xpath) XmlBeans.getContextTypeLoader().newInstance(Xpath.type, xmlOptions);
                }
            }

            static {
                Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector$Xpath;
                if (clsClass$ == null) {
                    clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument$Selector$Xpath");
                    AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector$Xpath = clsClass$;
                }
                type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "xpath6f9aattrtype");
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument$Selector");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument$Selector = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "selector233felemtype");
        }

        String getXpath();

        void setXpath(String str);

        Xpath xgetXpath();

        void xsetXpath(Xpath xpath);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SelectorDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "selectorcb44doctype");
    }

    Selector addNewSelector();

    Selector getSelector();

    void setSelector(Selector selector);
}
