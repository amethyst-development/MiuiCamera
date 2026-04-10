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
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface All extends ExplicitGroup {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.All$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$All;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$All$MaxOccurs;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$All$MinOccurs;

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
        public static All newInstance() {
            return (All) XmlBeans.getContextTypeLoader().newInstance(All.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, All.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static All parse(String str) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(str, All.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static All newInstance(XmlOptions xmlOptions) {
            return (All) XmlBeans.getContextTypeLoader().newInstance(All.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, All.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static All parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(str, All.type, xmlOptions);
        }

        public static All parse(File file) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(file, All.type, (XmlOptions) null);
        }

        public static All parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(file, All.type, xmlOptions);
        }

        public static All parse(URL url) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(url, All.type, (XmlOptions) null);
        }

        public static All parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(url, All.type, xmlOptions);
        }

        public static All parse(InputStream inputStream) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(inputStream, All.type, (XmlOptions) null);
        }

        public static All parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(inputStream, All.type, xmlOptions);
        }

        public static All parse(Reader reader) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(reader, All.type, (XmlOptions) null);
        }

        public static All parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (All) XmlBeans.getContextTypeLoader().parse(reader, All.type, xmlOptions);
        }

        public static All parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, All.type, (XmlOptions) null);
        }

        public static All parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, All.type, xmlOptions);
        }

        public static All parse(Node node) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(node, All.type, (XmlOptions) null);
        }

        public static All parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(node, All.type, xmlOptions);
        }

        public static All parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(xMLInputStream, All.type, (XmlOptions) null);
        }

        public static All parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (All) XmlBeans.getContextTypeLoader().parse(xMLInputStream, All.type, xmlOptions);
        }
    }

    public interface MaxOccurs extends AllNNI {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static MaxOccurs newInstance() {
                return (MaxOccurs) XmlBeans.getContextTypeLoader().newInstance(MaxOccurs.type, null);
            }

            public static MaxOccurs newValue(Object obj) {
                return (MaxOccurs) MaxOccurs.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static MaxOccurs newInstance(XmlOptions xmlOptions) {
                return (MaxOccurs) XmlBeans.getContextTypeLoader().newInstance(MaxOccurs.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All$MaxOccurs;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.All$MaxOccurs");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All$MaxOccurs = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "maxoccurse8b1attrtype");
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        Object getObjectValue();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        SchemaType instanceType();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        void objectSet(Object obj);

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        Object objectValue();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        void setObjectValue(Object obj);
    }

    public interface MinOccurs extends XmlNonNegativeInteger {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static MinOccurs newInstance() {
                return (MinOccurs) XmlBeans.getContextTypeLoader().newInstance(MinOccurs.type, null);
            }

            public static MinOccurs newValue(Object obj) {
                return (MinOccurs) MinOccurs.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static MinOccurs newInstance(XmlOptions xmlOptions) {
                return (MinOccurs) XmlBeans.getContextTypeLoader().newInstance(MinOccurs.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All$MinOccurs;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.All$MinOccurs");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All$MinOccurs = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "minoccurs9283attrtype");
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.All");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$All = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "all3c04type");
    }
}
