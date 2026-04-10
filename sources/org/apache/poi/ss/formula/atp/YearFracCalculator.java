package org.apache.poi.ss.formula.atp;

import A.C0542c0;
import A.C0589l2;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes7.dex */
final class YearFracCalculator {
    private static final int DAYS_PER_LEAP_YEAR = 366;
    private static final int DAYS_PER_NORMAL_YEAR = 365;
    private static final int LONG_FEB_LEN = 29;
    private static final int LONG_MONTH_LEN = 31;
    private static final int MS_PER_DAY = 86400000;
    private static final int MS_PER_HOUR = 3600000;
    private static final int SHORT_FEB_LEN = 28;
    private static final int SHORT_MONTH_LEN = 30;
    private static final TimeZone UTC_TIME_ZONE = TimeZone.getTimeZone("UTC");

    public static final class SimpleDate {
        public static final int FEBRUARY = 2;
        public static final int JANUARY = 1;
        public final int day;
        public final int month;
        public long tsMilliseconds;
        public final int year;

        public SimpleDate(Calendar calendar) {
            this.year = calendar.get(1);
            this.month = calendar.get(2) + 1;
            this.day = calendar.get(5);
            this.tsMilliseconds = calendar.getTimeInMillis();
        }
    }

    private YearFracCalculator() {
    }

    private static double averageYearLength(int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 <= i11; i13++) {
            i12 = isLeapYear(i13) ? i12 + DAYS_PER_LEAP_YEAR : i12 + DAYS_PER_NORMAL_YEAR;
        }
        return ((double) i12) / ((double) ((i11 - i10) + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double basis0(int i10, int i11) {
        SimpleDate simpleDateCreateDate = createDate(i10);
        SimpleDate simpleDateCreateDate2 = createDate(i11);
        int i12 = simpleDateCreateDate.day;
        int i13 = simpleDateCreateDate2.day;
        if (i12 != 31 || i13 != 31) {
            if (i12 != 31) {
                if (i12 == 30 && i13 == 31) {
                    i13 = 30;
                } else if (simpleDateCreateDate.month == 2 && isLastDayOfMonth(simpleDateCreateDate)) {
                    if (simpleDateCreateDate2.month == 2 && isLastDayOfMonth(simpleDateCreateDate2)) {
                        i12 = 30;
                        i13 = 30;
                    } else {
                        i12 = 30;
                    }
                }
            }
        }
        return calculateAdjusted(simpleDateCreateDate, simpleDateCreateDate2, i12, i13);
    }

    public static double basis1(int i10, int i11) {
        SimpleDate simpleDateCreateDate = createDate(i10);
        SimpleDate simpleDateCreateDate2 = createDate(i11);
        return ((double) dateDiff(simpleDateCreateDate.tsMilliseconds, simpleDateCreateDate2.tsMilliseconds)) / (isGreaterThanOneYear(simpleDateCreateDate, simpleDateCreateDate2) ? averageYearLength(simpleDateCreateDate.year, simpleDateCreateDate2.year) : shouldCountFeb29(simpleDateCreateDate, simpleDateCreateDate2) ? 366.0d : 365.0d);
    }

    public static double basis2(int i10, int i11) {
        return ((double) (i11 - i10)) / 360.0d;
    }

    public static double basis3(double d, double d10) {
        return (d10 - d) / 365.0d;
    }

    public static double basis4(int i10, int i11) {
        SimpleDate simpleDateCreateDate = createDate(i10);
        SimpleDate simpleDateCreateDate2 = createDate(i11);
        int i12 = simpleDateCreateDate.day;
        int i13 = simpleDateCreateDate2.day;
        if (i12 == 31) {
            i12 = 30;
        }
        if (i13 == 31) {
            i13 = 30;
        }
        return calculateAdjusted(simpleDateCreateDate, simpleDateCreateDate2, i12, i13);
    }

    public static double calculate(double d, double d10, int i10) throws EvaluationException {
        if (i10 < 0 || i10 >= 5) {
            throw new EvaluationException(ErrorEval.NUM_ERROR);
        }
        int iFloor = (int) Math.floor(d);
        int iFloor2 = (int) Math.floor(d10);
        if (iFloor == iFloor2) {
            return 0.0d;
        }
        if (iFloor > iFloor2) {
            iFloor2 = iFloor;
            iFloor = iFloor2;
        }
        if (i10 == 0) {
            return basis0(iFloor, iFloor2);
        }
        if (i10 == 1) {
            return basis1(iFloor, iFloor2);
        }
        if (i10 == 2) {
            return basis2(iFloor, iFloor2);
        }
        if (i10 == 3) {
            return basis3(iFloor, iFloor2);
        }
        if (i10 == 4) {
            return basis4(iFloor, iFloor2);
        }
        throw new IllegalStateException("cannot happen");
    }

    private static double calculateAdjusted(SimpleDate simpleDate, SimpleDate simpleDate2, int i10, int i11) {
        return ((double) ((i11 - i10) + C0542c0.e(simpleDate2.month, simpleDate.month, 30, (simpleDate2.year - simpleDate.year) * CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY))) / 360.0d;
    }

    private static SimpleDate createDate(int i10) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(UTC_TIME_ZONE);
        DateUtil.setCalendar(gregorianCalendar, i10, 0, false);
        return new SimpleDate(gregorianCalendar);
    }

    private static int dateDiff(long j10, long j11) {
        long j12 = j11 - j10;
        if (((int) ((j12 % DateUtil.DAY_MILLISECONDS) / 3600000)) == 0) {
            return (int) ((j12 / 8.64E7d) + 0.5d);
        }
        StringBuilder sbC = C0589l2.c(j10, "Unexpected date diff between ", " and ");
        sbC.append(j11);
        throw new RuntimeException(sbC.toString());
    }

    private static int getLastDayOfMonth(SimpleDate simpleDate) {
        switch (simpleDate.month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 2:
            default:
                return isLeapYear(simpleDate.year) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
        }
    }

    private static boolean isGreaterThanOneYear(SimpleDate simpleDate, SimpleDate simpleDate2) {
        int i10 = simpleDate.year;
        int i11 = simpleDate2.year;
        if (i10 == i11) {
            return false;
        }
        if (i10 + 1 != i11) {
            return true;
        }
        int i12 = simpleDate.month;
        int i13 = simpleDate2.month;
        if (i12 > i13) {
            return false;
        }
        return i12 < i13 || simpleDate.day < simpleDate2.day;
    }

    private static boolean isLastDayOfMonth(SimpleDate simpleDate) {
        int i10 = simpleDate.day;
        return i10 >= 28 && i10 == getLastDayOfMonth(simpleDate);
    }

    private static boolean isLeapYear(int i10) {
        if (i10 % 4 != 0) {
            return false;
        }
        return i10 % 400 == 0 || i10 % 100 != 0;
    }

    private static boolean shouldCountFeb29(SimpleDate simpleDate, SimpleDate simpleDate2) {
        int i10;
        boolean zIsLeapYear = isLeapYear(simpleDate.year);
        if (zIsLeapYear && simpleDate.year == simpleDate2.year) {
            return true;
        }
        boolean zIsLeapYear2 = isLeapYear(simpleDate2.year);
        if (!zIsLeapYear && !zIsLeapYear2) {
            return false;
        }
        if (zIsLeapYear) {
            int i11 = simpleDate.month;
            return i11 == 1 || i11 == 2;
        }
        if (!zIsLeapYear2 || (i10 = simpleDate2.month) == 1) {
            return false;
        }
        return i10 != 2 || simpleDate2.day == 29;
    }
}
