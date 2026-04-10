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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface AppinfoDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AppinfoDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument$Appinfo;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public interface Appinfo extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Appinfo newInstance() {
                return (Appinfo) XmlBeans.getContextTypeLoader().newInstance(Appinfo.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Appinfo newInstance(XmlOptions xmlOptions) {
                return (Appinfo) XmlBeans.getContextTypeLoader().newInstance(Appinfo.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument$Appinfo;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AppinfoDocument$Appinfo");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument$Appinfo = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "appinfo650belemtype");
        }

        String getSource();

        boolean isSetSource();

        void setSource(String str);

        void unsetSource();

        XmlAnyURI xgetSource();

        void xsetSource(XmlAnyURI xmlAnyURI);
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AppinfoDocument newInstance() {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().newInstance(AppinfoDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AppinfoDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AppinfoDocument parse(String str) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(str, AppinfoDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AppinfoDocument newInstance(XmlOptions xmlOptions) {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().newInstance(AppinfoDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AppinfoDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AppinfoDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(str, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(File file) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(file, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(file, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(URL url) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(url, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(url, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(Reader reader) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(reader, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(reader, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(Node node) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(node, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(node, AppinfoDocument.type, xmlOptions);
        }

        public static AppinfoDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AppinfoDocument.type, (XmlOptions) null);
        }

        public static AppinfoDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AppinfoDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AppinfoDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AppinfoDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AppinfoDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "appinfo2ea6doctype");
    }

    Appinfo addNewAppinfo();

    Appinfo getAppinfo();

    void setAppinfo(Appinfo appinfo);
}
