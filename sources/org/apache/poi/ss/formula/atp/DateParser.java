package org.apache.poi.ss.formula.atp;

import A.Q;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;

/* JADX INFO: loaded from: classes7.dex */
public class DateParser {
    public DateParser instance = new DateParser();

    private DateParser() {
    }

    private static Calendar makeDate(int i10, int i11, int i12) throws EvaluationException {
        if (i11 < 1 || i11 > 12) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(i10, i11 - 1, 1, 0, 0, 0);
        gregorianCalendar.set(14, 0);
        if (i12 < 1 || i12 > gregorianCalendar.getActualMaximum(5)) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        gregorianCalendar.set(5, i12);
        return gregorianCalendar;
    }

    public static Calendar parseDate(String str) throws EvaluationException {
        String[] strArrSplit = Pattern.compile("/").split(str);
        if (strArrSplit.length != 3) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        String strSubstring = strArrSplit[2];
        int iIndexOf = strSubstring.indexOf(32);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            int i10 = Integer.parseInt(strArrSplit[0]);
            int i11 = Integer.parseInt(strArrSplit[1]);
            int i12 = Integer.parseInt(strSubstring);
            if (i10 < 0 || i11 < 0 || i12 < 0 || (i10 > 12 && i11 > 12 && i12 > 12)) {
                throw new EvaluationException(ErrorEval.VALUE_INVALID);
            }
            if (i10 < 1900 || i10 >= 9999) {
                throw new RuntimeException(Q.e("Unable to determine date format for text '", str, "'"));
            }
            return makeDate(i10, i11, i12);
        } catch (NumberFormatException unused) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
    }
}
