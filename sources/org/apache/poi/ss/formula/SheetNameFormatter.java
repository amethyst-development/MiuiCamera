package org.apache.poi.ss.formula;

import A.C0594m2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.util.CellReference;

/* JADX INFO: loaded from: classes7.dex */
public final class SheetNameFormatter {
    private static final Pattern CELL_REF_PATTERN = Pattern.compile("([A-Za-z]+)([0-9]+)");
    private static final char DELIMITER = '\'';

    private SheetNameFormatter() {
    }

    private static void appendAndEscape(StringBuffer stringBuffer, String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\'') {
                stringBuffer.append(DELIMITER);
            }
            stringBuffer.append(cCharAt);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void appendFormat(StringBuffer stringBuffer, String str) {
        if (!needsDelimiting(str)) {
            stringBuffer.append(str);
            return;
        }
        stringBuffer.append(DELIMITER);
        appendAndEscape(stringBuffer, str);
        stringBuffer.append(DELIMITER);
    }

    public static boolean cellReferenceIsWithinRange(String str, String str2) {
        return CellReference.cellReferenceIsWithinRange(str, str2, SpreadsheetVersion.EXCEL97);
    }

    public static String format(String str) {
        StringBuffer stringBuffer = new StringBuffer(str.length() + 2);
        appendFormat(stringBuffer, str);
        return stringBuffer.toString();
    }

    public static boolean isSpecialChar(char c6) {
        if (Character.isLetterOrDigit(c6)) {
            return false;
        }
        if (c6 == '\t' || c6 == '\n' || c6 == '\r') {
            throw new RuntimeException(C0594m2.h(new StringBuilder("Illegal character (0x"), ") found in sheet name", c6));
        }
        return (c6 == '.' || c6 == '_') ? false : true;
    }

    private static boolean nameLooksLikeBooleanLiteral(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt != 'F') {
            if (cCharAt != 'T') {
                if (cCharAt != 'f') {
                    if (cCharAt != 't') {
                        return false;
                    }
                }
            }
            return "TRUE".equalsIgnoreCase(str);
        }
        return "FALSE".equalsIgnoreCase(str);
    }

    public static boolean nameLooksLikePlainCellReference(String str) {
        Matcher matcher = CELL_REF_PATTERN.matcher(str);
        if (matcher.matches()) {
            return cellReferenceIsWithinRange(matcher.group(1), matcher.group(2));
        }
        return false;
    }

    private static boolean needsDelimiting(String str) {
        int length = str.length();
        if (length < 1) {
            throw new RuntimeException("Zero length string is an invalid sheet name");
        }
        if (Character.isDigit(str.charAt(0))) {
            return true;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (isSpecialChar(str.charAt(i10))) {
                return true;
            }
        }
        return (Character.isLetter(str.charAt(0)) && Character.isDigit(str.charAt(length - 1)) && nameLooksLikePlainCellReference(str)) || nameLooksLikeBooleanLiteral(str);
    }

    public static void appendFormat(StringBuffer stringBuffer, String str, String str2) {
        if (!needsDelimiting(str) && !needsDelimiting(str2)) {
            stringBuffer.append('[');
            stringBuffer.append(str);
            stringBuffer.append(']');
            stringBuffer.append(str2);
            return;
        }
        stringBuffer.append(DELIMITER);
        stringBuffer.append('[');
        appendAndEscape(stringBuffer, str.replace('[', '(').replace(']', ')'));
        stringBuffer.append(']');
        appendAndEscape(stringBuffer, str2);
        stringBuffer.append(DELIMITER);
    }
}
