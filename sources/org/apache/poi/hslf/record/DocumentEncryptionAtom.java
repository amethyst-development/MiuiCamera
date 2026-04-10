package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class DocumentEncryptionAtom extends RecordAtom {
    private static long _type = 12052;
    private byte[] _header;
    private byte[] data;
    private String encryptionProviderName;

    public DocumentEncryptionAtom(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        int i12 = i11 - 8;
        byte[] bArr3 = new byte[i12];
        this.data = bArr3;
        System.arraycopy(bArr, i10 + 8, bArr3, 0, i12);
        int i13 = i10 + 52;
        int i14 = -1;
        for (int i15 = i13; i15 < i10 + i11 && i14 < 0; i15 += 2) {
            if (bArr[i15] == 0 && bArr[i15 + 1] == 0) {
                i14 = i15;
            }
        }
        this.encryptionProviderName = StringUtil.getFromUnicodeLE(bArr, i13, (i14 - i13) / 2);
    }

    public String getEncryptionProviderName() {
        return this.encryptionProviderName;
    }

    public int getKeyLength() {
        return this.data[28];
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        outputStream.write(this._header);
        outputStream.write(this.data);
    }
}
