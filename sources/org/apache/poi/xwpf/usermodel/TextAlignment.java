package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum TextAlignment {
    TOP(1),
    CENTER(2),
    BASELINE(3),
    BOTTOM(4),
    AUTO(5);

    private static Map<Integer, TextAlignment> imap = new HashMap();
    private final int value;

    static {
        for (TextAlignment textAlignment : values()) {
            imap.put(new Integer(textAlignment.getValue()), textAlignment);
        }
    }

    TextAlignment(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static TextAlignment valueOf(int i10) {
        TextAlignment textAlignment = imap.get(new Integer(i10));
        if (textAlignment != null) {
            return textAlignment;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown text alignment: ", i10));
    }
}
