package org.apache.poi.hwpf.model;

import java.io.IOException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.model.types.DOPAbstractType;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class DocumentProperties extends DOPAbstractType {
    private byte[] _preserved;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DocumentProperties(byte[] bArr, int i10) {
        this(bArr, i10, DOPAbstractType.getSize());
    }

    @Override // org.apache.poi.hwpf.model.types.DOPAbstractType
    public void serialize(byte[] bArr, int i10) {
        super.serialize(bArr, i10);
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        byte[] bArr = new byte[DOPAbstractType.getSize()];
        serialize(bArr, 0);
        hWPFOutputStream.write(bArr);
        hWPFOutputStream.write(this._preserved);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DocumentProperties(byte[] bArr, int i10, int i11) {
        super.fillFields(bArr, i10);
        int size = DOPAbstractType.getSize();
        if (i11 != size) {
            this._preserved = LittleEndian.getByteArray(bArr, i10 + size, i11 - size);
        } else {
            this._preserved = new byte[0];
        }
    }
}
