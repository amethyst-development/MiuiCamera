package org.apache.poi.hssf.eventusermodel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RecordFactory;

/* JADX INFO: loaded from: classes7.dex */
public class HSSFRequest {
    private final Map<Short, List<HSSFListener>> _records = new HashMap(50);

    public void addListener(HSSFListener hSSFListener, short s9) {
        List<HSSFListener> arrayList = this._records.get(Short.valueOf(s9));
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this._records.put(Short.valueOf(s9), arrayList);
        }
        arrayList.add(hSSFListener);
    }

    public void addListenerForAllRecords(HSSFListener hSSFListener) {
        for (short s9 : RecordFactory.getAllKnownRecordSIDs()) {
            addListener(hSSFListener, s9);
        }
    }

    public short processRecord(Record record) throws HSSFUserException {
        List<HSSFListener> list = this._records.get(Short.valueOf(record.getSid()));
        if (list == null) {
            return (short) 0;
        }
        List<HSSFListener> list2 = list;
        short sAbortableProcessRecord = 0;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            HSSFListener hSSFListener = list2.get(i10);
            if (hSSFListener instanceof AbortableHSSFListener) {
                sAbortableProcessRecord = ((AbortableHSSFListener) hSSFListener).abortableProcessRecord(record);
                if (sAbortableProcessRecord != 0) {
                    break;
                }
            } else {
                hSSFListener.processRecord(record);
            }
        }
        return sAbortableProcessRecord;
    }
}
