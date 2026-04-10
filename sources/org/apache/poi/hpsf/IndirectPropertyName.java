package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class IndirectPropertyName {
    private CodePageString _value;

    public IndirectPropertyName(byte[] bArr, int i10) {
        this._value = new CodePageString(bArr, i10);
    }

    public int getSize() {
        return this._value.getSize();
    }
}
