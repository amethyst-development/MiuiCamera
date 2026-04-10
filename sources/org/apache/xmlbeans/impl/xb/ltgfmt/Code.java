package org.apache.xmlbeans.impl.xb.ltgfmt;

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
public interface Code extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.ltgfmt.Code$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$ltgfmt$Code;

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
        public static Code newInstance() {
            return (Code) XmlBeans.getContextTypeLoader().newInstance(Code.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Code.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Code parse(String str) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(str, Code.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Code newInstance(XmlOptions xmlOptions) {
            return (Code) XmlBeans.getContextTypeLoader().newInstance(Code.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Code.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Code parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(str, Code.type, xmlOptions);
        }

        public static Code parse(File file) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(file, Code.type, (XmlOptions) null);
        }

        public static Code parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(file, Code.type, xmlOptions);
        }

        public static Code parse(URL url) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(url, Code.type, (XmlOptions) null);
        }

        public static Code parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(url, Code.type, xmlOptions);
        }

        public static Code parse(InputStream inputStream) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(inputStream, Code.type, (XmlOptions) null);
        }

        public static Code parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(inputStream, Code.type, xmlOptions);
        }

        public static Code parse(Reader reader) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(reader, Code.type, (XmlOptions) null);
        }

        public static Code parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Code) XmlBeans.getContextTypeLoader().parse(reader, Code.type, xmlOptions);
        }

        public static Code parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Code.type, (XmlOptions) null);
        }

        public static Code parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Code.type, xmlOptions);
        }

        public static Code parse(Node node) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(node, Code.type, (XmlOptions) null);
        }

        public static Code parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(node, Code.type, xmlOptions);
        }

        public static Code parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Code.type, (XmlOptions) null);
        }

        public static Code parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Code) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Code.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$Code;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.ltgfmt.Code");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$Code = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "codef72ftype");
    }

    String getID();

    boolean isSetID();

    void setID(String str);

    void unsetID();

    XmlToken xgetID();

    void xsetID(XmlToken xmlToken);
}
