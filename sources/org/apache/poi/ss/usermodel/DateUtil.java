package org.apache.poi.ss.usermodel;

import A.C0542c0;
import A.M;
import A.N;
import A.N2;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class DateUtil {
    private static final int BAD_DATE = -1;
    public static final long DAY_MILLISECONDS = 86400000;
    public static final int HOURS_PER_DAY = 24;
    public static final int MINUTES_PER_HOUR = 60;
    public static final int SECONDS_PER_DAY = 86400;
    public static final int SECONDS_PER_MINUTE = 60;
    private static final Pattern TIME_SEPARATOR_PATTERN = Pattern.compile(":");
    private static final Pattern date_ptrn1 = Pattern.compile("^\\[\\$\\-.*?\\]");
    private static final Pattern date_ptrn2 = Pattern.compile("^\\[[a-zA-Z]+\\]");
    private static final Pattern date_ptrn3 = Pattern.compile("^[\\[\\]yYmMdDhHsS\\-/,. :\"\\\\]+0*[ampAMP/]*$");
    private static final Pattern date_ptrn4 = Pattern.compile("^\\[([hH]+|[mM]+|[sS]+)\\]");
    private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");

    public static final class FormatException extends Exception {
        public FormatException(String str) {
            super(str);
        }
    }

    public static int absoluteDay(Calendar calendar, boolean z4) {
        return calendar.get(6) + daysInPriorYears(calendar.get(1), z4);
    }

    public static double convertTime(String str) {
        try {
            return convertTimeInternal(str);
        } catch (FormatException e) {
            StringBuilder sbI = N.i("Bad time format '", str, "' expected 'HH:MM' or 'HH:MM:SS' - ");
            sbI.append(e.getMessage());
            throw new IllegalArgumentException(sbI.toString());
        }
    }

    private static double convertTimeInternal(String str) throws FormatException {
        String str2;
        int length = str.length();
        if (length < 4 || length > 8) {
            throw new FormatException("Bad length");
        }
        String[] strArrSplit = TIME_SEPARATOR_PATTERN.split(str);
        int length2 = strArrSplit.length;
        if (length2 == 2) {
            str2 = "00";
        } else {
            if (length2 != 3) {
                throw new FormatException(C0542c0.k(new StringBuilder("Expected 2 or 3 fields but got ("), ")", strArrSplit.length));
            }
            str2 = strArrSplit[2];
        }
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        int i10 = parseInt(str3, "hour", 24);
        return ((double) ((((i10 * 60) + parseInt(str4, "minute", 60)) * 60) + parseInt(str2, "second", 60))) / 86400.0d;
    }

    private static Calendar dayStart(Calendar calendar) {
        calendar.get(11);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.get(11);
        return calendar;
    }

    private static int daysInPriorYears(int i10, boolean z4) {
        if ((!z4 && i10 < 1900) || (z4 && i10 < 1900)) {
            throw new IllegalArgumentException("'year' must be 1900 or greater");
        }
        int i11 = i10 - 1;
        return C0542c0.e(i10, z4 ? 1904 : 1900, 365, ((i11 / 400) + ((i11 / 4) - (i11 / 100))) - 460);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double getExcelDate(Date date) {
        return getExcelDate(date, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Calendar getJavaCalendar(double d, boolean z4) {
        return getJavaCalendar(d, z4, null);
    }

    public static Calendar getJavaCalendarUTC(double d, boolean z4) {
        return getJavaCalendar(d, z4, TIMEZONE_UTC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Date getJavaDate(double d, TimeZone timeZone) {
        return getJavaDate(d, false, timeZone);
    }

    private static double internalGetExcelDate(Calendar calendar, boolean z4) {
        if (!z4 && calendar.get(1) < 1900) {
            return -1.0d;
        }
        if (z4 && calendar.get(1) < 1904) {
            return -1.0d;
        }
        double dAbsoluteDay = (((double) (calendar.get(14) + ((calendar.get(13) + ((calendar.get(12) + (calendar.get(11) * 60)) * 60)) * 1000))) / 8.64E7d) + ((double) absoluteDay(dayStart(calendar), z4));
        return (z4 || dAbsoluteDay < 60.0d) ? z4 ? dAbsoluteDay - 1.0d : dAbsoluteDay : dAbsoluteDay + 1.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isADateFormat(int i10, String str) {
        if (isInternalDateFormat(i10)) {
            return true;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (i11 < str.length() - 1) {
                int i12 = i11 + 1;
                char cCharAt2 = str.charAt(i12);
                if (cCharAt == '\\') {
                    if (cCharAt2 != ' ' && cCharAt2 != '\\') {
                        switch (cCharAt2) {
                            case ',':
                            case '-':
                            case '.':
                                break;
                            default:
                                sb2.append(cCharAt);
                                break;
                        }
                    }
                } else if (cCharAt == ';' && cCharAt2 == '@') {
                    i11 = i12;
                }
            }
            i11++;
        }
        String string = sb2.toString();
        if (date_ptrn4.matcher(string).matches()) {
            return true;
        }
        String strReplaceAll = date_ptrn2.matcher(date_ptrn1.matcher(string).replaceAll("")).replaceAll("");
        if (strReplaceAll.indexOf(59) > 0 && strReplaceAll.indexOf(59) < strReplaceAll.length() - 1) {
            strReplaceAll = strReplaceAll.substring(0, strReplaceAll.indexOf(59));
        }
        return date_ptrn3.matcher(strReplaceAll).matches();
    }

    public static boolean isCellDateFormatted(Cell cell) {
        CellStyle cellStyle;
        if (cell == null || !isValidExcelDate(cell.getNumericCellValue()) || (cellStyle = cell.getCellStyle()) == null) {
            return false;
        }
        return isADateFormat(cellStyle.getDataFormat(), cellStyle.getDataFormatString());
    }

    public static boolean isCellInternalDateFormatted(Cell cell) {
        if (cell != null && isValidExcelDate(cell.getNumericCellValue())) {
            return isInternalDateFormat(cell.getCellStyle().getDataFormat());
        }
        return false;
    }

    public static boolean isInternalDateFormat(int i10) {
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return true;
            default:
                switch (i10) {
                    case 45:
                    case 46:
                    case 47:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public static boolean isValidExcelDate(double d) {
        return d > -4.9E-324d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int parseInt(String str, String str2, int i10) throws FormatException {
        return parseInt(str, str2, 0, i10 - 1);
    }

    public static Date parseYYYYMMDDDate(String str) {
        try {
            return parseYYYYMMDDDateInternal(str);
        } catch (FormatException e) {
            StringBuilder sbI = N.i("Bad time format ", str, " expected 'YYYY/MM/DD' - ");
            sbI.append(e.getMessage());
            throw new IllegalArgumentException(sbI.toString());
        }
    }

    private static Date parseYYYYMMDDDateInternal(String str) throws FormatException {
        if (str.length() != 10) {
            throw new FormatException("Bad length");
        }
        String strSubstring = str.substring(0, 4);
        String strSubstring2 = str.substring(5, 7);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(parseInt(strSubstring, "year", -32768, 32767), parseInt(strSubstring2, "month", 1, 12) - 1, parseInt(str.substring(8, 10), "day", 1, 31), 0, 0, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTime();
    }

    public static void setCalendar(Calendar calendar, int i10, int i11, boolean z4) {
        int i12;
        int i13;
        if (z4) {
            i13 = 1;
            i12 = 1904;
        } else {
            i12 = 1900;
            i13 = i10 < 61 ? 0 : -1;
        }
        calendar.set(i12, 0, i10 + i13, 0, 0, 0);
        calendar.set(14, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static double getExcelDate(Date date, boolean z4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return internalGetExcelDate(gregorianCalendar, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Calendar getJavaCalendar(double d, boolean z4, TimeZone timeZone) {
        if (!isValidExcelDate(d)) {
            return null;
        }
        int iFloor = (int) Math.floor(d);
        int iB = (int) M.b(d, iFloor, 8.64E7d, 0.5d);
        GregorianCalendar gregorianCalendar = timeZone != null ? new GregorianCalendar(timeZone) : new GregorianCalendar();
        setCalendar(gregorianCalendar, iFloor, iB, z4);
        return gregorianCalendar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Date getJavaDate(double d) {
        return getJavaDate(d, (TimeZone) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static int parseInt(String str, String str2, int i10, int i11) throws FormatException {
        try {
            int i12 = Integer.parseInt(str);
            if (i12 >= i10 && i12 <= i11) {
                return i12;
            }
            throw new FormatException(str2 + " value (" + i12 + ") is outside the allowable range(0.." + i11 + ")");
        } catch (NumberFormatException unused) {
            throw new FormatException(N2.h("Bad int format '", str, "' for ", str2, " field"));
        }
    }

    public static Date getJavaDate(double d, boolean z4, TimeZone timeZone) {
        return getJavaCalendar(d, z4, timeZone).getTime();
    }

    public static Date getJavaDate(double d, boolean z4) {
        return getJavaCalendar(d, z4).getTime();
    }

    public static double getExcelDate(Calendar calendar, boolean z4) {
        return internalGetExcelDate((Calendar) calendar.clone(), z4);
    }
}
