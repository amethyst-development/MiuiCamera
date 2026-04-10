package org.apache.poi.hslf.record;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public interface PositionDependentRecord {
    int getLastOnDiskOffset();

    void setLastOnDiskOffset(int i10);

    void updateOtherRecordReferences(Hashtable<Integer, Integer> hashtable);
}
