package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import A.X;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlByte;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlPositiveInteger;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlShort;
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.regex.ParseException;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;
import org.apache.xmlbeans.impl.xb.xsdschema.Facet;
import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument;

/* JADX INFO: loaded from: classes7.dex */
public class StscSimpleTypeResolver {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final RegularExpression[] EMPTY_REGEX_ARRAY;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscSimpleTypeResolver;
    private static final Map facetCodeMap;
    private static CodeForNameEntry[] facetCodes;

    public static class CodeForNameEntry {
        public int code;
        public QName name;

        public CodeForNameEntry(QName qName, int i10) {
            this.name = qName;
            this.code = i10;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscSimpleTypeResolver == null) {
            class$org$apache$xmlbeans$impl$schema$StscSimpleTypeResolver = class$("org.apache.xmlbeans.impl.schema.StscSimpleTypeResolver");
        }
        $assertionsDisabled = true;
        EMPTY_REGEX_ARRAY = new RegularExpression[0];
        facetCodes = new CodeForNameEntry[]{new CodeForNameEntry(QNameHelper.forLNS(SessionDescription.ATTR_LENGTH, "http://www.w3.org/2001/XMLSchema"), 0), new CodeForNameEntry(QNameHelper.forLNS("minLength", "http://www.w3.org/2001/XMLSchema"), 1), new CodeForNameEntry(QNameHelper.forLNS("maxLength", "http://www.w3.org/2001/XMLSchema"), 2), new CodeForNameEntry(QNameHelper.forLNS("pattern", "http://www.w3.org/2001/XMLSchema"), 10), new CodeForNameEntry(QNameHelper.forLNS("enumeration", "http://www.w3.org/2001/XMLSchema"), 11), new CodeForNameEntry(QNameHelper.forLNS("whiteSpace", "http://www.w3.org/2001/XMLSchema"), 9), new CodeForNameEntry(QNameHelper.forLNS("maxInclusive", "http://www.w3.org/2001/XMLSchema"), 5), new CodeForNameEntry(QNameHelper.forLNS("maxExclusive", "http://www.w3.org/2001/XMLSchema"), 6), new CodeForNameEntry(QNameHelper.forLNS("minInclusive", "http://www.w3.org/2001/XMLSchema"), 4), new CodeForNameEntry(QNameHelper.forLNS("minExclusive", "http://www.w3.org/2001/XMLSchema"), 3), new CodeForNameEntry(QNameHelper.forLNS("totalDigits", "http://www.w3.org/2001/XMLSchema"), 7), new CodeForNameEntry(QNameHelper.forLNS("fractionDigits", "http://www.w3.org/2001/XMLSchema"), 8)};
        facetCodeMap = buildFacetCodeMap();
    }

    private static Map buildFacetCodeMap() {
        HashMap map = new HashMap();
        int i10 = 0;
        while (true) {
            CodeForNameEntry[] codeForNameEntryArr = facetCodes;
            if (i10 >= codeForNameEntryArr.length) {
                return map;
            }
            CodeForNameEntry codeForNameEntry = codeForNameEntryArr[i10];
            map.put(codeForNameEntry.name, new Integer(codeForNameEntry.code));
            i10++;
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private static int decimalSizeOfType(SchemaTypeImpl schemaTypeImpl) {
        int iMathematicalSizeOfType = mathematicalSizeOfType(schemaTypeImpl);
        if (iMathematicalSizeOfType == 8 && !XmlByte.type.isAssignableFrom(schemaTypeImpl)) {
            iMathematicalSizeOfType = 16;
        }
        if (iMathematicalSizeOfType != 16 || XmlShort.type.isAssignableFrom(schemaTypeImpl) || XmlUnsignedByte.type.isAssignableFrom(schemaTypeImpl)) {
            return iMathematicalSizeOfType;
        }
        return 32;
    }

    public static boolean facetAppliesToType(int i10, SchemaTypeImpl schemaTypeImpl) {
        int simpleVariety = schemaTypeImpl.getSimpleVariety();
        if (simpleVariety == 2) {
            return i10 == 10 || i10 == 11;
        }
        if (simpleVariety == 3) {
            if (i10 != 0 && i10 != 1 && i10 != 2) {
                switch (i10) {
                    case 9:
                    case 10:
                    case 11:
                        break;
                    default:
                        return false;
                }
            }
            return true;
        }
        switch (schemaTypeImpl.getPrimitiveType().getBuiltinTypeCode()) {
            case 2:
                return false;
            case 3:
                return i10 == 9 || i10 == 10;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 12:
                if (i10 != 0 && i10 != 1 && i10 != 2) {
                    switch (i10) {
                        case 9:
                        case 10:
                        case 11:
                            break;
                        default:
                            return false;
                    }
                }
                return true;
            case 9:
            case 10:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                switch (i10) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        return true;
                    case 7:
                    case 8:
                    default:
                        return false;
                }
            case 11:
                switch (i10) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        return true;
                    default:
                        return false;
                }
            default:
                if ($assertionsDisabled) {
                    return false;
                }
                throw new AssertionError();
        }
    }

    private static boolean isDiscreteType(SchemaTypeImpl schemaTypeImpl) {
        int builtinTypeCode;
        if (schemaTypeImpl.getFacet(8) == null && (builtinTypeCode = schemaTypeImpl.getPrimitiveType().getBuiltinTypeCode()) != 3) {
            switch (builtinTypeCode) {
            }
            return true;
        }
        return true;
    }

    public static boolean isMultipleFacet(int i10) {
        return i10 == 11 || i10 == 10;
    }

    private static boolean isNumericPrimitive(SchemaType schemaType) {
        switch (schemaType.getBuiltinTypeCode()) {
            case 9:
            case 10:
            case 11:
                return true;
            default:
                return false;
        }
    }

    private static SchemaType.Ref[] makeRefArray(Collection collection) {
        SchemaType.Ref[] refArr = new SchemaType.Ref[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            refArr[i10] = ((SchemaType) it.next()).getRef();
            i10++;
        }
        return refArr;
    }

