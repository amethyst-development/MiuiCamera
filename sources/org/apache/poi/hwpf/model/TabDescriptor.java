package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.TBDAbstractType;

/* JADX INFO: loaded from: classes7.dex */
public class TabDescriptor extends TBDAbstractType {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TabDescriptor() {
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[TBDAbstractType.getSize()];
        serialize(bArr, 0);
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TabDescriptor(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
