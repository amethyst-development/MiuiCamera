package org.apache.poi.ss.format;

import java.util.regex.Matcher;
import org.apache.poi.ss.format.CellFormatPart;

/* JADX INFO: loaded from: classes7.dex */
public class CellTextFormatter extends CellFormatter {
    static final CellFormatter SIMPLE_TEXT = new CellTextFormatter("@");
    private final String desc;
    private final int[] textPos;

    public CellTextFormatter(String str) {
        super(str);
        final int[] iArr = new int[1];
        String string = CellFormatPart.parseFormat(str, CellFormatType.TEXT, new CellFormatPart.PartHandler() { // from class: org.apache.poi.ss.format.CellTextFormatter.1
            @Override // org.apache.poi.ss.format.CellFormatPart.PartHandler
            public String handlePart(Matcher matcher, String str2, CellFormatType cellFormatType, StringBuffer stringBuffer) {
                if (!str2.equals("@")) {
                    return null;
                }
                int[] iArr2 = iArr;
                iArr2[0] = iArr2[0] + 1;
                return "\u0000";
            }
        }).toString();
        this.desc = string;
        int i10 = 0;
        this.textPos = new int[iArr[0]];
        int length = string.length() - 1;
        while (true) {
            int[] iArr2 = this.textPos;
            if (i10 >= iArr2.length) {
                return;
            }
            iArr2[i10] = this.desc.lastIndexOf("\u0000", length);
            length = this.textPos[i10] - 1;
            i10++;
        }
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        int length = stringBuffer.length();
        String string = obj.toString();
        if (obj instanceof Boolean) {
            string = string.toUpperCase();
        }
        stringBuffer.append(this.desc);
        int i10 = 0;
        while (true) {
            int[] iArr = this.textPos;
            if (i10 >= iArr.length) {
                return;
            }
            int i11 = iArr[i10] + length;
            stringBuffer.replace(i11, i11 + 1, string);
            i10++;
        }
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        SIMPLE_TEXT.formatValue(stringBuffer, obj);
    }
}
