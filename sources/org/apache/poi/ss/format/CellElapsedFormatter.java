package org.apache.poi.ss.format;

import A.C0542c0;
import A.S;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.ss.format.CellFormatPart;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CellElapsedFormatter extends CellFormatter {
    private static final double HOUR__FACTOR = 0.041666666666666664d;
    private static final double MIN__FACTOR = 6.944444444444444E-4d;
    private static final Pattern PERCENTS = Pattern.compile("%");
    private static final double SEC__FACTOR = 1.1574074074074073E-5d;
    private final String printfFmt;
    private final List<TimeSpec> specs;
    private TimeSpec topmost;

    public class ElapsedPartHandler implements CellFormatPart.PartHandler {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ElapsedPartHandler() {
        }

        @Override // org.apache.poi.ss.format.CellFormatPart.PartHandler
        public String handlePart(Matcher matcher, String str, CellFormatType cellFormatType, StringBuffer stringBuffer) {
            int length = stringBuffer.length();
            char cCharAt = str.charAt(0);
            if (cCharAt == '\n') {
                return "%n";
            }
            if (cCharAt == '\"') {
                str = S.i(str, 1, 1);
            } else {
                if (cCharAt != '*') {
                    if (cCharAt != '0') {
                        if (cCharAt == '_') {
                            return null;
                        }
                        if (cCharAt != 'h' && cCharAt != 'm' && cCharAt != 's') {
                            if (cCharAt != '[') {
                                if (cCharAt == '\\') {
                                    str = str.substring(1);
                                }
                            } else if (str.length() >= 3) {
                                if (CellElapsedFormatter.this.topmost != null) {
                                    throw new IllegalArgumentException("Duplicate '[' times in format");
                                }
                                String lowerCase = str.toLowerCase();
                                int length2 = lowerCase.length();
                                CellElapsedFormatter cellElapsedFormatter = CellElapsedFormatter.this;
                                cellElapsedFormatter.topmost = cellElapsedFormatter.assignSpec(lowerCase.charAt(1), length, length2 - 2);
                                return lowerCase.substring(1, length2 - 1);
                            }
                        }
                    }
                    String lowerCase2 = str.toLowerCase();
                    CellElapsedFormatter.this.assignSpec(lowerCase2.charAt(0), length, lowerCase2.length());
                    return lowerCase2;
                }
                if (str.length() > 1) {
                    str = CellFormatPart.expandChar(str);
                }
            }
            return CellElapsedFormatter.PERCENTS.matcher(str).replaceAll("%%");
        }
    }

    public static class TimeSpec {
        final double factor;
        final int len;
        double modBy = 0.0d;
        final int pos;
        final char type;

        public TimeSpec(char c6, int i10, int i11, double d) {
            this.type = c6;
            this.pos = i10;
            this.len = i11;
            this.factor = d;
        }

        public long valueFor(double d) {
            double d10 = this.modBy;
            double d11 = d10 == 0.0d ? d / this.factor : (d / this.factor) % d10;
            return this.type == '0' ? Math.round(d11) : (long) d11;
        }
    }

    public CellElapsedFormatter(String str) {
        super(str);
        ArrayList arrayList = new ArrayList();
        this.specs = arrayList;
        StringBuffer format = CellFormatPart.parseFormat(str, CellFormatType.ELAPSED, new ElapsedPartHandler());
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            TimeSpec timeSpec = (TimeSpec) listIterator.previous();
            int i10 = timeSpec.pos;
            format.replace(i10, timeSpec.len + i10, C0542c0.k(new StringBuilder("%0"), "d", timeSpec.len));
            char c6 = timeSpec.type;
            if (c6 != this.topmost.type) {
                timeSpec.modBy = modFor(c6, timeSpec.len);
            }
        }
        this.printfFmt = format.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TimeSpec assignSpec(char c6, int i10, int i11) {
        TimeSpec timeSpec = new TimeSpec(c6, i10, i11, factorFor(c6, i11));
        this.specs.add(timeSpec);
        return timeSpec;
    }

    private static double factorFor(char c6, int i10) {
        if (c6 == '0') {
            return SEC__FACTOR / Math.pow(10.0d, i10);
        }
        if (c6 == 'h') {
            return HOUR__FACTOR;
        }
        if (c6 == 'm') {
            return MIN__FACTOR;
        }
        if (c6 == 's') {
            return SEC__FACTOR;
        }
        throw new IllegalArgumentException("Uknown elapsed time spec: " + c6);
    }

    private static double modFor(char c6, int i10) {
        if (c6 == '0') {
            return Math.pow(10.0d, i10);
        }
        if (c6 == 'h') {
            return 24.0d;
        }
        if (c6 == 'm' || c6 == 's') {
            return 60.0d;
        }
        throw new IllegalArgumentException("Uknown elapsed time spec: " + c6);
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue < 0.0d) {
            stringBuffer.append(NameUtil.HYPHEN);
            dDoubleValue = -dDoubleValue;
        }
        Long[] lArr = new Long[this.specs.size()];
        for (int i10 = 0; i10 < this.specs.size(); i10++) {
            lArr[i10] = Long.valueOf(this.specs.get(i10).valueFor(dDoubleValue));
        }
        new Formatter(stringBuffer).format(this.printfFmt, lArr);
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        formatValue(stringBuffer, obj);
    }
}
