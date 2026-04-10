package org.apache.poi.hslf.record;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RecordAtom extends Record {
    @Override // org.apache.poi.hslf.record.Record
    public Record[] getChildRecords() {
        return null;
    }

    @Override // org.apache.poi.hslf.record.Record
    public boolean isAnAtom() {
        return true;
    }
}
