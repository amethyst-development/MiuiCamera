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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface NotationDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.NotationDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument$Notation;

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
        public static NotationDocument newInstance() {
            return (NotationDocument) XmlBeans.getContextTypeLoader().newInstance(NotationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NotationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static NotationDocument parse(String str) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(str, NotationDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NotationDocument newInstance(XmlOptions xmlOptions) {
            return (NotationDocument) XmlBeans.getContextTypeLoader().newInstance(NotationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NotationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NotationDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(str, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(File file) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(file, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(file, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(URL url) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(url, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(url, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(Reader reader) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(reader, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(reader, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(Node node) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(node, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(node, NotationDocument.type, xmlOptions);
        }

        public static NotationDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NotationDocument.type, (XmlOptions) null);
        }

        public static NotationDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (NotationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NotationDocument.type, xmlOptions);
        }
    }

    public interface Notation extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Notation newInstance() {
                return (Notation) XmlBeans.getContextTypeLoader().newInstance(Notation.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Notation newInstance(XmlOptions xmlOptions) {
                return (Notation) XmlBeans.getContextTypeLoader().newInstance(Notation.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument$Notation;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NotationDocument$Notation");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument$Notation = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "notation8b1felemtype");
        }

        String getName();

        String getPublic();

        String getSystem();

        boolean isSetPublic();

        boolean isSetSystem();

        void setName(String str);

        void setPublic(String str);

        void setSystem(String str);

        void unsetPublic();

        void unsetSystem();

        XmlNCName xgetName();

        Public xgetPublic();

        XmlAnyURI xgetSystem();

        void xsetName(XmlNCName xmlNCName);

        void xsetPublic(Public r12);

        void xsetSystem(XmlAnyURI xmlAnyURI);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NotationDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NotationDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "notation3381doctype");
    }

    Notation addNewNotation();

    Notation getNotation();

    void setNotation(Notation notation);
}
