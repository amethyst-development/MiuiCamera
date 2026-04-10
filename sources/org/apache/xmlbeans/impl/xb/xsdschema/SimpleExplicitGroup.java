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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleExplicitGroup extends ExplicitGroup {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SimpleExplicitGroup$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleExplicitGroup;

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
        public static SimpleExplicitGroup newInstance() {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().newInstance(SimpleExplicitGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleExplicitGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SimpleExplicitGroup parse(String str) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(str, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleExplicitGroup newInstance(XmlOptions xmlOptions) {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().newInstance(SimpleExplicitGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleExplicitGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleExplicitGroup parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(str, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(File file) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(file, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(file, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(URL url) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(url, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(url, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(InputStream inputStream) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(Reader reader) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(reader, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(reader, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(Node node) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(node, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(node, SimpleExplicitGroup.type, xmlOptions);
        }

        public static SimpleExplicitGroup parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleExplicitGroup.type, (XmlOptions) null);
        }

        public static SimpleExplicitGroup parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SimpleExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleExplicitGroup.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleExplicitGroup;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleExplicitGroup");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleExplicitGroup = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "simpleexplicitgroup428ctype");
    }
}
