package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Hashtable;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class UserEditAtom extends PositionDependentRecordAtom {
    public static final int LAST_VIEW_NONE = 0;
    public static final int LAST_VIEW_NOTES = 3;
    public static final int LAST_VIEW_OUTLINE_VIEW = 2;
    public static final int LAST_VIEW_SLIDE_VIEW = 1;
    private static long _type = 4085;
    private byte[] _header;
    private int docPersistRef;
    private int lastUserEditAtomOffset;
    private short lastViewType;
    private int lastViewedSlideID;
    private int maxPersistWritten;
    private int persistPointersOffset;
    private int pptVersion;
    private byte[] reserved;

    public UserEditAtom(byte[] bArr, int i10, int i11) {
        i11 = i11 < 34 ? 34 : i11;
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        this.lastViewedSlideID = LittleEndian.getInt(bArr, i10 + 8);
        this.pptVersion = LittleEndian.getInt(bArr, i10 + 12);
        this.lastUserEditAtomOffset = LittleEndian.getInt(bArr, i10 + 16);
        this.persistPointersOffset = LittleEndian.getInt(bArr, i10 + 20);
        this.docPersistRef = LittleEndian.getInt(bArr, i10 + 24);
        this.maxPersistWritten = LittleEndian.getInt(bArr, i10 + 28);
        this.lastViewType = LittleEndian.getShort(bArr, i10 + 32);
        byte[] bArr3 = new byte[i11 - 34];
        this.reserved = bArr3;
        System.arraycopy(bArr, i10 + 34, bArr3, 0, bArr3.length);
    }

    public int getDocPersistRef() {
        return this.docPersistRef;
    }

    public int getLastUserEditAtomOffset() {
        return this.lastUserEditAtomOffset;
    }

    public short getLastViewType() {
        return this.lastViewType;
    }

    public int getLastViewedSlideID() {
        return this.lastViewedSlideID;
    }

    public int getMaxPersistWritten() {
        return this.maxPersistWritten;
    }

    public int getPersistPointersOffset() {
        return this.persistPointersOffset;
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    public void setLastUserEditAtomOffset(int i10) {
        this.lastUserEditAtomOffset = i10;
    }

    public void setLastViewType(short s9) {
        this.lastViewType = s9;
    }

    public void setMaxPersistWritten(int i10) {
        this.maxPersistWritten = i10;
    }

    public void setPersistPointersOffset(int i10) {
        this.persistPointersOffset = i10;
    }

    @Override // org.apache.poi.hslf.record.PositionDependentRecordAtom, org.apache.poi.hslf.record.PositionDependentRecord
    public void updateOtherRecordReferences(Hashtable<Integer, Integer> hashtable) {
        int i10 = this.lastUserEditAtomOffset;
        if (i10 != 0) {
            Integer num = hashtable.get(Integer.valueOf(i10));
            if (num == null) {
                throw new RuntimeException("Couldn't find the new location of the UserEditAtom that used to be at " + this.lastUserEditAtomOffset);
            }
            this.lastUserEditAtomOffset = num.intValue();
        }
        Integer num2 = hashtable.get(Integer.valueOf(this.persistPointersOffset));
        if (num2 != null) {
            this.persistPointersOffset = num2.intValue();
        } else {
            throw new RuntimeException("Couldn't find the new location of the PersistPtr that used to be at " + this.persistPointersOffset);
        }
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        outputStream.write(this._header);
        Record.writeLittleEndian(this.lastViewedSlideID, outputStream);
        Record.writeLittleEndian(this.pptVersion, outputStream);
        Record.writeLittleEndian(this.lastUserEditAtomOffset, outputStream);
        Record.writeLittleEndian(this.persistPointersOffset, outputStream);
        Record.writeLittleEndian(this.docPersistRef, outputStream);
        Record.writeLittleEndian(this.maxPersistWritten, outputStream);
        Record.writeLittleEndian(this.lastViewType, outputStream);
        outputStream.write(this.reserved);
    }
}
