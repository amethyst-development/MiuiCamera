package org.apache.xmlbeans.impl.common;

import java.io.UnsupportedEncodingException;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.xml.stream.XMLName;

/* JADX INFO: loaded from: classes7.dex */
public class XMLNameHelper {
    private static final char[] hexdigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static XMLName forLN(String str) {
        return new XmlNameImpl("", str);
    }

    public static XMLName forLNS(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        return new XmlNameImpl(str2, str);
    }

    public static XMLName forPretty(String str, int i10) {
        int iIndexOf = str.indexOf(64, i10);
        return iIndexOf < 0 ? new XmlNameImpl("", str.substring(i10)) : new XmlNameImpl(str.substring(iIndexOf + 1), str.substring(i10, iIndexOf));
    }

    public static QName getQName(XMLName xMLName) {
        if (xMLName == null) {
            return null;
        }
        return QNameHelper.forLNS(xMLName.getLocalName(), xMLName.getNamespaceUri());
    }

    public static String hexsafe(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (isSafe(cCharAt)) {
                stringBuffer.append(cCharAt);
            } else {
                try {
                    byte[] bytes = str.substring(i10, i10 + 1).getBytes("UTF-8");
                    for (int i11 = 0; i11 < bytes.length; i11++) {
                        stringBuffer.append(NameUtil.USCORE);
                        char[] cArr = hexdigits;
                        stringBuffer.append(cArr[(bytes[i11] >> 4) & 15]);
                        stringBuffer.append(cArr[bytes[i11] & 15]);
                    }
                } catch (UnsupportedEncodingException unused) {
                    stringBuffer.append("_BAD_UTF8_CHAR");
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String hexsafedir(XMLName xMLName) {
        if (xMLName.getNamespaceUri() == null || xMLName.getNamespaceUri().length() == 0) {
            StringBuffer stringBuffer = new StringBuffer("_nons/");
            stringBuffer.append(hexsafe(xMLName.getLocalName()));
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(hexsafe(xMLName.getNamespaceUri()));
        stringBuffer2.append("/");
        stringBuffer2.append(hexsafe(xMLName.getLocalName()));
        return stringBuffer2.toString();
    }

    private static boolean isSafe(int i10) {
        if (i10 >= 97 && i10 <= 122) {
            return true;
        }
        if (i10 < 65 || i10 > 90) {
            return i10 >= 48 && i10 <= 57;
        }
        return true;
    }

    public static String pretty(XMLName xMLName) {
        if (xMLName == null) {
            return "null";
        }
        if (xMLName.getNamespaceUri() == null || xMLName.getNamespaceUri().length() == 0) {
            return xMLName.getLocalName();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(xMLName.getLocalName());
        stringBuffer.append("@");
        stringBuffer.append(xMLName.getNamespaceUri());
        return stringBuffer.toString();
    }
}
