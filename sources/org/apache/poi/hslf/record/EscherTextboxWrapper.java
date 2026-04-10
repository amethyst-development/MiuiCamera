package org.apache.poi.hslf.record;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.ddf.EscherTextboxRecord;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherTextboxWrapper extends RecordContainer {
    private EscherTextboxRecord _escherRecord;
    private long _type;
    private int shapeId;
    private StyleTextProp9Atom styleTextProp9Atom;
    private StyleTextPropAtom styleTextPropAtom;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EscherTextboxWrapper(EscherTextboxRecord escherTextboxRecord) {
        this._escherRecord = escherTextboxRecord;
        this._type = escherTextboxRecord.getRecordId();
        byte[] data = this._escherRecord.getData();
        Record[] recordArrFindChildRecords = Record.findChildRecords(data, 0, data.length);
        this._children = recordArrFindChildRecords;
        for (Record record : recordArrFindChildRecords) {
            if (record instanceof StyleTextPropAtom) {
                this.styleTextPropAtom = (StyleTextPropAtom) record;
            }
        }
    }

    public EscherTextboxRecord getEscherRecord() {
        return this._escherRecord;
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return this._type;
    }

    public int getShapeId() {
        return this.shapeId;
    }

    public StyleTextProp9Atom getStyleTextProp9Atom() {
        return this.styleTextProp9Atom;
    }

    public StyleTextPropAtom getStyleTextPropAtom() {
        return this.styleTextPropAtom;
    }

    public void setShapeId(int i10) {
        this.shapeId = i10;
    }

    public void setStyleTextProp9Atom(StyleTextProp9Atom styleTextProp9Atom) {
        this.styleTextProp9Atom = styleTextProp9Atom;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (true) {
            Record[] recordArr = this._children;
            if (i10 >= recordArr.length) {
                this._escherRecord.setData(byteArrayOutputStream.toByteArray());
                return;
            } else {
                recordArr[i10].writeOut(byteArrayOutputStream);
                i10++;
            }
        }
    }

    public EscherTextboxWrapper() {
        EscherTextboxRecord escherTextboxRecord = new EscherTextboxRecord();
        this._escherRecord = escherTextboxRecord;
        escherTextboxRecord.setRecordId(EscherTextboxRecord.RECORD_ID);
        this._escherRecord.setOptions((short) 15);
        this._children = new Record[0];
    }
}
