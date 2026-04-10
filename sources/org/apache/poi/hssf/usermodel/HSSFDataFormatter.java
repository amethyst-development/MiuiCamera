package org.apache.poi.hssf.usermodel;

import java.util.Locale;
import org.apache.poi.ss.usermodel.DataFormatter;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFDataFormatter extends DataFormatter {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFDataFormatter(Locale locale) {
        super(locale);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSSFDataFormatter() {
        this(Locale.getDefault());
    }
}
