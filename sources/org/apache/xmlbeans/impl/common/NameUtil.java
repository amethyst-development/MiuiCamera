package org.apache.xmlbeans.impl.common;

import A.W;
import A3.H2;
import com.xiaomi.onetrack.CrashAnalysis;
import com.xiaomi.onetrack.h.d.a;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;

/* JADX INFO: loaded from: classes7.dex */
public class NameUtil {
    public static final char AYAH = 1757;
    public static final char COLON = ':';
    private static final boolean DEBUG = false;
    private static final int DIGIT = 2;
    public static final char DOT = 183;
    public static final char ELHIZB = 1758;
    public static final char HYPHEN = '-';
    private static final String JAVA_NS_PREFIX = "java:";
    private static final String LANG_PREFIX = "java.";
    private static final int LOWER = 5;
    private static final int MARK = 3;
    private static final int NOCASE = 6;
    public static final char PERIOD = '.';
    private static final int PUNCT = 1;
    private static final int START = 0;
    public static final char TELEIA = 903;
    private static final int UPPER = 4;
    public static final char USCORE = '_';
    private static final Set javaWords = new HashSet(Arrays.asList("assert", "abstract", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", "default", a.f20302k, XmlErrorCodes.DOUBLE, "else", "enum", "extends", "false", "final", "finally", "float", "for", "goto", "if", "implements", "import", "instanceof", XmlErrorCodes.INT, JamXmlElements.INTERFACE, XmlErrorCodes.LONG, CrashAnalysis.NATIVE_CRASH, "new", "null", "package", "private", "protected", "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this", "threadsafe", "throw", "throws", "transient", com.xiaomi.onetrack.util.a.f20365i, "try", "void", "volatile", "while"));
    private static final Set javaNames = new HashSet(Arrays.asList("CharSequence", "Cloneable", "Comparable", "Runnable", "Boolean", "Byte", "Character", "Class", "ClassLoader", "Compiler", "Double", "Float", "InheritableThreadLocal", "Integer", "Long", "Math", "Number", "Object", "Package", "Process", "Runtime", "RuntimePermission", "SecurityManager", "Short", "StackTraceElement", "StrictMath", "String", "StringBuffer", "System", "Thread", "ThreadGroup", "ThreadLocal", "Throwable", "Void", "ArithmeticException", "ArrayIndexOutOfBoundsException", "ArrayStoreException", "ClassCastException", "ClassNotFoundException", "CloneNotSupportedException", "Exception", "IllegalAccessException", "IllegalArgumentException", "IllegalMonitorStateException", "IllegalStateException", "IllegalThreadStateException", "IndexOutOfBoundsException", "InstantiationException", "InterruptedException", "NegativeArraySizeException", "NoSuchFieldException", "NoSuchMethodException", "NullPointerException", "NumberFormatException", "RuntimeException", "SecurityException", "StringIndexOutOfBoundsException", "UnsupportedOperationException", "AbstractMethodError", "AssertionError", "ClassCircularityError", "ClassFormatError", "Error", "ExceptionInInitializerError", "IllegalAccessError", "IncompatibleClassChangeError", "InstantiationError", "InternalError", "LinkageError", "NoClassDefFoundError", "NoSuchFieldError", "NoSuchMethodError", "OutOfMemoryError", "StackOverflowError", "ThreadDeath", "UnknownError", "UnsatisfiedLinkError", "UnsupportedClassVersionError", "VerifyError", "VirtualMachineError", "BigInteger", "BigDecimal", "Enum", "Date", "GDate", "GDuration", XmlErrorCodes.QNAME, "List", "XmlObject", "XmlCursor", "XmlBeans", "SchemaType"));

    private static void addCapped(List list, String str) {
        if (str.length() > 0) {
            list.add(upperCaseFirstLetter(str));
        }
    }

    private static int findSchemeColon(String str) {
        int length = str.length();
        if (length == 0 || !isUriAlphaChar(str.charAt(0))) {
            return -1;
        }
        int i10 = 1;
        while (i10 < length && isUriSchemeChar(str.charAt(i10))) {
            i10++;
        }
        if (i10 == length || str.charAt(i10) != ':') {
            return -1;
        }
        while (i10 < length && str.charAt(i10) == ':') {
            i10++;
        }
        return i10 - 1;
    }

    public static int getCharClass(char c6, boolean z4) {
        if (isPunctuation(c6, z4)) {
            return 1;
        }
        if (Character.isDigit(c6)) {
            return 2;
        }
        if (Character.isUpperCase(c6)) {
            return 4;
        }
        if (Character.isLowerCase(c6)) {
            return 5;
        }
        if (Character.isLetter(c6)) {
            return 6;
        }
        return Character.isJavaIdentifierPart(c6) ? 3 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getClassNameFromQName(QName qName) {
        return getClassNameFromQName(qName, false);
    }

    public static String getNamespaceFromPackage(Class cls) {
        for (Class componentType = cls; componentType.isArray(); componentType = componentType.getComponentType()) {
        }
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return W.f(JAVA_NS_PREFIX, iLastIndexOf < 0 ? "" : name.substring(0, iLastIndexOf));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getPackageFromNamespace(String str) {
        return getPackageFromNamespace(str, false);
    }

    public static boolean isJavaCommonClassName(String str) {
        return javaNames.contains(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean isJavaReservedWord(String str) {
        return isJavaReservedWord(str, true);
    }

    private static boolean isLetter(int i10) {
        return i10 == 4 || i10 == 5 || i10 == 6;
    }

    public static boolean isPunctuation(char c6, boolean z4) {
        return c6 == '-' || c6 == '.' || c6 == ':' || c6 == 183 || (c6 == '_' && !z4) || c6 == 903 || c6 == 1757 || c6 == 1758;
    }

    private static boolean isUriAlphaChar(char c6) {
        return (c6 >= 'a' && c6 <= 'z') || (c6 >= 'A' && c6 <= 'Z');
    }

    private static boolean isUriSchemeChar(char c6) {
        return (c6 >= 'a' && c6 <= 'z') || (c6 >= 'A' && c6 <= 'Z') || ((c6 >= '0' && c6 <= '9') || c6 == '-' || c6 == '.' || c6 == '+');
    }

    public static boolean isValidJavaIdentifier(String str) {
        if (str == null) {
            throw new IllegalArgumentException("id cannot be null");
        }
        int length = str.length();
        if (length == 0 || javaWords.contains(str) || !Character.isJavaIdentifierStart(str.charAt(0))) {
            return false;
        }
        for (int i10 = 1; i10 < length; i10++) {
            if (!Character.isJavaIdentifierPart(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    private static String jls77String(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!Character.isJavaIdentifierPart(stringBuffer.charAt(i10)) || '$' == stringBuffer.charAt(i10)) {
                stringBuffer.setCharAt(i10, USCORE);
            }
        }
        if (stringBuffer.length() == 0 || !Character.isJavaIdentifierStart(stringBuffer.charAt(0))) {
            stringBuffer.insert(0, USCORE);
        }
        if (isJavaReservedWord(str)) {
            stringBuffer.append(USCORE);
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String lowerCamelCase(String str) {
        return lowerCamelCase(str, false, true);
    }

    public static void main(String[] strArr) {
        for (String str : strArr) {
            System.out.println(upperCaseUnderbar(str));
        }
    }

    public static String nonJavaCommonClassName(String str) {
        return isJavaCommonClassName(str) ? W.f("X", str) : str;
    }

    public static String nonJavaKeyword(String str) {
        return isJavaReservedWord(str) ? W.f("x", str) : str;
    }

    private static String processFilename(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            return (iLastIndexOf + 3 == str.length() || iLastIndexOf + 4 == str.length() || str.substring(iLastIndexOf + 1).toLowerCase() == "html") ? str.substring(0, iLastIndexOf) : str;
        }
        return str;
    }

    private static List splitDNS(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        for (int iLastIndexOf = str.lastIndexOf(46); iLastIndexOf != -1; iLastIndexOf--) {
            if (str.charAt(iLastIndexOf) == '.') {
                arrayList.add(jls77String(str.substring(iLastIndexOf + 1, length)));
                length = iLastIndexOf;
            }
        }
        arrayList.add(jls77String(str.substring(0, length)));
        if (arrayList.size() >= 3 && ((String) H2.f(1, arrayList)).toLowerCase().equals("www")) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    public static List splitWords(String str, boolean z4) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int charClass = getCharClass(str.charAt(i10), z4);
            if (i12 != 1 && charClass == 1) {
                addCapped(arrayList, str.substring(i11, i10));
                do {
                    int charClass2 = getCharClass(str.charAt(i10), z4);
                    if (charClass2 == 1) {
                        i10++;
                    } else {
                        i12 = charClass2;
                        i11 = i10;
                    }
                } while (i10 < length);
                return arrayList;
            }
            if ((i12 == 2) != (charClass == 2) || ((i12 == 5 && charClass != 5) || isLetter(i12) != isLetter(charClass))) {
                addCapped(arrayList, str.substring(i11, i10));
                i11 = i10;
            } else if (i12 == 4 && charClass == 5 && i10 > i11 + 1) {
                int i13 = i10 - 1;
                addCapped(arrayList, str.substring(i11, i13));
                i11 = i13;
            }
            i12 = charClass;
            i10++;
        }
        addCapped(arrayList, str.substring(i11));
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String upperCamelCase(String str) {
        return upperCamelCase(str, false);
    }

    public static String upperCaseFirstLetter(String str) {
        if (str.length() == 0 || Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.setCharAt(0, Character.toUpperCase(stringBuffer.charAt(0)));
        return stringBuffer.toString();
    }

    public static String upperCaseUnderbar(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        List listSplitWords = splitWords(str, false);
        int size = listSplitWords.size() - 1;
        if (size >= 0 && !Character.isJavaIdentifierStart(((String) listSplitWords.get(0)).charAt(0))) {
            stringBuffer.append("X_");
        }
        for (int i10 = 0; i10 < size; i10++) {
            stringBuffer.append((String) listSplitWords.get(i10));
            stringBuffer.append(USCORE);
        }
        if (size >= 0) {
            stringBuffer.append((String) listSplitWords.get(size));
        }
        int length = stringBuffer.length();
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.setCharAt(i11, Character.toUpperCase(stringBuffer.charAt(i11)));
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String getClassNameFromQName(QName qName, boolean z4) {
        String strUpperCamelCase = upperCamelCase(qName.getLocalPart(), z4);
        String packageFromNamespace = getPackageFromNamespace(qName.getNamespaceURI(), z4);
        if (packageFromNamespace == null) {
            return strUpperCamelCase;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(packageFromNamespace);
        stringBuffer.append(".");
        stringBuffer.append(strUpperCamelCase);
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String getPackageFromNamespace(String str, boolean z4) {
        List listAsList;
        if (str == null || str.length() == 0) {
            return "noNamespace";
        }
        int length = str.length();
        int iFindSchemeColon = findSchemeColon(str);
        if (iFindSchemeColon == length - 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str.substring(0, iFindSchemeColon));
            listAsList = arrayList;
        } else if (iFindSchemeColon < 0 || !str.substring(0, iFindSchemeColon).equals("java")) {
            ArrayList arrayList2 = new ArrayList();
            int i10 = iFindSchemeColon + 1;
            loop1: while (i10 < length) {
                while (str.charAt(i10) == '/') {
                    i10++;
                    if (i10 >= length) {
                        break loop1;
                    }
                }
                int i11 = i10;
                while (str.charAt(i11) != '/' && (i11 = i11 + 1) < length) {
                }
                arrayList2.add(str.substring(i10, i11));
                i10 = i11;
            }
            if (arrayList2.size() > 1) {
                arrayList2.set(arrayList2.size() - 1, processFilename((String) H2.f(1, arrayList2)));
            }
            if (arrayList2.size() > 0) {
                List listSplitDNS = splitDNS((String) arrayList2.get(0));
                arrayList2.remove(0);
                arrayList2.addAll(0, listSplitDNS);
            }
            listAsList = arrayList2;
        } else {
            listAsList = Arrays.asList(str.substring(iFindSchemeColon + 1).split(ab.f20373a));
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            String strNonJavaKeyword = nonJavaKeyword(lowerCamelCase((String) it.next(), z4, true));
            if (strNonJavaKeyword.length() > 0) {
                stringBuffer.append(strNonJavaKeyword);
                stringBuffer.append(PERIOD);
            }
        }
        return stringBuffer.length() == 0 ? "noNamespace" : z4 ? stringBuffer.substring(0, stringBuffer.length() - 1).toLowerCase() : stringBuffer.substring(0, stringBuffer.length() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static boolean isJavaReservedWord(String str, boolean z4) {
        if (z4) {
            str = str.toLowerCase();
        }
        return javaWords.contains(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String lowerCamelCase(String str, boolean z4, boolean z7) {
        StringBuffer stringBuffer = new StringBuffer();
        List listSplitWords = splitWords(str, z4);
        if (listSplitWords.size() > 0) {
            String lowerCase = ((String) listSplitWords.get(0)).toLowerCase();
            if (!Character.isJavaIdentifierStart(lowerCase.charAt(0)) && z7) {
                stringBuffer.append("x");
            }
            stringBuffer.append(lowerCase);
            Iterator it = listSplitWords.iterator();
            it.next();
            while (it.hasNext()) {
                stringBuffer.append((String) it.next());
            }
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String upperCamelCase(String str, boolean z4) {
        StringBuffer stringBuffer = new StringBuffer();
        List listSplitWords = splitWords(str, z4);
        if (listSplitWords.size() > 0) {
            if (!Character.isJavaIdentifierStart(((String) listSplitWords.get(0)).charAt(0))) {
                stringBuffer.append("X");
            }
            Iterator it = listSplitWords.iterator();
            while (it.hasNext()) {
                stringBuffer.append((String) it.next());
            }
        }
        return stringBuffer.toString();
    }
}
