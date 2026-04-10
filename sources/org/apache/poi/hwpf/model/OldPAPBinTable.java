package org.apache.poi.hwpf.model;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class OldPAPBinTable extends PAPBinTable {
    public OldPAPBinTable(byte[] bArr, int i10, int i11, int i12, TextPieceTable textPieceTable) {
        PlexOfCps plexOfCps = new PlexOfCps(bArr, i10, i11, 2);
        int length = plexOfCps.length();
        for (int i13 = 0; i13 < length; i13++) {
            for (PAPX papx : new PAPFormattedDiskPage(bArr, bArr, LittleEndian.getUShort(plexOfCps.getProperty(i13).getBytes()) * 512, textPieceTable).getPAPXs()) {
                if (papx != null) {
                    this._paragraphs.add(papx);
                }
            }
        }
    }
}
