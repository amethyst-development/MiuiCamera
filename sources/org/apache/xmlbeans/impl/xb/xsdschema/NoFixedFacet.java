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
public interface NoFixedFacet extends Facet {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.NoFixedFacet$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NoFixedFacet;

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
        public static NoFixedFacet newInstance() {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().newInstance(NoFixedFacet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NoFixedFacet.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static NoFixedFacet parse(String str) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(str, NoFixedFacet.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NoFixedFacet newInstance(XmlOptions xmlOptions) {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().newInstance(NoFixedFacet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NoFixedFacet.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NoFixedFacet parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(str, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(File file) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(file, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(file, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(URL url) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(url, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(url, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(InputStream inputStream) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(inputStream, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(inputStream, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(Reader reader) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(reader, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(reader, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(Node node) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(node, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(node, NoFixedFacet.type, xmlOptions);
        }

        public static NoFixedFacet parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NoFixedFacet.type, (XmlOptions) null);
        }

        public static NoFixedFacet parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (NoFixedFacet) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NoFixedFacet.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NoFixedFacet;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NoFixedFacet");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NoFixedFacet = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "nofixedfacet250ftype");
    }
}
