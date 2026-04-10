package org.apache.poi.hpbf.model;

import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.poifs.filesystem.DirectoryNode;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EscherPart extends HPBFPart {
    private EscherRecord[] records;

    public EscherPart(DirectoryNode directoryNode, String[] strArr) throws IOException {
        super(directoryNode, strArr);
        EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        ArrayList arrayList = new ArrayList();
        int length = this.data.length;
        while (length > 0) {
            EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(this.data, 0);
            escherRecordCreateRecord.fillFields(this.data, 0, defaultEscherRecordFactory);
            length -= escherRecordCreateRecord.getRecordSize();
            arrayList.add(escherRecordCreateRecord);
        }
        this.records = (EscherRecord[]) arrayList.toArray(new EscherRecord[arrayList.size()]);
    }

    @Override // org.apache.poi.hpbf.model.HPBFPart
    public void generateData() {
        int i10 = 0;
        int i11 = 0;
        int recordSize = 0;
        while (true) {
            EscherRecord[] escherRecordArr = this.records;
            if (i11 >= escherRecordArr.length) {
                break;
            }
            recordSize += escherRecordArr[i11].getRecordSize();
            i11++;
        }
        this.data = new byte[recordSize];
        int iSerialize = 0;
        while (true) {
            EscherRecord[] escherRecordArr2 = this.records;
            if (i10 >= escherRecordArr2.length) {
                return;
            }
            iSerialize += escherRecordArr2[i10].serialize(iSerialize, this.data);
            i10++;
        }
    }

    public EscherRecord[] getEscherRecords() {
        return this.records;
    }
}
