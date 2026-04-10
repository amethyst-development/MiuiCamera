package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Name {
    String getComment();

    String getNameName();

    String getRefersToFormula();

    int getSheetIndex();

    String getSheetName();

    boolean isDeleted();

    boolean isFunctionName();

    void setComment(String str);

    void setFunction(boolean z4);

    void setNameName(String str);

    void setRefersToFormula(String str);

    void setSheetIndex(int i10);
}
