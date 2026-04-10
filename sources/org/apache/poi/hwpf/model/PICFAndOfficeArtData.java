package org.apache.poi.hwpf.model;

import java.util.LinkedList;
import java.util.List;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.hwpf.model.types.PICFAbstractType;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class PICFAndOfficeArtData {
    private List<EscherRecord> _blipRecords;
    private short _cchPicName;
    private PICF _picf;
    private EscherContainerRecord _shape;
    private byte[] _stPicName;

    public PICFAndOfficeArtData(byte[] bArr, int i10) {
        this._picf = new PICF(bArr, i10);
        int size = PICFAbstractType.getSize() + i10;
        if (this._picf.getMm() == 102) {
            short uByte = LittleEndian.getUByte(bArr, size);
            this._cchPicName = uByte;
            int i11 = size + 1;
            this._stPicName = LittleEndian.getByteArray(bArr, i11, uByte);
            size = i11 + this._cchPicName;
        }
        EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        this._shape = escherContainerRecord;
        int iFillFields = escherContainerRecord.fillFields(bArr, size, defaultEscherRecordFactory) + size;
        this._blipRecords = new LinkedList();
        while (iFillFields - i10 < this._picf.getLcb()) {
            EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(bArr, iFillFields);
            if (escherRecordCreateRecord.getRecordId() != -4089 && (escherRecordCreateRecord.getRecordId() < -4072 || escherRecordCreateRecord.getRecordId() > -3817)) {
                return;
            }
            iFillFields += escherRecordCreateRecord.fillFields(bArr, iFillFields, defaultEscherRecordFactory);
            this._blipRecords.add(escherRecordCreateRecord);
        }
    }

    public List<EscherRecord> getBlipRecords() {
        return this._blipRecords;
    }

    public PICF getPicf() {
        return this._picf;
    }

    public EscherContainerRecord getShape() {
        return this._shape;
    }

    public byte[] getStPicName() {
        return this._stPicName;
    }
}
