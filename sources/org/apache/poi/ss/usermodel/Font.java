package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Font {
    public static final byte ANSI_CHARSET = 0;
    public static final short BOLDWEIGHT_BOLD = 700;
    public static final short BOLDWEIGHT_NORMAL = 400;
    public static final short COLOR_NORMAL = Short.MAX_VALUE;
    public static final short COLOR_RED = 10;
    public static final byte DEFAULT_CHARSET = 1;
    public static final short SS_NONE = 0;
    public static final short SS_SUB = 2;
    public static final short SS_SUPER = 1;
    public static final byte SYMBOL_CHARSET = 2;
    public static final byte U_DOUBLE = 2;
    public static final byte U_DOUBLE_ACCOUNTING = 34;
    public static final byte U_NONE = 0;
    public static final byte U_SINGLE = 1;
    public static final byte U_SINGLE_ACCOUNTING = 33;

    short getBoldweight();

    int getCharSet();

    short getColor();

    short getFontHeight();

    short getFontHeightInPoints();

    String getFontName();

    short getIndex();

    boolean getItalic();

    boolean getStrikeout();

    short getTypeOffset();

    byte getUnderline();

    void setBoldweight(short s9);

    void setCharSet(byte b);

    void setCharSet(int i10);

    void setColor(short s9);

    void setFontHeight(short s9);

    void setFontHeightInPoints(short s9);

    void setFontName(String str);

    void setItalic(boolean z4);

    void setStrikeout(boolean z4);

    void setTypeOffset(short s9);

    void setUnderline(byte b);
}
