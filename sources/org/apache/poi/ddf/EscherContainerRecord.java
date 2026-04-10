package org.apache.poi.ddf;

import androidx.constraintlayout.core.a;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherContainerRecord extends EscherRecord {
    public static final short BSTORE_CONTAINER = -4095;
    public static final short DGG_CONTAINER = -4096;
    public static final short DG_CONTAINER = -4094;
    public static final short SOLVER_CONTAINER = -4091;
    public static final short SPGR_CONTAINER = -4093;
    public static final short SP_CONTAINER = -4092;
    private static POILogger log = POILogFactory.getLogger(EscherContainerRecord.class);
    private final List<EscherRecord> _childRecords = new ArrayList();
    private int _remainingLength;

    public static final class ReadOnlyIterator implements Iterator<EscherRecord> {
        private int _index = 0;
        private final List<EscherRecord> _list;

        public ReadOnlyIterator(List<EscherRecord> list) {
            this._list = list;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._index < this._list.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        public EscherRecord next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<EscherRecord> list = this._list;
            int i10 = this._index;
            this._index = i10 + 1;
            return list.get(i10);
        }
    }

    public void addChildBefore(EscherRecord escherRecord, int i10) {
        int i11 = 0;
        while (i11 < this._childRecords.size()) {
            if (this._childRecords.get(i11).getRecordId() == i10) {
                this._childRecords.add(i11, escherRecord);
                i11++;
            }
            i11++;
        }
    }

    public void addChildRecord(EscherRecord escherRecord) {
        this._childRecords.add(escherRecord);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public void display(PrintWriter printWriter, int i10) {
        super.display(printWriter, i10);
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            it.next().display(printWriter, i10 + 1);
        }
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        int i11 = 8;
        int i12 = i10 + 8;
        while (header > 0 && i12 < bArr.length) {
            EscherRecord escherRecordCreateRecord = escherRecordFactory.createRecord(bArr, i12);
            int iFillFields = escherRecordCreateRecord.fillFields(bArr, i12, escherRecordFactory);
            i11 += iFillFields;
            i12 += iFillFields;
            header -= iFillFields;
            addChildRecord(escherRecordCreateRecord);
            if (i12 >= bArr.length && header > 0) {
                this._remainingLength = header;
                log.log(5, "Not enough Escher data: " + header + " bytes remaining but no space left");
            }
        }
        return i11;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public EscherRecord getChild(int i10) {
        return this._childRecords.get(i10);
    }

    public <T extends EscherRecord> T getChildById(short s9) {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getRecordId() == s9) {
                return t10;
            }
        }
        return null;
    }

    public List<EscherContainerRecord> getChildContainers() {
        ArrayList arrayList = new ArrayList();
        for (EscherRecord escherRecord : this._childRecords) {
            if (escherRecord instanceof EscherContainerRecord) {
                arrayList.add((EscherContainerRecord) escherRecord);
            }
        }
        return arrayList;
    }

    public Iterator<EscherRecord> getChildIterator() {
        return new ReadOnlyIterator(this._childRecords);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public List<EscherRecord> getChildRecords() {
        return new ArrayList(this._childRecords);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        switch (getRecordId()) {
            case -4096:
                return "DggContainer";
            case -4095:
                return "BStoreContainer";
            case -4094:
                return "DgContainer";
            case -4093:
                return "SpgrContainer";
            case -4092:
                return "SpContainer";
            case -4091:
                return "SolverContainer";
            default:
                return "Container 0x" + HexDump.toHex(getRecordId());
        }
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += it.next().getRecordSize();
        }
        return recordSize + 8;
    }

    public void getRecordsById(short s9, List<EscherRecord> list) {
        for (EscherRecord escherRecord : this._childRecords) {
            if (escherRecord instanceof EscherContainerRecord) {
                ((EscherContainerRecord) escherRecord).getRecordsById(s9, list);
            } else if (escherRecord.getRecordId() == s9) {
                list.add(escherRecord);
            }
        }
    }

    public boolean hasChildOfType(short s9) {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            if (it.next().getRecordId() == s9) {
                return true;
            }
        }
        return false;
    }

    public boolean removeChildRecord(EscherRecord escherRecord) {
        return this._childRecords.remove(escherRecord);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        Iterator<EscherRecord> it = this._childRecords.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += it.next().getRecordSize();
        }
        LittleEndian.putInt(bArr, i10 + 4, recordSize + this._remainingLength);
        int iSerialize = i10 + 8;
        Iterator<EscherRecord> it2 = this._childRecords.iterator();
        while (it2.hasNext()) {
            iSerialize += it2.next().serialize(iSerialize, bArr, escherSerializationListener);
        }
        int i11 = iSerialize - i10;
        escherSerializationListener.afterRecordSerialize(iSerialize, getRecordId(), i11, this);
        return i11;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public void setChildRecords(List<EscherRecord> list) {
        List<EscherRecord> list2 = this._childRecords;
        if (list == list2) {
            throw new IllegalStateException("Child records private data member has escaped");
        }
        list2.clear();
        this._childRecords.addAll(list);
    }

    public String toString() {
        String property = System.getProperty("line.separator");
        StringBuffer stringBuffer = new StringBuffer();
        if (this._childRecords.size() > 0) {
            stringBuffer.append("  children: " + property);
            int i10 = 0;
            for (EscherRecord escherRecord : this._childRecords) {
                stringBuffer.append("   Child " + i10 + ":" + property);
                String strReplaceAll = String.valueOf(escherRecord).replaceAll("\n", "\n    ");
                stringBuffer.append("    ");
                stringBuffer.append(strReplaceAll);
                stringBuffer.append(property);
                i10++;
            }
        }
        return EscherContainerRecord.class.getName() + " (" + getRecordName() + "):" + property + "  isContainer: " + isContainerRecord() + property + "  version: 0x" + HexDump.toHex(getVersion()) + property + "  instance: 0x" + HexDump.toHex(getInstance()) + property + "  recordId: 0x" + HexDump.toHex(getRecordId()) + property + "  numchildren: " + this._childRecords.size() + property + stringBuffer.toString();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getRecordName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            sbG.append(it.next().toXml(str + "\t"));
        }
        sbG.append(str);
        sbG.append("</");
        sbG.append(getRecordName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
