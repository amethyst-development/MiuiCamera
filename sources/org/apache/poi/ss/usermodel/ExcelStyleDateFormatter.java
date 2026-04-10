package org.apache.poi.ss.usermodel;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.math.RoundingMode;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class ExcelStyleDateFormatter extends SimpleDateFormat {
    public static final char HH_BRACKET_SYMBOL = 57361;
    public static final char H_BRACKET_SYMBOL = 57360;
    public static final char LL_BRACKET_SYMBOL = 57367;
    public static final char L_BRACKET_SYMBOL = 57366;
    public static final char MMMMM_START_SYMBOL = 57345;
    public static final char MMMMM_TRUNCATE_SYMBOL = 57346;
    public static final char MM_BRACKET_SYMBOL = 57363;
    public static final char M_BRACKET_SYMBOL = 57362;
    public static final char SS_BRACKET_SYMBOL = 57365;
    public static final char S_BRACKET_SYMBOL = 57364;
    private double dateToBeFormatted;
    private DecimalFormat format1digit;
    private DecimalFormat format2digits;
    private DecimalFormat format3digit;
    private DecimalFormat format4digits;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExcelStyleDateFormatter() {
        this.format1digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format2digits = new DecimalFormat("00");
        this.format3digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format4digits = new DecimalFormat("00");
        DecimalFormat decimalFormat = this.format1digit;
        RoundingMode roundingMode = RoundingMode.DOWN;
        DataFormatter.setExcelStyleRoundingMode(decimalFormat, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format2digits, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format3digit);
        DataFormatter.setExcelStyleRoundingMode(this.format4digits);
        this.dateToBeFormatted = 0.0d;
    }

    private static String processFormatPattern(String str) {
        return str.replaceAll("MMMMM", "\ue001MMM\ue002").replaceAll("\\[H\\]", String.valueOf(H_BRACKET_SYMBOL)).replaceAll("\\[HH\\]", String.valueOf(HH_BRACKET_SYMBOL)).replaceAll("\\[m\\]", String.valueOf(M_BRACKET_SYMBOL)).replaceAll("\\[mm\\]", String.valueOf(MM_BRACKET_SYMBOL)).replaceAll("\\[s\\]", String.valueOf(S_BRACKET_SYMBOL)).replaceAll("\\[ss\\]", String.valueOf(SS_BRACKET_SYMBOL)).replaceAll("s.000", "s.S").replaceAll("s.00", "s.\ue017").replaceAll("s.0", "s.\ue016");
    }

    @Override // java.text.SimpleDateFormat, java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        String string = super.format(date, stringBuffer, fieldPosition).toString();
        if (string.indexOf(57345) != -1) {
            string = string.replaceAll("\ue001(\\w)\\w+\ue002", "$1");
        }
        if (string.indexOf(57360) != -1 || string.indexOf(57361) != -1) {
            double d = ((float) this.dateToBeFormatted) * 24.0f;
            string = string.replaceAll(String.valueOf(H_BRACKET_SYMBOL), this.format1digit.format(d)).replaceAll(String.valueOf(HH_BRACKET_SYMBOL), this.format2digits.format(d));
        }
        if (string.indexOf(57362) != -1 || string.indexOf(57363) != -1) {
            double d10 = ((float) this.dateToBeFormatted) * 24.0f * 60.0f;
            string = string.replaceAll(String.valueOf(M_BRACKET_SYMBOL), this.format1digit.format(d10)).replaceAll(String.valueOf(MM_BRACKET_SYMBOL), this.format2digits.format(d10));
        }
        if (string.indexOf(57364) != -1 || string.indexOf(57365) != -1) {
            double d11 = (float) (this.dateToBeFormatted * 24.0d * 60.0d * 60.0d);
            string = string.replaceAll(String.valueOf(S_BRACKET_SYMBOL), this.format1digit.format(d11)).replaceAll(String.valueOf(SS_BRACKET_SYMBOL), this.format2digits.format(d11));
        }
        if (string.indexOf(57366) != -1 || string.indexOf(57367) != -1) {
            double d12 = this.dateToBeFormatted;
            float fFloor = ((float) ((((d12 - Math.floor(d12)) * 24.0d) * 60.0d) * 60.0d)) - ((int) r13);
            string = string.replaceAll(String.valueOf(L_BRACKET_SYMBOL), this.format3digit.format(10.0f * fFloor)).replaceAll(String.valueOf(LL_BRACKET_SYMBOL), this.format4digits.format(fFloor * 100.0f));
        }
        return new StringBuffer(string);
    }

    public void setDateToBeFormatted(double d) {
        this.dateToBeFormatted = d;
    }

    public ExcelStyleDateFormatter(String str) {
        super(processFormatPattern(str));
        this.format1digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format2digits = new DecimalFormat("00");
        this.format3digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format4digits = new DecimalFormat("00");
        DecimalFormat decimalFormat = this.format1digit;
        RoundingMode roundingMode = RoundingMode.DOWN;
        DataFormatter.setExcelStyleRoundingMode(decimalFormat, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format2digits, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format3digit);
        DataFormatter.setExcelStyleRoundingMode(this.format4digits);
        this.dateToBeFormatted = 0.0d;
    }

    public ExcelStyleDateFormatter(String str, DateFormatSymbols dateFormatSymbols) {
        super(processFormatPattern(str), dateFormatSymbols);
        this.format1digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format2digits = new DecimalFormat("00");
        this.format3digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format4digits = new DecimalFormat("00");
        DecimalFormat decimalFormat = this.format1digit;
        RoundingMode roundingMode = RoundingMode.DOWN;
        DataFormatter.setExcelStyleRoundingMode(decimalFormat, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format2digits, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format3digit);
        DataFormatter.setExcelStyleRoundingMode(this.format4digits);
        this.dateToBeFormatted = 0.0d;
    }

    public ExcelStyleDateFormatter(String str, Locale locale) {
        super(processFormatPattern(str), locale);
        this.format1digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format2digits = new DecimalFormat("00");
        this.format3digit = new DecimalFormat(SessionDescription.SUPPORTED_SDP_VERSION);
        this.format4digits = new DecimalFormat("00");
        DecimalFormat decimalFormat = this.format1digit;
        RoundingMode roundingMode = RoundingMode.DOWN;
        DataFormatter.setExcelStyleRoundingMode(decimalFormat, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format2digits, roundingMode);
        DataFormatter.setExcelStyleRoundingMode(this.format3digit);
        DataFormatter.setExcelStyleRoundingMode(this.format4digits);
        this.dateToBeFormatted = 0.0d;
    }
}
