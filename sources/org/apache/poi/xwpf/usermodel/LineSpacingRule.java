package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum LineSpacingRule {
    AUTO(1),
    EXACT(2),
    AT_LEAST(3);

    private static Map<Integer, LineSpacingRule> imap = new HashMap();
    private final int value;

    static {
        for (LineSpacingRule lineSpacingRule : values()) {
            imap.put(new Integer(lineSpacingRule.getValue()), lineSpacingRule);
        }
    }

    LineSpacingRule(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static LineSpacingRule valueOf(int i10) {
        LineSpacingRule lineSpacingRule = imap.get(new Integer(i10));
        if (lineSpacingRule != null) {
            return lineSpacingRule;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown line type: ", i10));
    }
}
