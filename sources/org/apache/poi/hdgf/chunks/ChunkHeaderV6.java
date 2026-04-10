package org.apache.poi.hdgf.chunks;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkHeaderV6 extends ChunkHeader {
    protected short unknown2;
    protected short unknown3;

    public static int getHeaderSize() {
        return 19;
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
        int i10;
        return this.unknown1 != 0 || (i10 = this.type) == 113 || i10 == 112 || i10 == 107 || i10 == 106 || i10 == 105 || i10 == 102 || i10 == 101 || i10 == 44;
    }
}
