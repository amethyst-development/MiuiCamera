package org.apache.poi.hwpf.dev;

import A.N;
import A.P;
import A.W;
import A3.H2;
import K2.j;
import com.xiaomi.onetrack.util.a;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class RecordUtil {
    public static String getBitFieldFunction(String str, String str2, String str3, String str4) {
        String bitFieldType = getBitFieldType(str, str2, str3);
        String str5 = new String();
        if (str4.equals(a.f20365i)) {
            str5 = androidx.concurrent.futures.a.g(bitFieldType, " ");
        }
        if (bitFieldType.equals("boolean")) {
            StringBuilder sbI = H2.i(str5, "is");
            sbI.append(getFieldName1stCap(str, 0));
            return sbI.toString();
        }
        StringBuilder sbI2 = H2.i(str5, "get");
        sbI2.append(getFieldName1stCap(str, 0));
        return sbI2.toString();
    }

    public static String getBitFieldGet(String str, String str2, String str3, String str4) {
        String bitFieldType = getBitFieldType(str, str2, str3);
        if (!bitFieldType.equals("boolean")) {
            return W.h(P.g("( ", bitFieldType, " )", str, ".getValue("), str4, ");");
        }
        return str + ".isSet(" + str4 + ");";
    }

    public static String getBitFieldSet(String str, String str2, String str3, String str4) {
        if (getBitFieldType(str, str2, str3).equals("boolean")) {
            if (str3.equals(XmlErrorCodes.INT)) {
                return getFieldName(str, 0) + ".setBoolean(" + str4 + ", value)";
            }
            StringBuilder sbI = N.i("(", str3, ")");
            sbI.append(getFieldName(str, 0));
            sbI.append(".setBoolean(");
            sbI.append(str4);
            sbI.append(", value)");
            return sbI.toString();
        }
        if (str3.equals(XmlErrorCodes.INT)) {
            return getFieldName(str, 0) + ".setValue(" + str4 + ", value)";
        }
        StringBuilder sbI2 = N.i("(", str3, ")");
        sbI2.append(getFieldName(str, 0));
        sbI2.append(".setValue(");
        sbI2.append(str4);
        sbI2.append(", value)");
        return sbI2.toString();
    }

    public static String getBitFieldType(String str, String str2, String str3) {
        int i10 = (int) Long.parseLong(str2.substring(2), 16);
        byte b = 0;
        for (int i11 = 0; i11 < (str3.equals("byte") ? 8 : str3.equals("short") ? 16 : str3.equals(XmlErrorCodes.INT) ? 32 : 0); i11++) {
            b = (byte) (b + (1 & (i10 >> i11)));
        }
        return b == 1 ? "boolean" : b < 8 ? "byte" : b < 16 ? "short" : XmlErrorCodes.INT;
    }

    public static String getConstName(String str, String str2, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        toConstIdentifier(str, stringBuffer);
        stringBuffer.append(NameUtil.USCORE);
        toConstIdentifier(str2, stringBuffer);
        pad(stringBuffer, i10);
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getFieldName(int i10, String str, int i11) {
        StringBuffer stringBuffer = new StringBuffer(j.g(i10, "field_", "_"));
        toIdentifier(str, stringBuffer);
        pad(stringBuffer, i11);
        return stringBuffer.toString();
    }

    public static String getFieldName1stCap(String str, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        toIdentifier(str, stringBuffer);
        stringBuffer.setCharAt(0, Character.toUpperCase(stringBuffer.charAt(0)));
        pad(stringBuffer, i10);
        return stringBuffer.toString();
    }

    public static String getType1stCap(String str, String str2, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        StringBuffer stringBufferPad = pad(stringBuffer, i10);
        stringBufferPad.setCharAt(0, Character.toUpperCase(stringBufferPad.charAt(0)));
        return stringBufferPad.toString();
    }

    public static StringBuffer pad(StringBuffer stringBuffer, int i10) {
        for (int length = stringBuffer.length(); length < i10; length++) {
            stringBuffer.append(' ');
        }
        return stringBuffer;
    }

    private static void toConstIdentifier(String str, StringBuffer stringBuffer) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == ' ') {
                stringBuffer.append(NameUtil.USCORE);
            } else {
                stringBuffer.append(Character.toUpperCase(str.charAt(i10)));
            }
        }
    }

    private static void toIdentifier(String str, StringBuffer stringBuffer) {
        int i10 = 0;
        while (i10 < str.length()) {
            if (str.charAt(i10) == ' ') {
                i10++;
                stringBuffer.append(Character.toUpperCase(str.charAt(i10)));
            } else {
                stringBuffer.append(str.charAt(i10));
            }
            i10++;
        }
    }

    public static String getFieldName(String str, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        toIdentifier(str, stringBuffer);
        pad(stringBuffer, i10);
        return stringBuffer.toString();
    }
}
