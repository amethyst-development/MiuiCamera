package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public enum PrintCellComments {
    NONE(1),
    AS_DISPLAYED(2),
    AT_END(3);

    private static PrintCellComments[] _table = new PrintCellComments[4];
    private int comments;

    static {
        for (PrintCellComments printCellComments : values()) {
            _table[printCellComments.getValue()] = printCellComments;
        }
    }

    PrintCellComments(int i10) {
        this.comments = i10;
    }

    public int getValue() {
        return this.comments;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static PrintCellComments valueOf(int i10) {
        return _table[i10];
    }
}
