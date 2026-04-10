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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleContentDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument$SimpleContent;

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
        public static SimpleContentDocument newInstance() {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().newInstance(SimpleContentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleContentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SimpleContentDocument parse(String str) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(str, SimpleContentDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleContentDocument newInstance(XmlOptions xmlOptions) {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().newInstance(SimpleContentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleContentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleContentDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(str, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(File file) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(file, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(file, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(URL url) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(url, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(url, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(Reader reader) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(reader, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(reader, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(Node node) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(node, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(node, SimpleContentDocument.type, xmlOptions);
        }

        public static SimpleContentDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleContentDocument.type, (XmlOptions) null);
        }

        public static SimpleContentDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SimpleContentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleContentDocument.type, xmlOptions);
        }
    }

    public interface SimpleContent extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static SimpleContent newInstance() {
                return (SimpleContent) XmlBeans.getContextTypeLoader().newInstance(SimpleContent.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static SimpleContent newInstance(XmlOptions xmlOptions) {
                return (SimpleContent) XmlBeans.getContextTypeLoader().newInstance(SimpleContent.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument$SimpleContent;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument$SimpleContent");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument$SimpleContent = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "simplecontent9a5belemtype");
        }

        SimpleExtensionType addNewExtension();

        SimpleRestrictionType addNewRestriction();

        SimpleExtensionType getExtension();

        SimpleRestrictionType getRestriction();

        boolean isSetExtension();

        boolean isSetRestriction();

        void setExtension(SimpleExtensionType simpleExtensionType);

        void setRestriction(SimpleRestrictionType simpleRestrictionType);

        void unsetExtension();

        void unsetRestriction();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleContentDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "simplecontent8acedoctype");
    }

    SimpleContent addNewSimpleContent();

    SimpleContent getSimpleContent();

    void setSimpleContent(SimpleContent simpleContent);
}
