package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface FontFormatting {
    public static final short SS_NONE = 0;
    public static final short SS_SUB = 2;
    public static final short SS_SUPER = 1;
    public static final byte U_DOUBLE = 2;
    public static final byte U_DOUBLE_ACCOUNTING = 34;
    public static final byte U_NONE = 0;
    public static final byte U_SINGLE = 1;
    public static final byte U_SINGLE_ACCOUNTING = 33;

    short getEscapementType();

    short getFontColorIndex();

    int getFontHeight();

    short getUnderlineType();

    boolean isBold();

    boolean isItalic();

    void resetFontStyle();

    void setEscapementType(short s9);

    void setFontColorIndex(short s9);

    void setFontHeight(int i10);

    void setFontStyle(boolean z4, boolean z7);

    void setUnderlineType(short s9);
}
