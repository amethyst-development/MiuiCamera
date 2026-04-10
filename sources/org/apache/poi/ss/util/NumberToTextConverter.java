package org.apache.poi.ss.util;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class NumberToTextConverter {
    private static final long EXCEL_NAN_BITS = -276939487313920L;
    private static final int MAX_TEXT_LEN = 20;

    private NumberToTextConverter() {
    }

    private static void appendExp(StringBuilder sb2, int i10) {
        if (i10 >= 10) {
            sb2.append(i10);
        } else {
            sb2.append('0');
            sb2.append((char) (i10 + 48));
        }
    }

    private static void convertToText(StringBuilder sb2, NormalisedDecimal normalisedDecimal) {
        String significantDecimalDigits;
        NormalisedDecimal normalisedDecimalRoundUnits = normalisedDecimal.roundUnits();
        int decimalExponent = normalisedDecimalRoundUnits.getDecimalExponent();
        if (Math.abs(decimalExponent) > 98) {
            significantDecimalDigits = normalisedDecimalRoundUnits.getSignificantDecimalDigitsLastDigitRounded();
            if (significantDecimalDigits.length() == 16) {
                decimalExponent++;
            }
        } else {
            significantDecimalDigits = normalisedDecimalRoundUnits.getSignificantDecimalDigits();
        }
        int iCountSignifantDigits = countSignifantDigits(significantDecimalDigits);
        if (decimalExponent < 0) {
            formatLessThanOne(sb2, significantDecimalDigits, decimalExponent, iCountSignifantDigits);
        } else {
            formatGreaterThanOne(sb2, significantDecimalDigits, decimalExponent, iCountSignifantDigits);
        }
    }

    private static int countSignifantDigits(String str) {
        int length = str.length() - 1;
        while (str.charAt(length) == '0') {
            length--;
            if (length < 0) {
                throw new RuntimeException("No non-zero digits found");
            }
        }
        return length + 1;
    }

    private static void formatGreaterThanOne(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 > 19) {
            sb2.append(str.charAt(0));
            if (i11 > 1) {
                sb2.append(NameUtil.PERIOD);
                sb2.append(str.subSequence(1, i11));
            }
            sb2.append("E+");
            appendExp(sb2, i10);
            return;
        }
        int i12 = (i11 - i10) - 1;
        if (i12 > 0) {
            int i13 = i10 + 1;
            sb2.append(str.subSequence(0, i13));
            sb2.append(NameUtil.PERIOD);
            sb2.append(str.subSequence(i13, i11));
            return;
        }
        sb2.append(str.subSequence(0, i11));
        for (int i14 = -i12; i14 > 0; i14--) {
            sb2.append('0');
        }
    }

    private static void formatLessThanOne(StringBuilder sb2, String str, int i10, int i11) {
        int i12 = -i10;
        if (!needsScientificNotation(i12 + 1 + i11)) {
            sb2.append("0.");
            for (int i13 = i12 - 1; i13 > 0; i13--) {
                sb2.append('0');
            }
            sb2.append(str.subSequence(0, i11));
            return;
        }
        sb2.append(str.charAt(0));
        if (i11 > 1) {
            sb2.append(NameUtil.PERIOD);
            sb2.append(str.subSequence(1, i11));
        }
        sb2.append("E-");
        appendExp(sb2, i12);
    }

    private static boolean needsScientificNotation(int i10) {
        return i10 > 20;
    }

    public static String rawDoubleBitsToText(long j10) {
        boolean z4 = false;
        boolean z7 = j10 < 0;
        if (z7) {
            j10 &= Long.MAX_VALUE;
        }
        if (j10 == 0) {
            return z7 ? "-0" : SessionDescription.SUPPORTED_SDP_VERSION;
        }
        ExpandedDouble expandedDouble = new ExpandedDouble(j10);
        if (expandedDouble.getBinaryExponent() < -1022) {
            return z7 ? "-0" : SessionDescription.SUPPORTED_SDP_VERSION;
        }
        if (expandedDouble.getBinaryExponent() != 1024) {
            z4 = z7;
        } else if (j10 == EXCEL_NAN_BITS) {
            return "3.484840871308E+308";
        }
        NormalisedDecimal normalisedDecimalNormaliseBaseTen = expandedDouble.normaliseBaseTen();
        StringBuilder sb2 = new StringBuilder(21);
        if (z4) {
            sb2.append(NameUtil.HYPHEN);
        }
        convertToText(sb2, normalisedDecimalNormaliseBaseTen);
        return sb2.toString();
    }

    public static String toText(double d) {
        return rawDoubleBitsToText(Double.doubleToLongBits(d));
    }
}
