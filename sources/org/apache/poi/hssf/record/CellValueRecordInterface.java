package org.apache.poi.hssf.record;

/* JADX INFO: loaded from: classes7.dex */
public interface CellValueRecordInterface {
    short getColumn();

    int getRow();

    short getXFIndex();

    void setColumn(short s9);

    void setRow(int i10);

    void setXFIndex(short s9);
}
