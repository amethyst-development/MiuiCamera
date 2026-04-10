package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.File;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.xmlbeans.Filer;
import org.apache.xmlbeans.SchemaAnnotation;
import org.apache.xmlbeans.SchemaAttributeGroup;
import org.apache.xmlbeans.SchemaComponent;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaModelGroup;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.values.XmlIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlStringImpl;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class BuiltinSchemaTypeSystem extends SchemaTypeLoaderBase implements SchemaTypeSystem {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final SchemaAnnotation[] EMPTY_SCHEMAANNOTATION_ARRAY;
    private static final SchemaAttributeGroup[] EMPTY_SCHEMAATTRIBUTEGROUP_ARRAY;
    private static final SchemaGlobalAttribute[] EMPTY_SCHEMAATTRIBUTE_ARRAY;
    private static final SchemaGlobalElement[] EMPTY_SCHEMAELEMENT_ARRAY;
    private static final SchemaModelGroup[] EMPTY_SCHEMAMODELGROUP_ARRAY;
    private static final SchemaType.Ref[] EMPTY_SCHEMATYPEREF_ARRAY;
    private static final SchemaType[] EMPTY_SCHEMATYPE_ARRAY;
    private static final XmlValueRef[] FACETS_BUILTIN_LIST;
    private static final XmlValueRef[] FACETS_BYTE;
    private static final XmlValueRef[] FACETS_INT;
    private static final XmlValueRef[] FACETS_INTEGER;
    static final XmlValueRef[] FACETS_LIST;
    private static final XmlValueRef[] FACETS_LONG;
    private static final XmlValueRef[] FACETS_NEGATIVE;
    private static final XmlValueRef[] FACETS_NONE;
    private static final XmlValueRef[] FACETS_NONNEGATIVE;
    private static final XmlValueRef[] FACETS_NONPOSITIVE;
    private static final XmlValueRef[] FACETS_POSITIVE;
    private static final XmlValueRef[] FACETS_SHORT;
    static final XmlValueRef[] FACETS_UNION;
    private static final XmlValueRef[] FACETS_UNSIGNED_BYTE;
    private static final XmlValueRef[] FACETS_UNSIGNED_INT;
    private static final XmlValueRef[] FACETS_UNSIGNED_LONG;
    private static final XmlValueRef[] FACETS_UNSIGNED_SHORT;
    private static final XmlValueRef[] FACETS_WS_COLLAPSE;
    private static final XmlValueRef[] FACETS_WS_PRESERVE;
    private static final XmlValueRef[] FACETS_WS_REPLACE;
    private static final boolean[] FIXED_FACETS_INTEGER;
    static final boolean[] FIXED_FACETS_LIST;
    private static final boolean[] FIXED_FACETS_NONE;
    static final boolean[] FIXED_FACETS_UNION;
    private static final boolean[] FIXED_FACETS_WS;
    public static final SchemaTypeImpl ST_ANY_SIMPLE;
    public static final SchemaTypeImpl ST_ANY_TYPE;
    public static final SchemaTypeImpl ST_ANY_URI;
    public static final SchemaTypeImpl ST_BASE_64_BINARY;
    public static final SchemaTypeImpl ST_BOOLEAN;
    public static final SchemaTypeImpl ST_BYTE;
    public static final SchemaTypeImpl ST_DATE;
    public static final SchemaTypeImpl ST_DATE_TIME;
    public static final SchemaTypeImpl ST_DECIMAL;
    public static final SchemaTypeImpl ST_DOUBLE;
    public static final SchemaTypeImpl ST_DURATION;
    public static final SchemaTypeImpl ST_ENTITIES;
    public static final SchemaTypeImpl ST_ENTITY;
    public static final SchemaTypeImpl ST_FLOAT;
    public static final SchemaTypeImpl ST_G_DAY;
    public static final SchemaTypeImpl ST_G_MONTH;
    public static final SchemaTypeImpl ST_G_MONTH_DAY;
    public static final SchemaTypeImpl ST_G_YEAR;
    public static final SchemaTypeImpl ST_G_YEAR_MONTH;
    public static final SchemaTypeImpl ST_HEX_BINARY;
    public static final SchemaTypeImpl ST_ID;
    public static final SchemaTypeImpl ST_IDREF;
    public static final SchemaTypeImpl ST_IDREFS;
    public static final SchemaTypeImpl ST_INT;
    public static final SchemaTypeImpl ST_INTEGER;
    public static final SchemaTypeImpl ST_LANGUAGE;
    public static final SchemaTypeImpl ST_LONG;
    public static final SchemaTypeImpl ST_NAME;
    public static final SchemaTypeImpl ST_NCNAME;
    public static final SchemaTypeImpl ST_NEGATIVE_INTEGER;
    public static final SchemaTypeImpl ST_NMTOKEN;
    public static final SchemaTypeImpl ST_NMTOKENS;
    public static final SchemaTypeImpl ST_NON_NEGATIVE_INTEGER;
    public static final SchemaTypeImpl ST_NON_POSITIVE_INTEGER;
    public static final SchemaTypeImpl ST_NORMALIZED_STRING;
    public static final SchemaTypeImpl ST_NOTATION;
    public static final SchemaTypeImpl ST_NO_TYPE;
    public static final SchemaTypeImpl ST_POSITIVE_INTEGER;
    public static final SchemaTypeImpl ST_QNAME;
    public static final SchemaTypeImpl ST_SHORT;
    public static final SchemaTypeImpl ST_STRING;
    public static final SchemaTypeImpl ST_TIME;
    public static final SchemaTypeImpl ST_TOKEN;
    public static final SchemaTypeImpl ST_UNSIGNED_BYTE;
    public static final SchemaTypeImpl ST_UNSIGNED_INT;
    public static final SchemaTypeImpl ST_UNSIGNED_LONG;
    public static final SchemaTypeImpl ST_UNSIGNED_SHORT;
    private static final XmlValueRef XMLSTR_COLLAPSE;
    private static final XmlValueRef XMLSTR_PRESERVE;
    private static final XmlValueRef XMLSTR_REPLACE;
    private static BuiltinSchemaTypeSystem _global;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$BuiltinSchemaTypeSystem;
    private SchemaContainer _container;
    private Map _typeMap = new HashMap();
    private SchemaTypeImpl[] _typeArray = new SchemaTypeImpl[47];
    private Map _handlesToObjects = new HashMap();
    private Map _objectsToHandles = new HashMap();
    private Map _typesByClassname = new HashMap();

    static {
        if (class$org$apache$xmlbeans$impl$schema$BuiltinSchemaTypeSystem == null) {
            class$org$apache$xmlbeans$impl$schema$BuiltinSchemaTypeSystem = class$("org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem");
        }
        $assertionsDisabled = true;
        EMPTY_SCHEMATYPE_ARRAY = new SchemaType[0];
        EMPTY_SCHEMATYPEREF_ARRAY = new SchemaType.Ref[0];
        EMPTY_SCHEMAELEMENT_ARRAY = new SchemaGlobalElement[0];
        EMPTY_SCHEMAATTRIBUTE_ARRAY = new SchemaGlobalAttribute[0];
        EMPTY_SCHEMAMODELGROUP_ARRAY = new SchemaModelGroup[0];
        EMPTY_SCHEMAATTRIBUTEGROUP_ARRAY = new SchemaAttributeGroup[0];
        EMPTY_SCHEMAANNOTATION_ARRAY = new SchemaAnnotation[0];
        BuiltinSchemaTypeSystem builtinSchemaTypeSystem = new BuiltinSchemaTypeSystem();
        _global = builtinSchemaTypeSystem;
        ST_ANY_TYPE = builtinSchemaTypeSystem.getBuiltinType(1);
        ST_ANY_SIMPLE = _global.getBuiltinType(2);
        ST_BOOLEAN = _global.getBuiltinType(3);
        ST_BASE_64_BINARY = _global.getBuiltinType(4);
        ST_HEX_BINARY = _global.getBuiltinType(5);
        ST_ANY_URI = _global.getBuiltinType(6);
        ST_QNAME = _global.getBuiltinType(7);
        ST_NOTATION = _global.getBuiltinType(8);
        ST_FLOAT = _global.getBuiltinType(9);
        ST_DOUBLE = _global.getBuiltinType(10);
        ST_DECIMAL = _global.getBuiltinType(11);
        ST_STRING = _global.getBuiltinType(12);
        ST_DURATION = _global.getBuiltinType(13);
        ST_DATE_TIME = _global.getBuiltinType(14);
        ST_TIME = _global.getBuiltinType(15);
        ST_DATE = _global.getBuiltinType(16);
        ST_G_YEAR_MONTH = _global.getBuiltinType(17);
        ST_G_YEAR = _global.getBuiltinType(18);
        ST_G_MONTH_DAY = _global.getBuiltinType(19);
        ST_G_DAY = _global.getBuiltinType(20);
        ST_G_MONTH = _global.getBuiltinType(21);
        ST_INTEGER = _global.getBuiltinType(22);
        ST_LONG = _global.getBuiltinType(23);
        ST_INT = _global.getBuiltinType(24);
        ST_SHORT = _global.getBuiltinType(25);
        ST_BYTE = _global.getBuiltinType(26);
        ST_NON_POSITIVE_INTEGER = _global.getBuiltinType(27);
        ST_NEGATIVE_INTEGER = _global.getBuiltinType(28);
        ST_NON_NEGATIVE_INTEGER = _global.getBuiltinType(29);
        ST_POSITIVE_INTEGER = _global.getBuiltinType(30);
        ST_UNSIGNED_LONG = _global.getBuiltinType(31);
        ST_UNSIGNED_INT = _global.getBuiltinType(32);
        ST_UNSIGNED_SHORT = _global.getBuiltinType(33);
        ST_UNSIGNED_BYTE = _global.getBuiltinType(34);
        ST_NORMALIZED_STRING = _global.getBuiltinType(35);
        ST_TOKEN = _global.getBuiltinType(36);
        ST_NAME = _global.getBuiltinType(37);
        ST_NCNAME = _global.getBuiltinType(38);
        ST_LANGUAGE = _global.getBuiltinType(39);
        ST_ID = _global.getBuiltinType(40);
        ST_IDREF = _global.getBuiltinType(41);
        ST_IDREFS = _global.getBuiltinType(42);
        ST_ENTITY = _global.getBuiltinType(43);
        ST_ENTITIES = _global.getBuiltinType(44);
        ST_NMTOKEN = _global.getBuiltinType(45);
        ST_NMTOKENS = _global.getBuiltinType(46);
        ST_NO_TYPE = _global.getBuiltinType(0);
        XMLSTR_PRESERVE = buildString("preserve");
        XMLSTR_REPLACE = buildString("preserve");
        XMLSTR_COLLAPSE = buildString("preserve");
        XmlValueRef[] xmlValueRefArr = {null, null, null, null, null, null, null, null, null, null, null, null};
        FACETS_NONE = xmlValueRefArr;
        boolean[] zArr = {false, false, false, false, false, false, false, false, false, false, false, false};
        FIXED_FACETS_NONE = zArr;
        XmlValueRef[] xmlValueRefArr2 = {null, null, null, null, null, null, null, null, null, build_wsstring(3), null, null};
        FACETS_WS_COLLAPSE = xmlValueRefArr2;
        FACETS_WS_REPLACE = new XmlValueRef[]{null, null, null, null, null, null, null, null, null, build_wsstring(2), null, null};
        FACETS_WS_PRESERVE = new XmlValueRef[]{null, null, null, null, null, null, null, null, null, build_wsstring(1), null, null};
        BigInteger bigInteger = BigInteger.ZERO;
        FACETS_INTEGER = new XmlValueRef[]{null, null, null, null, null, null, null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_LONG = new XmlValueRef[]{null, null, null, null, buildInteger(BigInteger.valueOf(Long.MIN_VALUE)), buildInteger(BigInteger.valueOf(Long.MAX_VALUE)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_INT = new XmlValueRef[]{null, null, null, null, buildInteger(BigInteger.valueOf(-2147483648L)), buildInteger(BigInteger.valueOf(2147483647L)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_SHORT = new XmlValueRef[]{null, null, null, null, buildInteger(BigInteger.valueOf(-32768L)), buildInteger(BigInteger.valueOf(32767L)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_BYTE = new XmlValueRef[]{null, null, null, null, buildInteger(BigInteger.valueOf(-128L)), buildInteger(BigInteger.valueOf(127L)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_NONNEGATIVE = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger), null, null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        BigInteger bigInteger2 = BigInteger.ONE;
        FACETS_POSITIVE = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger2), null, null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_NONPOSITIVE = new XmlValueRef[]{null, null, null, null, null, buildInteger(bigInteger), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_NEGATIVE = new XmlValueRef[]{null, null, null, null, null, buildInteger(bigInteger2.negate()), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_UNSIGNED_LONG = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger), buildInteger(new BigInteger("18446744073709551615")), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_UNSIGNED_INT = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger), buildInteger(BigInteger.valueOf(4294967295L)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_UNSIGNED_SHORT = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger), buildInteger(BigInteger.valueOf(WebSocketProtocol.PAYLOAD_SHORT_MAX)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_UNSIGNED_BYTE = new XmlValueRef[]{null, null, null, null, buildInteger(bigInteger), buildInteger(BigInteger.valueOf(255L)), null, null, buildNnInteger(bigInteger), build_wsstring(3), null, null};
        FACETS_BUILTIN_LIST = new XmlValueRef[]{null, buildNnInteger(bigInteger2), null, null, null, null, null, null, null, build_wsstring(3), null, null};
        boolean[] zArr2 = {false, false, false, false, false, false, false, false, false, true, false, false};
        FIXED_FACETS_WS = zArr2;
        FIXED_FACETS_INTEGER = new boolean[]{false, false, false, false, false, false, false, false, true, true, false, false};
        FACETS_UNION = xmlValueRefArr;
        FIXED_FACETS_UNION = zArr;
        FACETS_LIST = xmlValueRefArr2;
        FIXED_FACETS_LIST = zArr2;
        for (int i10 = 0; i10 <= 46; i10++) {
            _global.fillInType(i10);
        }
    }

    private BuiltinSchemaTypeSystem() {
        SchemaContainer schemaContainer = new SchemaContainer("http://www.w3.org/2001/XMLSchema");
        this._container = schemaContainer;
        schemaContainer.setTypeSystem(this);
        setupBuiltin(1, "anyType", "org.apache.xmlbeans.XmlObject");
        setupBuiltin(2, "anySimpleType", "org.apache.xmlbeans.XmlAnySimpleType");
        setupBuiltin(3, "boolean", "org.apache.xmlbeans.XmlBoolean");
        setupBuiltin(4, XmlErrorCodes.BASE64BINARY, "org.apache.xmlbeans.XmlBase64Binary");
        setupBuiltin(5, XmlErrorCodes.HEXBINARY, "org.apache.xmlbeans.XmlHexBinary");
        setupBuiltin(6, XmlErrorCodes.ANYURI, "org.apache.xmlbeans.XmlAnyURI");
        setupBuiltin(7, XmlErrorCodes.QNAME, "org.apache.xmlbeans.XmlQName");
        setupBuiltin(8, "NOTATION", "org.apache.xmlbeans.XmlNOTATION");
        setupBuiltin(9, "float", "org.apache.xmlbeans.XmlFloat");
        setupBuiltin(10, XmlErrorCodes.DOUBLE, "org.apache.xmlbeans.XmlDouble");
        setupBuiltin(11, XmlErrorCodes.DECIMAL, "org.apache.xmlbeans.XmlDecimal");
        setupBuiltin(12, TypedValues.Custom.S_STRING, "org.apache.xmlbeans.XmlString");
        setupBuiltin(13, "duration", "org.apache.xmlbeans.XmlDuration");
        setupBuiltin(14, "dateTime", "org.apache.xmlbeans.XmlDateTime");
        setupBuiltin(15, "time", "org.apache.xmlbeans.XmlTime");
        setupBuiltin(16, "date", "org.apache.xmlbeans.XmlDate");
        setupBuiltin(17, "gYearMonth", "org.apache.xmlbeans.XmlGYearMonth");
        setupBuiltin(18, "gYear", "org.apache.xmlbeans.XmlGYear");
        setupBuiltin(19, "gMonthDay", "org.apache.xmlbeans.XmlGMonthDay");
        setupBuiltin(20, "gDay", "org.apache.xmlbeans.XmlGDay");
        setupBuiltin(21, "gMonth", "org.apache.xmlbeans.XmlGMonth");
        setupBuiltin(22, "integer", "org.apache.xmlbeans.XmlInteger");
        setupBuiltin(23, XmlErrorCodes.LONG, "org.apache.xmlbeans.XmlLong");
        setupBuiltin(24, XmlErrorCodes.INT, "org.apache.xmlbeans.XmlInt");
        setupBuiltin(25, "short", "org.apache.xmlbeans.XmlShort");
        setupBuiltin(26, "byte", "org.apache.xmlbeans.XmlByte");
        setupBuiltin(27, "nonPositiveInteger", "org.apache.xmlbeans.XmlNonPositiveInteger");
        setupBuiltin(28, "negativeInteger", "org.apache.xmlbeans.XmlNegativeInteger");
        setupBuiltin(29, "nonNegativeInteger", "org.apache.xmlbeans.XmlNonNegativeInteger");
        setupBuiltin(30, "positiveInteger", "org.apache.xmlbeans.XmlPositiveInteger");
        setupBuiltin(31, "unsignedLong", "org.apache.xmlbeans.XmlUnsignedLong");
        setupBuiltin(32, "unsignedInt", "org.apache.xmlbeans.XmlUnsignedInt");
        setupBuiltin(33, "unsignedShort", "org.apache.xmlbeans.XmlUnsignedShort");
        setupBuiltin(34, "unsignedByte", "org.apache.xmlbeans.XmlUnsignedByte");
        setupBuiltin(35, "normalizedString", "org.apache.xmlbeans.XmlNormalizedString");
        setupBuiltin(36, "token", "org.apache.xmlbeans.XmlToken");
        setupBuiltin(37, "Name", "org.apache.xmlbeans.XmlName");
        setupBuiltin(38, XmlErrorCodes.NCNAME, "org.apache.xmlbeans.XmlNCName");
        setupBuiltin(39, IjkMediaMeta.IJKM_KEY_LANGUAGE, "org.apache.xmlbeans.XmlLanguage");
        setupBuiltin(40, "ID", "org.apache.xmlbeans.XmlID");
        setupBuiltin(41, "IDREF", "org.apache.xmlbeans.XmlIDREF");
        setupBuiltin(42, "IDREFS", "org.apache.xmlbeans.XmlIDREFS");
        setupBuiltin(43, "ENTITY", "org.apache.xmlbeans.XmlENTITY");
        setupBuiltin(44, "ENTITIES", "org.apache.xmlbeans.XmlENTITIES");
        setupBuiltin(45, XmlErrorCodes.NMTOKEN, "org.apache.xmlbeans.XmlNMTOKEN");
        setupBuiltin(46, "NMTOKENS", "org.apache.xmlbeans.XmlNMTOKENS");
        setupBuiltin(0, null, null);
        this._container.setImmutable();
    }

    private static XmlValueRef buildInteger(BigInteger bigInteger) {
        if (bigInteger == null) {
            return null;
        }
        try {
            XmlIntegerImpl xmlIntegerImpl = new XmlIntegerImpl();
            xmlIntegerImpl.set(bigInteger);
            xmlIntegerImpl.setImmutable();
            return new XmlValueRef(xmlIntegerImpl);
        } catch (XmlValueOutOfRangeException unused) {
            return null;
        }
    }

    private static XmlValueRef buildNnInteger(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0) {
            return null;
        }
        try {
            XmlIntegerImpl xmlIntegerImpl = new XmlIntegerImpl();
            xmlIntegerImpl.set(bigInteger);
            xmlIntegerImpl.setImmutable();
            return new XmlValueRef(xmlIntegerImpl);
        } catch (XmlValueOutOfRangeException unused) {
            return null;
        }
    }

    private static XmlValueRef buildString(String str) {
        if (str == null) {
            return null;
        }
        try {
            XmlStringImpl xmlStringImpl = new XmlStringImpl();
            xmlStringImpl.set(str);
            xmlStringImpl.setImmutable();
            return new XmlValueRef(xmlStringImpl);
        } catch (XmlValueOutOfRangeException unused) {
            return null;
        }
    }

    private static XmlValueRef build_wsstring(int i10) {
        if (i10 == 1) {
            return XMLSTR_PRESERVE;
        }
        if (i10 == 2) {
            return XMLSTR_REPLACE;
        }
        if (i10 != 3) {
            return null;
        }
        return XMLSTR_COLLAPSE;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static SchemaTypeSystem get() {
        return _global;
    }

    private SchemaTypeImpl getBuiltinType(int i10) {
        return this._typeArray[i10];
    }

    public static SchemaType getNoType() {
        return ST_NO_TYPE;
    }

    private void setupBuiltin(int i10, String str, String str2) {
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(this._container, true);
        this._container.addGlobalType(schemaTypeImpl.getRef());
        QName qNameForLNS = str == null ? null : QNameHelper.forLNS(str, "http://www.w3.org/2001/XMLSchema");
        if (str == null) {
            str = "NO_TYPE";
        }
        String strConcat = "_BI_".concat(str);
        schemaTypeImpl.setName(qNameForLNS);
        schemaTypeImpl.setBuiltinTypeCode(i10);
        if (str2 != null) {
            schemaTypeImpl.setFullJavaName(str2);
        }
        this._typeArray[i10] = schemaTypeImpl;
        this._typeMap.put(qNameForLNS, schemaTypeImpl);
        this._handlesToObjects.put(strConcat, schemaTypeImpl);
        this._objectsToHandles.put(schemaTypeImpl, strConcat);
        if (str2 != null) {
            this._typesByClassname.put(str2, schemaTypeImpl);
        }
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaAnnotation[] annotations() {
        return EMPTY_SCHEMAANNOTATION_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaAttributeGroup[] attributeGroups() {
        return EMPTY_SCHEMAATTRIBUTEGROUP_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] attributeTypes() {
        return EMPTY_SCHEMATYPE_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] documentTypes() {
        return EMPTY_SCHEMATYPE_ARRAY;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0148  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void fillInType(int r14) {
        /*
            r13 = this;
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r13 = r13.getBuiltinType(r14)
            r0 = 3
            r6 = 0
            r1 = 0
            r7 = 1
            switch(r14) {
                case 0: goto L71;
                case 1: goto L6d;
                case 2: goto L6a;
                case 3: goto L67;
                case 4: goto L67;
                case 5: goto L67;
                case 6: goto L67;
                case 7: goto L67;
                case 8: goto L67;
                case 9: goto L67;
                case 10: goto L67;
                case 11: goto L67;
                case 12: goto L67;
                case 13: goto L67;
                case 14: goto L67;
                case 15: goto L67;
                case 16: goto L67;
                case 17: goto L67;
                case 18: goto L67;
                case 19: goto L67;
                case 20: goto L67;
                case 21: goto L67;
                case 22: goto L64;
                case 23: goto L61;
                case 24: goto L5e;
                case 25: goto L5b;
                case 26: goto L58;
                case 27: goto L55;
                case 28: goto L52;
                case 29: goto L4f;
                case 30: goto L4c;
                case 31: goto L49;
                case 32: goto L46;
                case 33: goto L43;
                case 34: goto L40;
                case 35: goto L3d;
                case 36: goto L3a;
                case 37: goto L37;
                case 38: goto L34;
                case 39: goto L31;
                case 40: goto L2c;
                case 41: goto L2c;
                case 42: goto L17;
                case 43: goto L2c;
                case 44: goto L17;
                case 45: goto L31;
                case 46: goto L17;
                default: goto Lb;
            }
        Lb:
            boolean r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.$assertionsDisabled
            if (r2 == 0) goto L11
            goto L6a
        L11:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L17:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_ANY_SIMPLE
            r3 = 42
            if (r14 != r3) goto L22
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r3 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_IDREF
        L1f:
            r4 = r0
            goto L75
        L22:
            r3 = 44
            if (r14 != r3) goto L29
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r3 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_ENTITY
            goto L1f
        L29:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r3 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NMTOKEN
            goto L1f
        L2c:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NCNAME
        L2e:
            r3 = r1
            r4 = r7
            goto L75
        L31:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_TOKEN
            goto L2e
        L34:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NAME
            goto L2e
        L37:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_TOKEN
            goto L2e
        L3a:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NORMALIZED_STRING
            goto L2e
        L3d:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_STRING
            goto L2e
        L40:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_UNSIGNED_SHORT
            goto L2e
        L43:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_UNSIGNED_INT
            goto L2e
        L46:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_UNSIGNED_LONG
            goto L2e
        L49:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NON_NEGATIVE_INTEGER
            goto L2e
        L4c:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NON_NEGATIVE_INTEGER
            goto L2e
        L4f:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_INTEGER
            goto L2e
        L52:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_NON_POSITIVE_INTEGER
            goto L2e
        L55:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_INTEGER
            goto L2e
        L58:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_SHORT
            goto L2e
        L5b:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_INT
            goto L2e
        L5e:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_LONG
            goto L2e
        L61:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_INTEGER
            goto L2e
        L64:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_DECIMAL
            goto L2e
        L67:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_ANY_SIMPLE
            goto L2e
        L6a:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_ANY_TYPE
            goto L2e
        L6d:
            r2 = r1
            r3 = r2
        L6f:
            r4 = r6
            goto L75
        L71:
            org.apache.xmlbeans.impl.schema.SchemaTypeImpl r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.ST_ANY_TYPE
            r3 = r1
            goto L6f
        L75:
            r13.setDerivationType(r7)
            r13.setSimpleTypeVariety(r4)
            if (r4 == 0) goto L81
            r13.setSimpleType(r7)
            goto L90
        L81:
            boolean r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.$assertionsDisabled
            if (r5 != 0) goto L90
            if (r14 == r7) goto L90
            if (r14 != 0) goto L8a
            goto L90
        L8a:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L90:
            if (r2 != 0) goto L94
            r5 = r1
            goto L98
        L94:
            org.apache.xmlbeans.SchemaType$Ref r5 = r2.getRef()
        L98:
            r13.setBaseTypeRef(r5)
            if (r2 != 0) goto L9f
            r5 = r6
            goto La4
        L9f:
            int r5 = r2.getBaseDepth()
            int r5 = r5 + r7
        La4:
            r13.setBaseDepth(r5)
            if (r3 != 0) goto Lab
            r3 = r1
            goto Laf
        Lab:
            org.apache.xmlbeans.SchemaType$Ref r3 = r3.getRef()
        Laf:
            r13.setListItemTypeRef(r3)
            r3 = 2
            if (r14 < r3) goto Lc1
            r5 = 21
            if (r14 > r5) goto Lc1
            org.apache.xmlbeans.SchemaType$Ref r2 = r13.getRef()
            r13.setPrimitiveTypeRef(r2)
            goto Lef
        Lc1:
            if (r4 != r7) goto Lef
            if (r2 == 0) goto Le3
            org.apache.xmlbeans.SchemaType r4 = r2.getPrimitiveType()
            if (r4 == 0) goto Ld7
            org.apache.xmlbeans.SchemaType r2 = r2.getPrimitiveType()
            org.apache.xmlbeans.SchemaType$Ref r2 = r2.getRef()
            r13.setPrimitiveTypeRef(r2)
            goto Lef
        Ld7:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Base.gpt was null for "
            java.lang.String r14 = androidx.appcompat.widget.a.f(r0, r14)
            r13.<init>(r14)
            throw r13
        Le3:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Base was null for "
            java.lang.String r14 = androidx.appcompat.widget.a.f(r0, r14)
            r13.<init>(r14)
            throw r13
        Lef:
            r2 = 64
            r4 = 32
            r5 = 16
            r8 = 1000000(0xf4240, float:1.401298E-39)
            switch(r14) {
                case 0: goto L182;
                case 1: goto L182;
                case 2: goto L182;
                case 3: goto L17d;
                case 4: goto L17d;
                case 5: goto L17d;
                case 6: goto L17d;
                case 7: goto L17d;
                case 8: goto L17d;
                case 9: goto L17d;
                case 10: goto L17d;
                case 11: goto L175;
                case 12: goto L16d;
                case 13: goto L17d;
                case 14: goto L17d;
                case 15: goto L17d;
                case 16: goto L17d;
                case 17: goto L17d;
                case 18: goto L17d;
                case 19: goto L17d;
                case 20: goto L17d;
                case 21: goto L17d;
                case 22: goto L168;
                case 23: goto L163;
                case 24: goto L15e;
                case 25: goto L159;
                case 26: goto L152;
                case 27: goto L14d;
                case 28: goto L148;
                case 29: goto L143;
                case 30: goto L13e;
                case 31: goto L139;
                case 32: goto L130;
                case 33: goto L129;
                case 34: goto L123;
                case 35: goto L11a;
                case 36: goto L110;
                case 37: goto L110;
                case 38: goto L110;
                case 39: goto L110;
                case 40: goto L110;
                case 41: goto L110;
                case 42: goto L110;
                case 43: goto L110;
                case 44: goto L107;
                case 45: goto L110;
                case 46: goto L107;
                default: goto Lfb;
            }
        Lfb:
            boolean r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.$assertionsDisabled
            if (r0 == 0) goto L101
            goto L182
        L101:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L107:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_BUILTIN_LIST
            boolean[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_NONE
        L10b:
            r4 = r2
            r2 = r6
            r8 = r2
            goto L187
        L110:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_WS_COLLAPSE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_NONE
        L114:
            r8 = r6
        L115:
            r12 = r2
            r2 = r0
            r0 = r12
            goto L187
        L11a:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_WS_REPLACE
            boolean[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_NONE
            r4 = r2
            r2 = r3
            r8 = r6
            goto L187
        L123:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_UNSIGNED_BYTE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
        L127:
            r8 = r5
            goto L115
        L129:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_UNSIGNED_SHORT
            boolean[] r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
        L12d:
            r8 = r4
            r4 = r5
            goto L115
        L130:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_UNSIGNED_INT
            boolean[] r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
        L134:
            r8 = r2
            r2 = r0
            r0 = r4
            r4 = r5
            goto L187
        L139:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_UNSIGNED_LONG
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L13e:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_POSITIVE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L143:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_NONNEGATIVE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L148:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_NEGATIVE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L14d:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_NONPOSITIVE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L152:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_BYTE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            r5 = 8
            goto L127
        L159:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_SHORT
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L127
        L15e:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_INT
            boolean[] r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L12d
        L163:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_LONG
            boolean[] r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L134
        L168:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_INTEGER
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_INTEGER
            goto L115
        L16d:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_WS_PRESERVE
            boolean[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_NONE
            r4 = r2
            r8 = r6
            r2 = r7
            goto L187
        L175:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_WS_COLLAPSE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_WS
            r5 = 1000001(0xf4241, float:1.4013E-39)
            goto L127
        L17d:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_WS_COLLAPSE
            boolean[] r4 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_WS
            goto L114
        L182:
            org.apache.xmlbeans.impl.schema.XmlValueRef[] r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FACETS_NONE
            boolean[] r2 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.FIXED_FACETS_NONE
            goto L10b
        L187:
            switch(r14) {
                case 0: goto L1a9;
                case 1: goto L1a9;
                case 2: goto L1a9;
                case 3: goto L1a4;
                case 4: goto L1a9;
                case 5: goto L1a9;
                case 6: goto L1a9;
                case 7: goto L1a9;
                case 8: goto L1a9;
                case 9: goto L19f;
                case 10: goto L19f;
                case 11: goto L19f;
                case 12: goto L1a9;
                case 13: goto L19a;
                case 14: goto L19a;
                case 15: goto L19a;
                case 16: goto L19a;
                case 17: goto L19a;
                case 18: goto L19a;
                case 19: goto L19a;
                case 20: goto L19a;
                case 21: goto L19a;
                case 22: goto L19f;
                case 23: goto L195;
                case 24: goto L195;
                case 25: goto L195;
                case 26: goto L195;
                case 27: goto L195;
                case 28: goto L195;
                case 29: goto L195;
                case 30: goto L195;
                case 31: goto L195;
                case 32: goto L195;
                case 33: goto L195;
                case 34: goto L195;
                case 35: goto L1a9;
                case 36: goto L1a9;
                case 37: goto L1a9;
                case 38: goto L1a9;
                case 39: goto L1a9;
                case 40: goto L1a9;
                case 41: goto L1a9;
                case 42: goto L1a9;
                case 43: goto L1a9;
                case 44: goto L1a9;
                case 45: goto L1a9;
                case 46: goto L1a9;
                default: goto L18a;
            }
        L18a:
            boolean r5 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.$assertionsDisabled
            if (r5 == 0) goto L18f
            goto L1a9
        L18f:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L195:
            r5 = r3
            r9 = r7
        L197:
            r10 = r9
            r11 = r10
            goto L1ac
        L19a:
            r9 = r6
            r10 = r9
            r11 = r10
            r5 = r7
            goto L1ac
        L19f:
            r5 = r3
            r9 = r6
            r11 = r9
            r10 = r7
            goto L1ac
        L1a4:
            r5 = r6
            r9 = r5
            r10 = r9
            r11 = r7
            goto L1ac
        L1a9:
            r5 = r6
            r9 = r5
            goto L197
        L1ac:
            r13.setBasicFacets(r0, r4)
            r13.setWhiteSpaceRule(r2)
            r13.setOrdered(r5)
            r13.setBounded(r9)
            r13.setNumeric(r10)
            r13.setFinite(r11)
            r13.setDecimalSize(r8)
            org.apache.xmlbeans.SchemaType$Ref[] r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.EMPTY_SCHEMATYPEREF_ARRAY
            r13.setAnonymousTypeRefs(r0)
            switch(r14) {
                case 37: goto L1d8;
                case 38: goto L1d5;
                case 39: goto L1d2;
                case 40: goto L1d0;
                case 41: goto L1d0;
                case 42: goto L1c9;
                case 43: goto L1d0;
                case 44: goto L1c9;
                case 45: goto L1cc;
                default: goto L1c9;
            }
        L1c9:
            r0 = r1
            r2 = r6
            goto L1db
        L1cc:
            java.lang.String r0 = "\\c+"
        L1ce:
            r2 = r7
            goto L1db
        L1d0:
            r0 = r1
            goto L1ce
        L1d2:
            java.lang.String r0 = "[a-zA-Z]{1,8}(-[a-zA-Z0-9]{1,8})*"
            goto L1ce
        L1d5:
            java.lang.String r0 = "[\\i-[:]][\\c-[:]]*"
            goto L1ce
        L1d8:
            java.lang.String r0 = "\\i\\c*"
            goto L1ce
        L1db:
            if (r0 == 0) goto L1f5
            org.apache.xmlbeans.impl.regex.RegularExpression r0 = org.apache.xmlbeans.impl.regex.SchemaRegularExpression.forPattern(r0)     // Catch: org.apache.xmlbeans.impl.regex.ParseException -> L1e2
            goto L1e7
        L1e2:
            boolean r0 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.$assertionsDisabled
            if (r0 == 0) goto L1ef
            r0 = r1
        L1e7:
            org.apache.xmlbeans.impl.regex.RegularExpression[] r0 = new org.apache.xmlbeans.impl.regex.RegularExpression[]{r0}
            r13.setPatterns(r0)
            goto L1f5
        L1ef:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L1f5:
            r13.setPatternFacet(r2)
            if (r14 != r7) goto L23a
            org.apache.xmlbeans.impl.schema.SchemaParticleImpl r14 = new org.apache.xmlbeans.impl.schema.SchemaParticleImpl
            r14.<init>()
            r0 = 5
            r14.setParticleType(r0)
            org.apache.xmlbeans.QNameSet r8 = org.apache.xmlbeans.QNameSet.ALL
            r14.setWildcardSet(r8)
            r14.setWildcardProcess(r3)
            java.math.BigInteger r0 = java.math.BigInteger.ZERO
            r14.setMinOccurs(r0)
            r14.setMaxOccurs(r1)
            r14.setTransitionRules(r8, r7)
            r14.setTransitionNotes(r8, r7)
            org.apache.xmlbeans.impl.schema.SchemaAttributeModelImpl r2 = new org.apache.xmlbeans.impl.schema.SchemaAttributeModelImpl
            r2.<init>()
            r2.setWildcardProcess(r3)
            r2.setWildcardSet(r8)
            r0 = 4
            r13.setComplexTypeVariety(r0)
            java.util.Map r4 = java.util.Collections.EMPTY_MAP
            r5 = 0
            r0 = r13
            r1 = r14
            r3 = r4
            r0.setContentModel(r1, r2, r3, r4, r5)
            org.apache.xmlbeans.SchemaType$Ref[] r14 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.EMPTY_SCHEMATYPEREF_ARRAY
            r13.setAnonymousTypeRefs(r14)
            r13.setWildcardSummary(r8, r7, r8, r7)
            goto L257
        L23a:
            if (r14 != 0) goto L257
            org.apache.xmlbeans.impl.schema.SchemaAttributeModelImpl r2 = new org.apache.xmlbeans.impl.schema.SchemaAttributeModelImpl
            r2.<init>()
            r13.setComplexTypeVariety(r7)
            java.util.Map r4 = java.util.Collections.EMPTY_MAP
            r5 = 0
            r1 = 0
            r0 = r13
            r3 = r4
            r0.setContentModel(r1, r2, r3, r4, r5)
            org.apache.xmlbeans.SchemaType$Ref[] r14 = org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.EMPTY_SCHEMATYPEREF_ARRAY
            r13.setAnonymousTypeRefs(r14)
            org.apache.xmlbeans.QNameSet r14 = org.apache.xmlbeans.QNameSet.EMPTY
            r13.setWildcardSummary(r14, r6, r14, r6)
        L257:
            r13.setOrderSensitive(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem.fillInType(int):void");
    }

    @Override // org.apache.xmlbeans.impl.schema.SchemaTypeLoaderBase, org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalAttribute findAttribute(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaAttributeGroup.Ref findAttributeGroupRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalAttribute.Ref findAttributeRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.schema.SchemaTypeLoaderBase, org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType findAttributeType(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findAttributeTypeRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.schema.SchemaTypeLoaderBase, org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType findDocumentType(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findDocumentTypeRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.schema.SchemaTypeLoaderBase, org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalElement findElement(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalElement.Ref findElementRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaIdentityConstraint.Ref findIdentityConstraintRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaModelGroup.Ref findModelGroupRef(QName qName) {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.schema.SchemaTypeLoaderBase, org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType findType(QName qName) {
        return (SchemaType) this._typeMap.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findTypeRef(QName qName) {
        SchemaType schemaTypeFindType = findType(qName);
        if (schemaTypeFindType == null) {
            return null;
        }
        return schemaTypeFindType.getRef();
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public ClassLoader getClassLoader() throws Throwable {
        Class clsClass$ = class$org$apache$xmlbeans$impl$schema$BuiltinSchemaTypeSystem;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem");
            class$org$apache$xmlbeans$impl$schema$BuiltinSchemaTypeSystem = clsClass$;
        }
        return clsClass$.getClassLoader();
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public String getName() {
        return "schema.typesystem.builtin";
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public InputStream getSourceAsStream(String str) {
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaGlobalAttribute[] globalAttributes() {
        return EMPTY_SCHEMAATTRIBUTE_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaGlobalElement[] globalElements() {
        return EMPTY_SCHEMAELEMENT_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] globalTypes() {
        SchemaTypeImpl[] schemaTypeImplArr = this._typeArray;
        int length = schemaTypeImplArr.length - 1;
        SchemaType[] schemaTypeArr = new SchemaType[length];
        System.arraycopy(schemaTypeImplArr, 1, schemaTypeArr, 0, length);
        return schemaTypeArr;
    }

    public String handleForType(SchemaType schemaType) {
        return (String) this._objectsToHandles.get(schemaType);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public boolean isNamespaceDefined(String str) {
        return str.equals("http://www.w3.org/2001/XMLSchema");
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaModelGroup[] modelGroups() {
        return EMPTY_SCHEMAMODELGROUP_ARRAY;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void resolve() {
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaComponent resolveHandle(String str) {
        return (SchemaComponent) this._handlesToObjects.get(str);
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void save(Filer filer) {
        throw new UnsupportedOperationException("The builtin schema type system cannot be saved.");
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void saveToDirectory(File file) {
        throw new UnsupportedOperationException("The builtin schema type system cannot be saved.");
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType typeForClassname(String str) {
        return (SchemaType) this._typesByClassname.get(str);
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType typeForHandle(String str) {
        return (SchemaType) this._handlesToObjects.get(str);
    }
}
