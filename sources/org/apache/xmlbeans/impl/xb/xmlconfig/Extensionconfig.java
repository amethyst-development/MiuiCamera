package org.apache.xmlbeans.impl.xb.xmlconfig;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Extensionconfig extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$Interface;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$PrePostSet;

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
        public static Extensionconfig newInstance() {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().newInstance(Extensionconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Extensionconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Extensionconfig parse(String str) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(str, Extensionconfig.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Extensionconfig newInstance(XmlOptions xmlOptions) {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().newInstance(Extensionconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Extensionconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Extensionconfig parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(str, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(File file) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(file, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(file, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(URL url) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(url, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(url, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(InputStream inputStream) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(Reader reader) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(reader, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(reader, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(Node node) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(node, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(node, Extensionconfig.type, xmlOptions);
        }

        public static Extensionconfig parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Extensionconfig.type, (XmlOptions) null);
        }

        public static Extensionconfig parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Extensionconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Extensionconfig.type, xmlOptions);
        }
    }

    public interface Interface extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Interface newInstance() {
                return (Interface) XmlBeans.getContextTypeLoader().newInstance(Interface.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Interface newInstance(XmlOptions xmlOptions) {
                return (Interface) XmlBeans.getContextTypeLoader().newInstance(Interface.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$Interface;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig$Interface");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$Interface = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "interface02a7elemtype");
        }

        String getName();

        String getStaticHandler();

        boolean isSetName();

        void setName(String str);

        void setStaticHandler(String str);

        void unsetName();

        XmlString xgetName();

        XmlString xgetStaticHandler();

        void xsetName(XmlString xmlString);

        void xsetStaticHandler(XmlString xmlString);
    }

    public interface PrePostSet extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static PrePostSet newInstance() {
                return (PrePostSet) XmlBeans.getContextTypeLoader().newInstance(PrePostSet.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static PrePostSet newInstance(XmlOptions xmlOptions) {
                return (PrePostSet) XmlBeans.getContextTypeLoader().newInstance(PrePostSet.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$PrePostSet;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig$PrePostSet");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig$PrePostSet = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "prepostset5c9delemtype");
        }

        String getStaticHandler();

        void setStaticHandler(String str);

        XmlString xgetStaticHandler();

        void xsetStaticHandler(XmlString xmlString);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Extensionconfig = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "extensionconfig2ac2type");
    }

    Interface addNewInterface();

    PrePostSet addNewPrePostSet();

    Object getFor();

    Interface getInterfaceArray(int i10);

    Interface[] getInterfaceArray();

    PrePostSet getPrePostSet();

    Interface insertNewInterface(int i10);

    boolean isSetFor();

    boolean isSetPrePostSet();

    void removeInterface(int i10);

    void setFor(Object obj);

    void setInterfaceArray(int i10, Interface r22);

    void setInterfaceArray(Interface[] interfaceArr);

    void setPrePostSet(PrePostSet prePostSet);

    int sizeOfInterfaceArray();

    void unsetFor();

    void unsetPrePostSet();

    JavaNameList xgetFor();

    void xsetFor(JavaNameList javaNameList);
}
