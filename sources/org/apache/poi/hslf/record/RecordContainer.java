package org.apache.poi.hslf.record;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import org.apache.poi.hslf.util.MutableByteArrayOutputStream;
import org.apache.poi.util.ArrayUtil;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RecordContainer extends Record {
    protected Record[] _children;
    private Boolean changingChildRecordsLock = Boolean.TRUE;

    private void addChildAt(Record record, int i10) {
        synchronized (this.changingChildRecordsLock) {
            appendChild(record);
            moveChildRecords(this._children.length - 1, i10, 1);
        }
    }

    private void appendChild(Record record) {
        synchronized (this.changingChildRecordsLock) {
            Record[] recordArr = this._children;
            Record[] recordArr2 = new Record[recordArr.length + 1];
            System.arraycopy(recordArr, 0, recordArr2, 0, recordArr.length);
            recordArr2[this._children.length] = record;
            this._children = recordArr2;
        }
    }

    private int findChildLocation(Record record) {
        synchronized (this.changingChildRecordsLock) {
            int i10 = 0;
            while (true) {
                try {
                    Record[] recordArr = this._children;
                    if (i10 >= recordArr.length) {
                        return -1;
                    }
                    if (recordArr[i10].equals(record)) {
                        return i10;
                    }
                    i10++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void handleParentAwareRecords(RecordContainer recordContainer) {
        for (Object obj : recordContainer.getChildRecords()) {
            if (obj instanceof ParentAwareRecord) {
                ((ParentAwareRecord) obj).setParentRecord(recordContainer);
            }
            if (obj instanceof RecordContainer) {
                handleParentAwareRecords((RecordContainer) obj);
            }
        }
    }

    private void moveChildRecords(int i10, int i11, int i12) {
        if (i10 == i11 || i12 == 0) {
            return;
        }
        int i13 = i10 + i12;
        Record[] recordArr = this._children;
        if (i13 > recordArr.length) {
            throw new IllegalArgumentException("Asked to move more records than there are!");
        }
        ArrayUtil.arrayMoveWithin(recordArr, i10, i11, i12);
    }

    public void addChildAfter(Record record, Record record2) {
        synchronized (this.changingChildRecordsLock) {
            try {
                int iFindChildLocation = findChildLocation(record2);
                if (iFindChildLocation == -1) {
                    throw new IllegalArgumentException("Asked to add a new child after another record, but that record wasn't one of our children!");
                }
                addChildAt(record, iFindChildLocation + 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addChildBefore(Record record, Record record2) {
        synchronized (this.changingChildRecordsLock) {
            try {
                int iFindChildLocation = findChildLocation(record2);
                if (iFindChildLocation == -1) {
                    throw new IllegalArgumentException("Asked to add a new child before another record, but that record wasn't one of our children!");
                }
                addChildAt(record, iFindChildLocation);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void appendChildRecord(Record record) {
        synchronized (this.changingChildRecordsLock) {
            appendChild(record);
        }
    }

    public Record findFirstOfType(long j10) {
        int i10 = 0;
        while (true) {
            Record[] recordArr = this._children;
            if (i10 >= recordArr.length) {
                return null;
            }
            if (recordArr[i10].getRecordType() == j10) {
                return this._children[i10];
            }
            i10++;
        }
    }

    @Override // org.apache.poi.hslf.record.Record
    public Record[] getChildRecords() {
        return this._children;
    }

    @Override // org.apache.poi.hslf.record.Record
    public boolean isAnAtom() {
        return false;
    }

    public void moveChildBefore(Record record, Record record2) {
        moveChildrenBefore(record, 1, record2);
    }

    public void moveChildrenAfter(Record record, int i10, Record record2) {
        if (i10 < 1) {
            return;
        }
        synchronized (this.changingChildRecordsLock) {
            try {
                int iFindChildLocation = findChildLocation(record2);
                if (iFindChildLocation == -1) {
                    throw new IllegalArgumentException("Asked to move children before another record, but that record wasn't one of our children!");
                }
                int i11 = iFindChildLocation + 1;
                int iFindChildLocation2 = findChildLocation(record);
                if (iFindChildLocation2 == -1) {
                    throw new IllegalArgumentException("Asked to move a record that wasn't a child!");
                }
                moveChildRecords(iFindChildLocation2, i11, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void moveChildrenBefore(Record record, int i10, Record record2) {
        if (i10 < 1) {
            return;
        }
        synchronized (this.changingChildRecordsLock) {
            try {
                int iFindChildLocation = findChildLocation(record2);
                if (iFindChildLocation == -1) {
                    throw new IllegalArgumentException("Asked to move children before another record, but that record wasn't one of our children!");
                }
                int iFindChildLocation2 = findChildLocation(record);
                if (iFindChildLocation2 == -1) {
                    throw new IllegalArgumentException("Asked to move a record that wasn't a child!");
                }
                moveChildRecords(iFindChildLocation2, iFindChildLocation, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Record removeChild(Record record) {
        ArrayList arrayList = new ArrayList();
        Record record2 = null;
        for (Record record3 : this._children) {
            if (record3 != record) {
                arrayList.add(record3);
            } else {
                record2 = record3;
            }
        }
        this._children = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
        return record2;
    }

    public void setChildRecord(Record[] recordArr) {
        this._children = recordArr;
    }

    public void writeOut(byte b, byte b4, long j10, Record[] recordArr, OutputStream outputStream) throws IOException {
        if (!(outputStream instanceof MutableByteArrayOutputStream)) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(new byte[]{b, b4});
            byte[] bArr = new byte[2];
            LittleEndian.putShort(bArr, (short) j10);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(new byte[]{0, 0, 0, 0});
            for (Record record : recordArr) {
                record.writeOut(byteArrayOutputStream);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            LittleEndian.putInt(byteArray, 4, byteArray.length - 8);
            outputStream.write(byteArray);
            return;
        }
        MutableByteArrayOutputStream mutableByteArrayOutputStream = (MutableByteArrayOutputStream) outputStream;
        int bytesWritten = mutableByteArrayOutputStream.getBytesWritten();
        mutableByteArrayOutputStream.write(new byte[]{b, b4});
        byte[] bArr2 = new byte[2];
        LittleEndian.putShort(bArr2, (short) j10);
        mutableByteArrayOutputStream.write(bArr2);
        mutableByteArrayOutputStream.write(new byte[4]);
        for (Record record2 : recordArr) {
            record2.writeOut(mutableByteArrayOutputStream);
        }
        byte[] bArr3 = new byte[4];
        LittleEndian.putInt(bArr3, 0, (mutableByteArrayOutputStream.getBytesWritten() - bytesWritten) - 8);
        mutableByteArrayOutputStream.overwrite(bArr3, bytesWritten + 4);
    }
}
