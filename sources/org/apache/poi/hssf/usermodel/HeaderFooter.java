package org.apache.poi.hssf.usermodel;

import A.C0644w3;
import A.N2;
import V1.A;
import com.xiaomi.onetrack.util.ab;
import org.apache.poi.xssf.usermodel.helpers.HeaderFooterHelper;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HeaderFooter implements org.apache.poi.ss.usermodel.HeaderFooter {

    public enum MarkupTag {
        SHEET_NAME_FIELD("&A", false),
        DATE_FIELD(HeaderFooterHelper.HeaderFooterEntity_Date, false),
        FILE_FIELD(HeaderFooterHelper.HeaderFooterEntity_File, false),
        FULL_FILE_FIELD("&Z", false),
        PAGE_FIELD("&P", false),
        TIME_FIELD(HeaderFooterHelper.HeaderFooterEntity_Time, false),
        NUM_PAGES_FIELD("&N", false),
        PICTURE_FIELD("&G", false),
        BOLD_FIELD("&B", true),
        ITALIC_FIELD("&I", true),
        STRIKETHROUGH_FIELD("&S", true),
        SUBSCRIPT_FIELD("&Y", true),
        SUPERSCRIPT_FIELD("&X", true),
        UNDERLINE_FIELD("&U", true),
        DOUBLE_UNDERLINE_FIELD("&E", true);

        private final boolean _occursInPairs;
        private final String _representation;

        MarkupTag(String str, boolean z4) {
            this._representation = str;
            this._occursInPairs = z4;
        }

        public String getRepresentation() {
            return this._representation;
        }

        public boolean occursPairs() {
            return this._occursInPairs;
        }
    }

    public static String date() {
        return MarkupTag.DATE_FIELD.getRepresentation();
    }

    public static String endBold() {
        return MarkupTag.BOLD_FIELD.getRepresentation();
    }

    public static String endDoubleUnderline() {
        return MarkupTag.DOUBLE_UNDERLINE_FIELD.getRepresentation();
    }

    public static String endUnderline() {
        return MarkupTag.UNDERLINE_FIELD.getRepresentation();
    }

    public static String file() {
        return MarkupTag.FILE_FIELD.getRepresentation();
    }

    public static String font(String str, String str2) {
        return N2.h("&\"", str, ab.b, str2, "\"");
    }

    public static String fontSize(short s9) {
        return C0644w3.i("&", s9);
    }

    public static String numPages() {
        return MarkupTag.NUM_PAGES_FIELD.getRepresentation();
    }

    public static String page() {
        return MarkupTag.PAGE_FIELD.getRepresentation();
    }

    private String[] splitParts() {
        String rawText = getRawText();
        String strSubstring = "";
        String strSubstring2 = "";
        String strSubstring3 = strSubstring2;
        while (true) {
            if (rawText.length() <= 1) {
                rawText = strSubstring2;
                break;
            }
            if (rawText.charAt(0) != '&') {
                break;
            }
            int length = rawText.length();
            char cCharAt = rawText.charAt(1);
            if (cCharAt == 'C') {
                if (rawText.indexOf("&L") >= 0) {
                    length = Math.min(length, rawText.indexOf("&L"));
                }
                if (rawText.indexOf("&R") >= 0) {
                    length = Math.min(length, rawText.indexOf("&R"));
                }
                strSubstring2 = rawText.substring(2, length);
                rawText = rawText.substring(length);
            } else if (cCharAt == 'L') {
                if (rawText.indexOf("&C") >= 0) {
                    length = Math.min(length, rawText.indexOf("&C"));
                }
                if (rawText.indexOf("&R") >= 0) {
                    length = Math.min(length, rawText.indexOf("&R"));
                }
                strSubstring = rawText.substring(2, length);
                rawText = rawText.substring(length);
            } else {
                if (cCharAt != 'R') {
                    break;
                }
                if (rawText.indexOf("&C") >= 0) {
                    length = Math.min(length, rawText.indexOf("&C"));
                }
                if (rawText.indexOf("&L") >= 0) {
                    length = Math.min(length, rawText.indexOf("&L"));
                }
                strSubstring3 = rawText.substring(2, length);
                rawText = rawText.substring(length);
            }
        }
        return new String[]{strSubstring, rawText, strSubstring3};
    }

    public static String startBold() {
        return MarkupTag.BOLD_FIELD.getRepresentation();
    }

    public static String startDoubleUnderline() {
        return MarkupTag.DOUBLE_UNDERLINE_FIELD.getRepresentation();
    }

    public static String startUnderline() {
        return MarkupTag.UNDERLINE_FIELD.getRepresentation();
    }

    public static String stripFields(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        for (MarkupTag markupTag : MarkupTag.values()) {
            String representation = markupTag.getRepresentation();
            while (true) {
                int iIndexOf = str.indexOf(representation);
                if (iIndexOf > -1) {
                    str = str.substring(0, iIndexOf) + str.substring(representation.length() + iIndexOf);
                }
            }
        }
        return str.replaceAll("\\&\\d+", "").replaceAll("\\&\".*?,.*?\"", "");
    }

    public static String tab() {
        return MarkupTag.SHEET_NAME_FIELD.getRepresentation();
    }

    public static String time() {
        return MarkupTag.TIME_FIELD.getRepresentation();
    }

    private void updateHeaderFooterText(String[] strArr) {
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        if (str2.length() < 1 && str.length() < 1 && str3.length() < 1) {
            setHeaderFooterText("");
            return;
        }
        StringBuilder sbH = A.h("&C", str2, "&L", 64, str);
        sbH.append("&R");
        sbH.append(str3);
        setHeaderFooterText(sbH.toString());
    }

    private void updatePart(int i10, String str) {
        String[] strArrSplitParts = splitParts();
        if (str == null) {
            str = "";
        }
        strArrSplitParts[i10] = str;
        updateHeaderFooterText(strArrSplitParts);
    }

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final String getCenter() {
        return splitParts()[1];
    }

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final String getLeft() {
        return splitParts()[0];
    }

    public abstract String getRawText();

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final String getRight() {
        return splitParts()[2];
    }

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final void setCenter(String str) {
        updatePart(1, str);
    }

    public abstract void setHeaderFooterText(String str);

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final void setLeft(String str) {
        updatePart(0, str);
    }

    @Override // org.apache.poi.ss.usermodel.HeaderFooter
    public final void setRight(String str) {
        updatePart(2, str);
    }
}
