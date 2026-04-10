package org.apache.poi.ss.util;

import A.Q;
import A.W;
import K2.j;

/* JADX INFO: loaded from: classes7.dex */
public class WorkbookUtil {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String createSafeSheetName(String str) {
        return createSafeSheetName(str, ' ');
    }

    public static void validateSheetName(String str) {
        if (str == null) {
            throw new IllegalArgumentException("sheetName must not be null");
        }
        int length = str.length();
        if (length < 1 || length > 31) {
            throw new IllegalArgumentException(Q.e("sheetName '", str, "' is invalid - character count MUST be greater than or equal to 1 and less than or equal to 31"));
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '*' && cCharAt != '/' && cCharAt != ':' && cCharAt != '?') {
                switch (cCharAt) {
                    case '[':
                    case '\\':
                    case ']':
                        break;
                    default:
                        break;
                }
            }
            StringBuilder sb2 = new StringBuilder("Invalid char (");
            sb2.append(cCharAt);
            sb2.append(") found at index (");
            sb2.append(i10);
            sb2.append(") in sheet name '");
            throw new IllegalArgumentException(W.h(sb2, str, "'"));
        }
        if (str.charAt(0) == '\'' || str.charAt(length - 1) == '\'') {
            throw new IllegalArgumentException(Q.e("Invalid sheet name '", str, "'. Sheet names must not begin or end with (')."));
        }
    }

    public static void validateSheetState(int i10) {
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(j.g(i10, "Ivalid sheet state : ", "\nSheet state must beone of the Workbook.SHEET_STATE_* constants"));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String createSafeSheetName(String str, char c6) {
        if (str == null) {
            return "null";
        }
        if (str.length() < 1) {
            return "empty";
        }
        int iMin = Math.min(31, str.length());
        StringBuilder sb2 = new StringBuilder(str.substring(0, iMin));
        for (int i10 = 0; i10 < iMin; i10++) {
            char cCharAt = sb2.charAt(i10);
            if (cCharAt == 0 || cCharAt == 3) {
                sb2.setCharAt(i10, c6);
            } else if (cCharAt != '\'') {
                if (cCharAt != '*' && cCharAt != '/' && cCharAt != ':' && cCharAt != '?') {
                    switch (cCharAt) {
                    }
                }
            } else if (i10 == 0 || i10 == iMin - 1) {
                sb2.setCharAt(i10, c6);
            }
        }
        return sb2.toString();
    }
}
