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
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ListDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ListDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument$List;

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
        public static ListDocument newInstance() {
            return (ListDocument) XmlBeans.getContextTypeLoader().newInstance(ListDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ListDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ListDocument parse(String str) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(str, ListDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ListDocument newInstance(XmlOptions xmlOptions) {
            return (ListDocument) XmlBeans.getContextTypeLoader().newInstance(ListDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ListDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ListDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(str, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(File file) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(file, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(file, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(URL url) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(url, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(url, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(Reader reader) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(reader, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(reader, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(Node node) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(node, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(node, ListDocument.type, xmlOptions);
        }

        public static ListDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ListDocument.type, (XmlOptions) null);
        }

        public static ListDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ListDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ListDocument.type, xmlOptions);
        }
    }

    public interface List extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static List newInstance() {
                return (List) XmlBeans.getContextTypeLoader().newInstance(List.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static List newInstance(XmlOptions xmlOptions) {
                return (List) XmlBeans.getContextTypeLoader().newInstance(List.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument$List;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ListDocument$List");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument$List = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "list391felemtype");
        }

        LocalSimpleType addNewSimpleType();

        QName getItemType();

        LocalSimpleType getSimpleType();

        boolean isSetItemType();

        boolean isSetSimpleType();

        void setItemType(QName qName);

        void setSimpleType(LocalSimpleType localSimpleType);

        void unsetItemType();

        void unsetSimpleType();

        XmlQName xgetItemType();

        void xsetItemType(XmlQName xmlQName);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ListDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ListDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "listcde5doctype");
    }

    List addNewList();

    List getList();

    void setList(List list);
}
