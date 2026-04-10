package org.apache.poi.hdgf.chunks;

import A.C0542c0;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkSeparator {
    protected byte[] separatorData;

    public ChunkSeparator(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[4];
        this.separatorData = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 4);
    }

    public String toString() {
        return C0542c0.k(new StringBuilder("<ChunkSeparator of length "), ">", this.separatorData.length);
    }
}
