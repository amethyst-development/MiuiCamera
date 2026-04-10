package org.apache.poi.hdgf.streams;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.poi.hdgf.HDGFLZW;

/* JADX INFO: loaded from: classes7.dex */
public final class CompressedStreamStore extends StreamStore {
    private byte[] blockHeader;
    private boolean blockHeaderInContents;
    private byte[] compressedContents;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CompressedStreamStore(byte[] bArr, int i10, int i11) throws IOException {
        this(decompress(bArr, i10, i11));
        byte[] bArr2 = new byte[i11];
        this.compressedContents = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public static byte[][] decompress(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArrDecompress = new HDGFLZW().decompress(new ByteArrayInputStream(bArr, i10, i11));
        byte[][] bArr2 = {new byte[4], new byte[bArrDecompress.length - 4]};
        System.arraycopy(bArrDecompress, 0, bArr2[0], 0, 4);
        byte[] bArr3 = bArr2[1];
        System.arraycopy(bArrDecompress, 4, bArr3, 0, bArr3.length);
        return bArr2;
    }

    public byte[] _getBlockHeader() {
        return this.blockHeader;
    }

    public byte[] _getCompressedContents() {
        return this.compressedContents;
    }

    @Override // org.apache.poi.hdgf.streams.StreamStore
    public void copyBlockHeaderToContents() {
        if (this.blockHeaderInContents) {
            return;
        }
        prependContentsWith(this.blockHeader);
        this.blockHeaderInContents = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private CompressedStreamStore(byte[][] bArr) {
        byte[] bArr2 = bArr[1];
        super(bArr2, 0, bArr2.length);
        this.blockHeader = new byte[4];
        this.blockHeaderInContents = false;
        this.blockHeader = bArr[0];
    }
}
