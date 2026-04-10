package org.apache.poi.hslf.record;

import A.B2;
import Mf.f;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherBoolProperty;
import org.apache.poi.ddf.EscherClientDataRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherDgRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherRGBProperty;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.ddf.EscherSpgrRecord;
import org.apache.poi.ddf.EscherTextboxRecord;
import org.apache.poi.ddf.UnknownEscherRecord;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class PPDrawing extends RecordAtom {
    private byte[] _header;
    private long _type;
    private EscherRecord[] childRecords;

    /* JADX INFO: renamed from: dg, reason: collision with root package name */
    private EscherDgRecord f27277dg;
    private EscherTextboxWrapper[] textboxWrappers;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PPDrawing(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        this._type = LittleEndian.getUShort(this._header, 2);
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr, i10, bArr3, 0, i11);
        DefaultEscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        Vector<EscherRecord> vector = new Vector<>();
        findEscherChildren(defaultEscherRecordFactory, bArr3, 8, i11 - 8, vector);
        EscherRecord[] escherRecordArr = (EscherRecord[]) vector.toArray(new EscherRecord[vector.size()]);
        this.childRecords = escherRecordArr;
        if (1 == escherRecordArr.length && -4094 == escherRecordArr[0].getRecordId()) {
            EscherRecord escherRecord = this.childRecords[0];
            if (escherRecord instanceof EscherContainerRecord) {
                this.textboxWrappers = findInDgContainer((EscherContainerRecord) escherRecord);
                return;
            }
        }
        Vector<EscherTextboxWrapper> vector2 = new Vector<>();
        findEscherTextboxRecord(this.childRecords, vector2);
        this.textboxWrappers = (EscherTextboxWrapper[]) vector2.toArray(new EscherTextboxWrapper[vector2.size()]);
    }

    private void create() {
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        escherContainerRecord.setRecordId(EscherContainerRecord.DG_CONTAINER);
        escherContainerRecord.setOptions((short) 15);
        EscherDgRecord escherDgRecord = new EscherDgRecord();
        escherDgRecord.setOptions((short) 16);
        escherDgRecord.setNumShapes(1);
        escherContainerRecord.addChildRecord(escherDgRecord);
        EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
        escherContainerRecord2.setOptions((short) 15);
        escherContainerRecord2.setRecordId(EscherContainerRecord.SPGR_CONTAINER);
        EscherContainerRecord escherContainerRecord3 = new EscherContainerRecord();
        escherContainerRecord3.setOptions((short) 15);
        escherContainerRecord3.setRecordId(EscherContainerRecord.SP_CONTAINER);
        EscherSpgrRecord escherSpgrRecord = new EscherSpgrRecord();
        escherSpgrRecord.setOptions((short) 1);
        escherContainerRecord3.addChildRecord(escherSpgrRecord);
        EscherSpRecord escherSpRecord = new EscherSpRecord();
        escherSpRecord.setOptions((short) 2);
        escherSpRecord.setFlags(5);
        escherContainerRecord3.addChildRecord(escherSpRecord);
        escherContainerRecord2.addChildRecord(escherContainerRecord3);
        escherContainerRecord.addChildRecord(escherContainerRecord2);
        EscherContainerRecord escherContainerRecord4 = new EscherContainerRecord();
        escherContainerRecord4.setOptions((short) 15);
        escherContainerRecord4.setRecordId(EscherContainerRecord.SP_CONTAINER);
        EscherSpRecord escherSpRecord2 = new EscherSpRecord();
        escherSpRecord2.setOptions((short) 18);
        escherSpRecord2.setFlags(3072);
        escherContainerRecord4.addChildRecord(escherSpRecord2);
        EscherOptRecord escherOptRecord = new EscherOptRecord();
        escherOptRecord.setRecordId(EscherOptRecord.RECORD_ID);
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.FILL__FILLCOLOR, 134217728));
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.FILL__FILLBACKCOLOR, 134217733));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.FILL__RECTRIGHT, 10064750));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.FILL__RECTBOTTOM, 7778750));
        escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.FILL__NOFILLHITTEST, 1179666));
        escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524288));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.SHAPE__BLACKANDWHITESETTINGS, 9));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.SHAPE__BACKGROUNDSHAPE, 65537));
        escherContainerRecord4.addChildRecord(escherOptRecord);
        escherContainerRecord.addChildRecord(escherContainerRecord4);
        this.childRecords = new EscherRecord[]{escherContainerRecord};
    }

    private void findEscherChildren(DefaultEscherRecordFactory defaultEscherRecordFactory, byte[] bArr, int i10, int i11, Vector<EscherRecord> vector) {
        int i12 = LittleEndian.getInt(bArr, i10 + 4) + 8;
        EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(bArr, i10);
        escherRecordCreateRecord.fillFields(bArr, i10, defaultEscherRecordFactory);
        vector.add(escherRecordCreateRecord);
        int recordSize = escherRecordCreateRecord.getRecordSize();
        if (recordSize < 8) {
            Record.logger.log(5, B2.e(i10, recordSize, "Hit short DDF record at ", " - "));
        }
        if (recordSize != i12) {
            POILogger pOILogger = Record.logger;
            StringBuilder sbG = f.g(i12, "Record length=", " but getRecordSize() returned ");
            sbG.append(escherRecordCreateRecord.getRecordSize());
            sbG.append("; record: ");
            sbG.append(escherRecordCreateRecord.getClass());
            pOILogger.log(5, sbG.toString());
        } else {
            i12 = recordSize;
        }
        int i13 = i10 + i12;
        int i14 = i11 - i12;
        if (i14 >= 8) {
            findEscherChildren(defaultEscherRecordFactory, bArr, i13, i14, vector);
        }
    }

    private void findEscherTextboxRecord(EscherRecord[] escherRecordArr, Vector<EscherTextboxWrapper> vector) {
        for (int i10 = 0; i10 < escherRecordArr.length; i10++) {
            EscherRecord escherRecord = escherRecordArr[i10];
            if (escherRecord instanceof EscherTextboxRecord) {
                EscherTextboxWrapper escherTextboxWrapper = new EscherTextboxWrapper((EscherTextboxRecord) escherRecord);
                vector.add(escherTextboxWrapper);
                int i11 = i10;
                while (true) {
                    if (i11 >= 0) {
                        EscherRecord escherRecord2 = escherRecordArr[i11];
                        if (escherRecord2 instanceof EscherSpRecord) {
                            escherTextboxWrapper.setShapeId(((EscherSpRecord) escherRecord2).getShapeId());
                            break;
                        }
                        i11--;
                    }
                }
            } else if (escherRecord.isContainerRecord()) {
                List<EscherRecord> childRecords = escherRecordArr[i10].getChildRecords();
                EscherRecord[] escherRecordArr2 = new EscherRecord[childRecords.size()];
                childRecords.toArray(escherRecordArr2);
                findEscherTextboxRecord(escherRecordArr2, vector);
            }
        }
    }

    private EscherTextboxWrapper[] findInDgContainer(EscherContainerRecord escherContainerRecord) {
        LinkedList linkedList = new LinkedList();
        for (EscherContainerRecord escherContainerRecord2 : findAllEscherContainerRecordOfType(EscherContainerRecord.SP_CONTAINER, findFirstEscherContainerRecordOfType(EscherContainerRecord.SPGR_CONTAINER, escherContainerRecord))) {
            StyleTextProp9Atom styleTextProp9AtomFindInSpContainer = findInSpContainer(escherContainerRecord2);
            EscherRecord escherRecordFindFirstEscherRecordOfType = findFirstEscherRecordOfType(EscherSpRecord.RECORD_ID, escherContainerRecord2);
            EscherSpRecord escherSpRecord = (escherRecordFindFirstEscherRecordOfType == null || !(escherRecordFindFirstEscherRecordOfType instanceof EscherSpRecord)) ? null : (EscherSpRecord) escherRecordFindFirstEscherRecordOfType;
            EscherRecord escherRecordFindFirstEscherRecordOfType2 = findFirstEscherRecordOfType(EscherTextboxRecord.RECORD_ID, escherContainerRecord2);
            if (escherRecordFindFirstEscherRecordOfType2 != null && (escherRecordFindFirstEscherRecordOfType2 instanceof EscherTextboxRecord)) {
                EscherTextboxWrapper escherTextboxWrapper = new EscherTextboxWrapper((EscherTextboxRecord) escherRecordFindFirstEscherRecordOfType2);
                escherTextboxWrapper.setStyleTextProp9Atom(styleTextProp9AtomFindInSpContainer);
                if (escherSpRecord != null) {
                    escherTextboxWrapper.setShapeId(escherSpRecord.getShapeId());
                }
                linkedList.add(escherTextboxWrapper);
            }
        }
        return (EscherTextboxWrapper[]) linkedList.toArray(new EscherTextboxWrapper[linkedList.size()]);
    }

    private StyleTextProp9Atom findInSpContainer(EscherContainerRecord escherContainerRecord) {
        EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType;
        EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType2;
        EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType3 = findFirstEscherContainerRecordOfType(EscherClientDataRecord.RECORD_ID, escherContainerRecord);
        if (escherContainerRecordFindFirstEscherContainerRecordOfType3 == null || (escherContainerRecordFindFirstEscherContainerRecordOfType = findFirstEscherContainerRecordOfType((short) 5000, escherContainerRecordFindFirstEscherContainerRecordOfType3)) == null || (escherContainerRecordFindFirstEscherContainerRecordOfType2 = findFirstEscherContainerRecordOfType((short) 5002, escherContainerRecordFindFirstEscherContainerRecordOfType)) == null || 2 != escherContainerRecordFindFirstEscherContainerRecordOfType2.getChildRecords().size()) {
            return null;
        }
        Record recordBuildFromUnknownEscherRecord = buildFromUnknownEscherRecord((UnknownEscherRecord) escherContainerRecordFindFirstEscherContainerRecordOfType2.getChild(0));
        Record recordBuildFromUnknownEscherRecord2 = buildFromUnknownEscherRecord((UnknownEscherRecord) escherContainerRecordFindFirstEscherContainerRecordOfType2.getChild(1));
        if (!(recordBuildFromUnknownEscherRecord instanceof CString) || !"___PPT9".equals(((CString) recordBuildFromUnknownEscherRecord).getText()) || !(recordBuildFromUnknownEscherRecord2 instanceof BinaryTagDataBlob)) {
            return null;
        }
        BinaryTagDataBlob binaryTagDataBlob = (BinaryTagDataBlob) recordBuildFromUnknownEscherRecord2;
        if (1 != binaryTagDataBlob.getChildRecords().length) {
            return null;
        }
        return (StyleTextProp9Atom) binaryTagDataBlob.findFirstOfType(4012L);
    }

    public void addTextboxWrapper(EscherTextboxWrapper escherTextboxWrapper) {
        EscherTextboxWrapper[] escherTextboxWrapperArr = this.textboxWrappers;
        EscherTextboxWrapper[] escherTextboxWrapperArr2 = new EscherTextboxWrapper[escherTextboxWrapperArr.length + 1];
        System.arraycopy(escherTextboxWrapperArr, 0, escherTextboxWrapperArr2, 0, escherTextboxWrapperArr.length);
        escherTextboxWrapperArr2[this.textboxWrappers.length] = escherTextboxWrapper;
        this.textboxWrappers = escherTextboxWrapperArr2;
    }

    public Record buildFromUnknownEscherRecord(UnknownEscherRecord unknownEscherRecord) {
        byte[] data = unknownEscherRecord.getData();
        int length = data.length + 8;
        byte[] bArr = new byte[length];
        System.arraycopy(data, 0, bArr, 8, data.length);
        short version = unknownEscherRecord.getVersion();
        short recordId = unknownEscherRecord.getRecordId();
        int recordSize = unknownEscherRecord.getRecordSize();
        LittleEndian.putShort(bArr, 0, version);
        LittleEndian.putShort(bArr, 2, recordId);
        LittleEndian.putInt(bArr, 4, recordSize);
        return Record.createRecordForType(recordId, bArr, 0, length);
    }

    public EscherContainerRecord[] findAllEscherContainerRecordOfType(short s9, EscherContainerRecord escherContainerRecord) {
        if (escherContainerRecord == null) {
            return new EscherContainerRecord[0];
        }
        List<EscherContainerRecord> childContainers = escherContainerRecord.getChildContainers();
        LinkedList linkedList = new LinkedList();
        for (EscherContainerRecord escherContainerRecord2 : childContainers) {
            if (s9 == escherContainerRecord2.getRecordId()) {
                linkedList.add(escherContainerRecord2);
            }
        }
        return (EscherContainerRecord[]) linkedList.toArray(new EscherContainerRecord[linkedList.size()]);
    }

    public EscherContainerRecord findFirstEscherContainerRecordOfType(short s9, EscherContainerRecord escherContainerRecord) {
        if (escherContainerRecord == null) {
            return null;
        }
        for (EscherContainerRecord escherContainerRecord2 : escherContainerRecord.getChildContainers()) {
            if (s9 == escherContainerRecord2.getRecordId()) {
                return escherContainerRecord2;
            }
        }
        return null;
    }

    public EscherRecord findFirstEscherRecordOfType(short s9, EscherContainerRecord escherContainerRecord) {
        if (escherContainerRecord == null) {
            return null;
        }
        for (EscherRecord escherRecord : escherContainerRecord.getChildRecords()) {
            if (s9 == escherRecord.getRecordId()) {
                return escherRecord;
            }
        }
        return null;
    }

    @Override // org.apache.poi.hslf.record.RecordAtom, org.apache.poi.hslf.record.Record
    public Record[] getChildRecords() {
        return null;
    }

    public EscherDgRecord getEscherDgRecord() {
        if (this.f27277dg == null) {
            Iterator<EscherRecord> childIterator = ((EscherContainerRecord) this.childRecords[0]).getChildIterator();
            while (true) {
                if (!childIterator.hasNext()) {
                    break;
                }
                EscherRecord next = childIterator.next();
                if (next instanceof EscherDgRecord) {
                    this.f27277dg = (EscherDgRecord) next;
                    break;
                }
            }
        }
        return this.f27277dg;
    }

    public EscherRecord[] getEscherRecords() {
        return this.childRecords;
    }

    public StyleTextProp9Atom[] getNumberedListInfo() {
        EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType;
        EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType2;
        LinkedList linkedList = new LinkedList();
        for (EscherRecord escherRecord : getEscherRecords()) {
            if ((escherRecord instanceof EscherContainerRecord) && -4094 == escherRecord.getRecordId()) {
                for (EscherContainerRecord escherContainerRecord : findAllEscherContainerRecordOfType(EscherContainerRecord.SP_CONTAINER, findFirstEscherContainerRecordOfType(EscherContainerRecord.SPGR_CONTAINER, (EscherContainerRecord) escherRecord))) {
                    EscherContainerRecord escherContainerRecordFindFirstEscherContainerRecordOfType3 = findFirstEscherContainerRecordOfType(EscherClientDataRecord.RECORD_ID, escherContainerRecord);
                    if (escherContainerRecordFindFirstEscherContainerRecordOfType3 != null && (escherContainerRecordFindFirstEscherContainerRecordOfType = findFirstEscherContainerRecordOfType((short) 5000, escherContainerRecordFindFirstEscherContainerRecordOfType3)) != null && (escherContainerRecordFindFirstEscherContainerRecordOfType2 = findFirstEscherContainerRecordOfType((short) 5002, escherContainerRecordFindFirstEscherContainerRecordOfType)) != null && 2 == escherContainerRecordFindFirstEscherContainerRecordOfType2.getChildRecords().size()) {
                        Record recordBuildFromUnknownEscherRecord = buildFromUnknownEscherRecord((UnknownEscherRecord) escherContainerRecordFindFirstEscherContainerRecordOfType2.getChild(0));
                        Record recordBuildFromUnknownEscherRecord2 = buildFromUnknownEscherRecord((UnknownEscherRecord) escherContainerRecordFindFirstEscherContainerRecordOfType2.getChild(1));
                        if ((recordBuildFromUnknownEscherRecord instanceof CString) && "___PPT9".equals(((CString) recordBuildFromUnknownEscherRecord).getText()) && (recordBuildFromUnknownEscherRecord2 instanceof BinaryTagDataBlob)) {
                            BinaryTagDataBlob binaryTagDataBlob = (BinaryTagDataBlob) recordBuildFromUnknownEscherRecord2;
                            if (1 == binaryTagDataBlob.getChildRecords().length) {
                                linkedList.add((StyleTextProp9Atom) binaryTagDataBlob.findFirstOfType(4012L));
                            }
                        }
                    }
                }
            }
        }
        return (StyleTextProp9Atom[]) linkedList.toArray(new StyleTextProp9Atom[linkedList.size()]);
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return this._type;
    }

    public EscherTextboxWrapper[] getTextboxWrappers() {
        return this.textboxWrappers;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            EscherTextboxWrapper[] escherTextboxWrapperArr = this.textboxWrappers;
            if (i11 >= escherTextboxWrapperArr.length) {
                break;
            }
            escherTextboxWrapperArr[i11].writeOut(null);
            i11++;
        }
        int i12 = 0;
        int recordSize = 0;
        while (true) {
            EscherRecord[] escherRecordArr = this.childRecords;
            if (i12 >= escherRecordArr.length) {
                break;
            }
            recordSize += escherRecordArr[i12].getRecordSize();
            i12++;
        }
        LittleEndian.putInt(this._header, 4, recordSize);
        outputStream.write(this._header);
        byte[] bArr = new byte[recordSize];
        int iSerialize = 0;
        while (true) {
            EscherRecord[] escherRecordArr2 = this.childRecords;
            if (i10 >= escherRecordArr2.length) {
                outputStream.write(bArr);
                return;
            } else {
                iSerialize += escherRecordArr2[i10].serialize(iSerialize, bArr);
                i10++;
            }
        }
    }

    public PPDrawing() {
        byte[] bArr = new byte[8];
        this._header = bArr;
        LittleEndian.putUShort(bArr, 0, 15);
        LittleEndian.putUShort(this._header, 2, RecordTypes.PPDrawing.typeID);
        LittleEndian.putInt(this._header, 4, 0);
        this.textboxWrappers = new EscherTextboxWrapper[0];
        create();
    }
}
