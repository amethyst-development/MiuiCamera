package org.apache.poi.ss.extractor;

/* JADX INFO: loaded from: classes7.dex */
public interface ExcelExtractor {
    String getText();

    void setFormulasNotResults(boolean z4);

    void setIncludeCellComments(boolean z4);

    void setIncludeSheetNames(boolean z4);
}
