package org.apache.poi.ss.formula;

import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.ptg.NamePtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;

/* JADX INFO: loaded from: classes7.dex */
public interface FormulaRenderingWorkbook {
    EvaluationWorkbook.ExternalSheet getExternalSheet(int i10);

    String getNameText(NamePtg namePtg);

    String getSheetNameByExternSheet(int i10);

    String resolveNameXText(NameXPtg nameXPtg);
}
