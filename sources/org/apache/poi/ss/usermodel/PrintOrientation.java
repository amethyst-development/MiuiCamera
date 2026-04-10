package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public enum PrintOrientation {
    DEFAULT(1),
    PORTRAIT(2),
    LANDSCAPE(3);

    private static PrintOrientation[] _table = new PrintOrientation[4];
    private int orientation;

    static {
        for (PrintOrientation printOrientation : values()) {
            _table[printOrientation.getValue()] = printOrientation;
        }
    }

    PrintOrientation(int i10) {
        this.orientation = i10;
    }

    public int getValue() {
        return this.orientation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static PrintOrientation valueOf(int i10) {
        return _table[i10];
    }
}
