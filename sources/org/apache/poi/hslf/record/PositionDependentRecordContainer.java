package org.apache.poi.hslf.record;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PositionDependentRecordContainer extends RecordContainer implements PositionDependentRecord {
    protected int myLastOnDiskOffset;
    private int sheetId;

    @Override // org.apache.poi.hslf.record.PositionDependentRecord
    public int getLastOnDiskOffset() {
        return this.myLastOnDiskOffset;
    }

    public int getSheetId() {
        return this.sheetId;
    }

    @Override // org.apache.poi.hslf.record.PositionDependentRecord
    public void setLastOnDiskOffset(int i10) {
        this.myLastOnDiskOffset = i10;
    }

    public void setSheetId(int i10) {
        this.sheetId = i10;
    }

    @Override // org.apache.poi.hslf.record.PositionDependentRecord
    public void updateOtherRecordReferences(Hashtable<Integer, Integer> hashtable) {
    }
}
