package org.apache.poi.ss.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class SheetReferences {
    Map map = new HashMap(5);

    public void addSheetReference(String str, int i10) {
        this.map.put(Integer.valueOf(i10), str);
    }

    public String getSheetName(int i10) {
        return (String) this.map.get(Integer.valueOf(i10));
    }
}
