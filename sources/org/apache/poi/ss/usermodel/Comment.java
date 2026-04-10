package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Comment {
    String getAuthor();

    int getColumn();

    int getRow();

    RichTextString getString();

    boolean isVisible();

    void setAuthor(String str);

    void setColumn(int i10);

    void setRow(int i10);

    void setString(RichTextString richTextString);

    void setVisible(boolean z4);
}
