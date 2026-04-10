package org.apache.poi.hdgf.chunks;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkHeaderV11 extends ChunkHeaderV6 {
    @Override // org.apache.poi.hdgf.chunks.ChunkHeaderV6, org.apache.poi.hdgf.chunks.ChunkHeader
    public Charset getChunkCharset() {
        return Charset.forName(C.UTF16LE_NAME);
    }

    @Override // org.apache.poi.hdgf.chunks.ChunkHeaderV6, org.apache.poi.hdgf.chunks.ChunkHeader
    public boolean hasSeparator() {
        int i10 = this.type;
        if (i10 != 31 && i10 != 201) {
            if (hasTrailer()) {
                return true;
            }
            short s9 = this.unknown2;
            if (s9 == 2 && this.unknown3 == 85) {
                return true;
            }
            if (s9 == 2 && this.unknown3 == 84 && this.type == 169) {
                return true;
            }
            if (s9 == 2 && this.unknown3 == 84 && this.type == 170) {
                return true;
            }
            if (s9 == 2 && this.unknown3 == 84 && this.type == 180) {
                return true;
            }
            if (s9 == 2 && this.unknown3 == 84 && this.type == 182) {
                return true;
            }
            if ((s9 == 3 && this.unknown3 != 80) || this.type == 105) {
                return true;
            }
        }
        return false;
    }
}