    private static XmlValueRef[] makeValueRefArray(XmlAnySimpleType[] xmlAnySimpleTypeArr) {
        int length = xmlAnySimpleTypeArr.length;
        XmlValueRef[] xmlValueRefArr = new XmlValueRef[length];
        for (int i10 = 0; i10 < length; i10++) {
            XmlAnySimpleType xmlAnySimpleType = xmlAnySimpleTypeArr[i10];
            xmlValueRefArr[i10] = xmlAnySimpleType == null ? null : new XmlValueRef(xmlAnySimpleType);
        }
        return xmlValueRefArr;
    }

    private static int mathematicalSizeOfType(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.getPrimitiveType().getBuiltinTypeCode() != 11) {
            return 0;
        }
        if (schemaTypeImpl.getFacet(8) == null || ((SimpleValue) schemaTypeImpl.getFacet(8)).getBigIntegerValue().signum() != 0) {
            return SchemaType.SIZE_BIG_DECIMAL;
        }
        BigInteger bigIntegerValueOf = null;
        BigInteger bigIntegerValue = schemaTypeImpl.getFacet(3) != null ? ((SimpleValue) schemaTypeImpl.getFacet(3)).getBigIntegerValue() : null;
        if (schemaTypeImpl.getFacet(4) != null) {
            bigIntegerValue = ((SimpleValue) schemaTypeImpl.getFacet(4)).getBigIntegerValue();
        }
        BigInteger bigIntegerValue2 = schemaTypeImpl.getFacet(5) != null ? ((SimpleValue) schemaTypeImpl.getFacet(5)).getBigIntegerValue() : null;
        if (schemaTypeImpl.getFacet(6) != null) {
            bigIntegerValue2 = ((SimpleValue) schemaTypeImpl.getFacet(6)).getBigIntegerValue();
        }
        if (schemaTypeImpl.getFacet(7) != null) {
            try {
                switch (((SimpleValue) schemaTypeImpl.getFacet(7)).getBigIntegerValue().intValue()) {
                    case 0:
                    case 1:
                    case 2:
                        bigIntegerValueOf = BigInteger.valueOf(99L);
                        break;
                    case 3:
                    case 4:
                        bigIntegerValueOf = BigInteger.valueOf(9999L);
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        bigIntegerValueOf = BigInteger.valueOf(999999999L);
                        break;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        bigIntegerValueOf = BigInteger.valueOf(999999999999999999L);
                        break;
                }
            } catch (XmlValueOutOfRangeException unused) {
            }
            if (bigIntegerValueOf != null) {
                BigInteger bigIntegerNegate = bigIntegerValueOf.negate();
                if (bigIntegerValue != null) {
                    bigIntegerNegate = bigIntegerValue.max(bigIntegerNegate);
                }
                bigIntegerValue = bigIntegerNegate;
                bigIntegerValue2 = bigIntegerValue2 == null ? bigIntegerValueOf : bigIntegerValue2.min(bigIntegerValueOf);
            }
        }
        if (bigIntegerValue == null || bigIntegerValue2 == null) {
            return 1000000;
        }
        if (bigIntegerValue.signum() < 0) {
            bigIntegerValue = bigIntegerValue.negate().subtract(BigInteger.ONE);
        }
        if (bigIntegerValue2.signum() < 0) {
            bigIntegerValue2 = bigIntegerValue2.negate().subtract(BigInteger.ONE);
        }
        BigInteger bigIntegerMax = bigIntegerValue2.max(bigIntegerValue);
        if (bigIntegerMax.compareTo(BigInteger.valueOf(127L)) <= 0) {
            return 8;
        }
        if (bigIntegerMax.compareTo(BigInteger.valueOf(32767L)) <= 0) {
            return 16;
        }
        if (bigIntegerMax.compareTo(BigInteger.valueOf(2147483647L)) <= 0) {
            return 32;
        }
        return bigIntegerMax.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0 ? 64 : 1000000;
    }

    private static int other_similar_limit(int i10) {
        if (i10 == 3) {
            return 4;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 6;
        }
        if (i10 == 6) {
            return 5;
        }
        if ($assertionsDisabled) {
            throw new IllegalStateException();
        }
        throw new AssertionError();
    }

    public static void resolveErrorSimpleType(SchemaTypeImpl schemaTypeImpl) {
        schemaTypeImpl.setSimpleTypeVariety(1);
        SchemaTypeImpl schemaTypeImpl2 = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl2.getBaseDepth() + 1);
        schemaTypeImpl.setPrimitiveTypeRef(schemaTypeImpl2.getRef());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e8, code lost:
    
        if (r7 == r11) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0357 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void resolveFacets(SchemaTypeImpl schemaTypeImpl, XmlObject xmlObject, SchemaTypeImpl schemaTypeImpl2) {
        ArrayList arrayList;
        int whiteSpaceRule;
        SchemaType baseEnumType;
        int i10;
        boolean[] zArr;
        Object[] objArr;
        XmlAnySimpleType facet;
        XmlAnySimpleType facet2;
        Object[] objArr2;
        char c6;
        Object[] objArr3;
        StscState stscState = StscState.get();
        boolean[] zArr2 = new boolean[12];
        XmlAnySimpleType[] basicFacets = schemaTypeImpl2.getBasicFacets();
        boolean[] fixedFacets = schemaTypeImpl2.getFixedFacets();
        boolean z4 = true;
        ArrayList arrayList2 = null;
        Object[] objArr4 = null;
        if (xmlObject != null) {
            XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
            boolean firstChild = xmlCursorNewCursor.toFirstChild();
            ArrayList arrayList3 = null;
            arrayList = null;
            whiteSpaceRule = 0;
            while (firstChild) {
                QName name = xmlCursorNewCursor.getName();
                String localPart = name.getLocalPart();
                int iTranslateFacetCode = translateFacetCode(name);
                if (iTranslateFacetCode == -1) {
                    zArr = zArr2;
                    objArr = objArr4;
                    i10 = whiteSpaceRule;
                    whiteSpaceRule = i10;
                    z4 = true;
                } else {
                    Facet facet3 = (Facet) xmlCursorNewCursor.getObject();
                    if (!facetAppliesToType(iTranslateFacetCode, schemaTypeImpl2)) {
                        stscState.error(XmlErrorCodes.FACETS_APPLICABLE, new Object[]{localPart, QNameHelper.pretty(schemaTypeImpl2.getName())}, facet3);
                    } else if (!zArr2[iTranslateFacetCode] || isMultipleFacet(iTranslateFacetCode)) {
                        zArr2[iTranslateFacetCode] = z4;
                        i10 = whiteSpaceRule;
                        switch (iTranslateFacetCode) {
                            case 0:
                                zArr = zArr2;
                                XmlNonNegativeInteger xmlNonNegativeIntegerBuildNnInteger = StscTranslator.buildNnInteger(facet3.getValue());
                                if (xmlNonNegativeIntegerBuildNnInteger == null) {
                                    stscState.error("Must be a nonnegative integer", 20, facet3);
                                } else if (!fixedFacets[iTranslateFacetCode] || basicFacets[iTranslateFacetCode].valueEquals(xmlNonNegativeIntegerBuildNnInteger)) {
                                    if (basicFacets[1] != null && ((facet2 = schemaTypeImpl2.getFacet(1)) == null || !facet2.valueEquals(basicFacets[1]) || facet2.compareValue(xmlNonNegativeIntegerBuildNnInteger) > 0)) {
                                        objArr = null;
                                        stscState.error(XmlErrorCodes.DATATYPE_LENGTH, (Object[]) null, facet3);
                                    } else if (basicFacets[2] == null || ((facet = schemaTypeImpl2.getFacet(2)) != null && facet.valueEquals(basicFacets[2]) && facet.compareValue(xmlNonNegativeIntegerBuildNnInteger) >= 0)) {
                                        objArr = null;
                                        basicFacets[iTranslateFacetCode] = xmlNonNegativeIntegerBuildNnInteger;
                                        whiteSpaceRule = i10;
                                        z4 = true;
                                        if (facet3.getFixed()) {
                                            fixedFacets[iTranslateFacetCode] = true;
                                        }
                                    } else {
                                        objArr = null;
                                        stscState.error(XmlErrorCodes.DATATYPE_LENGTH, (Object[]) null, facet3);
                                    }
                                    whiteSpaceRule = i10;
                                    z4 = true;
                                } else {
                                    stscState.error(XmlErrorCodes.FACET_FIXED, new Object[]{localPart}, facet3);
                                }
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                break;
                            case 1:
                            case 2:
                                XmlNonNegativeInteger xmlNonNegativeIntegerBuildNnInteger2 = StscTranslator.buildNnInteger(facet3.getValue());
                                if (xmlNonNegativeIntegerBuildNnInteger2 == null) {
                                    zArr = zArr2;
                                    stscState.error("Must be a nonnegative integer", 20, facet3);
                                } else {
                                    zArr = zArr2;
                                    if (!fixedFacets[iTranslateFacetCode] || basicFacets[iTranslateFacetCode].valueEquals(xmlNonNegativeIntegerBuildNnInteger2)) {
                                        if (basicFacets[0] != null) {
                                            XmlAnySimpleType facet4 = schemaTypeImpl2.getFacet(iTranslateFacetCode);
                                            if (facet4 == null || !facet4.valueEquals(xmlNonNegativeIntegerBuildNnInteger2) || (iTranslateFacetCode != 1 ? facet4.compareTo(basicFacets[0]) < 0 : facet4.compareTo(basicFacets[0]) > 0)) {
                                                objArr2 = null;
                                                stscState.error(XmlErrorCodes.DATATYPE_LENGTH, (Object[]) null, facet3);
                                                objArr = objArr2;
                                                whiteSpaceRule = i10;
                                                z4 = true;
                                            } else {
                                                c6 = 2;
                                                objArr2 = null;
                                            }
                                        } else {
                                            objArr2 = null;
                                            c6 = 2;
                                        }
                                        XmlAnySimpleType xmlAnySimpleType = basicFacets[c6];
                                        if (xmlAnySimpleType == null || xmlNonNegativeIntegerBuildNnInteger2.compareValue(xmlAnySimpleType) <= 0) {
                                            XmlAnySimpleType xmlAnySimpleType2 = basicFacets[1];
                                            if (xmlAnySimpleType2 == null || xmlNonNegativeIntegerBuildNnInteger2.compareValue(xmlAnySimpleType2) >= 0) {
                                                basicFacets[iTranslateFacetCode] = xmlNonNegativeIntegerBuildNnInteger2;
                                                objArr = null;
                                                whiteSpaceRule = i10;
                                                z4 = true;
                                                if (facet3.getFixed()) {
                                                }
                                            } else {
                                                stscState.error(XmlErrorCodes.DATATYPE_MIN_LENGTH_RESTRICTION, objArr2, facet3);
                                            }
                                        } else {
                                            stscState.error(XmlErrorCodes.DATATYPE_MAX_LENGTH_RESTRICTION, objArr2, facet3);
                                        }
                                        objArr = objArr2;
                                        whiteSpaceRule = i10;
                                        z4 = true;
                                    } else {
                                        stscState.error(XmlErrorCodes.FACET_FIXED, new Object[]{localPart}, facet3);
                                    }
                                }
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                if (zArr2[other_similar_limit(iTranslateFacetCode)]) {
                                    stscState.error("Cannot define both inclusive and exclusive limit in the same restriciton", 19, facet3);
                                } else {
                                    boolean z7 = iTranslateFacetCode == 3 || iTranslateFacetCode == 4;
                                    boolean z10 = iTranslateFacetCode == 3 || iTranslateFacetCode == 6;
                                    try {
                                        XmlAnySimpleType xmlAnySimpleTypeNewValue = schemaTypeImpl2.newValue(facet3.getValue(), true);
                                        if (!fixedFacets[iTranslateFacetCode] || basicFacets[iTranslateFacetCode].valueEquals(xmlAnySimpleTypeNewValue)) {
                                            XmlAnySimpleType xmlAnySimpleType3 = basicFacets[iTranslateFacetCode];
                                            if (xmlAnySimpleType3 != null) {
                                                int iCompareValue = xmlAnySimpleTypeNewValue.compareValue(xmlAnySimpleType3);
                                                if (iCompareValue != 2) {
                                                }
                                                stscState.error(z7 ? z10 ? "Must be greater than or equal to previous minExclusive" : "Must be greater than or equal to previous minInclusive" : z10 ? "Must be less than or equal to previous maxExclusive" : "Must be less than or equal to previous maxInclusive", 20, facet3);
                                            }
                                            basicFacets[iTranslateFacetCode] = xmlAnySimpleTypeNewValue;
                                            basicFacets[other_similar_limit(iTranslateFacetCode)] = null;
                                            zArr = zArr2;
                                            objArr = null;
                                            whiteSpaceRule = i10;
                                            z4 = true;
                                            if (facet3.getFixed()) {
                                            }
                                        } else {
                                            stscState.error(XmlErrorCodes.FACET_FIXED, new Object[]{localPart}, facet3);
                                        }
                                        break;
                                    } catch (XmlValueOutOfRangeException e) {
                                        if (iTranslateFacetCode == 3) {
                                            stscState.error(XmlErrorCodes.DATATYPE_MIN_EXCLUSIVE_RESTRICTION, new Object[]{e.getMessage()}, facet3);
                                        } else if (iTranslateFacetCode == 4) {
                                            stscState.error(XmlErrorCodes.DATATYPE_MIN_INCLUSIVE_RESTRICTION, new Object[]{e.getMessage()}, facet3);
                                        } else if (iTranslateFacetCode == 5) {
                                            stscState.error(XmlErrorCodes.DATATYPE_MAX_INCLUSIVE_RESTRICTION, new Object[]{e.getMessage()}, facet3);
                                        } else if (iTranslateFacetCode == 6) {
                                            stscState.error(XmlErrorCodes.DATATYPE_MAX_EXCLUSIVE_RESTRICTION, new Object[]{e.getMessage()}, facet3);
                                        }
                                    }
                                }
                                zArr = zArr2;
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                break;
                            case 7:
                                XmlPositiveInteger xmlPositiveIntegerBuildPosInteger = StscTranslator.buildPosInteger(facet3.getValue());
                                if (xmlPositiveIntegerBuildPosInteger == null) {
                                    stscState.error("Must be a positive integer", 20, facet3);
                                } else if (fixedFacets[iTranslateFacetCode] && !basicFacets[iTranslateFacetCode].valueEquals(xmlPositiveIntegerBuildPosInteger)) {
                                    stscState.error(XmlErrorCodes.FACET_FIXED, new Object[]{localPart}, facet3);
                                    zArr = zArr2;
                                    objArr = null;
                                    whiteSpaceRule = i10;
                                    z4 = true;
                                } else {
                                    XmlAnySimpleType xmlAnySimpleType4 = basicFacets[7];
                                    if (xmlAnySimpleType4 != null && xmlPositiveIntegerBuildPosInteger.compareValue(xmlAnySimpleType4) > 0) {
                                        stscState.error(XmlErrorCodes.DATATYPE_TOTAL_DIGITS_RESTRICTION, (Object[]) null, facet3);
                                    }
                                    basicFacets[iTranslateFacetCode] = xmlPositiveIntegerBuildPosInteger;
                                }
                                zArr = zArr2;
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                if (facet3.getFixed()) {
                                }
                                break;
                            case 8:
                                XmlNonNegativeInteger xmlNonNegativeIntegerBuildNnInteger3 = StscTranslator.buildNnInteger(facet3.getValue());
                                if (xmlNonNegativeIntegerBuildNnInteger3 == null) {
                                    stscState.error("Must be a nonnegative integer", 20, facet3);
                                } else if (fixedFacets[iTranslateFacetCode] && !basicFacets[iTranslateFacetCode].valueEquals(xmlNonNegativeIntegerBuildNnInteger3)) {
                                    stscState.error(XmlErrorCodes.FACET_FIXED, new Object[]{localPart}, facet3);
                                    zArr = zArr2;
                                    objArr = null;
                                    whiteSpaceRule = i10;
                                    z4 = true;
                                } else {
                                    XmlAnySimpleType xmlAnySimpleType5 = basicFacets[8];
                                    if (xmlAnySimpleType5 == null || xmlNonNegativeIntegerBuildNnInteger3.compareValue(xmlAnySimpleType5) <= 0) {
                                        objArr3 = null;
                                    } else {
                                        objArr3 = null;
                                        stscState.error(XmlErrorCodes.DATATYPE_FRACTION_DIGITS_RESTRICTION, (Object[]) null, facet3);
                                    }
                                    XmlAnySimpleType xmlAnySimpleType6 = basicFacets[7];
                                    if (xmlAnySimpleType6 != null && xmlNonNegativeIntegerBuildNnInteger3.compareValue(xmlAnySimpleType6) > 0) {
                                        stscState.error(XmlErrorCodes.DATATYPE_FRACTION_DIGITS_LE_TOTAL_DIGITS, objArr3, facet3);
                                    }
                                    basicFacets[iTranslateFacetCode] = xmlNonNegativeIntegerBuildNnInteger3;
                                }
                                zArr = zArr2;
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                if (facet3.getFixed()) {
                                }
                                break;
                            case 9:
                                whiteSpaceRule = translateWhitespaceCode(facet3.getValue());
                                if (schemaTypeImpl2.getWhiteSpaceRule() > whiteSpaceRule) {
                                    stscState.error(XmlErrorCodes.DATATYPE_WHITESPACE_RESTRICTION, (Object[]) null, facet3);
                                    zArr = zArr2;
                                    objArr = null;
                                    z4 = true;
                                    whiteSpaceRule = 0;
                                    break;
                                } else {
                                    basicFacets[iTranslateFacetCode] = StscState.build_wsstring(whiteSpaceRule).get();
                                    zArr = zArr2;
                                    objArr = null;
                                    z4 = true;
                                    if (facet3.getFixed()) {
                                    }
                                }
                                break;
                            case 10:
                                try {
                                    RegularExpression regularExpression = new RegularExpression(facet3.getValue().getStringValue(), "X");
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(regularExpression);
                                    zArr = zArr2;
                                    whiteSpaceRule = i10;
                                    objArr = null;
                                    z4 = true;
                                    if (facet3.getFixed()) {
                                    }
                                } catch (ParseException e2) {
                                    stscState.error(XmlErrorCodes.PATTERN_REGEX, new Object[]{facet3.getValue().getStringValue(), e2.getMessage()}, facet3);
                                    zArr = zArr2;
                                    objArr = null;
                                    whiteSpaceRule = i10;
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 11:
                                try {
                                    XmlAnySimpleType xmlAnySimpleTypeNewValue2 = schemaTypeImpl2.newValue(facet3.getValue(), true);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(xmlAnySimpleTypeNewValue2);
                                    zArr = zArr2;
                                    whiteSpaceRule = i10;
                                    objArr = null;
                                    z4 = true;
                                    if (facet3.getFixed()) {
                                    }
                                } catch (XmlValueOutOfRangeException e4) {
                                    stscState.error(XmlErrorCodes.DATATYPE_ENUM_RESTRICTION, new Object[]{facet3.getValue().getStringValue(), e4.getMessage()}, facet3);
                                    zArr = zArr2;
                                    objArr = null;
                                    whiteSpaceRule = i10;
                                    z4 = true;
                                    break;
                                }
                                break;
                            default:
                                zArr = zArr2;
                                objArr = null;
                                whiteSpaceRule = i10;
                                z4 = true;
                                if (facet3.getFixed()) {
                                }
                                break;
                        }
                    } else {
                        stscState.error(XmlErrorCodes.DATATYPE_SINGLE_FACET_VALUE, objArr4, facet3);
                    }
                    zArr = zArr2;
                    objArr = objArr4;
                    i10 = whiteSpaceRule;
                    whiteSpaceRule = i10;
                    z4 = true;
                }
                firstChild = xmlCursorNewCursor.toNextSibling();
                objArr4 = objArr;
                zArr2 = zArr;
            }
            arrayList2 = arrayList3;
        } else {
            arrayList = null;
            whiteSpaceRule = 0;
        }
        schemaTypeImpl.setBasicFacets(makeValueRefArray(basicFacets), fixedFacets);
        if (whiteSpaceRule == 0) {
            whiteSpaceRule = schemaTypeImpl2.getWhiteSpaceRule();
        }
        schemaTypeImpl.setWhiteSpaceRule(whiteSpaceRule);
        if (arrayList2 != null) {
            schemaTypeImpl.setEnumerationValues(makeValueRefArray((XmlAnySimpleType[]) arrayList2.toArray(new XmlAnySimpleType[arrayList2.size()])));
            if (schemaTypeImpl.isRedefinition()) {
                baseEnumType = schemaTypeImpl.getBaseType().getBaseEnumType();
                if (baseEnumType == null || schemaTypeImpl.getBaseType() == baseEnumType) {
                    baseEnumType = schemaTypeImpl;
                }
                schemaTypeImpl.setBaseEnumTypeRef(baseEnumType.getRef());
            } else {
                if (schemaTypeImpl.getBaseType().getBaseEnumType() != null) {
                    baseEnumType = schemaTypeImpl.getBaseType().getBaseEnumType();
                }
                schemaTypeImpl.setBaseEnumTypeRef(baseEnumType.getRef());
            }
        } else {
            schemaTypeImpl.copyEnumerationValues(schemaTypeImpl2);
        }
        RegularExpression[] regularExpressionArr = arrayList != null ? (RegularExpression[]) arrayList.toArray(EMPTY_REGEX_ARRAY) : EMPTY_REGEX_ARRAY;
        if (regularExpressionArr.length <= 0 && !schemaTypeImpl2.hasPatternFacet()) {
            z4 = false;
        }
        schemaTypeImpl.setPatternFacet(z4);
        schemaTypeImpl.setPatterns(regularExpressionArr);
    }

    public static void resolveFundamentalFacets(SchemaTypeImpl schemaTypeImpl) {
        int simpleVariety = schemaTypeImpl.getSimpleVariety();
        if (simpleVariety == 1) {
            SchemaTypeImpl schemaTypeImpl2 = (SchemaTypeImpl) schemaTypeImpl.getBaseType();
            schemaTypeImpl.setOrdered(schemaTypeImpl2.ordered());
            schemaTypeImpl.setBounded(((schemaTypeImpl.getFacet(3) == null && schemaTypeImpl.getFacet(4) == null) || (schemaTypeImpl.getFacet(5) == null && schemaTypeImpl.getFacet(6) == null)) ? false : true);
            schemaTypeImpl.setFinite(schemaTypeImpl2.isFinite() || (schemaTypeImpl.isBounded() && isDiscreteType(schemaTypeImpl)));
            if (!schemaTypeImpl2.isNumeric() && !isNumericPrimitive(schemaTypeImpl.getPrimitiveType())) {
                z = false;
            }
            schemaTypeImpl.setNumeric(z);
            schemaTypeImpl.setDecimalSize(decimalSizeOfType(schemaTypeImpl));
            return;
        }
        if (simpleVariety != 2) {
            if (simpleVariety != 3) {
                return;
            }
            schemaTypeImpl.setOrdered(0);
            schemaTypeImpl.setBounded((schemaTypeImpl.getFacet(0) == null && schemaTypeImpl.getFacet(2) == null) ? false : true);
            schemaTypeImpl.setFinite(schemaTypeImpl.getListItemType().isFinite() && schemaTypeImpl.isBounded());
            schemaTypeImpl.setNumeric(false);
            schemaTypeImpl.setDecimalSize(0);
            return;
        }
        SchemaType[] unionMemberTypes = schemaTypeImpl.getUnionMemberTypes();
        boolean z4 = true;
        boolean z7 = true;
        boolean z10 = true;
        int i10 = 0;
        for (int i11 = 0; i11 < unionMemberTypes.length; i11++) {
            if (unionMemberTypes[i11].ordered() != 0) {
                i10 = 1;
            }
            if (!unionMemberTypes[i11].isBounded()) {
                z4 = false;
            }
            if (!unionMemberTypes[i11].isFinite()) {
                z7 = false;
            }
            if (!unionMemberTypes[i11].isNumeric()) {
                z10 = false;
            }
        }
        schemaTypeImpl.setOrdered(i10);
        schemaTypeImpl.setBounded(z4);
        schemaTypeImpl.setFinite(z7);
        schemaTypeImpl.setNumeric(z10);
        schemaTypeImpl.setDecimalSize(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.apache.xmlbeans.impl.xb.xsdschema.SimpleType] */
    public static void resolveListType(SchemaTypeImpl schemaTypeImpl, ListDocument.List list, List list2) {
        XmlQName xmlQNameXgetItemType;
        SchemaTypeImpl schemaTypeImplTranslateAnonymousSimpleType;
        SchemaTypeImpl schemaTypeImpl2 = schemaTypeImpl;
        StscState stscState = StscState.get();
        schemaTypeImpl.setSimpleTypeVariety(3);
        SchemaTypeImpl schemaTypeImpl3 = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl3.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl3.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        if (schemaTypeImpl.isRedefinition()) {
            stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$EXTEND_OR_RESTRICT, new Object[]{XmlErrorCodes.LIST}, list);
        }
        QName itemType = list.getItemType();
        LocalSimpleType simpleType = list.getSimpleType();
        if (itemType == null || simpleType == null) {
            xmlQNameXgetItemType = simpleType;
        } else {
            stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$LIST_HAS_BOTH_ITEM_OR_SIMPLE_TYPE, (Object[]) null, list);
            xmlQNameXgetItemType = null;
        }
        if (itemType != null) {
            schemaTypeImplTranslateAnonymousSimpleType = stscState.findGlobalType(itemType, schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl.getTargetNamespace());
            xmlQNameXgetItemType = list.xgetItemType();
            if (schemaTypeImplTranslateAnonymousSimpleType == null) {
                stscState.notFoundError(itemType, 0, list.xgetItemType(), true);
                schemaTypeImplTranslateAnonymousSimpleType = schemaTypeImpl3;
            }
        } else if (xmlQNameXgetItemType == null) {
            stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$LIST_HAS_NEITHER_ITEM_OR_SIMPLE_TYPE, (Object[]) null, list);
            resolveErrorSimpleType(schemaTypeImpl);
            return;
        } else {
            schemaTypeImplTranslateAnonymousSimpleType = StscTranslator.translateAnonymousSimpleType(xmlQNameXgetItemType, schemaTypeImpl.getTargetNamespace(), schemaTypeImpl.getChameleonNamespace() != null, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), list2, schemaTypeImpl);
        }
        if (schemaTypeImplTranslateAnonymousSimpleType.finalList()) {
            stscState.error(XmlErrorCodes.SIMPLE_TYPE_PROPERTIES$LIST_FINAL, (Object[]) null, list);
        }
        StscResolver.resolveType(schemaTypeImplTranslateAnonymousSimpleType);
        if (!schemaTypeImplTranslateAnonymousSimpleType.isSimpleType()) {
            stscState.error(XmlErrorCodes.SIMPLE_TYPE_RESTRICTION$LIST_ITEM_NOT_SIMPLE, (Object[]) null, xmlQNameXgetItemType);
            schemaTypeImpl2 = schemaTypeImpl3;
        }
        int simpleVariety = schemaTypeImplTranslateAnonymousSimpleType.getSimpleVariety();
        if (simpleVariety == 1) {
            schemaTypeImpl2.setListItemTypeRef(schemaTypeImplTranslateAnonymousSimpleType.getRef());
        } else if (simpleVariety == 2) {
            if (schemaTypeImplTranslateAnonymousSimpleType.isUnionOfLists()) {
                stscState.error(XmlErrorCodes.SIMPLE_TYPE_RESTRICTION$LIST_ITEM_IS_UNION_OF_LIST, (Object[]) null, xmlQNameXgetItemType);
                resolveErrorSimpleType(schemaTypeImpl2);
                return;
            }
            schemaTypeImpl2.setListItemTypeRef(schemaTypeImplTranslateAnonymousSimpleType.getRef());
        } else if (simpleVariety == 3) {
            stscState.error(XmlErrorCodes.SIMPLE_TYPE_RESTRICTION$LIST_ITEM_IS_LIST, (Object[]) null, xmlQNameXgetItemType);
            resolveErrorSimpleType(schemaTypeImpl2);
            return;
        } else {
            if (!$assertionsDisabled) {
                throw new AssertionError();
            }
            schemaTypeImpl2.setListItemTypeRef(schemaTypeImpl3.getRef());
        }
        schemaTypeImpl2.setBasicFacets(StscState.FACETS_LIST, StscState.FIXED_FACETS_LIST);
        schemaTypeImpl2.setWhiteSpaceRule(3);
        resolveFundamentalFacets(schemaTypeImpl2);
    }

    public static void resolveSimpleRestrictionType(SchemaTypeImpl schemaTypeImpl, RestrictionDocument.Restriction restriction, List list) {
        LocalSimpleType localSimpleType;
        SchemaTypeImpl schemaTypeImplTranslateAnonymousSimpleType;
        QName base = restriction.getBase();
        LocalSimpleType simpleType = restriction.getSimpleType();
        StscState stscState = StscState.get();
        if (base == null || simpleType == null) {
            localSimpleType = simpleType;
        } else {
            stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$RESTRICTION_HAS_BOTH_BASE_OR_SIMPLE_TYPE, (Object[]) null, restriction);
            localSimpleType = null;
        }
        if (base != null) {
            if (schemaTypeImpl.isRedefinition()) {
                schemaTypeImplTranslateAnonymousSimpleType = stscState.findRedefinedGlobalType(restriction.getBase(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl);
                if (schemaTypeImplTranslateAnonymousSimpleType != null && !schemaTypeImplTranslateAnonymousSimpleType.getName().equals(schemaTypeImpl.getName())) {
                    stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$SAME_TYPE, new Object[]{"<simpleType>", QNameHelper.pretty(base), QNameHelper.pretty(schemaTypeImpl.getName())}, restriction);
                }
            } else {
                schemaTypeImplTranslateAnonymousSimpleType = stscState.findGlobalType(base, schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl.getTargetNamespace());
            }
            if (schemaTypeImplTranslateAnonymousSimpleType == null) {
                stscState.notFoundError(base, 0, restriction.xgetBase(), true);
                schemaTypeImplTranslateAnonymousSimpleType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
            }
        } else if (localSimpleType != null) {
            if (schemaTypeImpl.isRedefinition()) {
                StscState.get().error(XmlErrorCodes.SCHEMA_REDEFINE$EXTEND_OR_RESTRICT, new Object[]{"<simpleType>"}, localSimpleType);
            }
            schemaTypeImplTranslateAnonymousSimpleType = StscTranslator.translateAnonymousSimpleType(localSimpleType, schemaTypeImpl.getTargetNamespace(), schemaTypeImpl.getChameleonNamespace() != null, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), list, schemaTypeImpl);
        } else {
            stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$RESTRICTION_HAS_NEITHER_BASE_OR_SIMPLE_TYPE, (Object[]) null, restriction);
            schemaTypeImplTranslateAnonymousSimpleType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        if (!StscResolver.resolveType(schemaTypeImplTranslateAnonymousSimpleType)) {
            schemaTypeImplTranslateAnonymousSimpleType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        if (schemaTypeImplTranslateAnonymousSimpleType.finalRestriction()) {
            stscState.error(XmlErrorCodes.SIMPLE_TYPE_PROPERTIES$RESTRICTION_FINAL, (Object[]) null, restriction);
        }
        schemaTypeImpl.setBaseTypeRef(schemaTypeImplTranslateAnonymousSimpleType.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImplTranslateAnonymousSimpleType.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        if (!schemaTypeImplTranslateAnonymousSimpleType.isSimpleType()) {
            stscState.error(XmlErrorCodes.SIMPLE_TYPE_RESTRICTION$ATOMIC_NOT_SIMPLE, (Object[]) null, restriction.xgetBase());
            resolveErrorSimpleType(schemaTypeImpl);
            return;
        }
        schemaTypeImpl.setSimpleTypeVariety(schemaTypeImplTranslateAnonymousSimpleType.getSimpleVariety());
        int simpleVariety = schemaTypeImplTranslateAnonymousSimpleType.getSimpleVariety();
        if (simpleVariety == 1) {
            schemaTypeImpl.setPrimitiveTypeRef(schemaTypeImplTranslateAnonymousSimpleType.getPrimitiveType().getRef());
        } else if (simpleVariety == 2) {
            schemaTypeImpl.setUnionOfLists(schemaTypeImplTranslateAnonymousSimpleType.isUnionOfLists());
            schemaTypeImpl.setUnionMemberTypeRefs(makeRefArray(Arrays.asList(schemaTypeImplTranslateAnonymousSimpleType.getUnionMemberTypes())));
        } else if (simpleVariety == 3) {
            schemaTypeImpl.setListItemTypeRef(schemaTypeImplTranslateAnonymousSimpleType.getListItemType().getRef());
        }
        resolveFacets(schemaTypeImpl, restriction, schemaTypeImplTranslateAnonymousSimpleType);
        resolveFundamentalFacets(schemaTypeImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void resolveSimpleType(SchemaTypeImpl schemaTypeImpl) {
        boolean zContains;
        SimpleType simpleType = (SimpleType) schemaTypeImpl.getParseObject();
        if (!$assertionsDisabled && !schemaTypeImpl.isSimpleType()) {
            throw new AssertionError();
        }
        SchemaDocument.Schema schema = StscComplexTypeResolver.getSchema(simpleType);
        int i10 = (simpleType.isSetRestriction() ? 1 : 0) + (simpleType.isSetUnion() ? 1 : 0) + (simpleType.isSetList() ? 1 : 0);
        boolean z4 = true;
        if (i10 > 1) {
            StscState.get().error("A simple type must define either a list, a union, or a restriction: more than one found.", 52, simpleType);
        } else if (i10 < 1) {
            StscState.get().error("A simple type must define either a list, a union, or a restriction: none was found.", 52, simpleType);
            resolveErrorSimpleType(schemaTypeImpl);
            return;
        }
        Object obj = simpleType.isSetFinal() ? simpleType.getFinal() : (schema == null || !schema.isSetFinalDefault()) ? null : schema.getFinalDefault();
        if (obj == null) {
            z4 = false;
            zContains = false;
        } else if (obj instanceof String) {
            if ("#all".equals((String) obj)) {
                z = true;
                zContains = true;
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            boolean zContains2 = list.contains("restriction");
            zContains = list.contains(XmlErrorCodes.LIST);
            z = list.contains(XmlErrorCodes.UNION);
            z4 = zContains2;
        }
        schemaTypeImpl.setSimpleFinal(z4, zContains, z);
        ArrayList arrayList = new ArrayList();
        if (simpleType.getList() != null) {
            resolveListType(schemaTypeImpl, simpleType.getList(), arrayList);
        } else if (simpleType.getUnion() != null) {
            resolveUnionType(schemaTypeImpl, simpleType.getUnion(), arrayList);
        } else if (simpleType.getRestriction() != null) {
            resolveSimpleRestrictionType(schemaTypeImpl, simpleType.getRestriction(), arrayList);
        }
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
    }

    public static void resolveUnionType(SchemaTypeImpl schemaTypeImpl, UnionDocument.Union union, List list) {
        String string;
        XmlObject xmlObjectXgetMemberTypes;
        XmlObject xmlObjectXgetMemberTypes2;
        schemaTypeImpl.setSimpleTypeVariety(2);
        SchemaTypeImpl schemaTypeImpl2 = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl2.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        StscState stscState = StscState.get();
        if (schemaTypeImpl.isRedefinition()) {
            stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$EXTEND_OR_RESTRICT, new Object[]{XmlErrorCodes.UNION}, union);
        }
        List<QName> memberTypes = union.getMemberTypes();
        LocalSimpleType[] simpleTypeArray = union.getSimpleTypeArray();
        ArrayList arrayList = new ArrayList();
        if (simpleTypeArray.length == 0 && (memberTypes == null || memberTypes.size() == 0)) {
            stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$UNION_HAS_MEMBER_TYPES_OR_SIMPLE_TYPES, (Object[]) null, union);
        }
        if (memberTypes != null) {
            for (QName qName : memberTypes) {
                SchemaTypeImpl schemaTypeImplFindGlobalType = stscState.findGlobalType(qName, schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl.getTargetNamespace());
                if (schemaTypeImplFindGlobalType == null) {
                    stscState.notFoundError(qName, 0, union.xgetMemberTypes(), true);
                } else {
                    arrayList.add(schemaTypeImplFindGlobalType);
                }
            }
        }
        int i10 = 0;
        while (i10 < simpleTypeArray.length) {
            SchemaTypeImpl schemaTypeImplTranslateAnonymousSimpleType = StscTranslator.translateAnonymousSimpleType(simpleTypeArray[i10], schemaTypeImpl.getTargetNamespace(), schemaTypeImpl.getChameleonNamespace() != null, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), list, schemaTypeImpl);
            arrayList.add(schemaTypeImplTranslateAnonymousSimpleType);
            i10++;
            schemaTypeImplTranslateAnonymousSimpleType.setAnonymousUnionMemberOrdinal(i10);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            String string2 = "";
            if (!it.hasNext()) {
                break;
            }
            SchemaTypeImpl schemaTypeImpl3 = (SchemaTypeImpl) it.next();
            if (!StscResolver.resolveType(schemaTypeImpl3)) {
                if (schemaTypeImpl3.getOuterType().equals(schemaTypeImpl)) {
                    xmlObjectXgetMemberTypes2 = schemaTypeImpl3.getParseObject();
                } else {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(QNameHelper.pretty(schemaTypeImpl3.getName()));
                    stringBuffer.append(" ");
                    string2 = stringBuffer.toString();
                    xmlObjectXgetMemberTypes2 = union.xgetMemberTypes();
                }
                stscState.error(XmlErrorCodes.SCHEMA_SIMPLE_TYPE$CYCLIC_UNION, new Object[]{string2}, xmlObjectXgetMemberTypes2);
                it.remove();
            }
        }
        Iterator it2 = arrayList.iterator();
        boolean z4 = false;
        while (it2.hasNext()) {
            SchemaTypeImpl schemaTypeImpl4 = (SchemaTypeImpl) it2.next();
            if (!schemaTypeImpl4.isSimpleType()) {
                if (schemaTypeImpl4.getOuterType() == null || !schemaTypeImpl4.getOuterType().equals(schemaTypeImpl)) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(QNameHelper.pretty(schemaTypeImpl4.getName()));
                    stringBuffer2.append(" ");
                    string = stringBuffer2.toString();
                    xmlObjectXgetMemberTypes = union.xgetMemberTypes();
                } else {
                    xmlObjectXgetMemberTypes = schemaTypeImpl4.getParseObject();
                    string = "";
                }
                stscState.error(XmlErrorCodes.SIMPLE_TYPE_RESTRICTION$UNION_MEMBER_NOT_SIMPLE, new Object[]{string}, xmlObjectXgetMemberTypes);
                it2.remove();
            } else if (schemaTypeImpl4.getSimpleVariety() == 3 || (schemaTypeImpl4.getSimpleVariety() == 2 && schemaTypeImpl4.isUnionOfLists())) {
                z4 = true;
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((SchemaTypeImpl) arrayList.get(i11)).finalUnion()) {
                stscState.error(XmlErrorCodes.SIMPLE_TYPE_PROPERTIES$UNION_FINAL, (Object[]) null, union);
            }
        }
        schemaTypeImpl.setUnionOfLists(z4);
        schemaTypeImpl.setUnionMemberTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setBasicFacets(StscState.FACETS_UNION, StscState.FIXED_FACETS_UNION);
        resolveFundamentalFacets(schemaTypeImpl);
    }

    private static int translateFacetCode(QName qName) {
        Integer num = (Integer) facetCodeMap.get(qName);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public static int translateWhitespaceCode(XmlAnySimpleType xmlAnySimpleType) {
        String stringValue = xmlAnySimpleType.getStringValue();
        if (stringValue.equals("collapse")) {
            return 3;
        }
        if (stringValue.equals("preserve")) {
            return 1;
        }
        if (stringValue.equals("replace")) {
            return 2;
        }
        StscState.get().error(X.i("Unrecognized whitespace value \"", stringValue, "\""), 20, xmlAnySimpleType);
        return 0;
    }
}
