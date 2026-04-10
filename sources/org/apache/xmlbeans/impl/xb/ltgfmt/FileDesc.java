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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface FileDesc extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.ltgfmt.FileDesc$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc$Role;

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
        public static FileDesc newInstance() {
            return (FileDesc) XmlBeans.getContextTypeLoader().newInstance(FileDesc.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, FileDesc.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static FileDesc parse(String str) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(str, FileDesc.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static FileDesc newInstance(XmlOptions xmlOptions) {
            return (FileDesc) XmlBeans.getContextTypeLoader().newInstance(FileDesc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, FileDesc.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static FileDesc parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(str, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(File file) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(file, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(file, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(URL url) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(url, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(url, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(InputStream inputStream) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(inputStream, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(inputStream, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(Reader reader) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(reader, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(reader, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(Node node) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(node, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(node, FileDesc.type, xmlOptions);
        }

        public static FileDesc parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, FileDesc.type, (XmlOptions) null);
        }

        public static FileDesc parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (FileDesc) XmlBeans.getContextTypeLoader().parse(xMLInputStream, FileDesc.type, xmlOptions);
        }
    }

    public interface Role extends XmlToken {
        public static final Enum INSTANCE;
        public static final int INT_INSTANCE = 2;
        public static final int INT_RESOURCE = 3;
        public static final int INT_SCHEMA = 1;
        public static final Enum RESOURCE;
        public static final Enum SCHEMA;
        public static final SchemaType type;

        public static final class Enum extends StringEnumAbstractBase {
            static final int INT_INSTANCE = 2;
            static final int INT_RESOURCE = 3;
            static final int INT_SCHEMA = 1;
            private static final long serialVersionUID = 1;
            public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("schema", 1), new Enum("instance", 2), new Enum("resource", 3)});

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
            public static Role newInstance() {
                return (Role) XmlBeans.getContextTypeLoader().newInstance(Role.type, null);
            }

            public static Role newValue(Object obj) {
                return (Role) Role.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Role newInstance(XmlOptions xmlOptions) {
                return (Role) XmlBeans.getContextTypeLoader().newInstance(Role.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc$Role;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.ltgfmt.FileDesc$Role");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc$Role = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "role21a8attrtype");
            SCHEMA = Enum.forString("schema");
            INSTANCE = Enum.forString("instance");
            RESOURCE = Enum.forString("resource");
        }

        StringEnumAbstractBase enumValue();

        void set(StringEnumAbstractBase stringEnumAbstractBase);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.ltgfmt.FileDesc");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$FileDesc = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "filedesc9392type");
    }

    Code addNewCode();

    Code getCode();

    String getFileName();

    String getFolder();

    Role.Enum getRole();

    String getTsDir();

    boolean getValidity();

    boolean isSetCode();

    boolean isSetFileName();

    boolean isSetFolder();

    boolean isSetRole();

    boolean isSetTsDir();

    boolean isSetValidity();

    void setCode(Code code);

    void setFileName(String str);

    void setFolder(String str);

    void setRole(Role.Enum r12);

    void setTsDir(String str);

    void setValidity(boolean z4);

    void unsetCode();

    void unsetFileName();

    void unsetFolder();

    void unsetRole();

    void unsetTsDir();

    void unsetValidity();

    XmlToken xgetFileName();

    XmlToken xgetFolder();

    Role xgetRole();

    XmlToken xgetTsDir();

    XmlBoolean xgetValidity();

    void xsetFileName(XmlToken xmlToken);

    void xsetFolder(XmlToken xmlToken);

    void xsetRole(Role role);

    void xsetTsDir(XmlToken xmlToken);

    void xsetValidity(XmlBoolean xmlBoolean);
}
