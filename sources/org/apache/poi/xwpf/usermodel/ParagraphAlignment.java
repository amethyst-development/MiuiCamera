package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum ParagraphAlignment {
    LEFT(1),
    CENTER(2),
    RIGHT(3),
    BOTH(4),
    MEDIUM_KASHIDA(5),
    DISTRIBUTE(6),
    NUM_TAB(7),
    HIGH_KASHIDA(8),
    LOW_KASHIDA(9),
    THAI_DISTRIBUTE(10);

    private static Map<Integer, ParagraphAlignment> imap = new HashMap();
    private final int value;

    static {
        for (ParagraphAlignment paragraphAlignment : values()) {
            imap.put(new Integer(paragraphAlignment.getValue()), paragraphAlignment);
        }
    }

    ParagraphAlignment(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static ParagraphAlignment valueOf(int i10) {
        ParagraphAlignment paragraphAlignment = imap.get(new Integer(i10));
        if (paragraphAlignment != null) {
            return paragraphAlignment;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown paragraph alignment: ", i10));
    }
}
