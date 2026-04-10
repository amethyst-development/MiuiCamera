package org.apache.poi.hdf.extractor;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class FontTable {
    String[] fontNames;

    public FontTable(byte[] bArr) {
        int iConvertBytesToShort = Utils.convertBytesToShort(bArr, 0);
        this.fontNames = new String[iConvertBytesToShort];
        int i10 = 4;
        for (int i11 = 0; i11 < iConvertBytesToShort; i11++) {
            byte b = bArr[i10];
            int i12 = i10 + 40;
            StringBuffer stringBuffer = new StringBuffer();
            char unicodeCharacter = Utils.getUnicodeCharacter(bArr, i12);
            while (unicodeCharacter != 0) {
                stringBuffer.append(unicodeCharacter);
                i12 += 2;
                unicodeCharacter = Utils.getUnicodeCharacter(bArr, i12);
            }
            this.fontNames[i11] = stringBuffer.toString();
            if (this.fontNames[i11].startsWith("Times")) {
                this.fontNames[i11] = "Times";
            }
            i10 += b + 1;
        }
    }

    public String getFont(int i10) {
        return this.fontNames[i10];
    }
}
