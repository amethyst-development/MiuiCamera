package org.apache.poi.xssf.util;

import java.util.Comparator;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;

/* JADX INFO: loaded from: classes7.dex */
public class CTColComparator implements Comparator<CTCol> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    @Override // java.util.Comparator
    public int compare(CTCol cTCol, CTCol cTCol2) {
        if (cTCol.getMin() < cTCol2.getMin()) {
            return -1;
        }
        if (cTCol.getMin() > cTCol2.getMin()) {
            return 1;
        }
        if (cTCol.getMax() < cTCol2.getMax()) {
            return -1;
        }
        return cTCol.getMax() > cTCol2.getMax() ? 1 : 0;
    }
}
