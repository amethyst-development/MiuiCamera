package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class UnknownRecordPlaceholder extends RecordAtom {
    private byte[] _contents;
    private long _type;

    public UnknownRecordPlaceholder(byte[] bArr, int i10, int i11) {
        i11 = i11 < 0 ? 0 : i11;
        byte[] bArr2 = new byte[i11];
        this._contents = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this._type = LittleEndian.getUShort(this._contents, 2);
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return this._type;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        outputStream.write(this._contents);
    }
}
