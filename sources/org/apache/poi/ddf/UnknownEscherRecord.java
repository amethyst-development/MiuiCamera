package org.apache.poi.ddf;

import A.C0644w3;
import androidx.constraintlayout.core.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class UnknownEscherRecord extends EscherRecord {
    private static final byte[] NO_BYTES = new byte[0];
    private byte[] thedata = NO_BYTES;
    private List<EscherRecord> _childRecords = new ArrayList();

    public void addChildRecord(EscherRecord escherRecord) {
        getChildRecords().add(escherRecord);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public Object clone() {
        return super.clone();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        int i11 = 8;
        int i12 = i10 + 8;
        int length = bArr.length - i12;
        if (header > length) {
            header = length;
        }
        if (!isContainerRecord()) {
            byte[] bArr2 = new byte[header];
            this.thedata = bArr2;
            System.arraycopy(bArr, i12, bArr2, 0, header);
            return header + 8;
        }
        this.thedata = new byte[0];
        while (header > 0) {
            EscherRecord escherRecordCreateRecord = escherRecordFactory.createRecord(bArr, i12);
            int iFillFields = escherRecordCreateRecord.fillFields(bArr, i12, escherRecordFactory);
            i11 += iFillFields;
            i12 += iFillFields;
            header -= iFillFields;
            getChildRecords().add(escherRecordCreateRecord);
        }
        return i11;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public List<EscherRecord> getChildRecords() {
        return this._childRecords;
    }

    public byte[] getData() {
        return this.thedata;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Unknown 0x" + HexDump.toHex(getRecordId());
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return this.thedata.length + 8;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        int length = this.thedata.length;
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            length += it.next().getRecordSize();
        }
        LittleEndian.putInt(bArr, i10 + 4, length);
        byte[] bArr2 = this.thedata;
        int i11 = i10 + 8;
        System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
        int length2 = i11 + this.thedata.length;
        Iterator<EscherRecord> it2 = this._childRecords.iterator();
        while (it2.hasNext()) {
            length2 += it2.next().serialize(length2, bArr, escherSerializationListener);
        }
        int i12 = length2 - i10;
        escherSerializationListener.afterRecordSerialize(length2, getRecordId(), i12, this);
        return i12;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public void setChildRecords(List<EscherRecord> list) {
        this._childRecords = list;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (getChildRecords().size() > 0) {
            stringBuffer.append("  children: \n");
            Iterator<EscherRecord> it = this._childRecords.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().toString());
                stringBuffer.append('\n');
            }
        }
        return UnknownEscherRecord.class.getName() + ":\n  isContainer: " + isContainerRecord() + "\n  version: 0x" + HexDump.toHex(getVersion()) + "\n  instance: 0x" + HexDump.toHex(getInstance()) + "\n  recordId: 0x" + HexDump.toHex(getRecordId()) + "\n  numchildren: " + getChildRecords().size() + '\n' + HexDump.toHex(this.thedata, 32) + stringBuffer.toString();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        String hex = HexDump.toHex(this.thedata, 32);
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader("UnknownEscherRecord", HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<IsContainer>");
        sbG.append(isContainerRecord());
        sbG.append("</IsContainer>\n");
        sbG.append(str);
        sbG.append("\t<Numchildren>");
        sbG.append(HexDump.toHex(this._childRecords.size()));
        sbG.append("</Numchildren>\n");
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            sbG.append(it.next().toXml(str + "\t"));
        }
        return C0644w3.l(sbG, hex, "\n", str, "</UnknownEscherRecord>\n");
    }
}
