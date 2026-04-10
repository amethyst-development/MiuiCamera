package org.apache.xmlbeans.impl.values;

import java.math.BigDecimal;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlTokenSource;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidationContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JavaDecimalHolderEx extends JavaDecimalHolder {
    private SchemaType _schemaType;

    public JavaDecimalHolderEx(SchemaType schemaType, boolean z4) {
        this._schemaType = schemaType;
        initComplexType(z4, false);
    }

    public static void validateLexical(String str, SchemaType schemaType, ValidationContext validationContext) {
        JavaDecimalHolder.validateLexical(str, validationContext);
        if (!schemaType.hasPatternFacet() || schemaType.matchPatternFacet(str)) {
            return;
        }
        validationContext.invalid(XmlErrorCodes.DATATYPE_VALID$PATTERN_VALID, new Object[]{XmlErrorCodes.DECIMAL, str, QNameHelper.readable(schemaType)});
    }

    public static void validateValue(BigDecimal bigDecimal, SchemaType schemaType, ValidationContext validationContext) {
        XmlTokenSource facet = schemaType.getFacet(8);
        if (facet != null) {
            int iIntValue = ((XmlObjectBase) facet).bigIntegerValue().intValue();
            try {
                bigDecimal.setScale(iIntValue);
            } catch (ArithmeticException unused) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_FRACTION_DIGITS_VALID, new Object[]{new Integer(bigDecimal.scale()), bigDecimal.toString(), new Integer(iIntValue), QNameHelper.readable(schemaType)});
                return;
            }
        }
        XmlTokenSource facet2 = schemaType.getFacet(7);
        if (facet2 != null) {
            String string = bigDecimal.unscaledValue().toString();
            int iIntValue2 = ((XmlObjectBase) facet2).bigIntegerValue().intValue();
            int length = string.length();
            if (length > 0) {
                int i10 = string.charAt(0) == '-' ? length - 1 : length;
                int iScale = bigDecimal.scale();
                int i11 = 0;
                for (int i12 = length - 1; string.charAt(i12) == '0' && i12 > 0 && i11 < iScale; i12--) {
                    i11++;
                }
                length = i10 - i11;
            }
            if (length > iIntValue2) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_TOTAL_DIGITS_VALID, new Object[]{new Integer(length), bigDecimal.toString(), new Integer(iIntValue2), QNameHelper.readable(schemaType)});
                return;
            }
        }
        XmlTokenSource facet3 = schemaType.getFacet(3);
        if (facet3 != null) {
            BigDecimal bigDecimalBigDecimalValue = ((XmlObjectBase) facet3).bigDecimalValue();
            if (bigDecimal.compareTo(bigDecimalBigDecimalValue) <= 0) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_MIN_EXCLUSIVE_VALID, new Object[]{XmlErrorCodes.DECIMAL, bigDecimal, bigDecimalBigDecimalValue, QNameHelper.readable(schemaType)});
                return;
            }
        }
        XmlTokenSource facet4 = schemaType.getFacet(4);
        if (facet4 != null) {
            BigDecimal bigDecimalBigDecimalValue2 = ((XmlObjectBase) facet4).bigDecimalValue();
            if (bigDecimal.compareTo(bigDecimalBigDecimalValue2) < 0) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_MIN_INCLUSIVE_VALID, new Object[]{XmlErrorCodes.DECIMAL, bigDecimal, bigDecimalBigDecimalValue2, QNameHelper.readable(schemaType)});
                return;
            }
        }
        XmlTokenSource facet5 = schemaType.getFacet(5);
        if (facet5 != null) {
            BigDecimal bigDecimalBigDecimalValue3 = ((XmlObjectBase) facet5).bigDecimalValue();
            if (bigDecimal.compareTo(bigDecimalBigDecimalValue3) > 0) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_MAX_INCLUSIVE_VALID, new Object[]{XmlErrorCodes.DECIMAL, bigDecimal, bigDecimalBigDecimalValue3, QNameHelper.readable(schemaType)});
                return;
            }
        }
        XmlTokenSource facet6 = schemaType.getFacet(6);
        if (facet6 != null) {
            BigDecimal bigDecimalBigDecimalValue4 = ((XmlObjectBase) facet6).bigDecimalValue();
            if (bigDecimal.compareTo(bigDecimalBigDecimalValue4) >= 0) {
                validationContext.invalid(XmlErrorCodes.DATATYPE_MAX_EXCLUSIVE_VALID, new Object[]{XmlErrorCodes.DECIMAL, bigDecimal, bigDecimalBigDecimalValue4, QNameHelper.readable(schemaType)});
                return;
            }
        }
        Object[] enumerationValues = schemaType.getEnumerationValues();
        if (enumerationValues != null) {
            for (Object obj : enumerationValues) {
                if (bigDecimal.equals(((XmlObjectBase) obj).bigDecimalValue())) {
                    return;
                }
            }
            validationContext.invalid(XmlErrorCodes.DATATYPE_ENUM_VALID, new Object[]{XmlErrorCodes.DECIMAL, bigDecimal, QNameHelper.readable(schemaType)});
        }
    }

    @Override // org.apache.xmlbeans.impl.values.JavaDecimalHolder, org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.XmlObject
    public SchemaType schemaType() {
        return this._schemaType;
    }

    @Override // org.apache.xmlbeans.impl.values.JavaDecimalHolder, org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_BigDecimal(BigDecimal bigDecimal) {
        if (_validateOnSet()) {
            validateValue(bigDecimal, this._schemaType, XmlObjectBase._voorVc);
        }
        super.set_BigDecimal(bigDecimal);
    }

    @Override // org.apache.xmlbeans.impl.values.JavaDecimalHolder, org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_text(String str) {
        BigDecimal bigDecimal;
        if (_validateOnSet()) {
            validateLexical(str, this._schemaType, XmlObjectBase._voorVc);
        }
        try {
            bigDecimal = new BigDecimal(str);
        } catch (NumberFormatException unused) {
            XmlObjectBase._voorVc.invalid(XmlErrorCodes.DECIMAL, new Object[]{str});
            bigDecimal = null;
        }
        if (_validateOnSet()) {
            validateValue(bigDecimal, this._schemaType, XmlObjectBase._voorVc);
        }
        super.set_BigDecimal(bigDecimal);
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public void validate_simpleval(String str, ValidationContext validationContext) {
        validateLexical(str, schemaType(), validationContext);
        validateValue(bigDecimalValue(), schemaType(), validationContext);
    }
}
