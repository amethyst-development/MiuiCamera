package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.GrfhicAbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class Grfhic extends GrfhicAbstractType {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Grfhic() {
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[GrfhicAbstractType.getSize()];
        serialize(bArr, 0);
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Grfhic(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
