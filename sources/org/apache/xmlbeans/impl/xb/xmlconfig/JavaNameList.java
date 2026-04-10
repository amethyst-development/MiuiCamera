package org.apache.xmlbeans.impl.xb.xmlconfig;

import A.C0542c0;
import A.M;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaNameList extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.JavaNameList$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member2;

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
        public static JavaNameList newInstance() {
            return (JavaNameList) XmlBeans.getContextTypeLoader().newInstance(JavaNameList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, JavaNameList.type, null);
        }

        public static JavaNameList newValue(Object obj) {
            return (JavaNameList) JavaNameList.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static JavaNameList parse(String str) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(str, JavaNameList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static JavaNameList newInstance(XmlOptions xmlOptions) {
            return (JavaNameList) XmlBeans.getContextTypeLoader().newInstance(JavaNameList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, JavaNameList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static JavaNameList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(str, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(File file) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(file, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(file, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(URL url) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(url, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(url, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(InputStream inputStream) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(inputStream, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(inputStream, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(Reader reader) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(reader, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(reader, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(Node node) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(node, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(node, JavaNameList.type, xmlOptions);
        }

        public static JavaNameList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, JavaNameList.type, (XmlOptions) null);
        }

        public static JavaNameList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (JavaNameList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, JavaNameList.type, xmlOptions);
        }
    }

    public interface Member extends XmlToken {
        public static final int INT_X = 1;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public static final Enum f27302X;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_X = 1;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum(CloudFilterItem.FILTER_TYPE_ALL, 1)});

            private Enum(String str, int i10) {
                super(str, i10);
            }

            public static Enum forInt(int i10) {
                return (Enum) table.forInt(i10);
            }

            public static Enum forString(String str) {
                return (Enum) table.forString(str);
            }

            private Object readResolve() {
                return forInt(intValue());
            }
        }

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Member newInstance() {
                return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, null);
            }

            public static Member newValue(Object obj) {
                return (Member) Member.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Member newInstance(XmlOptions xmlOptions) {
                return (Member) XmlBeans.getContextTypeLoader().newInstance(Member.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.JavaNameList$Member");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "anon3e39type");
            f27302X = Enum.forString(CloudFilterItem.FILTER_TYPE_ALL);
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    public interface Member2 extends XmlAnySimpleType {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Member2 newInstance() {
                return (Member2) XmlBeans.getContextTypeLoader().newInstance(Member2.type, null);
            }

            public static Member2 newValue(Object obj) {
                return (Member2) Member2.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Member2 newInstance(XmlOptions xmlOptions) {
                return (Member2) XmlBeans.getContextTypeLoader().newInstance(Member2.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member2;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.JavaNameList$Member2");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList$Member2 = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "anon3a98type");
        }

        List getListValue();

        List listValue();

        void set(List list);

        void setListValue(List list);

        List xgetListValue();

        List xlistValue();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.JavaNameList");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$JavaNameList = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "javanamelistbcfetype");
    }

    Object getObjectValue();

    SchemaType instanceType();

    void objectSet(Object obj);

    Object objectValue();

    void setObjectValue(Object obj);
}
