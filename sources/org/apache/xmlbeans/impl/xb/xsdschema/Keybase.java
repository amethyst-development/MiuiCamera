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
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Keybase extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Keybase$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Keybase;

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
        public static Keybase newInstance() {
            return (Keybase) XmlBeans.getContextTypeLoader().newInstance(Keybase.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Keybase.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Keybase parse(String str) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(str, Keybase.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Keybase newInstance(XmlOptions xmlOptions) {
            return (Keybase) XmlBeans.getContextTypeLoader().newInstance(Keybase.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Keybase.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Keybase parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(str, Keybase.type, xmlOptions);
        }

        public static Keybase parse(File file) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(file, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(file, Keybase.type, xmlOptions);
        }

        public static Keybase parse(URL url) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(url, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(url, Keybase.type, xmlOptions);
        }

        public static Keybase parse(InputStream inputStream) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(inputStream, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(inputStream, Keybase.type, xmlOptions);
        }

        public static Keybase parse(Reader reader) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(reader, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(reader, Keybase.type, xmlOptions);
        }

        public static Keybase parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Keybase.type, xmlOptions);
        }

        public static Keybase parse(Node node) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(node, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(node, Keybase.type, xmlOptions);
        }

        public static Keybase parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Keybase.type, (XmlOptions) null);
        }

        public static Keybase parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Keybase) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Keybase.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Keybase;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Keybase");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Keybase = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "keybase3955type");
    }

    FieldDocument.Field addNewField();

    SelectorDocument.Selector addNewSelector();

    FieldDocument.Field getFieldArray(int i10);

    FieldDocument.Field[] getFieldArray();

    String getName();

    SelectorDocument.Selector getSelector();

    FieldDocument.Field insertNewField(int i10);

    void removeField(int i10);

    void setFieldArray(int i10, FieldDocument.Field field);

    void setFieldArray(FieldDocument.Field[] fieldArr);

    void setName(String str);

    void setSelector(SelectorDocument.Selector selector);

    int sizeOfFieldArray();

    XmlNCName xgetName();

    void xsetName(XmlNCName xmlNCName);
}
