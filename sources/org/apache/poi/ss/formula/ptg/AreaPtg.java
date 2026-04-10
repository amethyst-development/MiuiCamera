package org.apache.poi.ss.formula.ptg;

import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.util.LittleEndianInput;

/* JADX INFO: loaded from: classes7.dex */
public final class AreaPtg extends Area2DPtgBase {
    public static final short sid = 37;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AreaPtg(int i10, int i11, int i12, int i13, boolean z4, boolean z7, boolean z10, boolean z11) {
        super(i10, i11, i12, i13, z4, z7, z10, z11);
    }

    @Override // org.apache.poi.ss.formula.ptg.Area2DPtgBase
    public byte getSid() {
        return (byte) 37;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AreaPtg(LittleEndianInput littleEndianInput) {
        super(littleEndianInput);
    }

    public AreaPtg(String str) {
        super(new AreaReference(str));
    }

    public AreaPtg(AreaReference areaReference) {
        super(areaReference);
    }
}
