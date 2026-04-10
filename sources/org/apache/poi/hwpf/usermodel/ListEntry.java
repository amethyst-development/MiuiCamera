package org.apache.poi.hwpf.usermodel;

import org.apache.poi.hwpf.model.ListTables;
import org.apache.poi.hwpf.model.PAPX;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
public final class ListEntry extends Paragraph {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Internal
    public ListEntry(PAPX papx, ParagraphProperties paragraphProperties, Range range) {
        super(papx, paragraphProperties, range);
    }

    @Override // org.apache.poi.hwpf.usermodel.Paragraph, org.apache.poi.hwpf.usermodel.Range
    @Deprecated
    public int type() {
        return 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public ListEntry(PAPX papx, Range range, ListTables listTables) {
        super(papx, range);
    }
}
