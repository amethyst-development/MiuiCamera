package org.apache.poi.hwpf.converter;

import A.C0644w3;
import V1.A;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;

/* JADX INFO: loaded from: classes7.dex */
public final class NumberFormatter {
    private static final String[] ENGLISH_LETTERS = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", e.f19985a, "m", "n", "o", TtmlNode.TAG_P, "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
    private static final String[] ROMAN_LETTERS = {"m", "cm", "d", "cd", "c", "xc", e.f19985a, "xl", "x", "ix", "v", "iv", "i"};
    private static final int[] ROMAN_VALUES = {1000, 900, LongExposureModule.NEXT_UPDATE_DELAY, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final int T_ARABIC = 0;
    private static final int T_LOWER_LETTER = 4;
    private static final int T_LOWER_ROMAN = 2;
    private static final int T_ORDINAL = 5;
    private static final int T_UPPER_LETTER = 3;
    private static final int T_UPPER_ROMAN = 1;

    public static String getNumber(int i10, int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? String.valueOf(i10) : toLetters(i10) : toLetters(i10).toUpperCase() : toRoman(i10) : toRoman(i10).toUpperCase();
    }

    private static String toLetters(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(C0644w3.i("Unsupported number: ", i10));
        }
        if (i10 < 27) {
            return ENGLISH_LETTERS[i10 - 1];
        }
        long j10 = i10;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        int i12 = 0;
        while (j10 > i11) {
            i12++;
            i11 = (i11 * 26) + 26;
            if (i11 > Integer.MAX_VALUE) {
                throw new IllegalArgumentException(A.c(j10, "Unsupported number: "));
            }
        }
        while (true) {
            i12--;
            if (i12 <= 0) {
                sb2.append(ENGLISH_LETTERS[((int) j10) - 1]);
                return sb2.toString();
            }
            long j11 = 0;
            long j12 = 1;
            for (int i13 = 0; i13 < i12; i13++) {
                j12 *= 26;
                j11 = (j11 * 26) + 26;
            }
            int i14 = 0;
            while (j10 > j11) {
                i14++;
                j10 -= j12;
            }
            sb2.append(ENGLISH_LETTERS[i14 - 1]);
        }
    }

    private static String toRoman(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(C0644w3.i("Unsupported number: ", i10));
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            String[] strArr = ROMAN_LETTERS;
            if (i11 >= strArr.length) {
                return sb2.toString();
            }
            String str = strArr[i11];
            int i12 = ROMAN_VALUES[i11];
            while (i10 >= i12) {
                i10 -= i12;
                sb2.append(str);
            }
            i11++;
        }
    }
}
