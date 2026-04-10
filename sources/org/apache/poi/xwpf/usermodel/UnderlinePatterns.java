package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum UnderlinePatterns {
    SINGLE(1),
    WORDS(2),
    DOUBLE(3),
    THICK(4),
    DOTTED(5),
    DOTTED_HEAVY(6),
    DASH(7),
    DASHED_HEAVY(8),
    DASH_LONG(9),
    DASH_LONG_HEAVY(10),
    DOT_DASH(11),
    DASH_DOT_HEAVY(12),
    DOT_DOT_DASH(13),
    DASH_DOT_DOT_HEAVY(14),
    WAVE(15),
    WAVY_HEAVY(16),
    WAVY_DOUBLE(17),
    NONE(18);

    private static Map<Integer, UnderlinePatterns> imap = new HashMap();
    private final int value;

    static {
        for (UnderlinePatterns underlinePatterns : values()) {
            imap.put(new Integer(underlinePatterns.getValue()), underlinePatterns);
        }
    }

    UnderlinePatterns(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static UnderlinePatterns valueOf(int i10) {
        UnderlinePatterns underlinePatterns = imap.get(new Integer(i10));
        if (underlinePatterns != null) {
            return underlinePatterns;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown underline pattern: ", i10));
    }
}
