package org.apache.poi.ss.format;

import A.N;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.awt.Color;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JLabel;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CellFormatPart {
    public static final int COLOR_GROUP;
    public static final Pattern COLOR_PAT;
    public static final int CONDITION_OPERATOR_GROUP;
    public static final Pattern CONDITION_PAT;
    public static final int CONDITION_VALUE_GROUP;
    public static final Pattern FORMAT_PAT;
    private static final Map<String, Color> NAMED_COLORS = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    public static final int SPECIFICATION_GROUP;
    public static final Pattern SPECIFICATION_PAT;
    private final Color color;
    private CellFormatCondition condition;
    private final CellFormatter format;
    private final CellFormatType type;

    public interface PartHandler {
        String handlePart(Matcher matcher, String str, CellFormatType cellFormatType, StringBuffer stringBuffer);
    }

    static {
        for (HSSFColor hSSFColor : HSSFColor.getIndexHash().values()) {
            String simpleName = hSSFColor.getClass().getSimpleName();
            if (simpleName.equals(simpleName.toUpperCase())) {
                short[] triplet = hSSFColor.getTriplet();
                Color color = new Color(triplet[0], triplet[1], triplet[2]);
                Map<String, Color> map = NAMED_COLORS;
                map.put(simpleName, color);
                if (simpleName.indexOf(95) > 0) {
                    map.put(simpleName.replace(NameUtil.USCORE, ' '), color);
                }
                if (simpleName.indexOf("_PERCENT") > 0) {
                    map.put(simpleName.replace("_PERCENT", "%").replace(NameUtil.USCORE, ' '), color);
                }
            }
        }
        COLOR_PAT = Pattern.compile("\\[(black|blue|cyan|green|magenta|red|white|yellow|color [0-9]+)\\]", 6);
        CONDITION_PAT = Pattern.compile("([<>=]=?|!=|<>)    # The operator\n  \\s*([0-9]+(?:\\.[0-9]*)?)\\s*  # The constant to test against\n", 6);
        SPECIFICATION_PAT = Pattern.compile("\\\\.                 # Quoted single character\n|\"([^\\\\\"]|\\\\.)*\"         # Quoted string of characters (handles escaped quotes like \\\") \n|_.                             # Space as wide as a given character\n|\\*.                           # Repeating fill character\n|@                              # Text: cell text\n|([0?\\#](?:[0?\\#,]*))         # Number: digit + other digits and commas\n|e[-+]                          # Number: Scientific: Exponent\n|m{1,5}                         # Date: month or minute spec\n|d{1,4}                         # Date: day/date spec\n|y{2,4}                         # Date: year spec\n|h{1,2}                         # Date: hour spec\n|s{1,2}                         # Date: second spec\n|am?/pm?                        # Date: am/pm spec\n|\\[h{1,2}\\]                   # Elapsed time: hour spec\n|\\[m{1,2}\\]                   # Elapsed time: minute spec\n|\\[s{1,2}\\]                   # Elapsed time: second spec\n|[^;]                           # A character\n", 6);
        Pattern patternCompile = Pattern.compile("(?:\\[(black|blue|cyan|green|magenta|red|white|yellow|color [0-9]+)\\])?                  # Text color\n(?:\\[([<>=]=?|!=|<>)    # The operator\n  \\s*([0-9]+(?:\\.[0-9]*)?)\\s*  # The constant to test against\n\\])?                # Condition\n((?:\\\\.                 # Quoted single character\n|\"([^\\\\\"]|\\\\.)*\"         # Quoted string of characters (handles escaped quotes like \\\") \n|_.                             # Space as wide as a given character\n|\\*.                           # Repeating fill character\n|@                              # Text: cell text\n|([0?\\#](?:[0?\\#,]*))         # Number: digit + other digits and commas\n|e[-+]                          # Number: Scientific: Exponent\n|m{1,5}                         # Date: month or minute spec\n|d{1,4}                         # Date: day/date spec\n|y{2,4}                         # Date: year spec\n|h{1,2}                         # Date: hour spec\n|s{1,2}                         # Date: second spec\n|am?/pm?                        # Date: am/pm spec\n|\\[h{1,2}\\]                   # Elapsed time: hour spec\n|\\[m{1,2}\\]                   # Elapsed time: minute spec\n|\\[s{1,2}\\]                   # Elapsed time: second spec\n|[^;]                           # A character\n)+)                        # Format spec\n", 6);
        FORMAT_PAT = patternCompile;
        COLOR_GROUP = findGroup(patternCompile, "[Blue]@", "Blue");
        CONDITION_OPERATOR_GROUP = findGroup(patternCompile, "[>=1]@", ">=");
        CONDITION_VALUE_GROUP = findGroup(patternCompile, "[>=1]@", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        SPECIFICATION_GROUP = findGroup(patternCompile, "[Blue][>1]\\a ?", "\\a ?");
    }

    public CellFormatPart(String str) {
        Matcher matcher = FORMAT_PAT.matcher(str);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Unrecognized format: " + CellFormatter.quote(str));
        }
        this.color = getColor(matcher);
        this.condition = getCondition(matcher);
        this.type = getCellFormatType(matcher);
        this.format = getFormatter(matcher);
    }

    public static String expandChar(String str) {
        char cCharAt = str.charAt(1);
        return "" + cCharAt + cCharAt + cCharAt;
    }

    private static int findGroup(Pattern pattern, String str, String str2) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Pattern \"" + pattern.pattern() + "\" doesn't match \"" + str + "\"");
        }
        for (int i10 = 1; i10 <= matcher.groupCount(); i10++) {
            String strGroup = matcher.group(i10);
            if (strGroup != null && strGroup.equals(str2)) {
                return i10;
            }
        }
        StringBuilder sbI = N.i("\"", str2, "\" not found in \"");
        sbI.append(pattern.pattern());
        sbI.append("\"");
        throw new IllegalArgumentException(sbI.toString());
    }

    private CellFormatType formatType(String str) {
        String strTrim = str.trim();
        if (strTrim.equals("") || strTrim.equalsIgnoreCase("General")) {
            return CellFormatType.GENERAL;
        }
        Matcher matcher = SPECIFICATION_PAT.matcher(strTrim);
        boolean z4 = false;
        boolean z7 = false;
        while (matcher.find()) {
            String strGroup = matcher.group(0);
            if (strGroup.length() > 0) {
                switch (strGroup.charAt(0)) {
                    case '#':
                    case '?':
                        return CellFormatType.NUMBER;
                    case '0':
                        z7 = true;
                        break;
                    case '@':
                        return CellFormatType.TEXT;
                    case 'D':
                    case 'Y':
                    case 'd':
                    case 'y':
                        return CellFormatType.DATE;
                    case 'H':
                    case 'M':
                    case 'S':
                    case 'h':
                    case 'm':
                    case 's':
                        z4 = true;
                        break;
                    case '[':
                        return CellFormatType.ELAPSED;
                }
            }
        }
        return z4 ? CellFormatType.DATE : z7 ? CellFormatType.NUMBER : CellFormatType.TEXT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private CellFormatType getCellFormatType(Matcher matcher) {
        return formatType(matcher.group(SPECIFICATION_GROUP));
    }

    private static Color getColor(Matcher matcher) {
        String strGroup = matcher.group(COLOR_GROUP);
        if (strGroup == null || strGroup.length() == 0) {
            return null;
        }
        Color color = NAMED_COLORS.get(strGroup);
        if (color == null) {
            CellFormatter.logger.warning("Unknown color: " + CellFormatter.quote(strGroup));
        }
        return color;
    }

    private CellFormatCondition getCondition(Matcher matcher) {
        int i10 = CONDITION_OPERATOR_GROUP;
        String strGroup = matcher.group(i10);
        if (strGroup == null || strGroup.length() == 0) {
            return null;
        }
        return CellFormatCondition.getInstance(matcher.group(i10), matcher.group(CONDITION_VALUE_GROUP));
    }

    private CellFormatter getFormatter(Matcher matcher) {
        return this.type.formatter(matcher.group(SPECIFICATION_GROUP));
    }

    public static String group(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10);
        return strGroup == null ? "" : strGroup;
    }

    public static StringBuffer parseFormat(String str, CellFormatType cellFormatType, PartHandler partHandler) {
        int iIndexOf;
        Matcher matcher = SPECIFICATION_PAT.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            iIndexOf = 0;
            if (!matcher.find()) {
                break;
            }
            String strGroup = group(matcher, 0);
            if (strGroup.length() > 0) {
                String strHandlePart = partHandler.handlePart(matcher, strGroup, cellFormatType, stringBuffer);
                if (strHandlePart == null) {
                    char cCharAt = strGroup.charAt(0);
                    if (cCharAt == '\"') {
                        strGroup = quoteSpecial(strGroup.substring(1, strGroup.length() - 1), cellFormatType);
                    } else if (cCharAt == '*') {
                        strGroup = expandChar(strGroup);
                    } else if (cCharAt == '\\') {
                        strGroup = quoteSpecial(strGroup.substring(1), cellFormatType);
                    } else if (cCharAt == '_') {
                        strGroup = " ";
                    }
                } else {
                    strGroup = strHandlePart;
                }
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strGroup));
            }
        }
        matcher.appendTail(stringBuffer);
        if (cellFormatType.isSpecial('\'')) {
            int iIndexOf2 = 0;
            while (true) {
                iIndexOf2 = stringBuffer.indexOf("''", iIndexOf2);
                if (iIndexOf2 < 0) {
                    break;
                }
                stringBuffer.delete(iIndexOf2, iIndexOf2 + 2);
            }
            while (true) {
                iIndexOf = stringBuffer.indexOf("\u0000", iIndexOf);
                if (iIndexOf < 0) {
                    break;
                }
                stringBuffer.replace(iIndexOf, iIndexOf + 1, "''");
            }
        }
        return stringBuffer;
    }

    public static String quoteSpecial(String str, CellFormatType cellFormatType) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\'' && cellFormatType.isSpecial('\'')) {
                sb2.append((char) 0);
            } else {
                boolean zIsSpecial = cellFormatType.isSpecial(cCharAt);
                if (zIsSpecial) {
                    sb2.append("'");
                }
                sb2.append(cCharAt);
                if (zIsSpecial) {
                    sb2.append("'");
                }
            }
        }
        return sb2.toString();
    }

    public boolean applies(Object obj) {
        CellFormatCondition cellFormatCondition = this.condition;
        if (cellFormatCondition != null && (obj instanceof Number)) {
            return cellFormatCondition.pass(((Number) obj).doubleValue());
        }
        if (obj != null) {
            return true;
        }
        throw new NullPointerException("valueObject");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellFormatResult apply(Object obj) {
        String strSimpleFormat;
        Color color;
        boolean zApplies = applies(obj);
        if (zApplies) {
            strSimpleFormat = this.format.format(obj);
            color = this.color;
        } else {
            strSimpleFormat = this.format.simpleFormat(obj);
            color = null;
        }
        return new CellFormatResult(zApplies, strSimpleFormat, color);
    }

    public boolean hasCondition() {
        return this.condition != null;
    }

    public CellFormatType getCellFormatType() {
        return this.type;
    }

    public CellFormatResult apply(JLabel jLabel, Object obj) {
        CellFormatResult cellFormatResultApply = apply(obj);
        jLabel.setText(cellFormatResultApply.text);
        Color color = cellFormatResultApply.textColor;
        if (color != null) {
            jLabel.setForeground(color);
        }
        return cellFormatResultApply;
    }
}
