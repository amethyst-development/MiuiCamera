package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface UnionDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union$MemberTypes;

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
        public static UnionDocument newInstance() {
            return (UnionDocument) XmlBeans.getContextTypeLoader().newInstance(UnionDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, UnionDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static UnionDocument parse(String str) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(str, UnionDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static UnionDocument newInstance(XmlOptions xmlOptions) {
            return (UnionDocument) XmlBeans.getContextTypeLoader().newInstance(UnionDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, UnionDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static UnionDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(str, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(File file) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(file, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(file, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(URL url) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(url, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(url, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(inputStream, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(inputStream, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(Reader reader) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(reader, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(reader, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(Node node) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(node, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(node, UnionDocument.type, xmlOptions);
        }

        public static UnionDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, UnionDocument.type, (XmlOptions) null);
        }

        public static UnionDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (UnionDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, UnionDocument.type, xmlOptions);
        }
    }

    public interface Union extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Union newInstance() {
                return (Union) XmlBeans.getContextTypeLoader().newInstance(Union.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Union newInstance(XmlOptions xmlOptions) {
                return (Union) XmlBeans.getContextTypeLoader().newInstance(Union.type, xmlOptions);
            }
        }

        public interface MemberTypes extends XmlAnySimpleType {
            public static final SchemaType type;

            public static final class Factory {
                private Factory() {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public static MemberTypes newInstance() {
                    return (MemberTypes) XmlBeans.getContextTypeLoader().newInstance(MemberTypes.type, null);
                }

                public static MemberTypes newValue(Object obj) {
                    return (MemberTypes) MemberTypes.type.newValue(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                public static MemberTypes newInstance(XmlOptions xmlOptions) {
                    return (MemberTypes) XmlBeans.getContextTypeLoader().newInstance(MemberTypes.type, xmlOptions);
                }
            }

            static {
                Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union$MemberTypes;
                if (clsClass$ == null) {
                    clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument$Union$MemberTypes");
                    AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union$MemberTypes = clsClass$;
                }
                type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "membertypes2404attrtype");
            }

            List getListValue();

            List listValue();

            void set(List list);

            void setListValue(List list);

            List xgetListValue();

            List xlistValue();
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument$Union");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument$Union = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "union498belemtype");
        }

        LocalSimpleType addNewSimpleType();

        List getMemberTypes();

        LocalSimpleType getSimpleTypeArray(int i10);

        LocalSimpleType[] getSimpleTypeArray();

        LocalSimpleType insertNewSimpleType(int i10);

        boolean isSetMemberTypes();

        void removeSimpleType(int i10);

        void setMemberTypes(List list);

        void setSimpleTypeArray(int i10, LocalSimpleType localSimpleType);

        void setSimpleTypeArray(LocalSimpleType[] localSimpleTypeArr);

        int sizeOfSimpleTypeArray();

        void unsetMemberTypes();

        MemberTypes xgetMemberTypes();

        void xsetMemberTypes(MemberTypes memberTypes);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UnionDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "union5866doctype");
    }

    Union addNewUnion();

    Union getUnion();

    void setUnion(Union union);
}
