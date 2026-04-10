package org.apache.poi.hssf.util;

/* JADX INFO: loaded from: classes7.dex */
public final class CellReference extends org.apache.poi.ss.util.CellReference {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CellReference(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CellReference(int i10, int i11) {
        super(i10, i11, true, true);
    }

    public CellReference(int i10, int i11, boolean z4, boolean z7) {
        super(null, i10, i11, z4, z7);
    }

    public CellReference(String str, int i10, int i11, boolean z4, boolean z7) {
        super(str, i10, i11, z4, z7);
    }
}
