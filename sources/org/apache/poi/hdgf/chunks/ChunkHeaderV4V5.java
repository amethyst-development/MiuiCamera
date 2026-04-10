package org.apache.poi.hdgf.chunks;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkHeaderV4V5 extends ChunkHeader {
    protected short unknown2;
    protected short unknown3;

    public static int getHeaderSize() {
        return 12;
    }

    @Override // org.apache.poi.hdgf.chunks.ChunkHeader
    public Charset getChunkCharset() {
        return Charset.forName("ASCII");
    }

    @Override // org.apache.poi.hdgf.chunks.ChunkHeader
    public int getSizeInBytes() {
        return getHeaderSize();
    }

    public short getUnknown2() {
        return this.unknown2;
    }

    public short getUnknown3() {
        return this.unknown3;
    }

    @Override // org.apache.poi.hdgf.chunks.ChunkHeader
    public boolean hasSeparator() {
        return false;
    }

    @Override // org.apache.poi.hdgf.chunks.ChunkHeader
    public boolean hasTrailer() {
        return false;
    }
}
