package org.apache.poi.hmef.attribute;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.poi.hmef.CompressedRTF;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class MAPIRtfAttribute extends MAPIAttribute {
    private final String data;
    private final byte[] decompressed;

    public MAPIRtfAttribute(MAPIProperty mAPIProperty, int i10, byte[] bArr) throws IOException {
        super(mAPIProperty, i10, bArr);
        CompressedRTF compressedRTF = new CompressedRTF();
        byte[] bArrDecompress = compressedRTF.decompress(new ByteArrayInputStream(bArr));
        if (bArrDecompress.length > compressedRTF.getDeCompressedSize()) {
            int deCompressedSize = compressedRTF.getDeCompressedSize();
            byte[] bArr2 = new byte[deCompressedSize];
            this.decompressed = bArr2;
            System.arraycopy(bArrDecompress, 0, bArr2, 0, deCompressedSize);
        } else {
            this.decompressed = bArrDecompress;
        }
        byte[] bArr3 = this.decompressed;
        this.data = StringUtil.getFromCompressedUnicode(bArr3, 0, bArr3.length);
    }

    @Override // org.apache.poi.hmef.attribute.MAPIAttribute
    public byte[] getData() {
        return this.decompressed;
    }

    public String getDataString() {
        return this.data;
    }

    public byte[] getRawData() {
        return super.getData();
    }

    @Override // org.apache.poi.hmef.attribute.MAPIAttribute
    public String toString() {
        return getProperty().toString() + " " + this.data;
    }
}
