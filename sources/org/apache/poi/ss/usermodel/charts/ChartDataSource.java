package org.apache.poi.ss.usermodel.charts;

/* JADX INFO: loaded from: classes7.dex */
public interface ChartDataSource<T> {
    String getFormulaString();

    T getPointAt(int i10);

    int getPointCount();

    boolean isNumeric();

    boolean isReference();
}
