package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.FSPAAbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class FSPA extends FSPAAbstractType {

    @Deprecated
    public static final int FSPA_SIZE = FSPAAbstractType.getSize();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FSPA() {
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[FSPA_SIZE];
        serialize(bArr, 0);
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FSPA(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
