package org.apache.poi.hssf.usermodel;

import A.N2;
import A.Q;
import com.xiaomi.onetrack.util.ab;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes7.dex */
public class FontDetails {
    private String _fontName;
    private int _height;
    private final Map<Character, Integer> charWidths = new HashMap();

    public FontDetails(String str, int i10) {
        this._fontName = str;
        this._height = i10;
    }

    public static String buildFontCharactersProperty(String str) {
        return Q.e("font.", str, ".characters");
    }

    public static String buildFontHeightProperty(String str) {
        return Q.e("font.", str, ".height");
    }

    public static String buildFontWidthsProperty(String str) {
        return Q.e("font.", str, ".widths");
    }

    public static FontDetails create(String str, Properties properties) {
        String property = properties.getProperty(buildFontHeightProperty(str));
        String property2 = properties.getProperty(buildFontWidthsProperty(str));
        String property3 = properties.getProperty(buildFontCharactersProperty(str));
        if (property == null || property2 == null || property3 == null) {
            throw new IllegalArgumentException(Q.e("The supplied FontMetrics doesn't know about the font '", str, "', so we can't use it. Please add it to your font metrics file (see StaticFontMetrics.getFontDetails"));
        }
        FontDetails fontDetails = new FontDetails(str, Integer.parseInt(property));
        String[] strArrSplit = split(property3, ab.b, -1);
        String[] strArrSplit2 = split(property2, ab.b, -1);
        if (strArrSplit.length != strArrSplit2.length) {
            throw new RuntimeException(N2.g("Number of characters does not number of widths for font ", str));
        }
        for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
            if (strArrSplit[i10].length() != 0) {
                fontDetails.addChar(strArrSplit[i10].charAt(0), Integer.parseInt(strArrSplit2[i10]));
            }
        }
        return fontDetails;
    }

    private static String[] split(String str, String str2, int i10) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        int iCountTokens = stringTokenizer.countTokens();
        if (i10 != -1 && iCountTokens > i10) {
            iCountTokens = i10;
        }
        String[] strArr = new String[iCountTokens];
        int i11 = 0;
        while (true) {
            if (!stringTokenizer.hasMoreTokens()) {
                break;
            }
            if (i10 == -1 || i11 != iCountTokens - 1) {
                strArr[i11] = stringTokenizer.nextToken().trim();
                i11++;
            } else {
                StringBuffer stringBuffer = new StringBuffer(((iCountTokens - i11) * str.length()) / iCountTokens);
                while (stringTokenizer.hasMoreTokens()) {
                    stringBuffer.append(stringTokenizer.nextToken());
                    if (stringTokenizer.hasMoreTokens()) {
                        stringBuffer.append(str2);
                    }
                }
                strArr[i11] = stringBuffer.toString().trim();
            }
        }
        return strArr;
    }

    public void addChar(char c6, int i10) {
        this.charWidths.put(Character.valueOf(c6), Integer.valueOf(i10));
    }

    public void addChars(char[] cArr, int[] iArr) {
        for (int i10 = 0; i10 < cArr.length; i10++) {
            this.charWidths.put(Character.valueOf(cArr[i10]), Integer.valueOf(iArr[i10]));
        }
    }

    public int getCharWidth(char c6) {
        Integer num = this.charWidths.get(Character.valueOf(c6));
        return (num != null || c6 == 'W') ? num.intValue() : getCharWidth('W');
    }

    public String getFontName() {
        return this._fontName;
    }

    public int getHeight() {
        return this._height;
    }

    public int getStringWidth(String str) {
        int charWidth = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            charWidth += getCharWidth(str.charAt(i10));
        }
        return charWidth;
    }
}
