package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum VerticalAlign {
    BASELINE(1),
    SUPERSCRIPT(2),
    SUBSCRIPT(3);

    private static Map<Integer, VerticalAlign> imap = new HashMap();
    private final int value;

    static {
        for (VerticalAlign verticalAlign : values()) {
            imap.put(new Integer(verticalAlign.getValue()), verticalAlign);
        }
    }

    VerticalAlign(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static VerticalAlign valueOf(int i10) {
        VerticalAlign verticalAlign = imap.get(new Integer(i10));
        if (verticalAlign != null) {
            return verticalAlign;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown vertical alignment: ", i10));
    }
}
