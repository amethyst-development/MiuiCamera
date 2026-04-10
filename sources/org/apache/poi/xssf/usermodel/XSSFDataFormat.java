package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.model.StylesTable;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFDataFormat implements DataFormat {
    private StylesTable stylesSource;

    public XSSFDataFormat(StylesTable stylesTable) {
        this.stylesSource = stylesTable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.DataFormat
    public short getFormat(String str) {
        int builtinFormat = BuiltinFormats.getBuiltinFormat(str);
        if (builtinFormat == -1) {
            builtinFormat = this.stylesSource.putNumberFormat(str);
        }
        return (short) builtinFormat;
    }

    @Override // org.apache.poi.ss.usermodel.DataFormat
    public String getFormat(short s9) {
        String numberFormatAt = this.stylesSource.getNumberFormatAt(s9);
        return numberFormatAt == null ? BuiltinFormats.getBuiltinFormat(s9) : numberFormatAt;
    }
}
