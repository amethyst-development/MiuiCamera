package org.apache.poi.ss.formula.atp;

import A3.H2;
import java.util.Calendar;
import java.util.Date;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
public class WorkdayCalculator {
    public static final WorkdayCalculator instance = new WorkdayCalculator();

    private WorkdayCalculator() {
    }

    public int calculateNonWeekendHolidays(double d, double d10, double[] dArr) {
        double d11 = d < d10 ? d : d10;
        if (d10 > d) {
            d = d10;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < dArr.length; i11++) {
            if (isInARange(d11, d, dArr[i11]) && !isWeekend(dArr[i11])) {
                i10++;
            }
        }
        return d < d10 ? i10 : -i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int calculateWorkdays(double d, double d10, double[] dArr) {
        return H2.a((int) ((d10 - d) + 1.0d), pastDaysOfWeek(d, d10, 7), pastDaysOfWeek(d, d10, 1), calculateNonWeekendHolidays(d, d10, dArr));
    }

    public boolean isHoliday(double d, double[] dArr) {
        for (double d10 : dArr) {
            if (Math.round(d10) == Math.round(d)) {
                return true;
            }
        }
        return false;
    }

    public boolean isInARange(double d, double d10, double d11) {
        return d11 >= d && d11 <= d10;
    }

    public int isNonWorkday(double d, double[] dArr) {
        return (isWeekend(d) || isHoliday(d, dArr)) ? 1 : 0;
    }

    public boolean isWeekend(double d) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(DateUtil.getJavaDate(d));
        return calendar.get(7) == 7 || calendar.get(7) == 1;
    }

    public int pastDaysOfWeek(double d, double d10, int i10) {
        if (d10 > d) {
            d = d10;
        }
        int iFloor = (int) Math.floor(d);
        int i11 = 0;
        for (int iFloor2 = (int) Math.floor(d < d10 ? d : d10); iFloor2 <= iFloor; iFloor2++) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DateUtil.getJavaDate(iFloor2));
            if (calendar.get(7) == i10) {
                i11++;
            }
        }
        return d < d10 ? i11 : -i11;
    }

    public Date calculateWorkdays(double d, int i10, double[] dArr) {
        int iPastDaysOfWeek;
        Date javaDate = DateUtil.getJavaDate(d);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(javaDate);
        calendar.add(6, i10);
        do {
            double excelDate = DateUtil.getExcelDate(calendar.getTime());
            double d10 = d;
            iPastDaysOfWeek = pastDaysOfWeek(d10, excelDate, 7) + pastDaysOfWeek(d10, excelDate, 1) + calculateNonWeekendHolidays(d10, excelDate, dArr);
            calendar.add(6, iPastDaysOfWeek);
            d = ((double) isNonWorkday(excelDate, dArr)) + excelDate;
        } while (iPastDaysOfWeek != 0);
        return calendar.getTime();
    }
}
