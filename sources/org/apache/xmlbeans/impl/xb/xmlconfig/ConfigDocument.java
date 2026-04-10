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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ConfigDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument$Config;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public interface Config extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Config newInstance() {
                return (Config) XmlBeans.getContextTypeLoader().newInstance(Config.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Config newInstance(XmlOptions xmlOptions) {
                return (Config) XmlBeans.getContextTypeLoader().newInstance(Config.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument$Config;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument$Config");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument$Config = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "configf467elemtype");
        }

        Extensionconfig addNewExtension();

        Nsconfig addNewNamespace();

        Qnameconfig addNewQname();

        Extensionconfig getExtensionArray(int i10);

        Extensionconfig[] getExtensionArray();

        Nsconfig getNamespaceArray(int i10);

        Nsconfig[] getNamespaceArray();

        Qnameconfig getQnameArray(int i10);

        Qnameconfig[] getQnameArray();

        Extensionconfig insertNewExtension(int i10);

        Nsconfig insertNewNamespace(int i10);

        Qnameconfig insertNewQname(int i10);

        void removeExtension(int i10);

        void removeNamespace(int i10);

        void removeQname(int i10);

        void setExtensionArray(int i10, Extensionconfig extensionconfig);

        void setExtensionArray(Extensionconfig[] extensionconfigArr);

        void setNamespaceArray(int i10, Nsconfig nsconfig);

        void setNamespaceArray(Nsconfig[] nsconfigArr);

        void setQnameArray(int i10, Qnameconfig qnameconfig);

        void setQnameArray(Qnameconfig[] qnameconfigArr);

        int sizeOfExtensionArray();

        int sizeOfNamespaceArray();

        int sizeOfQnameArray();
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ConfigDocument newInstance() {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().newInstance(ConfigDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ConfigDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ConfigDocument parse(String str) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(str, ConfigDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ConfigDocument newInstance(XmlOptions xmlOptions) {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().newInstance(ConfigDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ConfigDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ConfigDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(str, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(File file) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(file, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(file, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(URL url) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(url, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(url, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(Reader reader) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(reader, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(reader, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(Node node) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(node, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(node, ConfigDocument.type, xmlOptions);
        }

        public static ConfigDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ConfigDocument.type, (XmlOptions) null);
        }

        public static ConfigDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ConfigDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ConfigDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$ConfigDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "config4185doctype");
    }

    Config addNewConfig();

    Config getConfig();

    void setConfig(Config config);
}
