package org.apache.poi.hdgf.chunks;

import A.C0542c0;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkTrailer {
    protected byte[] trailerData;

    public ChunkTrailer(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[8];
        this.trailerData = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
    }

    public String toString() {
        return C0542c0.k(new StringBuilder("<ChunkTrailer of length "), ">", this.trailerData.length);
    }
}
