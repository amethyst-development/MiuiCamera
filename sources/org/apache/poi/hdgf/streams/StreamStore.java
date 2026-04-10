package org.apache.poi.hdgf.streams;

/* JADX INFO: loaded from: classes7.dex */
public class StreamStore {
    private byte[] contents;

    public StreamStore(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.contents = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public byte[] _getContents() {
        return this.contents;
    }

    public void copyBlockHeaderToContents() {
    }

    public byte[] getContents() {
        return this.contents;
    }

    public void prependContentsWith(byte[] bArr) {
        byte[] bArr2 = new byte[this.contents.length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = this.contents;
        System.arraycopy(bArr3, 0, bArr2, bArr.length, bArr3.length);
        this.contents = bArr2;
    }
}
