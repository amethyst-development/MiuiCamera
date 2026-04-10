package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import A.X;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.BindingConfig;
import org.apache.xmlbeans.InterfaceExtension;
import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaStringEnumEntry;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class StscJavaizer {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final int MAX_ENUM_COUNT = 3668;
    private static final String[] PREFIXES;
    static String[] PROTECTED_PROPERTIES;
    static Set PROTECTED_PROPERTIES_SET;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscJavaizer;

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscJavaizer == null) {
            class$org$apache$xmlbeans$impl$schema$StscJavaizer = class$("org.apache.xmlbeans.impl.schema.StscJavaizer");
        }
        $assertionsDisabled = true;
        PREFIXES = new String[]{"get", "xget", "isNil", "isSet", "sizeOf", "set", "xset", "addNew", "setNil", "unset", "insert", "add", "insertNew", "addNew", "remove"};
        PROTECTED_PROPERTIES = new String[]{"StringValue", "BooleanValue", "ByteValue", "ShortValue", "IntValue", "LongValue", "BigIntegerValue", "BigDecimalValue", "FloatValue", "DoubleValue", "ByteArrayValue", "EnumValue", "CalendarValue", "DateValue", "GDateValue", "GDurationValue", "QNameValue", "ListValue", "ObjectValue", "Class"};
        PROTECTED_PROPERTIES_SET = new HashSet(Arrays.asList(PROTECTED_PROPERTIES));
    }

    public static void addAnonymousTypesFromRedefinition(SchemaType schemaType, List list) {
        while (((SchemaTypeImpl) schemaType).isRedefinition()) {
            if (schemaType.getDerivationType() != 2 && !schemaType.isSimpleType()) {
                return;
            }
            schemaType = schemaType.getBaseType();
            SchemaType[] anonymousTypes = schemaType.getAnonymousTypes();
            if (anonymousTypes.length > 0) {
                list.addAll(Arrays.asList(anonymousTypes));
            }
        }
    }

    public static void assignGlobalJavaNames(Collection collection) {
        HashSet hashSet = new HashSet();
        StscState stscState = StscState.get();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            SchemaTypeImpl schemaTypeImpl = (SchemaTypeImpl) it.next();
            String javaname = stscState.getJavaname(findTopName(schemaTypeImpl));
            if (schemaTypeImpl.isUnjavaized()) {
                schemaTypeImpl.setFullJavaName(pickFullJavaClassName(hashSet, findTopName(schemaTypeImpl), javaname, schemaTypeImpl.isDocumentType(), schemaTypeImpl.isAttributeType()));
                schemaTypeImpl.setFullJavaImplName(pickFullJavaImplName(hashSet, schemaTypeImpl.getFullJavaName()));
                setExtensions(schemaTypeImpl, stscState);
            }
        }
        verifyInterfaceNameCollisions(hashSet, stscState);
    }

    public static void assignJavaAnonymousTypeNames(SchemaTypeImpl schemaTypeImpl) {
        String javaname;
        String localPart;
        HashSet hashSet = new HashSet();
        SchemaType[] anonymousTypes = schemaTypeImpl.getAnonymousTypes();
        StscState stscState = StscState.get();
        int length = anonymousTypes.length;
        if (schemaTypeImpl.isRedefinition()) {
            ArrayList arrayList = new ArrayList();
            addAnonymousTypesFromRedefinition(schemaTypeImpl, arrayList);
            if (arrayList.size() > 0) {
                SchemaType[] schemaTypeArr = new SchemaType[arrayList.size() + length];
                arrayList.toArray(schemaTypeArr);
                System.arraycopy(anonymousTypes, 0, schemaTypeArr, arrayList.size(), length);
                anonymousTypes = schemaTypeArr;
            }
        }
        for (SchemaType outerType = schemaTypeImpl; outerType != null; outerType = outerType.getOuterType()) {
            hashSet.add(outerType.getShortJavaName());
        }
        for (SchemaType outerType2 = schemaTypeImpl; outerType2 != null; outerType2 = outerType2.getOuterType()) {
            hashSet.add(outerType2.getShortJavaImplName());
        }
        hashSet.add(getOutermostPackage(schemaTypeImpl.getFullJavaName()));
        for (int i10 = 0; i10 < anonymousTypes.length; i10++) {
            SchemaTypeImpl schemaTypeImpl2 = (SchemaTypeImpl) anonymousTypes[i10];
            if (schemaTypeImpl2 != null && !schemaTypeImpl2.isSkippedAnonymousType()) {
                if (schemaTypeImpl2.getContainerField() != null) {
                    localPart = schemaTypeImpl2.getContainerField().getName().getLocalPart();
                    javaname = stscState.getJavaname(schemaTypeImpl2.getContainerField().getName());
                } else {
                    int simpleVariety = schemaTypeImpl2.getOuterType().getSimpleVariety();
                    if (simpleVariety == 2) {
                        javaname = "Member";
                    } else if (simpleVariety == 3) {
                        javaname = "Item";
                    } else {
                        if (!$assertionsDisabled) {
                            StringBuffer stringBuffer = new StringBuffer("Weird type ");
                            stringBuffer.append(schemaTypeImpl2.toString());
                            throw new AssertionError(stringBuffer.toString());
                        }
                        javaname = "Base";
                    }
                    localPart = null;
                }
                if (i10 < length) {
                    schemaTypeImpl2.setShortJavaName(pickInnerJavaClassName(hashSet, localPart, javaname));
                    schemaTypeImpl2.setShortJavaImplName(pickInnerJavaImplName(hashSet, localPart, javaname != null ? javaname.concat("Impl") : null));
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(schemaTypeImpl.getFullJavaName());
                    stringBuffer2.append("$");
                    stringBuffer2.append(pickInnerJavaClassName(hashSet, localPart, javaname));
                    schemaTypeImpl2.setFullJavaName(stringBuffer2.toString());
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append(schemaTypeImpl.getFullJavaImplName());
                    stringBuffer3.append("$");
                    stringBuffer3.append(pickInnerJavaImplName(hashSet, localPart, javaname != null ? javaname.concat("Impl") : null));
                    schemaTypeImpl2.setFullJavaImplName(stringBuffer3.toString());
                }
                setExtensions(schemaTypeImpl2, stscState);
            }
        }
    }

    public static void assignJavaPropertyNames(Set set, SchemaProperty[] schemaPropertyArr, SchemaType schemaType, boolean z4) {
        StscState stscState = StscState.get();
        for (SchemaProperty schemaProperty : schemaPropertyArr) {
            SchemaPropertyImpl schemaPropertyImpl = (SchemaPropertyImpl) schemaProperty;
            SchemaProperty attributeProperty = schemaPropertyImpl.isAttribute() ? schemaType.getAttributeProperty(schemaPropertyImpl.getName()) : schemaType.getElementProperty(schemaPropertyImpl.getName());
            if ((attributeProperty != null) == z4) {
                QName name = schemaPropertyImpl.getName();
                schemaPropertyImpl.setJavaPropertyName(attributeProperty == null ? pickJavaPropertyName(set, name.getLocalPart(), stscState.getJavaname(name)) : attributeProperty.getJavaPropertyName());
                boolean z7 = schemaPropertyImpl.getMaxOccurs() == null || schemaPropertyImpl.getMaxOccurs().compareTo(BigInteger.ONE) > 0;
                boolean z10 = !z7 && schemaPropertyImpl.getMaxOccurs().signum() > 0;
                boolean z11 = z10 && schemaPropertyImpl.getMinOccurs().signum() == 0;
                SchemaType type = schemaPropertyImpl.getType();
                if (attributeProperty != null) {
                    if (attributeProperty.extendsJavaArray()) {
                        z10 = false;
                        z11 = false;
                        z7 = true;
                    }
                    if (attributeProperty.extendsJavaSingleton()) {
                        z10 = true;
                    }
                    boolean z12 = attributeProperty.extendsJavaOption() ? true : z11;
                    type = attributeProperty.javaBasedOnType();
                    z11 = z12;
                }
                schemaPropertyImpl.setExtendsJava(type.getRef(), z10, z11, z7);
            }
        }
    }

    public static void assignJavaTypeCodes(SchemaProperty[] schemaPropertyArr) {
        for (SchemaProperty schemaProperty : schemaPropertyArr) {
            SchemaPropertyImpl schemaPropertyImpl = (SchemaPropertyImpl) schemaProperty;
            schemaPropertyImpl.setJavaTypeCode(javaTypeCodeForType(schemaPropertyImpl.javaBasedOnType()));
        }
    }

    private static void avoidExtensionMethods(Set set, SchemaTypeImpl schemaTypeImpl) {
        InterfaceExtension[] interfaceExtensions = schemaTypeImpl.getInterfaceExtensions();
        if (interfaceExtensions != null) {
            for (InterfaceExtension interfaceExtension : interfaceExtensions) {
                for (InterfaceExtension.MethodSignature methodSignature : interfaceExtension.getMethods()) {
                    String name = methodSignature.getName();
                    int i10 = 0;
                    while (true) {
                        String[] strArr = PREFIXES;
                        if (i10 < strArr.length) {
                            String str = strArr[i10];
                            if (name.startsWith(str)) {
                                set.add(name.substring(str.length()));
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static QName findTopName(SchemaType schemaType) {
        if (schemaType.getName() != null) {
            return schemaType.getName();
        }
        if (schemaType.isDocumentType()) {
            if (schemaType.getContentModel() == null || schemaType.getContentModel().getParticleType() != 4) {
                throw new IllegalStateException();
            }
            return schemaType.getDocumentElementName();
        }
        if (schemaType.isAttributeType()) {
            if (schemaType.getAttributeModel() == null || schemaType.getAttributeModel().getAttributes().length != 1) {
                throw new IllegalStateException();
            }
            return schemaType.getAttributeTypeAttributeName();
        }
        SchemaField containerField = schemaType.getContainerField();
        boolean z4 = $assertionsDisabled;
        if (!z4 && containerField == null) {
            throw new AssertionError();
        }
        if (z4 || schemaType.getOuterType() == null) {
            return containerField.getName();
        }
        throw new AssertionError();
    }

    public static String getOutermostPackage(String str) {
        int iIndexOf;
        return (str != null && (iIndexOf = str.indexOf(46)) >= 0) ? str.substring(0, iIndexOf) : "";
    }

    public static boolean isPropertyModelOrderInsensitive(SchemaProperty[] schemaPropertyArr) {
        for (SchemaProperty schemaProperty : schemaPropertyArr) {
            if (schemaProperty.hasNillable() == 1 || schemaProperty.hasDefault() == 1 || schemaProperty.hasFixed() == 1) {
                return false;
            }
            if (schemaProperty.hasDefault() != 0 && schemaProperty.getDefaultText() == null) {
                return false;
            }
        }
        return true;
    }

    private static boolean isStringType(SchemaType schemaType) {
        return schemaType != null && schemaType.getSimpleVariety() == 1 && schemaType.getPrimitiveType().getBuiltinTypeCode() == 12;
    }

    public static int javaTypeCodeForType(SchemaType schemaType) {
        if (!schemaType.isSimpleType()) {
            return 0;
        }
        if (schemaType.getSimpleVariety() == 2) {
            SchemaType unionCommonBaseType = schemaType.getUnionCommonBaseType();
            if (unionCommonBaseType == null || unionCommonBaseType.isURType()) {
                return javaTypeCodeInCommon(schemaType.getUnionConstituentTypes());
            }
            schemaType = unionCommonBaseType;
        }
        if (schemaType.getSimpleVariety() == 3) {
            return 16;
        }
        if (schemaType.isURType()) {
            return 0;
        }
        switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
            case 2:
                return 10;
            case 3:
                return 1;
            case 4:
            case 5:
                return 11;
            case 6:
                return 10;
            case 7:
                return 15;
            case 8:
                return 0;
            case 9:
                return 2;
            case 10:
                return 3;
            case 11:
                int decimalSize = schemaType.getDecimalSize();
                if (decimalSize == 8) {
                    return 4;
                }
                if (decimalSize == 16) {
                    return 5;
                }
                if (decimalSize == 32) {
                    return 6;
                }
                if (decimalSize != 64) {
                    return decimalSize != 1000000 ? 8 : 9;
                }
                return 7;
            case 12:
                if (isStringType(schemaType.getBaseEnumType())) {
                    return (schemaType.getEnumerationValues() == null || schemaType.getEnumerationValues().length <= MAX_ENUM_COUNT) ? 18 : 10;
                }
                return 10;
            case 13:
                return 13;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return 17;
            default:
                if (!$assertionsDisabled) {
                    StringBuffer stringBuffer = new StringBuffer("unrecognized code ");
                    stringBuffer.append(schemaType.getPrimitiveType().getBuiltinTypeCode());
                    throw new AssertionError(stringBuffer.toString());
                }
                StringBuffer stringBuffer2 = new StringBuffer("unrecognized code ");
                stringBuffer2.append(schemaType.getPrimitiveType().getBuiltinTypeCode());
                stringBuffer2.append(" of ");
                stringBuffer2.append(schemaType.getPrimitiveType().getName());
                throw new IllegalStateException(stringBuffer2.toString());
        }
    }

    public static int javaTypeCodeInCommon(SchemaType[] schemaTypeArr) {
        int iJavaTypeCodeForType = 0;
        if (schemaTypeArr != null && schemaTypeArr.length != 0) {
            iJavaTypeCodeForType = javaTypeCodeForType(schemaTypeArr[0]);
            if (iJavaTypeCodeForType == 19) {
                return iJavaTypeCodeForType;
            }
            for (int i10 = 1; i10 < schemaTypeArr.length; i10++) {
                if (iJavaTypeCodeForType != javaTypeCodeForType(schemaTypeArr[i10])) {
                    return 19;
                }
            }
        }
        return iJavaTypeCodeForType;
    }

    public static void javaizeAllTypes(boolean z4) {
        StscState stscState = StscState.get();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(stscState.documentTypes()));
        arrayList.addAll(Arrays.asList(stscState.attributeTypes()));
        arrayList.addAll(Arrays.asList(stscState.globalTypes()));
        if (z4) {
            assignGlobalJavaNames(arrayList);
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            SchemaType schemaType = (SchemaType) arrayList.get(i10);
            if (z4) {
                javaizeType((SchemaTypeImpl) schemaType);
                String fullJavaName = schemaType.getFullJavaName();
                if (fullJavaName != null) {
                    stscState.addClassname(fullJavaName.replace('$', NameUtil.PERIOD), schemaType);
                }
            } else {
                skipJavaizingType((SchemaTypeImpl) schemaType);
            }
            arrayList.addAll(Arrays.asList(schemaType.getAnonymousTypes()));
            addAnonymousTypesFromRedefinition(schemaType, arrayList);
        }
    }

    public static void javaizeType(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.isJavaized()) {
            return;
        }
        SchemaTypeImpl schemaTypeImpl2 = (SchemaTypeImpl) schemaTypeImpl.getBaseType();
        if (schemaTypeImpl2 != null) {
            javaizeType(schemaTypeImpl2);
        }
        schemaTypeImpl.startJavaizing();
        schemaTypeImpl.setCompiled(true);
        secondPassProcessType(schemaTypeImpl);
        if (!schemaTypeImpl.isSimpleType()) {
            SchemaProperty[] elementProperties = schemaTypeImpl.getElementProperties();
            SchemaProperty[] attributeProperties = schemaTypeImpl.getAttributeProperties();
            HashSet hashSet = new HashSet();
            for (SchemaProperty schemaProperty : schemaTypeImpl2.getProperties()) {
                String javaPropertyName = schemaProperty.getJavaPropertyName();
                if (!$assertionsDisabled && hashSet.contains(javaPropertyName)) {
                    throw new AssertionError();
                }
                hashSet.add(javaPropertyName);
            }
            avoidExtensionMethods(hashSet, schemaTypeImpl);
            boolean z4 = true;
            while (true) {
                if (elementProperties.length > 0) {
                    assignJavaPropertyNames(hashSet, elementProperties, schemaTypeImpl2, z4);
                }
                assignJavaPropertyNames(hashSet, attributeProperties, schemaTypeImpl2, z4);
                if (!z4) {
                    break;
                } else {
                    z4 = false;
                }
            }
            SchemaProperty[] properties = schemaTypeImpl.getProperties();
            boolean zIsPropertyModelOrderInsensitive = isPropertyModelOrderInsensitive(properties);
            assignJavaTypeCodes(properties);
            schemaTypeImpl.setOrderSensitive(!zIsPropertyModelOrderInsensitive);
        }
        if (schemaTypeImpl.getFullJavaName() != null || schemaTypeImpl.getOuterType() != null) {
            assignJavaAnonymousTypeNames(schemaTypeImpl);
        }
        schemaTypeImpl.finishJavaizing();
    }

    public static String pickConstantName(Set set, String str) {
        String strUpperCaseUnderbar = NameUtil.upperCaseUnderbar(str);
        if (strUpperCaseUnderbar.length() == 0) {
            strUpperCaseUnderbar = "X";
        }
        if (strUpperCaseUnderbar.startsWith("INT_")) {
            strUpperCaseUnderbar = "X_".concat(strUpperCaseUnderbar);
        }
        String string = strUpperCaseUnderbar;
        int i10 = 1;
        while (set.contains(string)) {
            i10++;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strUpperCaseUnderbar);
            stringBuffer.append("_");
            stringBuffer.append(i10);
            string = stringBuffer.toString();
        }
        set.add(string);
        return string;
    }

    public static String pickFullJavaClassName(Set set, QName qName, String str, boolean z4, boolean z7) {
        boolean zProtectReservedGlobalClassNames;
        String string;
        if (str == null || str.indexOf(46) < 0) {
            StscState stscState = StscState.get();
            String namespaceURI = qName.getNamespaceURI();
            String classNameFromQName = NameUtil.getClassNameFromQName(qName);
            String packageOverride = stscState.getPackageOverride(namespaceURI);
            if (packageOverride != null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(packageOverride);
                stringBuffer.append(".");
                stringBuffer.append(classNameFromQName.substring(classNameFromQName.lastIndexOf(46) + 1));
                classNameFromQName = stringBuffer.toString();
            }
            String javaPrefix = stscState.getJavaPrefix(namespaceURI);
            if (javaPrefix != null) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(classNameFromQName.substring(0, classNameFromQName.lastIndexOf(46) + 1));
                stringBuffer2.append(javaPrefix);
                stringBuffer2.append(classNameFromQName.substring(classNameFromQName.lastIndexOf(46) + 1));
                classNameFromQName = stringBuffer2.toString();
            }
            if (str != null) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(classNameFromQName.substring(0, classNameFromQName.lastIndexOf(46) + 1));
                stringBuffer3.append(str);
                classNameFromQName = stringBuffer3.toString();
            }
            boolean zProtectReservedGlobalClassNames2 = protectReservedGlobalClassNames(classNameFromQName);
            if (str == null) {
                if (z4) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append(classNameFromQName);
                    stringBuffer4.append("Document");
                    classNameFromQName = stringBuffer4.toString();
                } else if (z7) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(classNameFromQName);
                    stringBuffer5.append("Attribute");
                    classNameFromQName = stringBuffer5.toString();
                }
                str = classNameFromQName;
                String javaSuffix = stscState.getJavaSuffix(namespaceURI);
                if (javaSuffix != null) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(str);
                    stringBuffer6.append(javaSuffix);
                    str = stringBuffer6.toString();
                }
            } else {
                str = classNameFromQName;
            }
            zProtectReservedGlobalClassNames = zProtectReservedGlobalClassNames2;
        } else {
            zProtectReservedGlobalClassNames = protectReservedGlobalClassNames(str);
        }
        String outermostPackage = getOutermostPackage(str);
        if (zProtectReservedGlobalClassNames) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(str);
            stringBuffer7.append(1);
            string = stringBuffer7.toString();
        } else {
            string = str;
        }
        int i10 = 1;
        while (true) {
            if (!set.contains(string.toLowerCase()) && !string.equals(outermostPackage)) {
                set.add(string.toLowerCase());
                return string;
            }
            i10++;
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(str);
            stringBuffer8.append(i10);
            string = stringBuffer8.toString();
        }
    }

    public static String pickFullJavaImplName(Set set, String str) {
        String strSubstring;
        String strSubstring2;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            strSubstring = str.substring(iLastIndexOf + 1);
            strSubstring2 = str.substring(0, iLastIndexOf);
        } else {
            strSubstring = str;
            strSubstring2 = null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strSubstring2);
        stringBuffer.append(".impl.");
        stringBuffer.append(strSubstring);
        stringBuffer.append("Impl");
        String string = stringBuffer.toString();
        String string2 = string;
        int i10 = 1;
        while (set.contains(string2.toLowerCase())) {
            i10++;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            stringBuffer2.append(i10);
            string2 = stringBuffer2.toString();
        }
        set.add(string2.toLowerCase());
        return string2;
    }

    public static String pickInnerJavaClassName(Set set, String str, String str2) {
        String string;
        if (str2 == null) {
            str2 = NameUtil.upperCamelCase(str);
        }
        if (protectReservedInnerClassNames(str2)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(1);
            string = stringBuffer.toString();
        } else {
            string = str2;
        }
        int i10 = 1;
        while (set.contains(string)) {
            i10++;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(i10);
            string = stringBuffer2.toString();
        }
        set.add(string);
        return string;
    }

    public static String pickInnerJavaImplName(Set set, String str, String str2) {
        if (str2 == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(str));
            stringBuffer.append("Impl");
            str2 = stringBuffer.toString();
        }
        int i10 = 1;
        String string = str2;
        while (set.contains(string)) {
            i10++;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(i10);
            string = stringBuffer2.toString();
        }
        set.add(string);
        return string;
    }

    public static String pickJavaPropertyName(Set set, String str, String str2) {
        String string;
        if (str2 == null) {
            str2 = NameUtil.upperCamelCase(str);
        }
        if (protectReservedPropertyNames(str2)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(1);
            string = stringBuffer.toString();
        } else {
            string = str2;
        }
        int i10 = 1;
        while (set.contains(string)) {
            i10++;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(i10);
            string = stringBuffer2.toString();
        }
        set.add(string);
        return string;
    }

    public static boolean protectReservedGlobalClassNames(String str) {
        String strSubstring = str.substring(str.lastIndexOf(46) + 1);
        return strSubstring.endsWith("Document") && !strSubstring.equals("Document");
    }

    public static boolean protectReservedInnerClassNames(String str) {
        return str.equals("Enum") || str.equals("Factory");
    }

    public static boolean protectReservedPropertyNames(String str) {
        return PROTECTED_PROPERTIES_SET.contains(str) || (str.endsWith(SoapEncSchemaTypeSystem.SOAP_ARRAY) && !str.equals(SoapEncSchemaTypeSystem.SOAP_ARRAY));
    }

    public static void secondPassProcessType(SchemaTypeImpl schemaTypeImpl) {
        XmlAnySimpleType[] enumerationValues;
        if (!isStringType(schemaTypeImpl) || (enumerationValues = schemaTypeImpl.getEnumerationValues()) == null) {
            return;
        }
        if (enumerationValues.length > MAX_ENUM_COUNT) {
            StscState stscState = StscState.get();
            StringBuffer stringBuffer = new StringBuffer("SchemaType Enumeration found with too many enumeration values to create a Java enumeration. The base SchemaType \"");
            stringBuffer.append(schemaTypeImpl.getBaseEnumType());
            stringBuffer.append("\" will be used instead");
            stscState.warning(stringBuffer.toString(), 1, (XmlObject) null);
            return;
        }
        SchemaStringEnumEntry[] schemaStringEnumEntryArr = new SchemaStringEnumEntry[enumerationValues.length];
        SchemaType baseEnumType = schemaTypeImpl.getBaseEnumType();
        int i10 = 0;
        if (baseEnumType == schemaTypeImpl) {
            HashSet hashSet = new HashSet();
            while (i10 < enumerationValues.length) {
                String stringValue = enumerationValues[i10].getStringValue();
                int i11 = i10 + 1;
                schemaStringEnumEntryArr[i10] = new SchemaStringEnumEntryImpl(stringValue, i11, pickConstantName(hashSet, stringValue));
                i10 = i11;
            }
        } else {
            while (i10 < enumerationValues.length) {
                schemaStringEnumEntryArr[i10] = baseEnumType.enumEntryForString(enumerationValues[i10].getStringValue());
                i10++;
            }
        }
        schemaTypeImpl.setStringEnumEntries(schemaStringEnumEntryArr);
    }

    private static void setExtensions(SchemaTypeImpl schemaTypeImpl, StscState stscState) {
        String fullJavaName = schemaTypeImpl.getFullJavaName();
        BindingConfig bindingConfig = stscState.getBindingConfig();
        if (fullJavaName == null || bindingConfig == null) {
            return;
        }
        schemaTypeImpl.setInterfaceExtensions(bindingConfig.getInterfaceExtensions(fullJavaName));
        schemaTypeImpl.setPrePostExtension(bindingConfig.getPrePostExtension(fullJavaName));
    }

    public static void skipJavaizingType(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.isJavaized()) {
            return;
        }
        SchemaTypeImpl schemaTypeImpl2 = (SchemaTypeImpl) schemaTypeImpl.getBaseType();
        if (schemaTypeImpl2 != null) {
            skipJavaizingType(schemaTypeImpl2);
        }
        schemaTypeImpl.startJavaizing();
        secondPassProcessType(schemaTypeImpl);
        schemaTypeImpl.finishJavaizing();
    }

    private static void verifyInterfaceNameCollisions(Set set, StscState stscState) {
        BindingConfig bindingConfig = stscState.getBindingConfig();
        if (bindingConfig == null) {
            return;
        }
        InterfaceExtension[] interfaceExtensions = bindingConfig.getInterfaceExtensions();
        for (int i10 = 0; i10 < interfaceExtensions.length; i10++) {
            if (set.contains(interfaceExtensions[i10].getInterface().toLowerCase())) {
                StringBuffer stringBuffer = new StringBuffer("InterfaceExtension interface '");
                stringBuffer.append(interfaceExtensions[i10].getInterface());
                stringBuffer.append("' creates a name collision with one of the generated interfaces or classes.");
                stscState.error(stringBuffer.toString(), 0, (XmlObject) null);
            }
            String staticHandler = interfaceExtensions[i10].getStaticHandler();
            if (staticHandler != null && set.contains(staticHandler.toLowerCase())) {
                stscState.error(X.i("InterfaceExtension handler class '", staticHandler, "' creates a name collision with one of the generated interfaces or classes."), 0, (XmlObject) null);
            }
        }
        for (PrePostExtension prePostExtension : bindingConfig.getPrePostExtensions()) {
            String staticHandler2 = prePostExtension.getStaticHandler();
            if (staticHandler2 != null && set.contains(staticHandler2.toLowerCase())) {
                stscState.error(X.i("PrePostExtension handler class '", staticHandler2, "' creates a name collision with one of the generated interfaces or classes."), 0, (XmlObject) null);
            }
        }
    }
}
