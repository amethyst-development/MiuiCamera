package org.apache.poi.hwpf.model;

import androidx.concurrent.futures.a;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class UnhandledDataStructure {
    byte[] _buf;

    public UnhandledDataStructure(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this._buf = bArr2;
        if (i10 + i11 <= bArr.length) {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return;
        }
        StringBuilder sb2 = new StringBuilder("buffer length is ");
        a.h(sb2, bArr.length, "but code is trying to read ", i11, " from offset ");
        sb2.append(i10);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public byte[] getBuf() {
        return this._buf;
    }
}
