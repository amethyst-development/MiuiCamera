package org.apache.poi.ss.format;

import A.M;
import A3.H2;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.util.ab;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.BitSet;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import org.apache.poi.ss.format.CellFormatPart;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CellNumberFormatter extends CellFormatter {
    private Special afterFractional;
    private Special afterInteger;
    private DecimalFormat decimalFmt;
    private Special decimalPoint;
    private String denominatorFmt;
    private List<Special> denominatorSpecials;
    private final String desc;
    private Special exponent;
    private List<Special> exponentDigitSpecials;
    private List<Special> exponentSpecials;
    private List<Special> fractionalSpecials;
    private boolean improperFraction;
    private boolean integerCommas;
    private List<Special> integerSpecials;
    private int maxDenominator;
    private Special numerator;
    private String numeratorFmt;
    private List<Special> numeratorSpecials;
    private String printfFmt;
    private double scale;
    private Special slash;
    private final List<Special> specials;
    static final CellFormatter SIMPLE_NUMBER = new CellFormatter("General") { // from class: org.apache.poi.ss.format.CellNumberFormatter.1
        @Override // org.apache.poi.ss.format.CellFormatter
        public void formatValue(StringBuffer stringBuffer, Object obj) {
            if (obj == null) {
                return;
            }
            if (!(obj instanceof Number)) {
                CellTextFormatter.SIMPLE_TEXT.formatValue(stringBuffer, obj);
            } else if (((Number) obj).doubleValue() % 1.0d == 0.0d) {
                CellNumberFormatter.SIMPLE_INT.formatValue(stringBuffer, obj);
            } else {
                CellNumberFormatter.SIMPLE_FLOAT.formatValue(stringBuffer, obj);
            }
        }

        @Override // org.apache.poi.ss.format.CellFormatter
        public void simpleValue(StringBuffer stringBuffer, Object obj) {
            formatValue(stringBuffer, obj);
        }
    };
    private static final CellFormatter SIMPLE_INT = new CellNumberFormatter("#");
    private static final CellFormatter SIMPLE_FLOAT = new CellNumberFormatter("#.#");

    public class NumPartHandler implements CellFormatPart.PartHandler {
        private char insertSignForExponent;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private NumPartHandler() {
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
        @Override // org.apache.poi.ss.format.CellFormatPart.PartHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String handlePart(Matcher matcher, String str, CellFormatType cellFormatType, StringBuffer stringBuffer) {
            int length = stringBuffer.length();
            char cCharAt = str.charAt(0);
            if (cCharAt == '#') {
                if (this.insertSignForExponent != 0) {
                    CellNumberFormatter.this.specials.add(new Special(this.insertSignForExponent, length));
                    stringBuffer.append(this.insertSignForExponent);
                    this.insertSignForExponent = (char) 0;
                    length++;
                }
                for (int i10 = 0; i10 < str.length(); i10++) {
                    CellNumberFormatter.this.specials.add(new Special(str.charAt(i10), length + i10));
                }
            } else if (cCharAt == '%') {
                CellNumberFormatter.access$1034(CellNumberFormatter.this, 100.0d);
            } else if (cCharAt != '?') {
                if (cCharAt != 'E' && cCharAt != 'e') {
                    switch (cCharAt) {
                        case '.':
                            if (CellNumberFormatter.this.decimalPoint == null && CellNumberFormatter.this.specials.size() > 0) {
                                CellNumberFormatter.this.specials.add(CellNumberFormatter.this.decimalPoint = new Special(NameUtil.PERIOD, length));
                            }
                            break;
                        case '/':
                            if (CellNumberFormatter.this.slash == null && CellNumberFormatter.this.specials.size() > 0) {
                                CellNumberFormatter cellNumberFormatter = CellNumberFormatter.this;
                                cellNumberFormatter.numerator = cellNumberFormatter.previousNumber();
                                if (CellNumberFormatter.this.numerator == CellNumberFormatter.firstDigit(CellNumberFormatter.this.specials)) {
                                    CellNumberFormatter.this.improperFraction = true;
                                }
                                CellNumberFormatter.this.specials.add(CellNumberFormatter.this.slash = new Special(NameUtil.PERIOD, length));
                            }
                            break;
                        case '0':
                            break;
                        default:
                            return null;
                    }
                } else if (CellNumberFormatter.this.exponent == null && CellNumberFormatter.this.specials.size() > 0) {
                    CellNumberFormatter.this.specials.add(CellNumberFormatter.this.exponent = new Special(NameUtil.PERIOD, length));
                    this.insertSignForExponent = str.charAt(1);
                    return str.substring(0, 1);
                }
            }
            return str;
        }
    }

    public static class Special {
        final char ch;
        int pos;

        public Special(char c6, int i10) {
            this.ch = c6;
            this.pos = i10;
        }

        public String toString() {
            return "'" + this.ch + "' @ " + this.pos;
        }
    }

    public static class StringMod implements Comparable<StringMod> {
        public static final int AFTER = 2;
        public static final int BEFORE = 1;
        public static final int REPLACE = 3;
        Special end;
        boolean endInclusive;
        final int op;
        final Special special;
        boolean startInclusive;
        CharSequence toAdd;

        public boolean equals(Object obj) {
            try {
                return compareTo((StringMod) obj) == 0;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        public int hashCode() {
            return this.special.hashCode() + this.op;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private StringMod(Special special, CharSequence charSequence, int i10) {
            this.special = special;
            this.toAdd = charSequence;
            this.op = i10;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
        @Override // java.lang.Comparable
        public int compareTo(StringMod stringMod) {
            int i10 = this.special.pos - stringMod.special.pos;
            return i10 != 0 ? i10 : this.op - stringMod.op;
        }

        public StringMod(Special special, boolean z4, Special special2, boolean z7, char c6) {
            this(special, z4, special2, z7);
            this.toAdd = c6 + "";
        }

        public StringMod(Special special, boolean z4, Special special2, boolean z7) {
            this.special = special;
            this.startInclusive = z4;
            this.end = special2;
            this.endInclusive = z7;
            this.op = 3;
            this.toAdd = "";
        }
    }

    public CellNumberFormatter(String str) {
        int iInterpretPrecision;
        int i10;
        super(str);
        this.scale = 1.0d;
        LinkedList linkedList = new LinkedList();
        this.specials = linkedList;
        StringBuffer format = CellFormatPart.parseFormat(str, CellFormatType.NUMBER, new NumPartHandler());
        if ((this.decimalPoint != null || this.exponent != null) && this.slash != null) {
            this.slash = null;
            this.numerator = null;
        }
        interpretCommas(format);
        if (this.decimalPoint == null) {
            iInterpretPrecision = 0;
            i10 = 0;
        } else {
            iInterpretPrecision = interpretPrecision();
            i10 = iInterpretPrecision + 1;
            if (iInterpretPrecision == 0) {
                linkedList.remove(this.decimalPoint);
                this.decimalPoint = null;
            }
        }
        boolean z4 = true;
        if (iInterpretPrecision == 0) {
            this.fractionalSpecials = Collections.emptyList();
        } else {
            this.fractionalSpecials = linkedList.subList(linkedList.indexOf(this.decimalPoint) + 1, fractionalEnd());
        }
        Special special = this.exponent;
        if (special == null) {
            this.exponentSpecials = Collections.emptyList();
        } else {
            int iIndexOf = linkedList.indexOf(special);
            this.exponentSpecials = specialsFor(iIndexOf, 2);
            this.exponentDigitSpecials = specialsFor(iIndexOf + 2);
        }
        if (this.slash == null) {
            this.numeratorSpecials = Collections.emptyList();
            this.denominatorSpecials = Collections.emptyList();
        } else {
            Special special2 = this.numerator;
            if (special2 == null) {
                this.numeratorSpecials = Collections.emptyList();
            } else {
                this.numeratorSpecials = specialsFor(linkedList.indexOf(special2));
            }
            List<Special> listSpecialsFor = specialsFor(linkedList.indexOf(this.slash) + 1);
            this.denominatorSpecials = listSpecialsFor;
            if (listSpecialsFor.isEmpty()) {
                this.numeratorSpecials = Collections.emptyList();
            } else {
                this.maxDenominator = maxValue(this.denominatorSpecials);
                this.numeratorFmt = singleNumberFormat(this.numeratorSpecials);
                this.denominatorFmt = singleNumberFormat(this.denominatorSpecials);
            }
        }
        this.integerSpecials = linkedList.subList(0, integerEnd());
        if (this.exponent == null) {
            StringBuffer stringBuffer = new StringBuffer("%0");
            stringBuffer.append(calculateIntegerPartWidth() + i10);
            stringBuffer.append(NameUtil.PERIOD);
            stringBuffer.append(iInterpretPrecision);
            stringBuffer.append("f");
            this.printfFmt = stringBuffer.toString();
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            List<Special> list = this.integerSpecials;
            if (list.size() == 1) {
                stringBuffer2.append(SessionDescription.SUPPORTED_SDP_VERSION);
                z4 = false;
            } else {
                Iterator<Special> it = list.iterator();
                while (it.hasNext()) {
                    if (isDigitFmt(it.next())) {
                        stringBuffer2.append(z4 ? '#' : '0');
                        z4 = false;
                    }
                }
            }
            if (this.fractionalSpecials.size() > 0) {
                stringBuffer2.append(NameUtil.PERIOD);
                Iterator<Special> it2 = this.fractionalSpecials.iterator();
                while (it2.hasNext()) {
                    if (isDigitFmt(it2.next())) {
                        if (!z4) {
                            stringBuffer2.append('0');
                        }
                        z4 = false;
                    }
                }
            }
            stringBuffer2.append('E');
            List<Special> list2 = this.exponentSpecials;
            placeZeros(stringBuffer2, list2.subList(2, list2.size()));
            this.decimalFmt = new DecimalFormat(stringBuffer2.toString());
        }
        if (this.exponent != null) {
            this.scale = 1.0d;
        }
        this.desc = format.toString();
    }

    public static /* synthetic */ double access$1034(CellNumberFormatter cellNumberFormatter, double d) {
        double d10 = cellNumberFormatter.scale * d;
        cellNumberFormatter.scale = d10;
        return d10;
    }

    private int calculateIntegerPartWidth() {
        Special next;
        ListIterator<Special> listIterator = this.specials.listIterator();
        int i10 = 0;
        while (listIterator.hasNext() && (next = listIterator.next()) != this.afterInteger) {
            if (isDigitFmt(next)) {
                i10++;
            }
        }
        return i10;
    }

    public static StringMod deleteMod(Special special, boolean z4, Special special2, boolean z7) {
        return new StringMod(special, z4, special2, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Special firstDigit(List<Special> list) {
        for (Special special : list) {
            if (isDigitFmt(special)) {
                return special;
            }
        }
        return null;
    }

    private int fractionalEnd() {
        Special special = this.exponent;
        if (special != null) {
            this.afterFractional = special;
        } else {
            Special special2 = this.numerator;
            if (special2 != null) {
                this.afterInteger = special2;
            } else {
                this.afterFractional = null;
            }
        }
        Special special3 = this.afterFractional;
        List<Special> list = this.specials;
        return special3 == null ? list.size() : list.indexOf(special3);
    }

    private static boolean hasChar(char c6, List<Special>... listArr) {
        for (List<Special> list : listArr) {
            Iterator<Special> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().ch == c6) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasOnly(char c6, List<Special>... listArr) {
        for (List<Special> list : listArr) {
            Iterator<Special> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().ch != c6) {
                    return false;
                }
            }
        }
        return true;
    }

    public static StringMod insertMod(Special special, CharSequence charSequence, int i10) {
        return new StringMod(special, charSequence, i10);
    }

    private int integerEnd() {
        Special special = this.decimalPoint;
        if (special != null) {
            this.afterInteger = special;
        } else {
            Special special2 = this.exponent;
            if (special2 != null) {
                this.afterInteger = special2;
            } else {
                Special special3 = this.numerator;
                if (special3 != null) {
                    this.afterInteger = special3;
                } else {
                    this.afterInteger = null;
                }
            }
        }
        Special special4 = this.afterInteger;
        List<Special> list = this.specials;
        return special4 == null ? list.size() : list.indexOf(special4);
    }

    private void interpretCommas(StringBuffer stringBuffer) {
        ListIterator<Special> listIterator = this.specials.listIterator(integerEnd());
        int i10 = 0;
        this.integerCommas = false;
        boolean z4 = true;
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().ch != ',') {
                z4 = false;
            } else if (z4) {
                this.scale /= 1000.0d;
            } else {
                this.integerCommas = true;
            }
        }
        if (this.decimalPoint != null) {
            ListIterator<Special> listIterator2 = this.specials.listIterator(fractionalEnd());
            while (listIterator2.hasPrevious() && listIterator2.previous().ch == ',') {
                this.scale /= 1000.0d;
            }
        }
        ListIterator<Special> listIterator3 = this.specials.listIterator();
        while (listIterator3.hasNext()) {
            Special next = listIterator3.next();
            next.pos -= i10;
            if (next.ch == ',') {
                i10++;
                listIterator3.remove();
                stringBuffer.deleteCharAt(next.pos);
            }
        }
    }

    private int interpretPrecision() {
        Special special = this.decimalPoint;
        if (special == null) {
            return -1;
        }
        List<Special> list = this.specials;
        ListIterator<Special> listIterator = list.listIterator(list.indexOf(special));
        if (listIterator.hasNext()) {
            listIterator.next();
        }
        int i10 = 0;
        while (listIterator.hasNext() && isDigitFmt(listIterator.next())) {
            i10++;
        }
        return i10;
    }

    private static boolean isDigitFmt(Special special) {
        char c6 = special.ch;
        return c6 == '0' || c6 == '?' || c6 == '#';
    }

    private static int maxValue(List<Special> list) {
        return (int) Math.round(Math.pow(10.0d, list.size()) - 1.0d);
    }

    private static void placeZeros(StringBuffer stringBuffer, List<Special> list) {
        Iterator<Special> it = list.iterator();
        while (it.hasNext()) {
            if (isDigitFmt(it.next())) {
                stringBuffer.append('0');
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Special previousNumber() {
        List<Special> list = this.specials;
        ListIterator<Special> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Special specialPrevious = listIterator.previous();
            if (isDigitFmt(specialPrevious)) {
                while (listIterator.hasPrevious()) {
                    Special specialPrevious2 = listIterator.previous();
                    if (specialPrevious.pos - specialPrevious2.pos > 1 || !isDigitFmt(specialPrevious2)) {
                        break;
                    }
                    specialPrevious = specialPrevious2;
                }
                return specialPrevious;
            }
        }
        return null;
    }

    public static StringMod replaceMod(Special special, boolean z4, Special special2, boolean z7, char c6) {
        return new StringMod(special, z4, special2, z7, c6);
    }

    private static String singleNumberFormat(List<Special> list) {
        return "%0" + list.size() + "d";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private List<Special> specialsFor(int i10, int i11) {
        if (i10 >= this.specials.size()) {
            return Collections.emptyList();
        }
        int i12 = i11 + i10;
        ListIterator<Special> listIterator = this.specials.listIterator(i12);
        Special next = listIterator.next();
        while (listIterator.hasNext()) {
            Special next2 = listIterator.next();
            if (!isDigitFmt(next2) || next2.pos - next.pos > 1) {
                break;
            }
            i12++;
            next = next2;
        }
        return this.specials.subList(i10, i12 + 1);
    }

    private void writeFraction(double d, StringBuffer stringBuffer, double d10, StringBuffer stringBuffer2, Set<StringMod> set) {
        double d11;
        int numerator;
        int denominator = 1;
        if (this.improperFraction) {
            d11 = 0.0d;
        } else {
            if (d10 == 0.0d && !hasChar('0', this.numeratorSpecials)) {
                writeInteger(stringBuffer, stringBuffer2, this.integerSpecials, set, false);
                Special special = (Special) H2.g(1, this.integerSpecials);
                Special special2 = (Special) H2.g(1, this.denominatorSpecials);
                if (hasChar('?', this.integerSpecials, this.numeratorSpecials, this.denominatorSpecials)) {
                    set.add(replaceMod(special, false, special2, true, ' '));
                    return;
                } else {
                    set.add(deleteMod(special, false, special2, true));
                    return;
                }
            }
            boolean z4 = d == 0.0d && d10 == 0.0d;
            boolean z7 = d10 != 0.0d || hasChar('0', this.numeratorSpecials);
            boolean z10 = z4 && (hasOnly('#', this.integerSpecials) || !hasChar('0', this.numeratorSpecials));
            boolean z11 = !z4 && d == 0.0d && z7 && !hasChar('0', this.integerSpecials);
            if (z10 || z11) {
                Special special3 = (Special) H2.g(1, this.integerSpecials);
                if (hasChar('?', this.integerSpecials, this.numeratorSpecials)) {
                    set.add(replaceMod(special3, true, this.numerator, false, ' '));
                } else {
                    set.add(deleteMod(special3, true, this.numerator, false));
                }
            } else {
                writeInteger(stringBuffer, stringBuffer2, this.integerSpecials, set, false);
            }
            d11 = 0.0d;
        }
        if (d10 != d11) {
            try {
                if (this.improperFraction && d10 % 1.0d == d11) {
                    numerator = (int) Math.round(d10);
                } else {
                    Fraction fraction = new Fraction(d10, this.maxDenominator);
                    numerator = fraction.getNumerator();
                    denominator = fraction.getDenominator();
                }
            } catch (RuntimeException e) {
                e.printStackTrace();
                return;
            }
        } else {
            numerator = (int) Math.round(d10);
        }
        writeSingleInteger(this.numeratorFmt, this.improperFraction ? (int) (((long) numerator) + Math.round(((double) denominator) * d)) : numerator, stringBuffer2, this.numeratorSpecials, set);
        writeSingleInteger(this.denominatorFmt, denominator, stringBuffer2, this.denominatorSpecials, set);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:9:0x0022 */
    private void writeFractional(StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        char c6;
        if (this.fractionalSpecials.size() > 0) {
            int iIndexOf = stringBuffer.indexOf(".") + 1;
            int iIndexOf2 = this.exponent != null ? stringBuffer.indexOf("e") : stringBuffer.length();
            do {
                iIndexOf2--;
                if (iIndexOf2 <= iIndexOf) {
                    break;
                }
            } while (stringBuffer.charAt(iIndexOf2) == '0');
            ListIterator<Special> listIterator = this.fractionalSpecials.listIterator();
            while (listIterator.hasNext()) {
                Special next = listIterator.next();
                char cCharAt = stringBuffer.charAt(iIndexOf);
                if (cCharAt != '0' || (c6 = next.ch) == '0' || iIndexOf < iIndexOf2) {
                    stringBuffer2.setCharAt(next.pos, cCharAt);
                } else if (c6 == '?') {
                    stringBuffer2.setCharAt(next.pos, ' ');
                }
                iIndexOf++;
            }
        }
    }

    private void writeInteger(StringBuffer stringBuffer, StringBuffer stringBuffer2, List<Special> list, Set<StringMod> set, boolean z4) {
        boolean z7;
        Special special;
        char c6;
        char cCharAt;
        int iIndexOf = stringBuffer.indexOf(".") - 1;
        if (iIndexOf < 0) {
            iIndexOf = ((this.exponent == null || list != this.integerSpecials) ? stringBuffer.length() : stringBuffer.indexOf(ExifInterface.LONGITUDE_EAST)) - 1;
        }
        int i10 = 0;
        while (i10 < iIndexOf && ((cCharAt = stringBuffer.charAt(i10)) == '0' || cCharAt == ',')) {
            i10++;
        }
        ListIterator<Special> listIterator = list.listIterator(list.size());
        Special special2 = null;
        int i11 = 0;
        while (listIterator.hasPrevious()) {
            char cCharAt2 = iIndexOf >= 0 ? stringBuffer.charAt(iIndexOf) : '0';
            Special specialPrevious = listIterator.previous();
            boolean z10 = z4 && i11 > 0 && i11 % 3 == 0;
            if (cCharAt2 != '0' || (c6 = specialPrevious.ch) == '0' || c6 == '?' || iIndexOf >= i10) {
                z7 = specialPrevious.ch == '?' && iIndexOf < i10;
                int i12 = specialPrevious.pos;
                if (z7) {
                    cCharAt2 = ' ';
                }
                stringBuffer2.setCharAt(i12, cCharAt2);
                special = specialPrevious;
            } else {
                special = special2;
                z7 = false;
            }
            if (z10) {
                set.add(insertMod(specialPrevious, z7 ? " " : ab.b, 2));
            }
            i11++;
            iIndexOf--;
            special2 = special;
        }
        if (iIndexOf >= 0) {
            int i13 = iIndexOf + 1;
            StringBuffer stringBuffer3 = new StringBuffer(stringBuffer.substring(0, i13));
            if (z4) {
                while (i13 > 0) {
                    if (i11 > 0 && i11 % 3 == 0) {
                        stringBuffer3.insert(i13, ',');
                    }
                    i11++;
                    i13--;
                }
            }
            set.add(insertMod(special2, stringBuffer3, 1));
        }
    }

    private void writeScientific(double d, StringBuffer stringBuffer, Set<StringMod> set) {
        StringBuffer stringBuffer2 = new StringBuffer();
        FieldPosition fieldPosition = new FieldPosition(1);
        this.decimalFmt.format(d, stringBuffer2, fieldPosition);
        writeInteger(stringBuffer2, stringBuffer, this.integerSpecials, set, this.integerCommas);
        writeFractional(stringBuffer2, stringBuffer);
        int endIndex = fieldPosition.getEndIndex();
        int i10 = endIndex + 1;
        char cCharAt = stringBuffer2.charAt(i10);
        if (cCharAt != '-') {
            stringBuffer2.insert(i10, '+');
            cCharAt = '+';
        }
        Special next = this.exponentSpecials.listIterator(1).next();
        char c6 = next.ch;
        if (cCharAt == '-' || c6 == '+') {
            set.add(replaceMod(next, true, next, true, cCharAt));
        } else {
            set.add(deleteMod(next, true, next, true));
        }
        writeInteger(new StringBuffer(stringBuffer2.substring(endIndex + 2)), stringBuffer, this.exponentDigitSpecials, set, false);
    }

    private void writeSingleInteger(String str, int i10, StringBuffer stringBuffer, List<Special> list, Set<StringMod> set) {
        StringBuffer stringBuffer2 = new StringBuffer();
        new Formatter(stringBuffer2).format(CellFormatter.LOCALE, str, Integer.valueOf(i10));
        writeInteger(stringBuffer2, stringBuffer, list, set, false);
    }

    /* JADX DEBUG: Duplicate block (B:48:0x00e8) to fix multi-entry loop: BACK_EDGE: B:50:0x00f0 -> B:48:0x00e8 */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0160  */
    @Override // org.apache.poi.ss.format.CellFormatter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        double d;
        double d10;
        int i10;
        double dDoubleValue = ((Number) obj).doubleValue() * this.scale;
        double d11 = 0.0d;
        int i11 = 1;
        boolean z4 = dDoubleValue < 0.0d;
        if (z4) {
            dDoubleValue = -dDoubleValue;
        }
        if (this.slash == null) {
            d = d11;
            d10 = dDoubleValue;
        } else if (this.improperFraction) {
            d = dDoubleValue;
            d10 = 0.0d;
        } else {
            d11 = dDoubleValue % 1.0d;
            dDoubleValue = (long) dDoubleValue;
            d = d11;
            d10 = dDoubleValue;
        }
        TreeSet treeSet = new TreeSet();
        StringBuffer stringBuffer2 = new StringBuffer(this.desc);
        if (this.exponent != null) {
            writeScientific(d10, stringBuffer2, treeSet);
        } else if (this.improperFraction) {
            writeFraction(d10, null, d, stringBuffer2, treeSet);
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            new Formatter(stringBuffer3).format(CellFormatter.LOCALE, this.printfFmt, Double.valueOf(d10));
            if (this.numerator == null) {
                writeFractional(stringBuffer3, stringBuffer2);
                writeInteger(stringBuffer3, stringBuffer2, this.integerSpecials, treeSet, this.integerCommas);
            } else {
                writeFraction(d10, stringBuffer3, d, stringBuffer2, treeSet);
            }
        }
        ListIterator<Special> listIterator = this.specials.listIterator();
        Iterator it = treeSet.iterator();
        StringMod stringMod = it.hasNext() ? (StringMod) it.next() : null;
        BitSet bitSet = new BitSet();
        int length = 0;
        while (listIterator.hasNext()) {
            Special next = listIterator.next();
            int i12 = next.pos;
            int i13 = i12 + length;
            if (!bitSet.get(i12) && stringBuffer2.charAt(i13) == '#') {
                stringBuffer2.deleteCharAt(i13);
                length--;
                bitSet.set(next.pos);
            }
            while (stringMod != null && next == stringMod.special) {
                int length2 = stringBuffer2.length();
                int i14 = next.pos;
                int i15 = i14 + length;
                int i16 = stringMod.op;
                if (i16 != i11) {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            throw new IllegalStateException("Unknown op: " + stringMod.op);
                        }
                        if (!stringMod.startInclusive) {
                            i14++;
                            i15++;
                        }
                        while (bitSet.get(i14)) {
                            i14++;
                            i15++;
                        }
                        int i17 = stringMod.end.pos;
                        if (stringMod.endInclusive) {
                            i17++;
                        }
                        int i18 = i17 + length;
                        if (i15 < i18) {
                            CharSequence charSequence = stringMod.toAdd;
                            if (charSequence == "") {
                                stringBuffer2.delete(i15, i18);
                            } else {
                                char cCharAt = charSequence.charAt(0);
                                while (i15 < i18) {
                                    stringBuffer2.setCharAt(i15, cCharAt);
                                    i15++;
                                }
                            }
                            bitSet.set(i14, i17);
                        }
                    } else if (!stringMod.toAdd.equals(ab.b) || !bitSet.get(next.pos)) {
                        i10 = 1;
                    }
                    length += stringBuffer2.length() - length2;
                    stringMod = !it.hasNext() ? (StringMod) it.next() : null;
                    i11 = 1;
                } else {
                    i10 = 0;
                }
                stringBuffer2.insert(i15 + i10, stringMod.toAdd);
                length += stringBuffer2.length() - length2;
                if (!it.hasNext()) {
                }
                i11 = 1;
            }
            i11 = 1;
        }
        if (z4) {
            stringBuffer.append(NameUtil.HYPHEN);
        }
        stringBuffer.append(stringBuffer2);
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        SIMPLE_NUMBER.formatValue(stringBuffer, obj);
    }

    private List<Special> specialsFor(int i10) {
        return specialsFor(i10, 0);
    }

    public static class Fraction {
        private final int denominator;
        private final int numerator;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0101, code lost:
        
            throw new java.lang.RuntimeException(r11 + r38 + r10 + r12 + "/" + r5 + ")");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private Fraction(double d, double d10, int i10, int i11) {
            String str;
            long j10;
            String str2;
            long j11;
            long jFloor = (long) Math.floor(d);
            String str3 = " to fraction (";
            String str4 = "Overflow trying to convert ";
            if (jFloor > 2147483647L) {
                StringBuilder sb2 = new StringBuilder("Overflow trying to convert ");
                sb2.append(d);
                sb2.append(" to fraction (");
                throw new IllegalArgumentException(M.e(jFloor, "/1)", sb2));
            }
            int i12 = 1;
            if (Math.abs(jFloor - d) < d10) {
                this.numerator = (int) jFloor;
                this.denominator = 1;
                return;
            }
            int i13 = 0;
            double d11 = d;
            long j12 = 1;
            long j13 = 0;
            boolean z4 = false;
            long j14 = 1;
            long j15 = jFloor;
            while (true) {
                i13 += i12;
                double d12 = 1.0d / (d11 - jFloor);
                long jFloor2 = (long) Math.floor(d12);
                long j16 = j15;
                long j17 = (jFloor2 * j15) + j14;
                long j18 = jFloor;
                long j19 = (jFloor2 * j12) + j13;
                if (j17 > 2147483647L || j19 > 2147483647L) {
                    break;
                }
                long j20 = jFloor2;
                boolean z7 = z4;
                double d13 = j17 / j19;
                if (i13 >= i11 || Math.abs(d13 - d) <= d10 || j19 >= i10) {
                    str = str3;
                    j10 = j16;
                    j20 = j18;
                    z4 = true;
                    long j21 = j12;
                    str2 = str4;
                    j11 = j21;
                } else {
                    str = str3;
                    j10 = j17;
                    j13 = j12;
                    d11 = d12;
                    j14 = j16;
                    z4 = z7;
                    str2 = str4;
                    j11 = j19;
                }
                if (z4) {
                    if (i13 >= i11) {
                        throw new RuntimeException("Unable to convert " + d + " to fraction after " + i11 + " iterations");
                    }
                    if (j19 < i10) {
                        this.numerator = (int) j17;
                        this.denominator = (int) j19;
                        return;
                    } else {
                        this.numerator = (int) j10;
                        this.denominator = (int) j11;
                        return;
                    }
                }
                jFloor = j20;
                i12 = 1;
                long j22 = j11;
                str3 = str;
                j15 = j10;
                str4 = str2;
                j12 = j22;
            }
        }

        public int getDenominator() {
            return this.denominator;
        }

        public int getNumerator() {
            return this.numerator;
        }

        public Fraction(double d, int i10) {
            this(d, 0.0d, i10, 100);
        }
    }
}
