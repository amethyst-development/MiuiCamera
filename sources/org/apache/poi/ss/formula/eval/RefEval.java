package org.apache.poi.ss.formula.eval;

/* JADX INFO: loaded from: classes7.dex */
public interface RefEval extends ValueEval {
    int getColumn();

    ValueEval getInnerValueEval();

    int getRow();

    AreaEval offset(int i10, int i11, int i12, int i13);
}
