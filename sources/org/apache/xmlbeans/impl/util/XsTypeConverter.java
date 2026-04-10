package org.apache.xmlbeans.impl.util;

import A.C0542c0;
import com.xiaomi.onetrack.util.a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.GDate;
import org.apache.xmlbeans.GDateBuilder;
import org.apache.xmlbeans.GDateSpecification;
import org.apache.xmlbeans.XmlCalendar;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.impl.common.InvalidLexicalValueException;

/* JADX INFO: loaded from: classes7.dex */
public final class XsTypeConverter {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final BigDecimal DECIMAL__ZERO;
    private static final String EMPTY_PREFIX = "";
    private static final char NAMESPACE_SEP = ':';
    private static final String NAN_LEX = "NaN";
    private static final String NEG_INF_LEX = "-INF";
    private static final String POS_INF_LEX = "INF";
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$util$XsTypeConverter;

    static {
        if (class$org$apache$xmlbeans$impl$util$XsTypeConverter == null) {
            class$org$apache$xmlbeans$impl$util$XsTypeConverter = class$("org.apache.xmlbeans.impl.util.XsTypeConverter");
        }
        $assertionsDisabled = true;
        DECIMAL__ZERO = new BigDecimal(0.0d);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static GDateSpecification getGDateValue(Date date, int i10) {
        GDateBuilder gDateBuilder = new GDateBuilder(date);
        gDateBuilder.setBuiltinTypeCode(i10);
        return gDateBuilder.toGDate();
    }

    public static String getQNameString(String str, String str2, String str3) {
        if (str3 == null || str == null || str.length() <= 0 || str3.length() <= 0) {
            return str2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str3);
        stringBuffer.append(':');
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static byte[] lexBase64Binary(CharSequence charSequence) {
        byte[] bArrDecode = Base64.decode(charSequence.toString().getBytes());
        if (bArrDecode != null) {
            return bArrDecode;
        }
        throw new InvalidLexicalValueException("invalid base64Binary value");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean lexBoolean(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            if ('0' == cCharAt) {
                return false;
            }
            if ('1' == cCharAt) {
                return true;
            }
        } else if (length != 4) {
            if (length == 5 && 'f' == charSequence.charAt(0) && 'a' == charSequence.charAt(1) && 'l' == charSequence.charAt(2) && 's' == charSequence.charAt(3) && 'e' == charSequence.charAt(4)) {
                return false;
            }
        } else if ('t' == charSequence.charAt(0) && 'r' == charSequence.charAt(1) && 'u' == charSequence.charAt(2) && 'e' == charSequence.charAt(3)) {
            return true;
        }
        StringBuffer stringBuffer = new StringBuffer("invalid boolean: ");
        stringBuffer.append((Object) charSequence);
        throw new InvalidLexicalValueException(stringBuffer.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte lexByte(CharSequence charSequence) throws NumberFormatException {
        return parseByte(charSequence);
    }

    public static XmlCalendar lexDateTime(CharSequence charSequence) {
        return getGDateValue(charSequence, 14).getCalendar();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BigDecimal lexDecimal(CharSequence charSequence) throws NumberFormatException {
        return new BigDecimal(trimTrailingZeros(charSequence.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double lexDouble(CharSequence charSequence) throws NumberFormatException {
        char cCharAt;
        String string = charSequence.toString();
        try {
            if (charSequence.length() > 0 && ((cCharAt = charSequence.charAt(charSequence.length() - 1)) == 'd' || cCharAt == 'D')) {
                StringBuffer stringBuffer = new StringBuffer("Invalid char '");
                stringBuffer.append(cCharAt);
                stringBuffer.append("' in double.");
                throw new NumberFormatException(stringBuffer.toString());
            }
            return Double.parseDouble(string);
        } catch (NumberFormatException e) {
            if (string.equals(POS_INF_LEX)) {
                return Double.POSITIVE_INFINITY;
            }
            if (string.equals(NEG_INF_LEX)) {
                return Double.NEGATIVE_INFINITY;
            }
            if (string.equals(NAN_LEX)) {
                return Double.NaN;
            }
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float lexFloat(CharSequence charSequence) throws NumberFormatException {
        char cCharAt;
        String string = charSequence.toString();
        try {
            if (charSequence.length() > 0 && (((cCharAt = charSequence.charAt(charSequence.length() - 1)) == 'f' || cCharAt == 'F') && charSequence.charAt(charSequence.length() - 2) != 'N')) {
                StringBuffer stringBuffer = new StringBuffer("Invalid char '");
                stringBuffer.append(cCharAt);
                stringBuffer.append("' in float.");
                throw new NumberFormatException(stringBuffer.toString());
            }
            return Float.parseFloat(string);
        } catch (NumberFormatException e) {
            if (string.equals(POS_INF_LEX)) {
                return Float.POSITIVE_INFINITY;
            }
            if (string.equals(NEG_INF_LEX)) {
                return Float.NEGATIVE_INFINITY;
            }
            if (string.equals(NAN_LEX)) {
                return Float.NaN;
            }
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static GDate lexGDate(CharSequence charSequence) {
        return new GDate(charSequence);
    }

    public static byte[] lexHexBinary(CharSequence charSequence) {
        byte[] bArrDecode = HexBin.decode(charSequence.toString().getBytes());
        if (bArrDecode != null) {
            return bArrDecode;
        }
        throw new InvalidLexicalValueException("invalid hexBinary value");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int lexInt(CharSequence charSequence) throws NumberFormatException {
        return parseInt(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BigInteger lexInteger(CharSequence charSequence) throws NumberFormatException {
        if (charSequence.length() > 1 && charSequence.charAt(0) == '+' && charSequence.charAt(1) == '-') {
            throw new NumberFormatException("Illegal char sequence '+-'");
        }
        return new BigInteger(trimInitialPlus(charSequence.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long lexLong(CharSequence charSequence) throws NumberFormatException {
        return Long.parseLong(trimInitialPlus(charSequence.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static QName lexQName(CharSequence charSequence, NamespaceContext namespaceContext) {
        String str;
        String string;
        String string2;
        int i10 = 0;
        while (true) {
            str = "";
            if (i10 >= charSequence.length()) {
                string = charSequence.toString();
                string2 = "";
                break;
            }
            if (charSequence.charAt(i10) == ':') {
                string2 = charSequence.subSequence(0, i10).toString();
                string = charSequence.subSequence(i10 + 1, charSequence.length()).toString();
                if (i10 == 0) {
                    StringBuffer stringBuffer = new StringBuffer("invalid xsd:QName '");
                    stringBuffer.append(charSequence.toString());
                    stringBuffer.append("'");
                    throw new InvalidLexicalValueException(stringBuffer.toString());
                }
            } else {
                i10++;
            }
        }
        String namespaceURI = namespaceContext.getNamespaceURI(string2);
        if (namespaceURI != null) {
            str = namespaceURI;
        } else if (string2 != null && string2.length() > 0) {
            throw new InvalidLexicalValueException("Can't resolve prefix: ".concat(string2));
        }
        return new QName(str, string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static short lexShort(CharSequence charSequence) throws NumberFormatException {
        return parseShort(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String lexString(CharSequence charSequence, Collection collection) {
        return charSequence.toString();
    }

    private static byte parseByte(CharSequence charSequence) {
        return (byte) parseIntXsdNumber(charSequence, -128, 127);
    }

    private static int parseInt(CharSequence charSequence) {
        return parseIntXsdNumber(charSequence, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static int parseIntXsdNumber(CharSequence charSequence, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int length = charSequence.length();
        int i17 = 1;
        if (length < 1) {
            StringBuffer stringBuffer = new StringBuffer("For input string: \"");
            stringBuffer.append(charSequence.toString());
            stringBuffer.append("\"");
            throw new NumberFormatException(stringBuffer.toString());
        }
        char cCharAt = charSequence.charAt(0);
        if (cCharAt == '-') {
            i15 = i10 / 10;
            i16 = -(i10 % 10);
            i14 = 1;
        } else {
            if (cCharAt == '+') {
                i12 = -(i11 / 10);
                i13 = i11 % 10;
                i14 = 1;
            } else {
                i12 = -(i11 / 10);
                i13 = i11 % 10;
                i14 = 0;
            }
            i17 = -1;
            int i18 = i13;
            i15 = i12;
            i16 = i18;
        }
        int i19 = 0;
        for (int i20 = 0; i20 < length - i14; i20++) {
            int iDigit = Character.digit(charSequence.charAt(i20 + i14), 10);
            if (iDigit < 0) {
                StringBuffer stringBuffer2 = new StringBuffer("For input string: \"");
                stringBuffer2.append(charSequence.toString());
                stringBuffer2.append("\"");
                throw new NumberFormatException(stringBuffer2.toString());
            }
            if (i19 < i15 || (i19 == i15 && iDigit > i16)) {
                StringBuffer stringBuffer3 = new StringBuffer("For input string: \"");
                stringBuffer3.append(charSequence.toString());
                stringBuffer3.append("\"");
                throw new NumberFormatException(stringBuffer3.toString());
            }
            i19 = (i19 * 10) - iDigit;
        }
        return i17 * i19;
    }

    private static short parseShort(CharSequence charSequence) {
        return (short) parseIntXsdNumber(charSequence, -32768, 32767);
    }

    public static CharSequence printBase64Binary(byte[] bArr) {
        return new String(Base64.encode(bArr));
    }

    public static String printBoolean(boolean z4) {
        return z4 ? a.f20365i : "false";
    }

    public static String printByte(byte b) {
        return Byte.toString(b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String printDate(Calendar calendar) {
        return printDateTime(calendar, 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String printDateTime(Calendar calendar) {
        return printDateTime(calendar, 14);
    }

    public static String printDecimal(BigDecimal bigDecimal) {
        return bigDecimal.toString();
    }

    public static String printDouble(double d) {
        return d == Double.POSITIVE_INFINITY ? POS_INF_LEX : d == Double.NEGATIVE_INFINITY ? NEG_INF_LEX : d == Double.NaN ? NAN_LEX : Double.toString(d);
    }

    public static String printFloat(float f10) {
        return f10 == Float.POSITIVE_INFINITY ? POS_INF_LEX : f10 == Float.NEGATIVE_INFINITY ? NEG_INF_LEX : f10 == Float.NaN ? NAN_LEX : Float.toString(f10);
    }

    public static String printGDate(GDate gDate, Collection collection) {
        return gDate.toString();
    }

    public static CharSequence printHexBinary(byte[] bArr) {
        return HexBin.bytesToString(bArr);
    }

    public static String printInt(int i10) {
        return Integer.toString(i10);
    }

    public static String printInteger(BigInteger bigInteger) {
        return bigInteger.toString();
    }

    public static String printLong(long j10) {
        return Long.toString(j10);
    }

    public static String printQName(QName qName, NamespaceContext namespaceContext, Collection collection) {
        String prefix;
        String namespaceURI = qName.getNamespaceURI();
        if (!$assertionsDisabled && namespaceURI == null) {
            throw new AssertionError();
        }
        if (namespaceURI.length() > 0) {
            prefix = namespaceContext.getPrefix(namespaceURI);
            if (prefix == null) {
                collection.add(XmlError.forMessage("NamespaceContext does not provide prefix for namespaceURI ".concat(namespaceURI)));
            }
        } else {
            prefix = null;
        }
        return getQNameString(namespaceURI, qName.getLocalPart(), prefix);
    }

    public static String printShort(short s9) {
        return Short.toString(s9);
    }

    public static String printString(String str) {
        return str;
    }

    public static String printTime(Calendar calendar) {
        return printDateTime(calendar, 15);
    }

    private static String trimInitialPlus(String str) {
        return (str.length() <= 0 || str.charAt(0) != '+') ? str : str.substring(1);
    }

    private static String trimTrailingZeros(String str) {
        int iLastIndexOf;
        int length = str.length() - 1;
        if (str.charAt(length) != '0' || (iLastIndexOf = str.lastIndexOf(46)) < 0) {
            return str;
        }
        while (length > iLastIndexOf) {
            if (str.charAt(length) != '0') {
                return str.substring(0, length + 1);
            }
            length--;
        }
        return str.substring(0, iLastIndexOf);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static byte lexByte(CharSequence charSequence, Collection collection) {
        try {
            return lexByte(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid byte: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return (byte) 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static GDate lexGDate(String str, Collection collection) {
        try {
            return lexGDate(str);
        } catch (IllegalArgumentException e) {
            collection.add(XmlError.forMessage(e.getMessage()));
            return new GDateBuilder().toGDate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int lexInt(CharSequence charSequence, Collection collection) {
        try {
            return lexInt(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid int:");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static short lexShort(CharSequence charSequence, Collection collection) {
        try {
            return lexShort(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid short: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return (short) 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String lexString(CharSequence charSequence) {
        return charSequence.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String printDate(Date date) {
        return getGDateValue(date, 16).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String printDateTime(Calendar calendar, int i10) {
        return getGDateValue(calendar, i10).toString();
    }

    public static BigDecimal lexDecimal(CharSequence charSequence, Collection collection) {
        try {
            return lexDecimal(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid long: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return DECIMAL__ZERO;
        }
    }

    public static long lexLong(CharSequence charSequence, Collection collection) {
        try {
            return lexLong(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid long: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return 0L;
        }
    }

    public static GDateSpecification getGDateValue(Calendar calendar, int i10) {
        GDateBuilder gDateBuilder = new GDateBuilder(calendar);
        gDateBuilder.setBuiltinTypeCode(i10);
        return gDateBuilder.toGDate();
    }

    public static String printDateTime(Date date) {
        return getGDateValue(date, 14).toString();
    }

    public static BigInteger lexInteger(CharSequence charSequence, Collection collection) {
        try {
            return lexInteger(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid long: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return BigInteger.ZERO;
        }
    }

    public static GDateSpecification getGDateValue(CharSequence charSequence, int i10) {
        GDateBuilder gDateBuilder = new GDateBuilder(charSequence);
        gDateBuilder.setBuiltinTypeCode(i10);
        return gDateBuilder.toGDate();
    }

    public static boolean lexBoolean(CharSequence charSequence, Collection collection) {
        try {
            return lexBoolean(charSequence);
        } catch (InvalidLexicalValueException e) {
            collection.add(XmlError.forMessage(e.getMessage()));
            return false;
        }
    }

    public static double lexDouble(CharSequence charSequence, Collection collection) {
        try {
            return lexDouble(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid double: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return Double.NaN;
        }
    }

    public static float lexFloat(CharSequence charSequence, Collection collection) {
        try {
            return lexFloat(charSequence);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer("invalid float: ");
            stringBuffer.append((Object) charSequence);
            collection.add(XmlError.forMessage(stringBuffer.toString()));
            return Float.NaN;
        }
    }

    public static QName lexQName(String str, Collection collection, NamespaceContext namespaceContext) {
        try {
            return lexQName(str, namespaceContext);
        } catch (InvalidLexicalValueException e) {
            collection.add(XmlError.forMessage(e.getMessage()));
            return new QName(null, str.substring(str.indexOf(58)));
        }
    }
}
