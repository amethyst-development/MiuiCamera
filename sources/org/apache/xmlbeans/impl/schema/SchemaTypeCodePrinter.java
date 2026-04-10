package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import A.C0644w3;
import V1.A;
import androidx.appcompat.widget.a;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.InterfaceExtension;
import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.SchemaCodePrinter;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaStringEnumEntry;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class SchemaTypeCodePrinter implements SchemaCodePrinter {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final int ADD_NEW_VALUE = 3;
    static final int INDENT_INCREMENT = 4;
    public static final String INDEX_CLASSNAME = "TypeSystemHolder";
    static final String LINE_SEPARATOR;
    static final String MAX_SPACES = "                                        ";
    private static final int NOTHING = 1;
    private static final int THROW_EXCEPTION = 4;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$SchemaTypeCodePrinter;
    int _indent = 0;
    boolean _useJava15;
    Writer _writer;

    static {
        if (class$org$apache$xmlbeans$impl$schema$SchemaTypeCodePrinter == null) {
            class$org$apache$xmlbeans$impl$schema$SchemaTypeCodePrinter = class$("org.apache.xmlbeans.impl.schema.SchemaTypeCodePrinter");
        }
        $assertionsDisabled = true;
        LINE_SEPARATOR = SystemProperties.getProperty("line.separator") == null ? "\n" : SystemProperties.getProperty("line.separator");
    }

    public SchemaTypeCodePrinter(XmlOptions xmlOptions) {
        String str = (xmlOptions == null || !XmlOptions.hasOption(xmlOptions, XmlOptions.GENERATE_JAVA_VERSION)) ? null : (String) xmlOptions.get(XmlOptions.GENERATE_JAVA_VERSION);
        this._useJava15 = XmlOptions.GENERATE_JAVA_15.equals(str == null ? XmlOptions.GENERATE_JAVA_14 : str);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private void emitSpecializedAccessors(SchemaType schemaType) throws IOException {
        int decimalSize;
        if (schemaType.getSimpleVariety() == 1 && schemaType.getPrimitiveType().getBuiltinTypeCode() == 11 && ((decimalSize = schemaType.getDecimalSize()) != schemaType.getBaseType().getDecimalSize() || schemaType.getBaseType().getFullJavaName() == null)) {
            if (decimalSize == 1000000) {
                emit("java.math.BigInteger getBigIntegerValue();");
                emit("void setBigIntegerValue(java.math.BigInteger bi);");
                emit("/** @deprecated */");
                emit("java.math.BigInteger bigIntegerValue();");
                emit("/** @deprecated */");
                emit("void set(java.math.BigInteger bi);");
            } else if (decimalSize == 64) {
                emit("long getLongValue();");
                emit("void setLongValue(long l);");
                emit("/** @deprecated */");
                emit("long longValue();");
                emit("/** @deprecated */");
                emit("void set(long l);");
            } else if (decimalSize == 32) {
                emit("int getIntValue();");
                emit("void setIntValue(int i);");
                emit("/** @deprecated */");
                emit("int intValue();");
                emit("/** @deprecated */");
                emit("void set(int i);");
            } else if (decimalSize == 16) {
                emit("short getShortValue();");
                emit("void setShortValue(short s);");
                emit("/** @deprecated */");
                emit("short shortValue();");
                emit("/** @deprecated */");
                emit("void set(short s);");
            } else if (decimalSize == 8) {
                emit("byte getByteValue();");
                emit("void setByteValue(byte b);");
                emit("/** @deprecated */");
                emit("byte byteValue();");
                emit("/** @deprecated */");
                emit("void set(byte b);");
            }
        }
        if (schemaType.getSimpleVariety() == 2) {
            emit("java.lang.Object getObjectValue();");
            emit("void setObjectValue(java.lang.Object val);");
            emit("/** @deprecated */");
            emit("java.lang.Object objectValue();");
            emit("/** @deprecated */");
            emit("void objectSet(java.lang.Object val);");
            emit("org.apache.xmlbeans.SchemaType instanceType();");
            SchemaType unionCommonBaseType = schemaType.getUnionCommonBaseType();
            if (unionCommonBaseType != null) {
                unionCommonBaseType.getSimpleVariety();
            }
            emitSpecializedAccessors(unionCommonBaseType);
        }
        if (schemaType.getSimpleVariety() == 3) {
            emit("java.util.List getListValue();");
            emit("java.util.List xgetListValue();");
            emit("void setListValue(java.util.List list);");
            emit("/** @deprecated */");
            emit("java.util.List listValue();");
            emit("/** @deprecated */");
            emit("java.util.List xlistValue();");
            emit("/** @deprecated */");
            emit("void set(java.util.List list);");
        }
    }

    public static SchemaType findBaseType(SchemaType schemaType) {
        while (schemaType.getFullJavaName() == null) {
            schemaType = schemaType.getBaseType();
        }
        return schemaType;
    }

    private SchemaProperty[] getDerivedProperties(SchemaType schemaType) {
        QName name = schemaType.getName();
        if (name == null || !name.equals(schemaType.getBaseType().getName())) {
            return schemaType.getDerivedProperties();
        }
        SchemaProperty[] derivedProperties = schemaType.getDerivedProperties();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 0; i10 < derivedProperties.length; i10++) {
            linkedHashMap.put(derivedProperties[i10].getName(), derivedProperties[i10]);
        }
        for (SchemaType baseType = schemaType.getBaseType(); baseType != null && name.equals(baseType.getName()); baseType = baseType.getBaseType()) {
            SchemaProperty[] derivedProperties2 = baseType.getDerivedProperties();
            for (int i11 = 0; i11 < derivedProperties2.length; i11++) {
                if (!linkedHashMap.containsKey(derivedProperties2[i11].getName())) {
                    linkedHashMap.put(derivedProperties2[i11].getName(), derivedProperties2[i11]);
                }
            }
        }
        return (SchemaProperty[]) linkedHashMap.values().toArray(new SchemaProperty[0]);
    }

    private static String getExtensionInterfaces(SchemaType schemaType) {
        SchemaTypeImpl impl = getImpl(schemaType);
        if (impl == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        InterfaceExtension[] interfaceExtensions = impl.getInterfaceExtensions();
        if (interfaceExtensions != null) {
            for (InterfaceExtension interfaceExtension : interfaceExtensions) {
                StringBuffer stringBuffer2 = new StringBuffer(", ");
                stringBuffer2.append(interfaceExtension.getInterface());
                stringBuffer.append(stringBuffer2.toString());
            }
        }
        return stringBuffer.toString();
    }

    private String getFullJavaName(SchemaType schemaType) {
        SchemaTypeImpl schemaTypeImpl = (SchemaTypeImpl) schemaType;
        String fullJavaName = schemaTypeImpl.getFullJavaName();
        while (schemaTypeImpl.isRedefinition()) {
            fullJavaName = schemaTypeImpl.getFullJavaName();
            schemaTypeImpl = (SchemaTypeImpl) schemaTypeImpl.getBaseType();
        }
        return fullJavaName;
    }

    private static SchemaTypeImpl getImpl(SchemaType schemaType) {
        if (schemaType instanceof SchemaTypeImpl) {
            return (SchemaTypeImpl) schemaType;
        }
        return null;
    }

    private static SchemaCodePrinter getPrinter(XmlOptions xmlOptions) {
        Object objSafeGet = XmlOptions.safeGet(xmlOptions, XmlOptions.SCHEMA_CODE_PRINTER);
        if (objSafeGet == null || !(objSafeGet instanceof SchemaCodePrinter)) {
            objSafeGet = new SchemaTypeCodePrinter(xmlOptions);
        }
        return (SchemaCodePrinter) objSafeGet;
    }

    public static void getTypeName(Class cls, StringBuffer stringBuffer) {
        int i10 = 0;
        while (cls.isArray()) {
            cls = cls.getComponentType();
            i10++;
        }
        stringBuffer.append(cls.getName());
        for (int i11 = 0; i11 < i10; i11++) {
            stringBuffer.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
    }

    public static String indexClassForSystem(SchemaTypeSystem schemaTypeSystem) {
        String name = schemaTypeSystem.getName();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(name);
        stringBuffer.append(".TypeSystemHolder");
        return stringBuffer.toString();
    }

    public static boolean isJavaPrimitive(int i10) {
        return i10 >= 1 && i10 <= 7;
    }

    public static String javaStringEscape(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\"' || cCharAt == '\\') {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 == '\n') {
                        stringBuffer.append("\\n");
                    } else if (cCharAt2 == '\r') {
                        stringBuffer.append("\\r");
                    } else if (cCharAt2 == '\"') {
                        stringBuffer.append("\\\"");
                    } else if (cCharAt2 != '\\') {
                        stringBuffer.append(cCharAt2);
                    } else {
                        stringBuffer.append("\\\\");
                    }
                }
                return stringBuffer.toString();
            }
        }
        return str;
    }

    public static String javaWrappedType(int i10) {
        switch (i10) {
            case 1:
                return "java.lang.Boolean";
            case 2:
                return "java.lang.Float";
            case 3:
                return "java.lang.Double";
            case 4:
                return "java.lang.Byte";
            case 5:
                return "java.lang.Short";
            case 6:
                return "java.lang.Integer";
            case 7:
                return "java.lang.Long";
            default:
                if ($assertionsDisabled) {
                    throw new IllegalStateException();
                }
                throw new AssertionError();
        }
    }

    private static String makeSafe(String str) {
        Charset charsetForName = Charset.forName(System.getProperty("file.encoding"));
        if (charsetForName == null) {
            throw new IllegalStateException("Default character set is null!");
        }
        CharsetEncoder charsetEncoderNewEncoder = charsetForName.newEncoder();
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (i10 < str.length() && charsetEncoderNewEncoder.canEncode(str.charAt(i10))) {
            i10++;
        }
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (charsetEncoderNewEncoder.canEncode(cCharAt)) {
                stringBuffer.append(cCharAt);
            } else {
                String hexString = Integer.toHexString(cCharAt);
                int length = hexString.length();
                if (length == 1) {
                    stringBuffer.append("\\u000");
                    stringBuffer.append(hexString);
                } else if (length == 2) {
                    stringBuffer.append("\\u00");
                    stringBuffer.append(hexString);
                } else if (length == 3) {
                    stringBuffer.append("\\u0");
                    stringBuffer.append(hexString);
                } else {
                    if (length != 4) {
                        throw new IllegalStateException();
                    }
                    stringBuffer.append("\\u");
                    stringBuffer.append(hexString);
                }
            }
            i10++;
        }
        return stringBuffer.toString();
    }

    public static String prettyQName(QName qName) {
        String localPart = qName.getLocalPart();
        if (qName.getNamespaceURI() == null) {
            return localPart;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(localPart);
        stringBuffer.append("(@");
        stringBuffer.append(qName.getNamespaceURI());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    private void printExtensionImplMethods(SchemaType schemaType) throws IOException {
        InterfaceExtension[] interfaceExtensions;
        SchemaTypeImpl impl = getImpl(schemaType);
        if (impl == null || (interfaceExtensions = impl.getInterfaceExtensions()) == null) {
            return;
        }
        for (int i10 = 0; i10 < interfaceExtensions.length; i10++) {
            InterfaceExtension.MethodSignature[] methods = interfaceExtensions[i10].getMethods();
            if (methods != null) {
                for (int i11 = 0; i11 < methods.length; i11++) {
                    StringBuffer stringBuffer = new StringBuffer("Implementation method for interface ");
                    stringBuffer.append(interfaceExtensions[i10].getStaticHandler());
                    printJavaDoc(stringBuffer.toString());
                    printInterfaceMethodDecl(methods[i11]);
                    startBlock();
                    printInterfaceMethodImpl(interfaceExtensions[i10].getStaticHandler(), methods[i11]);
                    endBlock();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void printType(Writer writer, SchemaType schemaType, XmlOptions xmlOptions) throws IOException {
        getPrinter(xmlOptions).printType(writer, schemaType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void printTypeImpl(Writer writer, SchemaType schemaType, XmlOptions xmlOptions) throws IOException {
        getPrinter(xmlOptions).printTypeImpl(writer, schemaType);
    }

    public static String shortIndexClassForSystem(SchemaTypeSystem schemaTypeSystem) {
        return INDEX_CLASSNAME;
    }

    public static boolean xmlTypeForPropertyIsUnion(SchemaProperty schemaProperty) {
        SchemaType schemaTypeJavaBasedOnType = schemaProperty.javaBasedOnType();
        return schemaTypeJavaBasedOnType.isSimpleType() && schemaTypeJavaBasedOnType.getSimpleVariety() == 2;
    }

    public void emit(String str) throws IOException {
        int i10 = this._indent;
        if (i10 > 20) {
            i10 = (i10 / 2) + 10;
        }
        if (i10 > 40) {
            i10 = 40;
        }
        this._writer.write(MAX_SPACES.substring(0, i10));
        try {
            this._writer.write(str);
        } catch (CharacterCodingException unused) {
            this._writer.write(makeSafe(str));
        }
        this._writer.write(LINE_SEPARATOR);
    }

    public void emitAddTarget(String str, boolean z4, boolean z7, String str2) throws IOException {
        if (z4) {
            emit(A.f("target = (", str2, ")get_store().add_attribute_user(", str, ");"));
        } else {
            emit(A.f("target = (", str2, ")get_store().add_element_user(", str, ");"));
        }
    }

    public void emitDeclareTarget(boolean z4, String str) throws IOException {
        if (z4) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(" target = null;");
            emit(stringBuffer.toString());
        }
    }

    public void emitGetTarget(String str, String str2, boolean z4, String str3, int i10, String str4) throws IOException {
        boolean z7 = $assertionsDisabled;
        if (!z7 && (str == null || str2 == null)) {
            throw new AssertionError();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str4);
        stringBuffer.append(" target = null;");
        emit(stringBuffer.toString());
        if (z4) {
            emit(A.f("target = (", str4, ")get_store().find_attribute_user(", str2, ");"));
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("target = (");
            stringBuffer2.append(str4);
            stringBuffer2.append(")get_store().find_element_user(");
            stringBuffer2.append(str);
            stringBuffer2.append(", ");
            stringBuffer2.append(str3);
            stringBuffer2.append(");");
            emit(stringBuffer2.toString());
        }
        if (i10 == 1) {
            return;
        }
        emit("if (target == null)");
        startBlock();
        if (i10 != 1) {
            if (i10 == 3) {
                emitAddTarget(str2, z4, false, str4);
            } else if (i10 == 4) {
                emit("throw new IndexOutOfBoundsException();");
            } else if (!z7) {
                throw new AssertionError(a.f("Bad behaviour type: ", i10));
            }
        }
        endBlock();
    }

    public void emitImplementationPostamble() throws IOException {
        outdent();
        emit("}");
    }

    public void emitImplementationPreamble() throws IOException {
        emit("synchronized (monitor())");
        emit("{");
        indent();
        emit("check_orphaned();");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void emitPost(SchemaType schemaType, int i10, String str, boolean z4) throws IOException {
        emitPost(schemaType, i10, str, z4, "-1");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void emitPre(SchemaType schemaType, int i10, String str, boolean z4) throws IOException {
        emitPre(schemaType, i10, str, z4, "-1");
    }

    public String encodeString(String str) {
        StringBuffer stringBuffer = new StringBuffer("\"");
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"') {
                stringBuffer.append("\\\"");
            } else if (cCharAt == '\\') {
                stringBuffer.append("\\\\");
            } else if (cCharAt == '\r') {
                stringBuffer.append("\\r");
            } else if (cCharAt == '\n') {
                stringBuffer.append("\\n");
            } else if (cCharAt == '\t') {
                stringBuffer.append("\\t");
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    public void endBlock() throws IOException {
        outdent();
        emit("}");
    }

    public String findJavaType(SchemaType schemaType) {
        while (schemaType.getFullJavaName() == null) {
            schemaType = schemaType.getBaseType();
        }
        return schemaType.getFullJavaName();
    }

    public String getAtomicRestrictionType(SchemaType schemaType) {
        switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
            case 2:
                return "org.apache.xmlbeans.impl.values.XmlAnySimpleTypeImpl";
            case 3:
                return "org.apache.xmlbeans.impl.values.JavaBooleanHolderEx";
            case 4:
                return "org.apache.xmlbeans.impl.values.JavaBase64HolderEx";
            case 5:
                return "org.apache.xmlbeans.impl.values.JavaHexBinaryHolderEx";
            case 6:
                return "org.apache.xmlbeans.impl.values.JavaUriHolderEx";
            case 7:
                return "org.apache.xmlbeans.impl.values.JavaQNameHolderEx";
            case 8:
                return "org.apache.xmlbeans.impl.values.JavaNotationHolderEx";
            case 9:
                return "org.apache.xmlbeans.impl.values.JavaFloatHolderEx";
            case 10:
                return "org.apache.xmlbeans.impl.values.JavaDoubleHolderEx";
            case 11:
                int decimalSize = schemaType.getDecimalSize();
                if (decimalSize == 8 || decimalSize == 16 || decimalSize == 32) {
                    return "org.apache.xmlbeans.impl.values.JavaIntHolderEx";
                }
                if (decimalSize == 64) {
                    return "org.apache.xmlbeans.impl.values.JavaLongHolderEx";
                }
                switch (decimalSize) {
                    case 1000000:
                        return "org.apache.xmlbeans.impl.values.JavaIntegerHolderEx";
                    case SchemaType.SIZE_BIG_DECIMAL /* 1000001 */:
                        return "org.apache.xmlbeans.impl.values.JavaDecimalHolderEx";
                    default:
                        if ($assertionsDisabled) {
                            return "org.apache.xmlbeans.impl.values.JavaDecimalHolderEx";
                        }
                        throw new AssertionError();
                }
            case 12:
                return schemaType.hasStringEnumValues() ? "org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx" : "org.apache.xmlbeans.impl.values.JavaStringHolderEx";
            case 13:
                return "org.apache.xmlbeans.impl.values.JavaGDurationHolderEx";
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return "org.apache.xmlbeans.impl.values.JavaGDateHolderEx";
            default:
                if ($assertionsDisabled) {
                    return null;
                }
                throw new AssertionError("unrecognized primitive type");
        }
    }

    public String getBaseClass(SchemaType schemaType) {
        SchemaType schemaTypeFindBaseType = findBaseType(schemaType.getBaseType());
        int simpleVariety = schemaType.getSimpleVariety();
        if (simpleVariety == 0) {
            return !XmlObject.type.equals(schemaTypeFindBaseType) ? schemaTypeFindBaseType.getFullJavaImplName() : "org.apache.xmlbeans.impl.values.XmlComplexContentImpl";
        }
        if (simpleVariety == 1) {
            if ($assertionsDisabled || !schemaType.isBuiltinType()) {
                return getAtomicRestrictionType(schemaType);
            }
            throw new AssertionError();
        }
        if (simpleVariety == 2) {
            return "org.apache.xmlbeans.impl.values.XmlUnionImpl";
        }
        if (simpleVariety == 3) {
            return "org.apache.xmlbeans.impl.values.XmlListImpl";
        }
        throw new IllegalStateException();
    }

    public String getIdentifier(Map map, QName qName) {
        return ((String[]) map.get(qName))[0];
    }

    public String getSetIdentifier(Map map, QName qName) {
        String[] strArr = (String[]) map.get(qName);
        String str = strArr[1];
        return str == null ? strArr[0] : str;
    }

    public void indent() {
        this._indent += 4;
    }

    public String javaTypeForProperty(SchemaProperty schemaProperty) {
        if (schemaProperty.getJavaTypeCode() == 0) {
            return findJavaType(schemaProperty.javaBasedOnType()).replace('$', NameUtil.PERIOD);
        }
        switch (schemaProperty.getJavaTypeCode()) {
            case 1:
                return "boolean";
            case 2:
                return "float";
            case 3:
                return XmlErrorCodes.DOUBLE;
            case 4:
                return "byte";
            case 5:
                return "short";
            case 6:
                return XmlErrorCodes.INT;
            case 7:
                return XmlErrorCodes.LONG;
            case 8:
                return "java.math.BigDecimal";
            case 9:
                return "java.math.BigInteger";
            case 10:
                return "java.lang.String";
            case 11:
                return "byte[]";
            case 12:
                return "org.apache.xmlbeans.GDate";
            case 13:
                return "org.apache.xmlbeans.GDuration";
            case 14:
                return "java.util.Date";
            case 15:
                return "javax.xml.namespace.QName";
            case 16:
                return "java.util.List";
            case 17:
                return "java.util.Calendar";
            case 18:
                SchemaType schemaTypeJavaBasedOnType = schemaProperty.javaBasedOnType();
                if (schemaTypeJavaBasedOnType.getSimpleVariety() == 2) {
                    schemaTypeJavaBasedOnType = schemaTypeJavaBasedOnType.getUnionCommonBaseType();
                }
                if (!$assertionsDisabled && schemaTypeJavaBasedOnType.getBaseEnumType() == null) {
                    throw new AssertionError();
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(findJavaType(schemaTypeJavaBasedOnType.getBaseEnumType()).replace('$', NameUtil.PERIOD));
                stringBuffer.append(".Enum");
                return stringBuffer.toString();
            case 19:
                return "java.lang.Object";
            default:
                if ($assertionsDisabled) {
                    throw new IllegalStateException();
                }
                throw new AssertionError();
        }
    }

    public String jsetMethod(int i10) throws IOException {
        switch (i10) {
            case 0:
                return "target.set";
            case 1:
                return "target.setBooleanValue";
            case 2:
                return "target.setFloatValue";
            case 3:
                return "target.setDoubleValue";
            case 4:
                return "target.setByteValue";
            case 5:
                return "target.setShortValue";
            case 6:
                return "target.setIntValue";
            case 7:
                return "target.setLongValue";
            case 8:
                return "target.setBigDecimalValue";
            case 9:
                return "target.setBigIntegerValue";
            case 10:
                return "target.setStringValue";
            case 11:
                return "target.setByteArrayValue";
            case 12:
                return "target.setGDateValue";
            case 13:
                return "target.setGDurationValue";
            case 14:
                return "target.setDateValue";
            case 15:
                return "target.setQNameValue";
            case 16:
                return "target.setListValue";
            case 17:
                return "target.setCalendarValue";
            case 18:
                return "target.setEnumValue";
            case 19:
                return "target.setObjectValue";
            default:
                throw new IllegalStateException();
        }
    }

    public void makeAttributeDefaultValue(String str, SchemaProperty schemaProperty, String str2) throws IOException {
        if (str == null) {
            str = schemaProperty.javaBasedOnType().getFullJavaName().replace('$', NameUtil.PERIOD);
        }
        emit(A.f("target = (", str, ")get_default_attribute_value(", str2, ");"));
    }

    public void makeMissingValue(int i10) throws IOException {
        switch (i10) {
            case 1:
                emit("return false;");
                break;
            case 2:
                emit("return 0.0f;");
                break;
            case 3:
                emit("return 0.0;");
                break;
            case 4:
            case 5:
            case 6:
                emit("return 0;");
                break;
            case 7:
                emit("return 0L;");
                break;
            default:
                emit("return null;");
                break;
        }
    }

    public void outdent() {
        this._indent -= 4;
    }

    public String prePostOpString(int i10) {
        if (i10 == 1) {
            return "org.apache.xmlbeans.PrePostExtension.OPERATION_SET";
        }
        if (i10 == 2) {
            return "org.apache.xmlbeans.PrePostExtension.OPERATION_INSERT";
        }
        if (i10 == 3) {
            return "org.apache.xmlbeans.PrePostExtension.OPERATION_REMOVE";
        }
        if ($assertionsDisabled) {
            return "org.apache.xmlbeans.PrePostExtension.OPERATION_SET";
        }
        throw new AssertionError();
    }

    public void printConstructor(SchemaType schemaType, String str) throws IOException {
        String string;
        emit("");
        StringBuffer stringBuffer = new StringBuffer("public ");
        stringBuffer.append(str);
        stringBuffer.append("(org.apache.xmlbeans.SchemaType sType)");
        emit(stringBuffer.toString());
        startBlock();
        StringBuffer stringBuffer2 = new StringBuffer("super(sType");
        if (schemaType.getSimpleVariety() == 0) {
            string = "";
        } else {
            StringBuffer stringBuffer3 = new StringBuffer(", ");
            stringBuffer3.append(!schemaType.isSimpleType());
            string = stringBuffer3.toString();
        }
        stringBuffer2.append(string);
        stringBuffer2.append(");");
        emit(stringBuffer2.toString());
        endBlock();
        if (schemaType.getSimpleVariety() != 0) {
            emit("");
            StringBuffer stringBuffer4 = new StringBuffer("protected ");
            stringBuffer4.append(str);
            stringBuffer4.append("(org.apache.xmlbeans.SchemaType sType, boolean b)");
            emit(stringBuffer4.toString());
            startBlock();
            emit("super(sType, b);");
            endBlock();
        }
    }

    public void printFactory(SchemaType schemaType) throws IOException {
        boolean z4 = !schemaType.isAnonymousType() || schemaType.isDocumentType() || schemaType.isAttributeType();
        String strReplace = schemaType.getFullJavaName().replace('$', NameUtil.PERIOD);
        emit("");
        emit("/**");
        emit(" * A factory class with static methods for creating instances");
        emit(" * of this type.");
        emit(" */");
        emit("");
        emit("public static final class Factory");
        emit("{");
        indent();
        if (schemaType.isSimpleType()) {
            StringBuffer stringBuffer = new StringBuffer("public static ");
            stringBuffer.append(strReplace);
            stringBuffer.append(" newValue(java.lang.Object obj) {");
            emit(stringBuffer.toString());
            StringBuffer stringBuffer2 = new StringBuffer("  return (");
            stringBuffer2.append(strReplace);
            stringBuffer2.append(") type.newValue( obj ); }");
            emit(stringBuffer2.toString());
            emit("");
        }
        if (schemaType.isAbstract()) {
            emit("/** @deprecated No need to be able to create instances of abstract types */");
        }
        StringBuffer stringBuffer3 = new StringBuffer("public static ");
        stringBuffer3.append(strReplace);
        stringBuffer3.append(" newInstance() {");
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("  return (");
        stringBuffer4.append(strReplace);
        stringBuffer4.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }");
        emit(stringBuffer4.toString());
        emit("");
        if (schemaType.isAbstract()) {
            emit("/** @deprecated No need to be able to create instances of abstract types */");
        }
        StringBuffer stringBuffer5 = new StringBuffer("public static ");
        stringBuffer5.append(strReplace);
        stringBuffer5.append(" newInstance(org.apache.xmlbeans.XmlOptions options) {");
        emit(stringBuffer5.toString());
        StringBuffer stringBuffer6 = new StringBuffer("  return (");
        stringBuffer6.append(strReplace);
        stringBuffer6.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }");
        emit(stringBuffer6.toString());
        emit("");
        if (z4) {
            emit("/** @param xmlAsString the string value to parse */");
            StringBuffer stringBuffer7 = new StringBuffer("public static ");
            stringBuffer7.append(strReplace);
            stringBuffer7.append(" parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer7.toString());
            StringBuffer stringBuffer8 = new StringBuffer("  return (");
            stringBuffer8.append(strReplace);
            stringBuffer8.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }");
            emit(stringBuffer8.toString());
            emit("");
            StringBuffer stringBuffer9 = new StringBuffer("public static ");
            stringBuffer9.append(strReplace);
            stringBuffer9.append(" parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer9.toString());
            StringBuffer stringBuffer10 = new StringBuffer("  return (");
            stringBuffer10.append(strReplace);
            stringBuffer10.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }");
            emit(stringBuffer10.toString());
            emit("");
            emit("/** @param file the file from which to load an xml document */");
            StringBuffer stringBuffer11 = new StringBuffer("public static ");
            stringBuffer11.append(strReplace);
            stringBuffer11.append(" parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer11.toString());
            StringBuffer stringBuffer12 = new StringBuffer("  return (");
            stringBuffer12.append(strReplace);
            stringBuffer12.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }");
            emit(stringBuffer12.toString());
            emit("");
            StringBuffer stringBuffer13 = new StringBuffer("public static ");
            stringBuffer13.append(strReplace);
            stringBuffer13.append(" parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer13.toString());
            StringBuffer stringBuffer14 = new StringBuffer("  return (");
            stringBuffer14.append(strReplace);
            stringBuffer14.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }");
            emit(stringBuffer14.toString());
            emit("");
            StringBuffer stringBuffer15 = new StringBuffer("public static ");
            stringBuffer15.append(strReplace);
            stringBuffer15.append(" parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer15.toString());
            StringBuffer stringBuffer16 = new StringBuffer("  return (");
            stringBuffer16.append(strReplace);
            stringBuffer16.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }");
            emit(stringBuffer16.toString());
            emit("");
            StringBuffer stringBuffer17 = new StringBuffer("public static ");
            stringBuffer17.append(strReplace);
            stringBuffer17.append(" parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer17.toString());
            StringBuffer stringBuffer18 = new StringBuffer("  return (");
            stringBuffer18.append(strReplace);
            stringBuffer18.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }");
            emit(stringBuffer18.toString());
            emit("");
            StringBuffer stringBuffer19 = new StringBuffer("public static ");
            stringBuffer19.append(strReplace);
            stringBuffer19.append(" parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer19.toString());
            StringBuffer stringBuffer20 = new StringBuffer("  return (");
            stringBuffer20.append(strReplace);
            stringBuffer20.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }");
            emit(stringBuffer20.toString());
            emit("");
            StringBuffer stringBuffer21 = new StringBuffer("public static ");
            stringBuffer21.append(strReplace);
            stringBuffer21.append(" parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer21.toString());
            StringBuffer stringBuffer22 = new StringBuffer("  return (");
            stringBuffer22.append(strReplace);
            stringBuffer22.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }");
            emit(stringBuffer22.toString());
            emit("");
            StringBuffer stringBuffer23 = new StringBuffer("public static ");
            stringBuffer23.append(strReplace);
            stringBuffer23.append(" parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer23.toString());
            StringBuffer stringBuffer24 = new StringBuffer("  return (");
            stringBuffer24.append(strReplace);
            stringBuffer24.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }");
            emit(stringBuffer24.toString());
            emit("");
            StringBuffer stringBuffer25 = new StringBuffer("public static ");
            stringBuffer25.append(strReplace);
            stringBuffer25.append(" parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {");
            emit(stringBuffer25.toString());
            StringBuffer stringBuffer26 = new StringBuffer("  return (");
            stringBuffer26.append(strReplace);
            stringBuffer26.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }");
            emit(stringBuffer26.toString());
            emit("");
            StringBuffer stringBuffer27 = new StringBuffer("public static ");
            stringBuffer27.append(strReplace);
            stringBuffer27.append(" parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer27.toString());
            StringBuffer stringBuffer28 = new StringBuffer("  return (");
            stringBuffer28.append(strReplace);
            stringBuffer28.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }");
            emit(stringBuffer28.toString());
            emit("");
            StringBuffer stringBuffer29 = new StringBuffer("public static ");
            stringBuffer29.append(strReplace);
            stringBuffer29.append(" parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer29.toString());
            StringBuffer stringBuffer30 = new StringBuffer("  return (");
            stringBuffer30.append(strReplace);
            stringBuffer30.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }");
            emit(stringBuffer30.toString());
            emit("");
            StringBuffer stringBuffer31 = new StringBuffer("public static ");
            stringBuffer31.append(strReplace);
            stringBuffer31.append(" parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer31.toString());
            StringBuffer stringBuffer32 = new StringBuffer("  return (");
            stringBuffer32.append(strReplace);
            stringBuffer32.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }");
            emit(stringBuffer32.toString());
            emit("");
            StringBuffer stringBuffer33 = new StringBuffer("public static ");
            stringBuffer33.append(strReplace);
            stringBuffer33.append(" parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {");
            emit(stringBuffer33.toString());
            StringBuffer stringBuffer34 = new StringBuffer("  return (");
            stringBuffer34.append(strReplace);
            stringBuffer34.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }");
            emit(stringBuffer34.toString());
            emit("");
            emit("/** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */");
            StringBuffer stringBuffer35 = new StringBuffer("public static ");
            stringBuffer35.append(strReplace);
            stringBuffer35.append(" parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {");
            emit(stringBuffer35.toString());
            StringBuffer stringBuffer36 = new StringBuffer("  return (");
            stringBuffer36.append(strReplace);
            stringBuffer36.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }");
            emit(stringBuffer36.toString());
            emit("");
            emit("/** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */");
            StringBuffer stringBuffer37 = new StringBuffer("public static ");
            stringBuffer37.append(strReplace);
            stringBuffer37.append(" parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {");
            emit(stringBuffer37.toString());
            StringBuffer stringBuffer38 = new StringBuffer("  return (");
            stringBuffer38.append(strReplace);
            stringBuffer38.append(") org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }");
            emit(stringBuffer38.toString());
            emit("");
            emit("/** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */");
            emit("public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {");
            emit("  return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }");
            emit("");
            emit("/** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */");
            emit("public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {");
            emit("  return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }");
            emit("");
        }
        emit("private Factory() { } // No instance of this class allowed");
        outdent();
        emit("}");
    }

    public void printGetterImpls(String str, SchemaProperty schemaProperty, QName qName, boolean z4, String str2, int i10, String str3, String str4, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, String str5, String str6) throws IOException {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        StringBuffer stringBuffer = new StringBuffer("\"");
        stringBuffer.append(qName.getLocalPart());
        stringBuffer.append("\"");
        stringBuffer.append(z4 ? " attribute" : " element");
        String string = stringBuffer.toString();
        boolean z14 = i10 == 0;
        String str26 = (z13 || !z14) ? "org.apache.xmlbeans.SimpleValue" : str4;
        if (z12) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(z11 ? "Gets first " : "Gets the ");
            stringBuffer2.append(string);
            printJavaDoc(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer("public ");
            stringBuffer3.append(str3);
            stringBuffer3.append(" get");
            stringBuffer3.append(str2);
            stringBuffer3.append("()");
            emit(stringBuffer3.toString());
            startBlock();
            emitImplementationPreamble();
            str9 = " get";
            str11 = "public boolean isNil";
            String str27 = str26;
            emitGetTarget(str6, str5, z4, SessionDescription.SUPPORTED_SDP_VERSION, 1, str27);
            if (z4 && (schemaProperty.hasDefault() == 2 || schemaProperty.hasFixed() == 2)) {
                emit("if (target == null)");
                startBlock();
                str24 = str27;
                makeAttributeDefaultValue(str24, schemaProperty, str5);
                endBlock();
            } else {
                str24 = str27;
            }
            emit("if (target == null)");
            startBlock();
            makeMissingValue(i10);
            endBlock();
            printJGetValue(i10, str3);
            emitImplementationPostamble();
            endBlock();
            if (z14) {
                str8 = "public ";
                str10 = " xget";
                str25 = "()";
                str12 = str24;
            } else {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(z11 ? "Gets (as xml) first " : "Gets (as xml) the ");
                stringBuffer4.append(string);
                printJavaDoc(stringBuffer4.toString());
                StringBuffer stringBuffer5 = new StringBuffer("public ");
                stringBuffer5.append(str4);
                stringBuffer5.append(" xget");
                stringBuffer5.append(str2);
                stringBuffer5.append("()");
                emit(stringBuffer5.toString());
                startBlock();
                emitImplementationPreamble();
                str25 = "()";
                str10 = " xget";
                str8 = "public ";
                str12 = str24;
                emitGetTarget(str6, str5, z4, SessionDescription.SUPPORTED_SDP_VERSION, 1, str4);
                if (z4 && (schemaProperty.hasDefault() == 2 || schemaProperty.hasFixed() == 2)) {
                    emit("if (target == null)");
                    startBlock();
                    makeAttributeDefaultValue(str4, schemaProperty, str5);
                    endBlock();
                }
                emit("return target;");
                emitImplementationPostamble();
                endBlock();
            }
            if (z7) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(z11 ? "Tests for nil first " : "Tests for nil ");
                stringBuffer6.append(string);
                printJavaDoc(stringBuffer6.toString());
                StringBuffer stringBuffer7 = new StringBuffer(str11);
                stringBuffer7.append(str2);
                str7 = str25;
                stringBuffer7.append(str7);
                emit(stringBuffer7.toString());
                startBlock();
                emitImplementationPreamble();
                emitGetTarget(str6, str5, z4, SessionDescription.SUPPORTED_SDP_VERSION, 1, str4);
                emit("if (target == null) return false;");
                str13 = "return target.isNil();";
                emit(str13);
                emitImplementationPostamble();
                endBlock();
            } else {
                str13 = "return target.isNil();";
                str7 = str25;
            }
        } else {
            str7 = "()";
            str8 = "public ";
            str9 = " get";
            str10 = " xget";
            str11 = "public boolean isNil";
            str12 = str26;
            str13 = "return target.isNil();";
        }
        if (z10) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(z11 ? "True if has at least one " : "True if has ");
            stringBuffer8.append(string);
            printJavaDoc(stringBuffer8.toString());
            StringBuffer stringBuffer9 = new StringBuffer("public boolean isSet");
            stringBuffer9.append(str2);
            stringBuffer9.append(str7);
            emit(stringBuffer9.toString());
            startBlock();
            emitImplementationPreamble();
            if (z4) {
                StringBuffer stringBuffer10 = new StringBuffer("return get_store().find_attribute_user(");
                stringBuffer10.append(str5);
                stringBuffer10.append(") != null;");
                emit(stringBuffer10.toString());
                str14 = str11;
                str15 = str6;
            } else {
                StringBuffer stringBuffer11 = new StringBuffer("return get_store().count_elements(");
                str14 = str11;
                str15 = str6;
                stringBuffer11.append(str15);
                stringBuffer11.append(") != 0;");
                emit(stringBuffer11.toString());
            }
            emitImplementationPostamble();
            endBlock();
        } else {
            str14 = str11;
            str15 = str6;
        }
        if (z11) {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append(str2);
            stringBuffer12.append(SoapEncSchemaTypeSystem.SOAP_ARRAY);
            String string2 = stringBuffer12.toString();
            if (this._useJava15) {
                str16 = string2;
                str17 = str14;
                str18 = "return get_store().count_elements(";
                str19 = str13;
                printListGetter15Impl(str, string, str2, isJavaPrimitive(i10) ? javaWrappedType(i10) : str3, str4, z14, false);
            } else {
                str16 = string2;
                str17 = str14;
                str18 = "return get_store().count_elements(";
                str19 = str13;
            }
            StringBuffer stringBuffer13 = new StringBuffer("Gets array of all ");
            stringBuffer13.append(string);
            stringBuffer13.append("s");
            printJavaDoc(stringBuffer13.toString());
            String str28 = str8;
            StringBuffer stringBuffer14 = new StringBuffer(str28);
            stringBuffer14.append(str3);
            stringBuffer14.append("[] get");
            String str29 = str16;
            stringBuffer14.append(str29);
            stringBuffer14.append(str7);
            emit(stringBuffer14.toString());
            startBlock();
            emitImplementationPreamble();
            emit("java.util.List targetList = new java.util.ArrayList();");
            StringBuffer stringBuffer15 = new StringBuffer("get_store().find_all_element_users(");
            stringBuffer15.append(str15);
            stringBuffer15.append(", targetList);");
            emit(stringBuffer15.toString());
            printJGetArrayValue(i10, str3);
            emitImplementationPostamble();
            endBlock();
            StringBuffer stringBuffer16 = new StringBuffer("Gets ith ");
            stringBuffer16.append(string);
            printJavaDoc(stringBuffer16.toString());
            StringBuffer stringBuffer17 = new StringBuffer(str28);
            stringBuffer17.append(str3);
            stringBuffer17.append(str9);
            stringBuffer17.append(str29);
            stringBuffer17.append("(int i)");
            emit(stringBuffer17.toString());
            startBlock();
            emitImplementationPreamble();
            emitGetTarget(str6, str5, z4, "i", 4, str12);
            printJGetValue(i10, str3);
            emitImplementationPostamble();
            endBlock();
            if (z14) {
                str20 = str18;
                str21 = "(int i)";
                str22 = str29;
            } else {
                if (this._useJava15) {
                    str20 = str18;
                    str23 = "s";
                    printListGetter15Impl(str, string, str2, str4, str4, z14, true);
                } else {
                    str20 = str18;
                    str23 = "s";
                }
                StringBuffer stringBuffer18 = new StringBuffer("Gets (as xml) array of all ");
                stringBuffer18.append(string);
                stringBuffer18.append(str23);
                printJavaDoc(stringBuffer18.toString());
                StringBuffer stringBuffer19 = new StringBuffer(str28);
                stringBuffer19.append(str4);
                stringBuffer19.append("[] xget");
                str22 = str29;
                stringBuffer19.append(str22);
                stringBuffer19.append(str7);
                emit(stringBuffer19.toString());
                startBlock();
                emitImplementationPreamble();
                emit("java.util.List targetList = new java.util.ArrayList();");
                StringBuffer stringBuffer20 = new StringBuffer("get_store().find_all_element_users(");
                stringBuffer20.append(str15);
                stringBuffer20.append(", targetList);");
                emit(stringBuffer20.toString());
                StringBuffer stringBuffer21 = new StringBuffer();
                stringBuffer21.append(str4);
                stringBuffer21.append("[] result = new ");
                stringBuffer21.append(str4);
                stringBuffer21.append("[targetList.size()];");
                emit(stringBuffer21.toString());
                emit("targetList.toArray(result);");
                emit("return result;");
                emitImplementationPostamble();
                endBlock();
                StringBuffer stringBuffer22 = new StringBuffer("Gets (as xml) ith ");
                stringBuffer22.append(string);
                printJavaDoc(stringBuffer22.toString());
                StringBuffer stringBuffer23 = new StringBuffer(str28);
                stringBuffer23.append(str4);
                stringBuffer23.append(str10);
                stringBuffer23.append(str22);
                str21 = "(int i)";
                stringBuffer23.append(str21);
                emit(stringBuffer23.toString());
                startBlock();
                emitImplementationPreamble();
                emitGetTarget(str6, str5, z4, "i", 4, str4);
                StringBuffer stringBuffer24 = new StringBuffer("return (");
                stringBuffer24.append(str4);
                stringBuffer24.append(")target;");
                emit(stringBuffer24.toString());
                emitImplementationPostamble();
                endBlock();
            }
            if (z7) {
                StringBuffer stringBuffer25 = new StringBuffer("Tests for nil ith ");
                stringBuffer25.append(string);
                printJavaDoc(stringBuffer25.toString());
                StringBuffer stringBuffer26 = new StringBuffer(str17);
                stringBuffer26.append(str22);
                stringBuffer26.append(str21);
                emit(stringBuffer26.toString());
                startBlock();
                emitImplementationPreamble();
                emitGetTarget(str6, str5, z4, "i", 4, str4);
                emit(str19);
                emitImplementationPostamble();
                endBlock();
            }
            StringBuffer stringBuffer27 = new StringBuffer("Returns number of ");
            stringBuffer27.append(string);
            printJavaDoc(stringBuffer27.toString());
            StringBuffer stringBuffer28 = new StringBuffer("public int sizeOf");
            stringBuffer28.append(str22);
            stringBuffer28.append(str7);
            emit(stringBuffer28.toString());
            startBlock();
            emitImplementationPreamble();
            StringBuffer stringBuffer29 = new StringBuffer(str20);
            stringBuffer29.append(str15);
            stringBuffer29.append(");");
            emit(stringBuffer29.toString());
            emitImplementationPostamble();
            endBlock();
        }
    }

    public void printInnerType(SchemaType schemaType, SchemaTypeSystem schemaTypeSystem) throws IOException {
        emit("");
        printInnerTypeJavaDoc(schemaType);
        startInterface(schemaType);
        printStaticTypeDeclaration(schemaType, schemaTypeSystem);
        if (!schemaType.isSimpleType()) {
            for (SchemaProperty schemaProperty : getDerivedProperties(schemaType)) {
                printPropertyGetters(schemaProperty.getName(), schemaProperty.isAttribute(), schemaProperty.getJavaPropertyName(), schemaProperty.getJavaTypeCode(), javaTypeForProperty(schemaProperty), xmlTypeForProperty(schemaProperty), schemaProperty.hasNillable() != 0, schemaProperty.extendsJavaOption(), schemaProperty.extendsJavaArray(), schemaProperty.extendsJavaSingleton());
                if (!schemaProperty.isReadOnly()) {
                    printPropertySetters(schemaProperty.getName(), schemaProperty.isAttribute(), schemaProperty.getJavaPropertyName(), schemaProperty.getJavaTypeCode(), javaTypeForProperty(schemaProperty), xmlTypeForProperty(schemaProperty), schemaProperty.hasNillable() != 0, schemaProperty.extendsJavaOption(), schemaProperty.extendsJavaArray(), schemaProperty.extendsJavaSingleton());
                }
            }
        } else if (schemaType.hasStringEnumValues()) {
            printStringEnumeration(schemaType);
        }
        printNestedInnerTypes(schemaType, schemaTypeSystem);
        printFactory(schemaType);
        endBlock();
    }

    public void printInnerTypeImpl(SchemaType schemaType, SchemaTypeSystem schemaTypeSystem, boolean z4) throws IOException {
        SchemaProperty[] derivedProperties;
        Map map;
        SchemaTypeCodePrinter schemaTypeCodePrinter = this;
        String shortJavaImplName = schemaType.getShortJavaImplName();
        printInnerTypeJavaDoc(schemaType);
        schemaTypeCodePrinter.startClass(schemaType, z4);
        schemaTypeCodePrinter.printConstructor(schemaType, shortJavaImplName);
        printExtensionImplMethods(schemaType);
        if (!schemaType.isSimpleType()) {
            if (schemaType.getContentType() == 2) {
                ArrayList arrayList = null;
                for (SchemaType baseType = schemaType.getBaseType(); !baseType.isSimpleType() && !baseType.isBuiltinType(); baseType = baseType.getBaseType()) {
                    SchemaProperty[] derivedProperties2 = baseType.getDerivedProperties();
                    for (int i10 = 0; i10 < derivedProperties2.length; i10++) {
                        if (!derivedProperties2[i10].isAttribute() || schemaType.getAttributeProperty(derivedProperties2[i10].getName()) == null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(derivedProperties2[i10]);
                        }
                    }
                }
                derivedProperties = schemaType.getProperties();
                if (arrayList != null) {
                    for (SchemaProperty schemaProperty : derivedProperties) {
                        arrayList.add(schemaProperty);
                    }
                    derivedProperties = (SchemaProperty[]) arrayList.toArray(new SchemaProperty[arrayList.size()]);
                }
            } else {
                derivedProperties = getDerivedProperties(schemaType);
            }
            SchemaProperty[] schemaPropertyArr = derivedProperties;
            Map mapPrintStaticFields = schemaTypeCodePrinter.printStaticFields(schemaPropertyArr);
            int i11 = 0;
            while (i11 < schemaPropertyArr.length) {
                SchemaProperty schemaProperty2 = schemaPropertyArr[i11];
                QName name = schemaProperty2.getName();
                String strXmlTypeForProperty = schemaTypeCodePrinter.xmlTypeForProperty(schemaProperty2);
                int i12 = i11;
                Map map2 = mapPrintStaticFields;
                SchemaProperty[] schemaPropertyArr2 = schemaPropertyArr;
                String str = shortJavaImplName;
                printGetterImpls(shortJavaImplName, schemaProperty2, name, schemaProperty2.isAttribute(), schemaProperty2.getJavaPropertyName(), schemaProperty2.getJavaTypeCode(), schemaTypeCodePrinter.javaTypeForProperty(schemaProperty2), strXmlTypeForProperty, schemaProperty2.hasNillable() != 0, schemaProperty2.extendsJavaOption(), schemaProperty2.extendsJavaArray(), schemaProperty2.extendsJavaSingleton(), xmlTypeForPropertyIsUnion(schemaProperty2), schemaTypeCodePrinter.getIdentifier(mapPrintStaticFields, name), schemaTypeCodePrinter.getSetIdentifier(mapPrintStaticFields, name));
                if (schemaProperty2.isReadOnly()) {
                    schemaTypeCodePrinter = this;
                    map = map2;
                } else {
                    schemaTypeCodePrinter = this;
                    map = map2;
                    printSetterImpls(name, schemaProperty2.isAttribute(), schemaProperty2.getJavaPropertyName(), schemaProperty2.getJavaTypeCode(), schemaTypeCodePrinter.javaTypeForProperty(schemaProperty2), strXmlTypeForProperty, schemaProperty2.hasNillable() != 0, schemaProperty2.extendsJavaOption(), schemaProperty2.extendsJavaArray(), schemaProperty2.extendsJavaSingleton(), xmlTypeForPropertyIsUnion(schemaProperty2), schemaTypeCodePrinter.getIdentifier(map2, name), schemaTypeCodePrinter.getSetIdentifier(map2, name), schemaType);
                }
                i11 = i12 + 1;
                mapPrintStaticFields = map;
                schemaPropertyArr = schemaPropertyArr2;
                shortJavaImplName = str;
            }
        }
        printNestedTypeImpls(schemaType, schemaTypeSystem);
        endBlock();
    }

    public void printInnerTypeJavaDoc(SchemaType schemaType) throws IOException {
        QName name = schemaType.getName();
        if (name == null) {
            if (schemaType.isDocumentType()) {
                name = schemaType.getDocumentElementName();
            } else if (schemaType.isAttributeType()) {
                name = schemaType.getAttributeTypeAttributeName();
            } else if (schemaType.getContainerField() != null) {
                name = schemaType.getContainerField().getName();
            }
        }
        emit("/**");
        if (schemaType.isDocumentType()) {
            StringBuffer stringBuffer = new StringBuffer(" * A document containing one ");
            stringBuffer.append(prettyQName(name));
            stringBuffer.append(" element.");
            emit(stringBuffer.toString());
        } else if (schemaType.isAttributeType()) {
            StringBuffer stringBuffer2 = new StringBuffer(" * A document containing one ");
            stringBuffer2.append(prettyQName(name));
            stringBuffer2.append(" attribute.");
            emit(stringBuffer2.toString());
        } else if (name != null) {
            StringBuffer stringBuffer3 = new StringBuffer(" * An XML ");
            stringBuffer3.append(prettyQName(name));
            stringBuffer3.append(".");
            emit(stringBuffer3.toString());
        } else {
            emit(" * An anonymous inner XML type.");
        }
        emit(" *");
        int simpleVariety = schemaType.getSimpleVariety();
        if (simpleVariety == 0) {
            emit(" * This is a complex type.");
        } else if (simpleVariety == 1) {
            StringBuffer stringBuffer4 = new StringBuffer(" * This is an atomic type that is a restriction of ");
            stringBuffer4.append(getFullJavaName(schemaType));
            stringBuffer4.append(".");
            emit(stringBuffer4.toString());
        } else if (simpleVariety == 2) {
            emit(" * This is a union type. Instances are of one of the following types:");
            for (SchemaType schemaType2 : schemaType.getUnionConstituentTypes()) {
                StringBuffer stringBuffer5 = new StringBuffer(" *     ");
                stringBuffer5.append(schemaType2.getFullJavaName());
                emit(stringBuffer5.toString());
            }
        } else if (simpleVariety == 3) {
            StringBuffer stringBuffer6 = new StringBuffer(" * This is a list type whose items are ");
            stringBuffer6.append(schemaType.getListItemType().getFullJavaName());
            stringBuffer6.append(".");
            emit(stringBuffer6.toString());
        }
        emit(" */");
    }

    public void printInterfaceMethodDecl(InterfaceExtension.MethodSignature methodSignature) throws IOException {
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("public ");
        stringBuffer.append(methodSignature.getReturnType());
        stringBuffer.append(" ");
        stringBuffer.append(methodSignature.getName());
        stringBuffer.append("(");
        String[] parameterTypes = methodSignature.getParameterTypes();
        int i10 = 0;
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            if (i11 != 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(parameterTypes[i11]);
            stringBuffer.append(" p");
            stringBuffer.append(i11);
        }
        stringBuffer.append(")");
        String[] exceptionTypes = methodSignature.getExceptionTypes();
        while (i10 < exceptionTypes.length) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(i10 == 0 ? " throws " : ", ");
            stringBuffer2.append(exceptionTypes[i10]);
            stringBuffer.append(stringBuffer2.toString());
            i10++;
        }
        emit(stringBuffer.toString());
    }

    public void printInterfaceMethodImpl(String str, InterfaceExtension.MethodSignature methodSignature) throws IOException {
        StringBuffer stringBuffer = new StringBuffer(60);
        if (!methodSignature.getReturnType().equals("void")) {
            stringBuffer.append("return ");
        }
        stringBuffer.append(str);
        stringBuffer.append(".");
        stringBuffer.append(methodSignature.getName());
        stringBuffer.append("(this");
        String[] parameterTypes = methodSignature.getParameterTypes();
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            StringBuffer stringBuffer2 = new StringBuffer(", p");
            stringBuffer2.append(i10);
            stringBuffer.append(stringBuffer2.toString());
        }
        stringBuffer.append(");");
        emit(stringBuffer.toString());
    }

    public void printJGetArrayValue(int i10, String str) throws IOException {
        switch (i10) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("[] result = new ");
                stringBuffer.append(str);
                stringBuffer.append("[targetList.size()];");
                emit(stringBuffer.toString());
                emit("targetList.toArray(result);");
                break;
            case 1:
                emit("boolean[] result = new boolean[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBooleanValue();");
                break;
            case 2:
                emit("float[] result = new float[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getFloatValue();");
                break;
            case 3:
                emit("double[] result = new double[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getDoubleValue();");
                break;
            case 4:
                emit("byte[] result = new byte[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getByteValue();");
                break;
            case 5:
                emit("short[] result = new short[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getShortValue();");
                break;
            case 6:
                emit("int[] result = new int[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getIntValue();");
                break;
            case 7:
                emit("long[] result = new long[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getLongValue();");
                break;
            case 8:
                emit("java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();");
                break;
            case 9:
                emit("java.math.BigInteger[] result = new java.math.BigInteger[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigIntegerValue();");
                break;
            case 10:
                emit("java.lang.String[] result = new java.lang.String[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();");
                break;
            case 11:
                emit("byte[][] result = new byte[targetList.size()][];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getByteArrayValue();");
                break;
            case 12:
                emit("org.apache.xmlbeans.GDate[] result = new org.apache.xmlbeans.GDate[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getGDateValue();");
                break;
            case 13:
                emit("org.apache.xmlbeans.GDuration[] result = new org.apache.xmlbeans.GDuration[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getGDurationValue();");
                break;
            case 14:
                emit("java.util.Date[] result = new java.util.Date[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getDateValue();");
                break;
            case 15:
                emit("javax.xml.namespace.QName[] result = new javax.xml.namespace.QName[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getQNameValue();");
                break;
            case 16:
                emit("java.util.List[] result = new java.util.List[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getListValue();");
                break;
            case 17:
                emit("java.util.Calendar[] result = new java.util.Calendar[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getCalendarValue();");
                break;
            case 18:
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(str);
                stringBuffer2.append("[] result = new ");
                stringBuffer2.append(str);
                stringBuffer2.append("[targetList.size()];");
                emit(stringBuffer2.toString());
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                StringBuffer stringBuffer3 = new StringBuffer("    result[i] = (");
                stringBuffer3.append(str);
                stringBuffer3.append(")((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getEnumValue();");
                emit(stringBuffer3.toString());
                break;
            case 19:
                emit("java.lang.Object[] result = new java.lang.Object[targetList.size()];");
                emit("for (int i = 0, len = targetList.size() ; i < len ; i++)");
                emit("    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getObjectValue();");
                break;
        }
        emit("return result;");
    }

    public void printJGetValue(int i10, String str) throws IOException {
        switch (i10) {
            case 0:
                emit("return target;");
                break;
            case 1:
                emit("return target.getBooleanValue();");
                break;
            case 2:
                emit("return target.getFloatValue();");
                break;
            case 3:
                emit("return target.getDoubleValue();");
                break;
            case 4:
                emit("return target.getByteValue();");
                break;
            case 5:
                emit("return target.getShortValue();");
                break;
            case 6:
                emit("return target.getIntValue();");
                break;
            case 7:
                emit("return target.getLongValue();");
                break;
            case 8:
                emit("return target.getBigDecimalValue();");
                break;
            case 9:
                emit("return target.getBigIntegerValue();");
                break;
            case 10:
                emit("return target.getStringValue();");
                break;
            case 11:
                emit("return target.getByteArrayValue();");
                break;
            case 12:
                emit("return target.getGDateValue();");
                break;
            case 13:
                emit("return target.getGDurationValue();");
                break;
            case 14:
                emit("return target.getDateValue();");
                break;
            case 15:
                emit("return target.getQNameValue();");
                break;
            case 16:
                emit("return target.getListValue();");
                break;
            case 17:
                emit("return target.getCalendarValue();");
                break;
            case 18:
                StringBuffer stringBuffer = new StringBuffer("return (");
                stringBuffer.append(str);
                stringBuffer.append(")target.getEnumValue();");
                emit(stringBuffer.toString());
                break;
            case 19:
                emit("return target.getObjectValue();");
                break;
        }
    }

    public void printJavaDoc(String str) throws IOException {
        emit("");
        emit("/**");
        StringBuffer stringBuffer = new StringBuffer(" * ");
        stringBuffer.append(str);
        emit(stringBuffer.toString());
        emit(" */");
    }

    public void printListGetter15Impl(String str, String str2, String str3, String str4, String str5, boolean z4, boolean z7) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str3);
        stringBuffer.append(SoapEncSchemaTypeSystem.SOAP_ARRAY);
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(str3);
        stringBuffer2.append("List");
        String string2 = stringBuffer2.toString();
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(str);
        stringBuffer3.append(".this.");
        String string3 = stringBuffer3.toString();
        String strConcat = (z7 ? "x" : "").concat("get");
        String strConcat2 = (z7 ? "x" : "").concat("set");
        StringBuffer stringBuffer4 = new StringBuffer("Gets ");
        stringBuffer4.append(z7 ? "(as xml) " : "");
        stringBuffer4.append("a List of ");
        stringBuffer4.append(str2);
        stringBuffer4.append("s");
        printJavaDoc(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer("public java.util.List<");
        stringBuffer5.append(str4);
        stringBuffer5.append("> ");
        stringBuffer5.append(strConcat);
        stringBuffer5.append(string2);
        stringBuffer5.append("()");
        emit(stringBuffer5.toString());
        startBlock();
        emit(A.f("final class ", string2, " extends java.util.AbstractList<", str4, ">"));
        startBlock();
        StringBuffer stringBuffer6 = new StringBuffer("public ");
        stringBuffer6.append(str4);
        stringBuffer6.append(" get(int i)");
        emit(stringBuffer6.toString());
        emit(A.f("    { return ", string3, strConcat, string, "(i); }"));
        emit("");
        StringBuffer stringBuffer7 = new StringBuffer("public ");
        stringBuffer7.append(str4);
        stringBuffer7.append(" set(int i, ");
        stringBuffer7.append(str4);
        stringBuffer7.append(" o)");
        emit(stringBuffer7.toString());
        startBlock();
        StringBuffer stringBuffer8 = new StringBuffer();
        C0644w3.m(stringBuffer8, str4, " old = ", string3, strConcat);
        stringBuffer8.append(string);
        stringBuffer8.append("(i);");
        emit(stringBuffer8.toString());
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append(string3);
        stringBuffer9.append(strConcat2);
        stringBuffer9.append(string);
        stringBuffer9.append("(i, o);");
        emit(stringBuffer9.toString());
        emit("return old;");
        endBlock();
        emit("");
        StringBuffer stringBuffer10 = new StringBuffer("public void add(int i, ");
        stringBuffer10.append(str4);
        stringBuffer10.append(" o)");
        emit(stringBuffer10.toString());
        if (z4 || z7) {
            emit(A.f("    { ", string3, "insertNew", str3, "(i).set(o); }"));
        } else {
            emit(A.f("    { ", string3, "insert", str3, "(i, o); }"));
        }
        emit("");
        StringBuffer stringBuffer11 = new StringBuffer("public ");
        stringBuffer11.append(str4);
        stringBuffer11.append(" remove(int i)");
        emit(stringBuffer11.toString());
        startBlock();
        StringBuffer stringBuffer12 = new StringBuffer();
        C0644w3.m(stringBuffer12, str4, " old = ", string3, strConcat);
        stringBuffer12.append(string);
        stringBuffer12.append("(i);");
        emit(stringBuffer12.toString());
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append(string3);
        stringBuffer13.append("remove");
        stringBuffer13.append(str3);
        stringBuffer13.append("(i);");
        emit(stringBuffer13.toString());
        emit("return old;");
        endBlock();
        emit("");
        emit("public int size()");
        StringBuffer stringBuffer14 = new StringBuffer("    { return ");
        stringBuffer14.append(string3);
        stringBuffer14.append("sizeOf");
        stringBuffer14.append(string);
        stringBuffer14.append("(); }");
        emit(stringBuffer14.toString());
        emit("");
        endBlock();
        emit("");
        emitImplementationPreamble();
        StringBuffer stringBuffer15 = new StringBuffer("return new ");
        stringBuffer15.append(string2);
        stringBuffer15.append("();");
        emit(stringBuffer15.toString());
        emitImplementationPostamble();
        endBlock();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.SchemaCodePrinter
    public void printLoader(Writer writer, SchemaTypeSystem schemaTypeSystem) throws IOException {
    }

    public void printNestedInnerTypes(SchemaType schemaType, SchemaTypeSystem schemaTypeSystem) throws IOException {
        boolean z4 = schemaType.getName() != null && schemaType.getName().equals(schemaType.getBaseType().getName());
        while (schemaType != null) {
            SchemaType[] anonymousTypes = schemaType.getAnonymousTypes();
            for (int i10 = 0; i10 < anonymousTypes.length; i10++) {
                if (anonymousTypes[i10].isSkippedAnonymousType()) {
                    printNestedInnerTypes(anonymousTypes[i10], schemaTypeSystem);
                } else {
                    printInnerType(anonymousTypes[i10], schemaTypeSystem);
                }
            }
            if (!z4) {
                return;
            }
            if (schemaType.getDerivationType() != 2 && !schemaType.isSimpleType()) {
                return;
            } else {
                schemaType = schemaType.getBaseType();
            }
        }
    }

    public void printNestedTypeImpls(SchemaType schemaType, SchemaTypeSystem schemaTypeSystem) throws IOException {
        boolean z4 = schemaType.getName() != null && schemaType.getName().equals(schemaType.getBaseType().getName());
        while (schemaType != null) {
            SchemaType[] anonymousTypes = schemaType.getAnonymousTypes();
            for (int i10 = 0; i10 < anonymousTypes.length; i10++) {
                if (anonymousTypes[i10].isSkippedAnonymousType()) {
                    printNestedTypeImpls(anonymousTypes[i10], schemaTypeSystem);
                } else {
                    printInnerTypeImpl(anonymousTypes[i10], schemaTypeSystem, true);
                }
            }
            if (!z4) {
                return;
            }
            if (schemaType.getDerivationType() != 2 && !schemaType.isSimpleType()) {
                return;
            } else {
                schemaType = schemaType.getBaseType();
            }
        }
    }

    public void printPackage(SchemaType schemaType, boolean z4) throws IOException {
        String fullJavaName = z4 ? schemaType.getFullJavaName() : schemaType.getFullJavaImplName();
        int iLastIndexOf = fullJavaName.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return;
        }
        String strSubstring = fullJavaName.substring(0, iLastIndexOf);
        StringBuffer stringBuffer = new StringBuffer("package ");
        stringBuffer.append(strSubstring);
        stringBuffer.append(";");
        emit(stringBuffer.toString());
    }

    public void printPropertyGetters(QName qName, boolean z4, String str, int i10, String str2, String str3, boolean z7, boolean z10, boolean z11, boolean z12) throws IOException {
        String str4;
        String str5;
        StringBuffer stringBuffer = new StringBuffer("\"");
        stringBuffer.append(qName.getLocalPart());
        stringBuffer.append("\"");
        stringBuffer.append(z4 ? " attribute" : " element");
        String string = stringBuffer.toString();
        boolean z13 = i10 == 0;
        if (z12) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(z11 ? "Gets first " : "Gets the ");
            stringBuffer2.append(string);
            printJavaDoc(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str2);
            stringBuffer3.append(" get");
            stringBuffer3.append(str);
            stringBuffer3.append("();");
            emit(stringBuffer3.toString());
            if (!z13) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(z11 ? "Gets (as xml) first " : "Gets (as xml) the ");
                stringBuffer4.append(string);
                printJavaDoc(stringBuffer4.toString());
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(str3);
                stringBuffer5.append(" xget");
                stringBuffer5.append(str);
                stringBuffer5.append("();");
                emit(stringBuffer5.toString());
            }
            if (z7) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(z11 ? "Tests for nil first " : "Tests for nil ");
                stringBuffer6.append(string);
                printJavaDoc(stringBuffer6.toString());
                StringBuffer stringBuffer7 = new StringBuffer("boolean isNil");
                stringBuffer7.append(str);
                stringBuffer7.append("();");
                emit(stringBuffer7.toString());
            }
        }
        if (z10) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(z11 ? "True if has at least one " : "True if has ");
            stringBuffer8.append(string);
            printJavaDoc(stringBuffer8.toString());
            StringBuffer stringBuffer9 = new StringBuffer("boolean isSet");
            stringBuffer9.append(str);
            stringBuffer9.append("();");
            emit(stringBuffer9.toString());
        }
        if (z11) {
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append(str);
            stringBuffer10.append(SoapEncSchemaTypeSystem.SOAP_ARRAY);
            String string2 = stringBuffer10.toString();
            if (this._useJava15) {
                String strJavaWrappedType = isJavaPrimitive(i10) ? javaWrappedType(i10) : str2;
                str4 = "boolean isNil";
                StringBuffer stringBuffer11 = new StringBuffer("Gets a List of ");
                stringBuffer11.append(string);
                stringBuffer11.append("s");
                printJavaDoc(stringBuffer11.toString());
                StringBuffer stringBuffer12 = new StringBuffer("java.util.List<");
                stringBuffer12.append(strJavaWrappedType);
                stringBuffer12.append("> get");
                stringBuffer12.append(str);
                stringBuffer12.append("List();");
                emit(stringBuffer12.toString());
            } else {
                str4 = "boolean isNil";
            }
            if (this._useJava15) {
                emit("");
                emit("/**");
                str5 = "/**";
                StringBuffer stringBuffer13 = new StringBuffer(" * Gets array of all ");
                stringBuffer13.append(string);
                stringBuffer13.append("s");
                emit(stringBuffer13.toString());
                emit(" * @deprecated");
                emit(" */");
            } else {
                str5 = "/**";
                StringBuffer stringBuffer14 = new StringBuffer("Gets array of all ");
                stringBuffer14.append(string);
                stringBuffer14.append("s");
                printJavaDoc(stringBuffer14.toString());
            }
            StringBuffer stringBuffer15 = new StringBuffer();
            stringBuffer15.append(str2);
            stringBuffer15.append("[] get");
            stringBuffer15.append(string2);
            stringBuffer15.append("();");
            emit(stringBuffer15.toString());
            StringBuffer stringBuffer16 = new StringBuffer("Gets ith ");
            stringBuffer16.append(string);
            printJavaDoc(stringBuffer16.toString());
            StringBuffer stringBuffer17 = new StringBuffer();
            stringBuffer17.append(str2);
            stringBuffer17.append(" get");
            stringBuffer17.append(string2);
            stringBuffer17.append("(int i);");
            emit(stringBuffer17.toString());
            if (!z13) {
                if (this._useJava15) {
                    StringBuffer stringBuffer18 = new StringBuffer("Gets (as xml) a List of ");
                    stringBuffer18.append(string);
                    stringBuffer18.append("s");
                    printJavaDoc(stringBuffer18.toString());
                    StringBuffer stringBuffer19 = new StringBuffer("java.util.List<");
                    stringBuffer19.append(str3);
                    stringBuffer19.append("> xget");
                    stringBuffer19.append(str);
                    stringBuffer19.append("List();");
                    emit(stringBuffer19.toString());
                }
                if (this._useJava15) {
                    emit("");
                    emit(str5);
                    StringBuffer stringBuffer20 = new StringBuffer(" * Gets (as xml) array of all ");
                    stringBuffer20.append(string);
                    stringBuffer20.append("s");
                    emit(stringBuffer20.toString());
                    emit(" * @deprecated");
                    emit(" */");
                } else {
                    StringBuffer stringBuffer21 = new StringBuffer("Gets (as xml) array of all ");
                    stringBuffer21.append(string);
                    stringBuffer21.append("s");
                    printJavaDoc(stringBuffer21.toString());
                }
                StringBuffer stringBuffer22 = new StringBuffer();
                stringBuffer22.append(str3);
                stringBuffer22.append("[] xget");
                stringBuffer22.append(string2);
                stringBuffer22.append("();");
                emit(stringBuffer22.toString());
                StringBuffer stringBuffer23 = new StringBuffer("Gets (as xml) ith ");
                stringBuffer23.append(string);
                printJavaDoc(stringBuffer23.toString());
                StringBuffer stringBuffer24 = new StringBuffer();
                stringBuffer24.append(str3);
                stringBuffer24.append(" xget");
                stringBuffer24.append(string2);
                stringBuffer24.append("(int i);");
                emit(stringBuffer24.toString());
            }
            if (z7) {
                StringBuffer stringBuffer25 = new StringBuffer("Tests for nil ith ");
                stringBuffer25.append(string);
                printJavaDoc(stringBuffer25.toString());
                StringBuffer stringBuffer26 = new StringBuffer(str4);
                stringBuffer26.append(string2);
                stringBuffer26.append("(int i);");
                emit(stringBuffer26.toString());
            }
            StringBuffer stringBuffer27 = new StringBuffer("Returns number of ");
            stringBuffer27.append(string);
            printJavaDoc(stringBuffer27.toString());
            StringBuffer stringBuffer28 = new StringBuffer("int sizeOf");
            stringBuffer28.append(string2);
            stringBuffer28.append("();");
            emit(stringBuffer28.toString());
        }
    }

    public void printPropertySetters(QName qName, boolean z4, String str, int i10, String str2, String str3, boolean z7, boolean z10, boolean z11, boolean z12) throws IOException {
        String str4;
        String str5;
        String str6;
        String strNonJavaKeyword = NameUtil.nonJavaKeyword(NameUtil.lowerCamelCase(str));
        if (strNonJavaKeyword.equals("i")) {
            strNonJavaKeyword = "iValue";
        }
        boolean z13 = i10 == 0;
        StringBuffer stringBuffer = new StringBuffer("\"");
        stringBuffer.append(qName.getLocalPart());
        stringBuffer.append("\"");
        stringBuffer.append(z4 ? " attribute" : " element");
        String string = stringBuffer.toString();
        if (z12) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(z11 ? "Sets first " : "Sets the ");
            stringBuffer2.append(string);
            printJavaDoc(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer("void set");
            C0644w3.m(stringBuffer3, str, "(", str2, " ");
            stringBuffer3.append(strNonJavaKeyword);
            stringBuffer3.append(");");
            emit(stringBuffer3.toString());
            if (!z13) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(z11 ? "Sets (as xml) first " : "Sets (as xml) the ");
                stringBuffer4.append(string);
                printJavaDoc(stringBuffer4.toString());
                StringBuffer stringBuffer5 = new StringBuffer("void xset");
                C0644w3.m(stringBuffer5, str, "(", str3, " ");
                stringBuffer5.append(strNonJavaKeyword);
                stringBuffer5.append(");");
                emit(stringBuffer5.toString());
            }
            if (z13 && !z11) {
                StringBuffer stringBuffer6 = new StringBuffer("Appends and returns a new empty ");
                stringBuffer6.append(string);
                printJavaDoc(stringBuffer6.toString());
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append(str3);
                stringBuffer7.append(" addNew");
                stringBuffer7.append(str);
                stringBuffer7.append("();");
                emit(stringBuffer7.toString());
            }
            if (z7) {
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append(z11 ? "Nils the first " : "Nils the ");
                stringBuffer8.append(string);
                printJavaDoc(stringBuffer8.toString());
                str4 = "void setNil";
                StringBuffer stringBuffer9 = new StringBuffer(str4);
                stringBuffer9.append(str);
                stringBuffer9.append("();");
                emit(stringBuffer9.toString());
            } else {
                str4 = "void setNil";
            }
        } else {
            str4 = "void setNil";
        }
        if (z10) {
            StringBuffer stringBuffer10 = new StringBuffer();
            str5 = " addNew";
            stringBuffer10.append(z11 ? "Removes first " : "Unsets the ");
            stringBuffer10.append(string);
            printJavaDoc(stringBuffer10.toString());
            StringBuffer stringBuffer11 = new StringBuffer("void unset");
            stringBuffer11.append(str);
            stringBuffer11.append("();");
            emit(stringBuffer11.toString());
        } else {
            str5 = " addNew";
        }
        if (z11) {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append(str);
            stringBuffer12.append(SoapEncSchemaTypeSystem.SOAP_ARRAY);
            String string2 = stringBuffer12.toString();
            StringBuffer stringBuffer13 = new StringBuffer("Sets array of all ");
            stringBuffer13.append(string);
            printJavaDoc(stringBuffer13.toString());
            StringBuffer stringBuffer14 = new StringBuffer("void set");
            stringBuffer14.append(string2);
            C0644w3.m(stringBuffer14, "(", str2, "[] ", strNonJavaKeyword);
            stringBuffer14.append("Array);");
            emit(stringBuffer14.toString());
            String str7 = str4;
            StringBuffer stringBuffer15 = new StringBuffer("Sets ith ");
            stringBuffer15.append(string);
            printJavaDoc(stringBuffer15.toString());
            StringBuffer stringBuffer16 = new StringBuffer("void set");
            stringBuffer16.append(string2);
            stringBuffer16.append("(int i, ");
            stringBuffer16.append(str2);
            stringBuffer16.append(" ");
            stringBuffer16.append(strNonJavaKeyword);
            stringBuffer16.append(");");
            emit(stringBuffer16.toString());
            if (!z13) {
                StringBuffer stringBuffer17 = new StringBuffer("Sets (as xml) array of all ");
                stringBuffer17.append(string);
                printJavaDoc(stringBuffer17.toString());
                StringBuffer stringBuffer18 = new StringBuffer("void xset");
                stringBuffer18.append(string2);
                C0644w3.m(stringBuffer18, "(", str3, "[] ", strNonJavaKeyword);
                stringBuffer18.append("Array);");
                emit(stringBuffer18.toString());
                StringBuffer stringBuffer19 = new StringBuffer("Sets (as xml) ith ");
                stringBuffer19.append(string);
                printJavaDoc(stringBuffer19.toString());
                StringBuffer stringBuffer20 = new StringBuffer("void xset");
                stringBuffer20.append(string2);
                stringBuffer20.append("(int i, ");
                stringBuffer20.append(str3);
                stringBuffer20.append(" ");
                stringBuffer20.append(strNonJavaKeyword);
                stringBuffer20.append(");");
                emit(stringBuffer20.toString());
            }
            if (z7) {
                StringBuffer stringBuffer21 = new StringBuffer("Nils the ith ");
                stringBuffer21.append(string);
                printJavaDoc(stringBuffer21.toString());
                StringBuffer stringBuffer22 = new StringBuffer(str7);
                stringBuffer22.append(string2);
                stringBuffer22.append("(int i);");
                emit(stringBuffer22.toString());
            }
            if (z13) {
                str6 = str;
            } else {
                StringBuffer stringBuffer23 = new StringBuffer("Inserts the value as the ith ");
                stringBuffer23.append(string);
                printJavaDoc(stringBuffer23.toString());
                StringBuffer stringBuffer24 = new StringBuffer("void insert");
                str6 = str;
                stringBuffer24.append(str6);
                C0644w3.m(stringBuffer24, "(int i, ", str2, " ", strNonJavaKeyword);
                stringBuffer24.append(");");
                emit(stringBuffer24.toString());
                StringBuffer stringBuffer25 = new StringBuffer("Appends the value as the last ");
                stringBuffer25.append(string);
                printJavaDoc(stringBuffer25.toString());
                StringBuffer stringBuffer26 = new StringBuffer("void add");
                stringBuffer26.append(str6);
                stringBuffer26.append("(");
                stringBuffer26.append(str2);
                stringBuffer26.append(" ");
                stringBuffer26.append(strNonJavaKeyword);
                stringBuffer26.append(");");
                emit(stringBuffer26.toString());
            }
            StringBuffer stringBuffer27 = new StringBuffer("Inserts and returns a new empty value (as xml) as the ith ");
            stringBuffer27.append(string);
            printJavaDoc(stringBuffer27.toString());
            StringBuffer stringBuffer28 = new StringBuffer();
            stringBuffer28.append(str3);
            stringBuffer28.append(" insertNew");
            stringBuffer28.append(str6);
            stringBuffer28.append("(int i);");
            emit(stringBuffer28.toString());
            StringBuffer stringBuffer29 = new StringBuffer("Appends and returns a new empty value (as xml) as the last ");
            stringBuffer29.append(string);
            printJavaDoc(stringBuffer29.toString());
            StringBuffer stringBuffer30 = new StringBuffer();
            stringBuffer30.append(str3);
            stringBuffer30.append(str5);
            stringBuffer30.append(str6);
            stringBuffer30.append("();");
            emit(stringBuffer30.toString());
            StringBuffer stringBuffer31 = new StringBuffer("Removes the ith ");
            stringBuffer31.append(string);
            printJavaDoc(stringBuffer31.toString());
            StringBuffer stringBuffer32 = new StringBuffer("void remove");
            stringBuffer32.append(str6);
            stringBuffer32.append("(int i);");
            emit(stringBuffer32.toString());
        }
    }

    public void printSetterImpls(QName qName, boolean z4, String str, int i10, String str2, String str3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, String str4, String str5, SchemaType schemaType) throws IOException {
        String str6;
        SchemaType schemaType2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        boolean z14;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z15;
        String str26;
        boolean z16;
        String str27;
        String str28;
        boolean z17;
        String str29;
        char c6;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        boolean z18;
        String str39;
        SchemaType schemaType3;
        String str40;
        String str41;
        String str42;
        String strNonJavaKeyword = NameUtil.nonJavaKeyword(NameUtil.lowerCamelCase(str));
        if (strNonJavaKeyword.equals("i")) {
            strNonJavaKeyword = "iValue";
        } else if (strNonJavaKeyword.equals(TypedValues.AttributesType.S_TARGET)) {
            strNonJavaKeyword = "targetValue";
        }
        String str43 = strNonJavaKeyword;
        boolean z19 = i10 == 0;
        boolean z20 = i10 == 19;
        boolean z21 = str4 != str5;
        String strJsetMethod = jsetMethod(i10);
        String str44 = (z13 || !z19) ? "org.apache.xmlbeans.SimpleValue" : str3;
        StringBuffer stringBuffer = new StringBuffer("\"");
        stringBuffer.append(qName.getLocalPart());
        stringBuffer.append("\"");
        stringBuffer.append(z4 ? " attribute" : " element");
        String string = stringBuffer.toString();
        if (z12) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(z11 ? "Sets first " : "Sets the ");
            stringBuffer2.append(string);
            printJavaDoc(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer("public void set");
            C0644w3.m(stringBuffer3, str, "(", str2, " ");
            stringBuffer3.append(str43);
            stringBuffer3.append(")");
            emit(stringBuffer3.toString());
            startBlock();
            emitImplementationPreamble();
            str9 = "public void set";
            str10 = str44;
            emitPre(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
            emitGetTarget(str5, str4, z4, SessionDescription.SUPPORTED_SDP_VERSION, 3, str10);
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(strJsetMethod);
            stringBuffer4.append("(");
            stringBuffer4.append(str43);
            stringBuffer4.append(");");
            emit(stringBuffer4.toString());
            emitPost(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
            emitImplementationPostamble();
            endBlock();
            if (z19) {
                str36 = " ";
                str37 = "(";
                str38 = "public void xset";
                str17 = string;
            } else {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(z11 ? "Sets (as xml) first " : "Sets (as xml) the ");
                stringBuffer5.append(string);
                printJavaDoc(stringBuffer5.toString());
                StringBuffer stringBuffer6 = new StringBuffer("public void xset");
                C0644w3.m(stringBuffer6, str, "(", str3, " ");
                stringBuffer6.append(str43);
                stringBuffer6.append(")");
                emit(stringBuffer6.toString());
                startBlock();
                emitImplementationPreamble();
                str36 = " ";
                str38 = "public void xset";
                emitPre(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
                str37 = "(";
                str17 = string;
                emitGetTarget(str5, str4, z4, SessionDescription.SUPPORTED_SDP_VERSION, 3, str3);
                StringBuffer stringBuffer7 = new StringBuffer("target.set(");
                stringBuffer7.append(str43);
                stringBuffer7.append(");");
                emit(stringBuffer7.toString());
                emitPost(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
                emitImplementationPostamble();
                endBlock();
            }
            if (!z19 || z11) {
                z18 = z4;
                str39 = "()";
                schemaType3 = schemaType;
                str7 = str38;
                str40 = "public ";
                str41 = str36;
                str42 = "return target;";
                String str45 = str37;
                str11 = strJsetMethod;
                str14 = str45;
            } else {
                StringBuffer stringBuffer8 = new StringBuffer("Appends and returns a new empty ");
                stringBuffer8.append(str17);
                printJavaDoc(stringBuffer8.toString());
                str40 = "public ";
                StringBuffer stringBuffer9 = new StringBuffer(str40);
                stringBuffer9.append(str3);
                stringBuffer9.append(" addNew");
                stringBuffer9.append(str);
                str39 = "()";
                stringBuffer9.append(str39);
                emit(stringBuffer9.toString());
                startBlock();
                emitImplementationPreamble();
                emitDeclareTarget(true, str3);
                z18 = z4;
                schemaType3 = schemaType;
                str7 = str38;
                str41 = str36;
                String str46 = str37;
                str11 = strJsetMethod;
                str14 = str46;
                emitPre(schemaType3, 2, str4, z18);
                emitAddTarget(str4, z18, true, str3);
                emitPost(schemaType3, 2, str4, z18);
                str42 = "return target;";
                emit(str42);
                emitImplementationPostamble();
                endBlock();
            }
            if (z7) {
                StringBuffer stringBuffer10 = new StringBuffer();
                stringBuffer10.append(z11 ? "Nils the first " : "Nils the ");
                stringBuffer10.append(str17);
                printJavaDoc(stringBuffer10.toString());
                StringBuffer stringBuffer11 = new StringBuffer("public void setNil");
                stringBuffer11.append(str);
                stringBuffer11.append(str39);
                emit(stringBuffer11.toString());
                startBlock();
                emitImplementationPreamble();
                schemaType2 = schemaType3;
                str6 = str42;
                str12 = ")";
                str16 = str4;
                str13 = str41;
                str15 = str39;
                emitPre(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
                str8 = str40;
                emitGetTarget(str5, str4, z4, SessionDescription.SUPPORTED_SDP_VERSION, 3, str3);
                emit("target.setNil();");
                emitPost(schemaType, 1, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
                emitImplementationPostamble();
                endBlock();
            } else {
                schemaType2 = schemaType3;
                str6 = str42;
                str8 = str40;
                str12 = ")";
                str13 = str41;
                str16 = str4;
                str15 = str39;
            }
        } else {
            str6 = "return target;";
            schemaType2 = schemaType;
            str7 = "public void xset";
            str8 = "public ";
            str9 = "public void set";
            str10 = str44;
            str11 = strJsetMethod;
            str12 = ")";
            str13 = " ";
            str14 = "(";
            str15 = "()";
            str16 = str4;
            str17 = string;
        }
        if (z10) {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append(z11 ? "Removes first " : "Unsets the ");
            stringBuffer12.append(str17);
            printJavaDoc(stringBuffer12.toString());
            StringBuffer stringBuffer13 = new StringBuffer("public void unset");
            stringBuffer13.append(str);
            stringBuffer13.append(str15);
            emit(stringBuffer13.toString());
            startBlock();
            emitImplementationPreamble();
            emitPre(schemaType, 3, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
            z14 = z4;
            if (z14) {
                StringBuffer stringBuffer14 = new StringBuffer("get_store().remove_attribute(");
                stringBuffer14.append(str16);
                stringBuffer14.append(");");
                emit(stringBuffer14.toString());
                str35 = str15;
                str19 = str5;
            } else {
                StringBuffer stringBuffer15 = new StringBuffer("get_store().remove_element(");
                str35 = str15;
                str19 = str5;
                stringBuffer15.append(str19);
                stringBuffer15.append(", 0);");
                emit(stringBuffer15.toString());
            }
            str18 = str35;
            emitPost(schemaType, 3, str4, z4, z11 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1");
            emitImplementationPostamble();
            endBlock();
        } else {
            z14 = z4;
            str18 = str15;
            str19 = str5;
        }
        if (z11) {
            StringBuffer stringBuffer16 = new StringBuffer();
            stringBuffer16.append(str);
            stringBuffer16.append(SoapEncSchemaTypeSystem.SOAP_ARRAY);
            String string2 = stringBuffer16.toString();
            StringBuffer stringBuffer17 = new StringBuffer("Sets array of all ");
            stringBuffer17.append(str17);
            printJavaDoc(stringBuffer17.toString());
            String str47 = str9;
            StringBuffer stringBuffer18 = new StringBuffer(str47);
            stringBuffer18.append(string2);
            String str48 = str8;
            C0644w3.m(stringBuffer18, str14, str2, "[] ", str43);
            stringBuffer18.append("Array)");
            emit(stringBuffer18.toString());
            startBlock();
            emitImplementationPreamble();
            emitPre(schemaType2, 1, str16, z14);
            if (!z20) {
                str20 = str48;
                str21 = str14;
                if (z21) {
                    StringBuffer stringBuffer19 = new StringBuffer("arraySetterHelper(");
                    stringBuffer19.append(str43);
                    stringBuffer19.append("Array, ");
                    stringBuffer19.append(str16);
                    stringBuffer19.append(", ");
                    stringBuffer19.append(str19);
                    stringBuffer19.append(");");
                    emit(stringBuffer19.toString());
                } else {
                    emit(A.f("arraySetterHelper(", str43, "Array, ", str16, ");"));
                }
            } else if (z21) {
                str20 = str48;
                str21 = str14;
                StringBuffer stringBuffer20 = new StringBuffer("unionArraySetterHelper(");
                stringBuffer20.append(str43);
                stringBuffer20.append("Array, ");
                stringBuffer20.append(str16);
                stringBuffer20.append(", ");
                stringBuffer20.append(str19);
                stringBuffer20.append(");");
                emit(stringBuffer20.toString());
            } else {
                str20 = str48;
                emit(A.f("unionArraySetterHelper(", str43, "Array, ", str16, ");"));
                str21 = str14;
            }
            emitPost(schemaType2, 1, str16, z14);
            emitImplementationPostamble();
            endBlock();
            StringBuffer stringBuffer21 = new StringBuffer("Sets ith ");
            stringBuffer21.append(str17);
            printJavaDoc(stringBuffer21.toString());
            StringBuffer stringBuffer22 = new StringBuffer(str47);
            stringBuffer22.append(string2);
            String str49 = str13;
            C0644w3.m(stringBuffer22, "(int i, ", str2, str49, str43);
            String str50 = str12;
            stringBuffer22.append(str50);
            emit(stringBuffer22.toString());
            startBlock();
            emitImplementationPreamble();
            String str51 = str20;
            emitPre(schemaType, 1, str4, z4, "i");
            boolean z22 = z14;
            emitGetTarget(str5, str4, z4, "i", 4, str10);
            StringBuffer stringBuffer23 = new StringBuffer();
            stringBuffer23.append(str11);
            String str52 = str21;
            stringBuffer23.append(str52);
            stringBuffer23.append(str43);
            stringBuffer23.append(");");
            emit(stringBuffer23.toString());
            emitPost(schemaType, 1, str4, z4, "i");
            emitImplementationPostamble();
            endBlock();
            if (z19) {
                str22 = "(int i, ";
                str23 = str52;
                str24 = str11;
                str25 = str50;
                z15 = true;
            } else {
                StringBuffer stringBuffer24 = new StringBuffer("Sets (as xml) array of all ");
                stringBuffer24.append(str17);
                printJavaDoc(stringBuffer24.toString());
                String str53 = str7;
                StringBuffer stringBuffer25 = new StringBuffer(str53);
                stringBuffer25.append(string2);
                C0644w3.m(stringBuffer25, str52, str3, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, str43);
                stringBuffer25.append("Array)");
                emit(stringBuffer25.toString());
                startBlock();
                emitImplementationPreamble();
                emitPre(schemaType, 1, str16, z22);
                emit(A.f("arraySetterHelper(", str43, "Array, ", str16, ");"));
                emitPost(schemaType, 1, str16, z22);
                emitImplementationPostamble();
                endBlock();
                StringBuffer stringBuffer26 = new StringBuffer("Sets (as xml) ith ");
                stringBuffer26.append(str17);
                printJavaDoc(stringBuffer26.toString());
                StringBuffer stringBuffer27 = new StringBuffer(str53);
                stringBuffer27.append(string2);
                str22 = "(int i, ";
                C0644w3.m(stringBuffer27, str22, str3, str49, str43);
                stringBuffer27.append(str50);
                emit(stringBuffer27.toString());
                startBlock();
                emitImplementationPreamble();
                str25 = str50;
                z15 = true;
                emitPre(schemaType, 1, str4, z4, "i");
                str23 = str52;
                str24 = str11;
                emitGetTarget(str5, str4, z4, "i", 4, str3);
                StringBuffer stringBuffer28 = new StringBuffer("target.set(");
                stringBuffer28.append(str43);
                stringBuffer28.append(");");
                emit(stringBuffer28.toString());
                emitPost(schemaType, 1, str4, z4, "i");
                emitImplementationPostamble();
                endBlock();
            }
            if (z7) {
                StringBuffer stringBuffer29 = new StringBuffer("Nils the ith ");
                stringBuffer29.append(str17);
                printJavaDoc(stringBuffer29.toString());
                StringBuffer stringBuffer30 = new StringBuffer("public void setNil");
                stringBuffer30.append(string2);
                stringBuffer30.append("(int i)");
                emit(stringBuffer30.toString());
                startBlock();
                emitImplementationPreamble();
                emitPre(schemaType, 1, str4, z4, "i");
                str26 = "(int i)";
                emitGetTarget(str5, str4, z4, "i", 4, str3);
                emit("target.setNil();");
                emitPost(schemaType, 1, str4, z4, "i");
                emitImplementationPostamble();
                endBlock();
            } else {
                str26 = "(int i)";
            }
            if (z19) {
                z16 = z4;
                str27 = ")get_store().insert_element_user(";
                str28 = str26;
                z17 = z15;
                str29 = ", ";
                c6 = 2;
                str30 = ", i);";
                str31 = str;
            } else {
                StringBuffer stringBuffer31 = new StringBuffer("Inserts the value as the ith ");
                stringBuffer31.append(str17);
                printJavaDoc(stringBuffer31.toString());
                StringBuffer stringBuffer32 = new StringBuffer("public void insert");
                stringBuffer32.append(str);
                C0644w3.m(stringBuffer32, str22, str2, str49, str43);
                stringBuffer32.append(str25);
                emit(stringBuffer32.toString());
                startBlock();
                emitImplementationPreamble();
                str28 = str26;
                emitPre(schemaType, 2, str4, z4, "i");
                StringBuffer stringBuffer33 = new StringBuffer();
                String str54 = str10;
                stringBuffer33.append(str54);
                stringBuffer33.append(" target = ");
                emit(stringBuffer33.toString());
                indent();
                if (z21) {
                    str33 = str23;
                    StringBuffer stringBuffer34 = new StringBuffer(str33);
                    stringBuffer34.append(str54);
                    stringBuffer34.append(")get_store().insert_element_user(");
                    stringBuffer34.append(str5);
                    str34 = ", ";
                    stringBuffer34.append(str34);
                    stringBuffer34.append(str16);
                    stringBuffer34.append(", i);");
                    emit(stringBuffer34.toString());
                } else {
                    str33 = str23;
                    emit(A.f(str33, str54, ")get_store().insert_element_user(", str16, ", i);"));
                    str34 = ", ";
                }
                outdent();
                StringBuffer stringBuffer35 = new StringBuffer();
                String str55 = str24;
                stringBuffer35.append(str55);
                stringBuffer35.append(str33);
                stringBuffer35.append(str43);
                stringBuffer35.append(");");
                emit(stringBuffer35.toString());
                str27 = ")get_store().insert_element_user(";
                str29 = str34;
                str30 = ", i);";
                String str56 = str33;
                emitPost(schemaType, 2, str4, z4, "i");
                emitImplementationPostamble();
                endBlock();
                StringBuffer stringBuffer36 = new StringBuffer("Appends the value as the last ");
                stringBuffer36.append(str17);
                printJavaDoc(stringBuffer36.toString());
                StringBuffer stringBuffer37 = new StringBuffer("public void add");
                str31 = str;
                stringBuffer37.append(str31);
                C0644w3.m(stringBuffer37, str56, str2, str49, str43);
                stringBuffer37.append(str25);
                emit(stringBuffer37.toString());
                startBlock();
                emitImplementationPreamble();
                z17 = true;
                emitDeclareTarget(true, str54);
                z16 = z4;
                c6 = 2;
                emitPre(schemaType, 2, str16, z16);
                emitAddTarget(str16, z16, true, str54);
                StringBuffer stringBuffer38 = new StringBuffer();
                stringBuffer38.append(str55);
                stringBuffer38.append(str56);
                stringBuffer38.append(str43);
                stringBuffer38.append(");");
                emit(stringBuffer38.toString());
                emitPost(schemaType, 2, str16, z16);
                emitImplementationPostamble();
                endBlock();
            }
            StringBuffer stringBuffer39 = new StringBuffer("Inserts and returns a new empty value (as xml) as the ith ");
            stringBuffer39.append(str17);
            printJavaDoc(stringBuffer39.toString());
            StringBuffer stringBuffer40 = new StringBuffer(str51);
            stringBuffer40.append(str3);
            stringBuffer40.append(" insertNew");
            stringBuffer40.append(str31);
            String str57 = str28;
            stringBuffer40.append(str57);
            emit(stringBuffer40.toString());
            startBlock();
            emitImplementationPreamble();
            emitDeclareTarget(z17, str3);
            String str58 = str31;
            emitPre(schemaType, 2, str4, z4, "i");
            if (z21) {
                str32 = str30;
                StringBuffer stringBuffer41 = new StringBuffer("target = (");
                stringBuffer41.append(str3);
                stringBuffer41.append(str27);
                stringBuffer41.append(str5);
                stringBuffer41.append(str29);
                stringBuffer41.append(str16);
                stringBuffer41.append(str32);
                emit(stringBuffer41.toString());
            } else {
                str32 = str30;
                emit(A.f("target = (", str3, str27, str16, str32));
            }
            emitPost(schemaType, 2, str4, z4, "i");
            String str59 = str6;
            emit(str59);
            emitImplementationPostamble();
            endBlock();
            StringBuffer stringBuffer42 = new StringBuffer("Appends and returns a new empty value (as xml) as the last ");
            stringBuffer42.append(str17);
            printJavaDoc(stringBuffer42.toString());
            StringBuffer stringBuffer43 = new StringBuffer(str51);
            stringBuffer43.append(str3);
            stringBuffer43.append(" addNew");
            stringBuffer43.append(str58);
            stringBuffer43.append(str18);
            emit(stringBuffer43.toString());
            startBlock();
            emitImplementationPreamble();
            emitDeclareTarget(z17, str3);
            emitPre(schemaType, 2, str16, z16);
            emitAddTarget(str16, z16, z17, str3);
            emitPost(schemaType, 2, str16, z16);
            emit(str59);
            emitImplementationPostamble();
            endBlock();
            StringBuffer stringBuffer44 = new StringBuffer("Removes the ith ");
            stringBuffer44.append(str17);
            printJavaDoc(stringBuffer44.toString());
            StringBuffer stringBuffer45 = new StringBuffer("public void remove");
            stringBuffer45.append(str58);
            stringBuffer45.append(str57);
            emit(stringBuffer45.toString());
            startBlock();
            emitImplementationPreamble();
            emitPre(schemaType, 3, str4, z4, "i");
            StringBuffer stringBuffer46 = new StringBuffer("get_store().remove_element(");
            stringBuffer46.append(str5);
            stringBuffer46.append(str32);
            emit(stringBuffer46.toString());
            emitPost(schemaType, 3, str4, z4, "i");
            emitImplementationPostamble();
            endBlock();
        }
    }

    public void printShortJavaDoc(String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer("/** ");
        stringBuffer.append(str);
        stringBuffer.append(" */");
        emit(stringBuffer.toString());
    }

    public Map printStaticFields(SchemaProperty[] schemaPropertyArr) throws IOException {
        HashMap map = new HashMap();
        emit("");
        for (int i10 = 0; i10 < schemaPropertyArr.length; i10++) {
            String[] strArr = new String[2];
            SchemaProperty schemaProperty = schemaPropertyArr[i10];
            QName name = schemaProperty.getName();
            map.put(name, strArr);
            String javaPropertyName = schemaProperty.getJavaPropertyName();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(javaPropertyName);
            stringBuffer.append("$");
            int i11 = i10 * 2;
            stringBuffer.append(i11);
            strArr[0] = stringBuffer.toString().toUpperCase();
            StringBuffer stringBuffer2 = new StringBuffer("\"");
            stringBuffer2.append(name.getNamespaceURI());
            stringBuffer2.append("\"");
            String string = stringBuffer2.toString();
            StringBuffer stringBuffer3 = new StringBuffer("private static final javax.xml.namespace.QName ");
            stringBuffer3.append(strArr[0]);
            stringBuffer3.append(" = ");
            emit(stringBuffer3.toString());
            indent();
            StringBuffer stringBuffer4 = new StringBuffer("new javax.xml.namespace.QName(");
            stringBuffer4.append(string);
            stringBuffer4.append(", \"");
            stringBuffer4.append(name.getLocalPart());
            stringBuffer4.append("\");");
            emit(stringBuffer4.toString());
            outdent();
            if (schemaPropertyArr[i10].acceptedNames() != null) {
                QName[] qNameArrAcceptedNames = schemaPropertyArr[i10].acceptedNames();
                if (qNameArrAcceptedNames.length > 1) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(javaPropertyName);
                    stringBuffer5.append("$");
                    stringBuffer5.append(i11 + 1);
                    strArr[1] = stringBuffer5.toString().toUpperCase();
                    StringBuffer stringBuffer6 = new StringBuffer("private static final org.apache.xmlbeans.QNameSet ");
                    stringBuffer6.append(strArr[1]);
                    stringBuffer6.append(" = org.apache.xmlbeans.QNameSet.forArray( new javax.xml.namespace.QName[] { ");
                    emit(stringBuffer6.toString());
                    indent();
                    for (int i12 = 0; i12 < qNameArrAcceptedNames.length; i12++) {
                        StringBuffer stringBuffer7 = new StringBuffer("new javax.xml.namespace.QName(\"");
                        stringBuffer7.append(qNameArrAcceptedNames[i12].getNamespaceURI());
                        stringBuffer7.append("\", \"");
                        stringBuffer7.append(qNameArrAcceptedNames[i12].getLocalPart());
                        stringBuffer7.append("\"),");
                        emit(stringBuffer7.toString());
                    }
                    outdent();
                    emit("});");
                }
            }
        }
        emit("");
        return map;
    }

    public void printStaticTypeDeclaration(SchemaType schemaType, SchemaTypeSystem schemaTypeSystem) throws IOException {
        String shortJavaName = schemaType.getShortJavaName();
        emit("public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)");
        indent();
        StringBuffer stringBufferF = androidx.constraintlayout.core.a.f("org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(", shortJavaName, ".class.getClassLoader(), \"");
        stringBufferF.append(schemaTypeSystem.getName());
        stringBufferF.append("\").resolveHandle(\"");
        stringBufferF.append(((SchemaTypeSystemImpl) schemaTypeSystem).handleForType(schemaType));
        stringBufferF.append("\");");
        emit(stringBufferF.toString());
        outdent();
    }

    public void printStringEnumeration(SchemaType schemaType) throws IOException {
        SchemaType baseEnumType = schemaType.getBaseEnumType();
        String fullJavaName = baseEnumType.getFullJavaName();
        if (baseEnumType == schemaType) {
            emit("");
            emit("org.apache.xmlbeans.StringEnumAbstractBase enumValue();");
            emit("void set(org.apache.xmlbeans.StringEnumAbstractBase e);");
        }
        emit("");
        SchemaStringEnumEntry[] stringEnumEntries = schemaType.getStringEnumEntries();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (int i10 = 0; i10 < stringEnumEntries.length; i10++) {
            String string = stringEnumEntries[i10].getString();
            if (hashSet.contains(string)) {
                hashSet2.add(string);
            } else {
                hashSet.add(string);
                String enumName = stringEnumEntries[i10].getEnumName();
                if (baseEnumType != schemaType) {
                    StringBuffer stringBuffer = new StringBuffer("static final ");
                    stringBuffer.append(fullJavaName);
                    stringBuffer.append(".Enum ");
                    stringBuffer.append(enumName);
                    stringBuffer.append(" = ");
                    stringBuffer.append(fullJavaName);
                    stringBuffer.append(".");
                    stringBuffer.append(enumName);
                    stringBuffer.append(";");
                    emit(stringBuffer.toString());
                } else {
                    StringBuffer stringBufferF = androidx.constraintlayout.core.a.f("static final Enum ", enumName, " = Enum.forString(\"");
                    stringBufferF.append(javaStringEscape(string));
                    stringBufferF.append("\");");
                    emit(stringBufferF.toString());
                }
            }
        }
        emit("");
        for (int i11 = 0; i11 < stringEnumEntries.length; i11++) {
            if (!hashSet2.contains(stringEnumEntries[i11].getString())) {
                StringBuffer stringBuffer2 = new StringBuffer("INT_");
                stringBuffer2.append(stringEnumEntries[i11].getEnumName());
                String string2 = stringBuffer2.toString();
                if (baseEnumType != schemaType) {
                    StringBuffer stringBuffer3 = new StringBuffer("static final int ");
                    stringBuffer3.append(string2);
                    stringBuffer3.append(" = ");
                    stringBuffer3.append(fullJavaName);
                    stringBuffer3.append(".");
                    stringBuffer3.append(string2);
                    stringBuffer3.append(";");
                    emit(stringBuffer3.toString());
                } else {
                    emit(A.f("static final int ", string2, " = Enum.", string2, ";"));
                }
            }
        }
        if (baseEnumType == schemaType) {
            emit("");
            emit("/**");
            StringBuffer stringBuffer4 = new StringBuffer(" * Enumeration value class for ");
            stringBuffer4.append(fullJavaName);
            stringBuffer4.append(".");
            emit(stringBuffer4.toString());
            emit(" * These enum values can be used as follows:");
            emit(" * <pre>");
            emit(" * enum.toString(); // returns the string value of the enum");
            emit(" * enum.intValue(); // returns an int value, useful for switches");
            if (stringEnumEntries.length > 0) {
                StringBuffer stringBuffer5 = new StringBuffer(" * // e.g., case Enum.INT_");
                stringBuffer5.append(stringEnumEntries[0].getEnumName());
                emit(stringBuffer5.toString());
            }
            emit(" * Enum.forString(s); // returns the enum value for a string");
            emit(" * Enum.forInt(i); // returns the enum value for an int");
            emit(" * </pre>");
            emit(" * Enumeration objects are immutable singleton objects that");
            emit(" * can be compared using == object equality. They have no");
            emit(" * public constructor. See the constants defined within this");
            emit(" * class for all the valid values.");
            emit(" */");
            emit("static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase");
            emit("{");
            indent();
            emit("/**");
            emit(" * Returns the enum value for a string, or null if none.");
            emit(" */");
            emit("public static Enum forString(java.lang.String s)");
            emit("    { return (Enum)table.forString(s); }");
            emit("/**");
            emit(" * Returns the enum value corresponding to an int, or null if none.");
            emit(" */");
            emit("public static Enum forInt(int i)");
            emit("    { return (Enum)table.forInt(i); }");
            emit("");
            emit("private Enum(java.lang.String s, int i)");
            emit("    { super(s, i); }");
            emit("");
            for (int i12 = 0; i12 < stringEnumEntries.length; i12++) {
                StringBuffer stringBuffer6 = new StringBuffer("INT_");
                stringBuffer6.append(stringEnumEntries[i12].getEnumName());
                String string3 = stringBuffer6.toString();
                int intValue = stringEnumEntries[i12].getIntValue();
                StringBuffer stringBuffer7 = new StringBuffer("static final int ");
                stringBuffer7.append(string3);
                stringBuffer7.append(" = ");
                stringBuffer7.append(intValue);
                stringBuffer7.append(";");
                emit(stringBuffer7.toString());
            }
            emit("");
            emit("public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =");
            emit("    new org.apache.xmlbeans.StringEnumAbstractBase.Table");
            emit("(");
            indent();
            emit("new Enum[]");
            emit("{");
            indent();
            for (int i13 = 0; i13 < stringEnumEntries.length; i13++) {
                String string4 = stringEnumEntries[i13].getString();
                StringBuffer stringBuffer8 = new StringBuffer("INT_");
                stringBuffer8.append(stringEnumEntries[i13].getEnumName());
                String string5 = stringBuffer8.toString();
                StringBuffer stringBuffer9 = new StringBuffer("new Enum(\"");
                stringBuffer9.append(javaStringEscape(string4));
                stringBuffer9.append("\", ");
                stringBuffer9.append(string5);
                stringBuffer9.append("),");
                emit(stringBuffer9.toString());
            }
            outdent();
            emit("}");
            outdent();
            emit(");");
            emit("private static final long serialVersionUID = 1L;");
            emit("private java.lang.Object readResolve() { return forInt(intValue()); } ");
            outdent();
            emit("}");
        }
    }

    public void printTopComment(SchemaType schemaType) throws IOException {
        QName attributeTypeAttributeName;
        emit("/*");
        if (schemaType.getName() != null) {
            StringBuffer stringBuffer = new StringBuffer(" * XML Type:  ");
            stringBuffer.append(schemaType.getName().getLocalPart());
            emit(stringBuffer.toString());
            StringBuffer stringBuffer2 = new StringBuffer(" * Namespace: ");
            stringBuffer2.append(schemaType.getName().getNamespaceURI());
            emit(stringBuffer2.toString());
        } else {
            if (schemaType.isDocumentType()) {
                attributeTypeAttributeName = schemaType.getDocumentElementName();
                emit(" * An XML document type.");
            } else if (schemaType.isAttributeType()) {
                attributeTypeAttributeName = schemaType.getAttributeTypeAttributeName();
                emit(" * An XML attribute type.");
            } else {
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                attributeTypeAttributeName = null;
            }
            if (!$assertionsDisabled && attributeTypeAttributeName == null) {
                throw new AssertionError();
            }
            StringBuffer stringBuffer3 = new StringBuffer(" * Localname: ");
            stringBuffer3.append(attributeTypeAttributeName.getLocalPart());
            emit(stringBuffer3.toString());
            StringBuffer stringBuffer4 = new StringBuffer(" * Namespace: ");
            stringBuffer4.append(attributeTypeAttributeName.getNamespaceURI());
            emit(stringBuffer4.toString());
        }
        StringBuffer stringBuffer5 = new StringBuffer(" * Java type: ");
        stringBuffer5.append(schemaType.getFullJavaName());
        emit(stringBuffer5.toString());
        emit(" *");
        emit(" * Automatically generated - do not modify.");
        emit(" */");
    }

    public void startBlock() throws IOException {
        emit("{");
        indent();
    }

    public void startClass(SchemaType schemaType, boolean z4) throws IOException {
        String shortJavaImplName = schemaType.getShortJavaImplName();
        String baseClass = getBaseClass(schemaType);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(schemaType.getFullJavaName().replace('$', NameUtil.PERIOD));
        if (schemaType.getSimpleVariety() == 2) {
            for (SchemaType schemaType2 : schemaType.getUnionMemberTypes()) {
                StringBuffer stringBuffer2 = new StringBuffer(", ");
                stringBuffer2.append(schemaType2.getFullJavaName().replace('$', NameUtil.PERIOD));
                stringBuffer.append(stringBuffer2.toString());
            }
        }
        StringBuffer stringBuffer3 = new StringBuffer("public ");
        C0644w3.m(stringBuffer3, z4 ? "static " : "", "class ", shortJavaImplName, " extends ");
        stringBuffer3.append(baseClass);
        stringBuffer3.append(" implements ");
        stringBuffer3.append(stringBuffer.toString());
        emit(stringBuffer3.toString());
        startBlock();
    }

    public void startInterface(SchemaType schemaType) throws IOException {
        String shortJavaName = schemaType.getShortJavaName();
        String strFindJavaType = findJavaType(schemaType.getBaseType());
        StringBuffer stringBuffer = new StringBuffer("public interface ");
        stringBuffer.append(shortJavaName);
        stringBuffer.append(" extends ");
        stringBuffer.append(strFindJavaType);
        stringBuffer.append(getExtensionInterfaces(schemaType));
        emit(stringBuffer.toString());
        emit("{");
        indent();
        emitSpecializedAccessors(schemaType);
    }

    public String xmlTypeForProperty(SchemaProperty schemaProperty) {
        return findJavaType(schemaProperty.javaBasedOnType()).replace('$', NameUtil.PERIOD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void printLoader(Writer writer, SchemaTypeSystem schemaTypeSystem, XmlOptions xmlOptions) throws IOException {
        getPrinter(xmlOptions).printLoader(writer, schemaTypeSystem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void emitPost(SchemaType schemaType, int i10, String str, boolean z4, String str2) throws IOException {
        PrePostExtension prePostExtension;
        SchemaTypeImpl impl = getImpl(schemaType);
        if (impl == null || (prePostExtension = impl.getPrePostExtension()) == null) {
            return;
        }
        if (prePostExtension.hasPreCall()) {
            endBlock();
        }
        if (prePostExtension.hasPostCall()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(prePostExtension.getStaticHandler());
            stringBuffer.append(".postSet(");
            stringBuffer.append(prePostOpString(i10));
            stringBuffer.append(", this, ");
            stringBuffer.append(str);
            stringBuffer.append(", ");
            stringBuffer.append(z4);
            stringBuffer.append(", ");
            stringBuffer.append(str2);
            stringBuffer.append(");");
            emit(stringBuffer.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void emitPre(SchemaType schemaType, int i10, String str, boolean z4, String str2) throws IOException {
        PrePostExtension prePostExtension;
        SchemaTypeImpl impl = getImpl(schemaType);
        if (impl == null || (prePostExtension = impl.getPrePostExtension()) == null || !prePostExtension.hasPreCall()) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("if ( ");
        stringBuffer.append(prePostExtension.getStaticHandler());
        stringBuffer.append(".preSet(");
        stringBuffer.append(prePostOpString(i10));
        stringBuffer.append(", this, ");
        stringBuffer.append(str);
        stringBuffer.append(", ");
        stringBuffer.append(z4);
        stringBuffer.append(", ");
        stringBuffer.append(str2);
        stringBuffer.append("))");
        emit(stringBuffer.toString());
        startBlock();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.SchemaCodePrinter
    public void printType(Writer writer, SchemaType schemaType) throws IOException {
        this._writer = writer;
        printTopComment(schemaType);
        printPackage(schemaType, true);
        emit("");
        printInnerType(schemaType, schemaType.getTypeSystem());
        this._writer.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.SchemaCodePrinter
    public void printTypeImpl(Writer writer, SchemaType schemaType) throws IOException {
        this._writer = writer;
        printTopComment(schemaType);
        printPackage(schemaType, false);
        printInnerTypeImpl(schemaType, schemaType.getTypeSystem(), false);
    }
}
