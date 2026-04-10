package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class FontTable implements HDFType {
    String[] fontNames;

    public FontTable(byte[] bArr) {
        int i10 = LittleEndian.getShort(bArr, 0);
        this.fontNames = new String[i10];
        int i11 = 4;
        for (int i12 = 0; i12 < i10; i12++) {
            byte b = bArr[i11];
            int i13 = i11 + 40;
            StringBuffer stringBuffer = new StringBuffer();
            short s9 = LittleEndian.getShort(bArr, i13);
            while (true) {
                char c6 = (char) s9;
                if (c6 != 0) {
                    stringBuffer.append(c6);
                    i13 += 2;
                    s9 = LittleEndian.getShort(bArr, i13);
                }
            }
            this.fontNames[i12] = stringBuffer.toString();
            i11 += b + 1;
        }
    }

    public String getFont(int i10) {
        return this.fontNames[i10];
    }
}
