package org.apache.poi.hslf.record;

/* JADX INFO: loaded from: classes7.dex */
public interface ParentAwareRecord {
    RecordContainer getParentRecord();

    void setParentRecord(RecordContainer recordContainer);
}
