package org.apache.xmlbeans.impl.regex;

import A.C0542c0;
import java.io.PrintStream;
import java.text.CharacterIterator;
import okio.Utf8;

/* JADX INFO: loaded from: classes7.dex */
public final class REUtil {
    static final int CACHESIZE = 20;
    static final RegularExpression[] regexCache = new RegularExpression[20];

    private REUtil() {
    }

    public static final int composeFromSurrogates(int i10, int i11) {
        return ((((i10 - 55296) << 10) + 65536) + i11) - Utf8.LOG_SURROGATE_HEADER;
    }

    public static final String createOptionString(int i10) {
        StringBuffer stringBuffer = new StringBuffer(9);
        if ((i10 & 256) != 0) {
            stringBuffer.append('F');
        }
        if ((i10 & 128) != 0) {
            stringBuffer.append('H');
        }
        if ((i10 & 512) != 0) {
            stringBuffer.append('X');
        }
        if ((i10 & 2) != 0) {
            stringBuffer.append('i');
        }
        if ((i10 & 8) != 0) {
            stringBuffer.append('m');
        }
        if ((i10 & 4) != 0) {
            stringBuffer.append('s');
        }
        if ((i10 & 32) != 0) {
            stringBuffer.append('u');
        }
        if ((i10 & 64) != 0) {
            stringBuffer.append('w');
        }
        if ((i10 & 16) != 0) {
            stringBuffer.append('x');
        }
        if ((i10 & 1024) != 0) {
            stringBuffer.append(',');
        }
        return stringBuffer.toString().intern();
    }

    public static RegularExpression createRegex(String str, String str2) throws ParseException {
        RegularExpression regularExpression;
        int options = parseOptions(str2);
        synchronized (regexCache) {
            int i10 = 0;
            while (true) {
                regularExpression = null;
                if (i10 >= 20) {
                    break;
                }
                try {
                    RegularExpression regularExpression2 = regexCache[i10];
                    if (regularExpression2 == null) {
                        i10 = -1;
                        break;
                    }
                    if (regularExpression2.equals(str, options)) {
                        regularExpression = regularExpression2;
                        break;
                    }
                    i10++;
                } finally {
                }
            }
            if (regularExpression == null) {
                regularExpression = new RegularExpression(str, str2);
                RegularExpression[] regularExpressionArr = regexCache;
                System.arraycopy(regularExpressionArr, 0, regularExpressionArr, 1, 19);
                regularExpressionArr[0] = regularExpression;
            } else if (i10 != 0) {
                RegularExpression[] regularExpressionArr2 = regexCache;
                System.arraycopy(regularExpressionArr2, 0, regularExpressionArr2, 1, i10);
                regularExpressionArr2[0] = regularExpression;
            }
        }
        return regularExpression;
    }

    public static final String decomposeToSurrogates(int i10) {
        int i11 = i10 - 65536;
        return new String(new char[]{(char) ((i11 >> 10) + 55296), (char) ((i11 & 1023) + Utf8.LOG_SURROGATE_HEADER)});
    }

