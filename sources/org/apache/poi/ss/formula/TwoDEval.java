package org.apache.poi.ss.formula;

import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
public interface TwoDEval extends ValueEval {
    TwoDEval getColumn(int i10);

    int getHeight();

    TwoDEval getRow(int i10);

    ValueEval getValue(int i10, int i11);

    int getWidth();

    boolean isColumn();

    boolean isRow();

    boolean isSubTotal(int i10, int i11);
}
