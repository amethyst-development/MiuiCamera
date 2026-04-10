package org.apache.poi.ss.format;

import java.awt.Color;

/* JADX INFO: loaded from: classes7.dex */
public class CellFormatResult {
    public final boolean applies;
    public final String text;
    public final Color textColor;

    public CellFormatResult(boolean z4, String str, Color color) {
        this.applies = z4;
        this.text = str;
        this.textColor = z4 ? color : null;
    }
}