    public static void dumpString(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            PrintStream printStream = System.out;
            printStream.print(Integer.toHexString(str.charAt(i10)));
            printStream.print(" ");
        }
        System.out.println();
    }

    public static final int getOptionValue(int i10) {
        if (i10 == 44) {
            return 1024;
        }
        if (i10 == 70) {
            return 256;
        }
        if (i10 == 72) {
            return 128;
        }
        if (i10 == 88) {
            return 512;
        }
        if (i10 == 105) {
            return 2;
        }
        if (i10 == 109) {
            return 8;
        }
        if (i10 == 115) {
            return 4;
        }
        if (i10 == 117) {
            return 32;
        }
        if (i10 != 119) {
            return i10 != 120 ? 0 : 16;
        }
        return 64;
    }

    public static final boolean isHighSurrogate(int i10) {
        return (i10 & 64512) == 55296;
    }

    public static final boolean isLowSurrogate(int i10) {
        return (i10 & 64512) == 56320;
    }

    public static void main(String[] strArr) {
        String str = null;
        try {
            if (strArr.length == 0) {
                System.out.println("Error:Usage: java REUtil -i|-m|-s|-u|-w|-X regularExpression String");
                System.exit(0);
            }
            String string = "";
            String str2 = null;
            for (int i10 = 0; i10 < strArr.length; i10++) {
                if (strArr[i10].length() == 0 || strArr[i10].charAt(0) != '-') {
                    if (str == null) {
                        str = strArr[i10];
                    } else if (str2 == null) {
                        str2 = strArr[i10];
                    } else {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Unnecessary: ");
                        stringBuffer.append(strArr[i10]);
                        printStream.println(stringBuffer.toString());
                    }
                } else if (strArr[i10].equals("-i")) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(string);
                    stringBuffer2.append("i");
                    string = stringBuffer2.toString();
                } else if (strArr[i10].equals("-m")) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append(string);
                    stringBuffer3.append("m");
                    string = stringBuffer3.toString();
                } else if (strArr[i10].equals("-s")) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append(string);
                    stringBuffer4.append("s");
                    string = stringBuffer4.toString();
                } else if (strArr[i10].equals("-u")) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(string);
                    stringBuffer5.append("u");
                    string = stringBuffer5.toString();
                } else if (strArr[i10].equals("-w")) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(string);
                    stringBuffer6.append("w");
                    string = stringBuffer6.toString();
                } else if (strArr[i10].equals("-X")) {
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append(string);
                    stringBuffer7.append("X");
                    string = stringBuffer7.toString();
                } else {
                    PrintStream printStream2 = System.err;
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append("Unknown option: ");
                    stringBuffer8.append(strArr[i10]);
                    printStream2.println(stringBuffer8.toString());
                }
            }
            RegularExpression regularExpression = new RegularExpression(str, string);
            PrintStream printStream3 = System.out;
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append("RegularExpression: ");
            stringBuffer9.append(regularExpression);
            printStream3.println(stringBuffer9.toString());
            Match match = new Match();
            regularExpression.matches(str2, match);
            for (int i11 = 0; i11 < match.getNumberOfGroups(); i11++) {
                if (i11 == 0) {
                    System.out.print("Matched range for the whole pattern: ");
                } else {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append("[");
                    stringBuffer10.append(i11);
                    stringBuffer10.append("]: ");
                    printStream4.print(stringBuffer10.toString());
                }
                if (match.getBeginning(i11) < 0) {
                    System.out.println("-1");
                } else {
                    PrintStream printStream5 = System.out;
                    StringBuffer stringBuffer11 = new StringBuffer();
                    stringBuffer11.append(match.getBeginning(i11));
                    stringBuffer11.append(", ");
                    stringBuffer11.append(match.getEnd(i11));
                    stringBuffer11.append(", ");
                    printStream5.print(stringBuffer11.toString());
                    StringBuffer stringBuffer12 = new StringBuffer();
                    stringBuffer12.append("\"");
                    stringBuffer12.append(match.getCapturedText(i11));
                    stringBuffer12.append("\"");
                    printStream5.println(stringBuffer12.toString());
                }
            }
        } catch (ParseException e) {
            if (str == null) {
                e.printStackTrace();
                return;
            }
            PrintStream printStream6 = System.err;
            StringBuffer stringBuffer13 = new StringBuffer("org.apache.xerces.utils.regex.ParseException: ");
            stringBuffer13.append(e.getMessage());
            printStream6.println(stringBuffer13.toString());
            printStream6.println("        ".concat(str));
            int location = e.getLocation();
            if (location >= 0) {
                printStream6.print("        ");
                for (int i12 = 0; i12 < location; i12++) {
                    System.err.print("-");
                }
                System.err.println("^");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean matches(String str, String str2) throws ParseException {
        return createRegex(str, null).matches(str2);
    }

    public static final int parseOptions(String str) throws ParseException {
        if (str == null) {
            return 0;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            int optionValue = getOptionValue(str.charAt(i11));
            if (optionValue == 0) {
                StringBuffer stringBuffer = new StringBuffer("Unknown Option: ");
                stringBuffer.append(str.substring(i11));
                throw new ParseException(stringBuffer.toString(), -1);
            }
            i10 |= optionValue;
        }
        return i10;
    }

    public static String quoteMeta(String str) {
        int length = str.length();
        StringBuffer stringBuffer = null;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (".*+?{[()|\\^$".indexOf(cCharAt) >= 0) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(C0542c0.e(length, i10, 2, i10));
                    if (i10 > 0) {
                        stringBuffer.append(str.substring(0, i10));
                    }
                }
                stringBuffer.append('\\');
                stringBuffer.append(cCharAt);
            } else if (stringBuffer != null) {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer != null ? stringBuffer.toString() : str;
    }

    public static String stripExtendedComment(String str) {
        char cCharAt;
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\f' && cCharAt2 != '\r' && cCharAt2 != ' ') {
                if (cCharAt2 == '#') {
                    do {
                        i10 = i11;
                        if (i10 < length) {
                            i11 = i10 + 1;
                            cCharAt = str.charAt(i10);
                            if (cCharAt == '\r') {
                                break;
                            }
                        }
                    } while (cCharAt != '\n');
                } else if (cCharAt2 != '\\' || i11 >= length) {
                    stringBuffer.append(cCharAt2);
                } else {
                    char cCharAt3 = str.charAt(i11);
                    if (cCharAt3 == '#' || cCharAt3 == '\t' || cCharAt3 == '\n' || cCharAt3 == '\f' || cCharAt3 == '\r' || cCharAt3 == ' ') {
                        stringBuffer.append(cCharAt3);
                    } else {
                        stringBuffer.append('\\');
                        stringBuffer.append(cCharAt3);
                    }
                    i10 += 2;
                }
            }
            i10 = i11;
        }
        return stringBuffer.toString();
    }

    public static final String substring(CharacterIterator characterIterator, int i10, int i11) {
        int i12 = i11 - i10;
        char[] cArr = new char[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            cArr[i13] = characterIterator.setIndex(i13 + i10);
        }
        return new String(cArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean matches(String str, String str2, String str3) throws ParseException {
        return createRegex(str, str2).matches(str3);
    }
}
