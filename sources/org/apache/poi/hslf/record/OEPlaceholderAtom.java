package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class OEPlaceholderAtom extends RecordAtom {
    public static final byte Body = 14;
    public static final byte CenteredTitle = 15;
    public static final byte ClipArt = 22;
    public static final byte Graph = 20;
    public static final byte MasterBody = 2;
    public static final byte MasterCenteredTitle = 3;
    public static final byte MasterDate = 7;
    public static final byte MasterFooter = 9;
    public static final byte MasterHeader = 10;
    public static final byte MasterNotesBody = 6;
    public static final byte MasterNotesSlideImage = 5;
    public static final byte MasterSlideNumber = 8;
    public static final byte MasterSubTitle = 4;
    public static final byte MasterTitle = 1;
    public static final byte MediaClip = 24;
    public static final byte None = 0;
    public static final byte NotesBody = 12;
    public static final byte NotesSlideImage = 11;
    public static final byte Object = 19;
    public static final byte OrganizationChart = 23;
    public static final int PLACEHOLDER_FULLSIZE = 0;
    public static final int PLACEHOLDER_HALFSIZE = 1;
    public static final int PLACEHOLDER_QUARTSIZE = 2;
    public static final byte Subtitle = 16;
    public static final byte Table = 21;
    public static final byte Title = 13;
    public static final byte VerticalTextBody = 18;
    public static final byte VerticalTextTitle = 17;
    private byte[] _header;
    private int placeholderId;
    private int placeholderSize;
    private int placementId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OEPlaceholderAtom() {
        byte[] bArr = new byte[8];
        this._header = bArr;
        LittleEndian.putUShort(bArr, 0, 0);
        LittleEndian.putUShort(this._header, 2, (int) getRecordType());
        LittleEndian.putInt(this._header, 4, 8);
        this.placementId = 0;
        this.placeholderId = 0;
        this.placeholderSize = 0;
    }

    public int getPlaceholderId() {
        return this.placeholderId;
    }

    public int getPlaceholderSize() {
        return this.placeholderSize;
    }

    public int getPlacementId() {
        return this.placementId;
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return RecordTypes.OEPlaceholderAtom.typeID;
    }

    public void setPlaceholderId(byte b) {
        this.placeholderId = b;
    }

    public void setPlaceholderSize(byte b) {
        this.placeholderSize = b;
    }

    public void setPlacementId(int i10) {
        this.placementId = i10;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        outputStream.write(this._header);
        byte[] bArr = new byte[8];
        LittleEndian.putInt(bArr, 0, this.placementId);
        bArr[4] = (byte) this.placeholderId;
        bArr[5] = (byte) this.placeholderSize;
        outputStream.write(bArr);
    }

    public OEPlaceholderAtom(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        int length = i10 + this._header.length;
        this.placementId = LittleEndian.getInt(bArr, length);
        this.placeholderId = LittleEndian.getUnsignedByte(bArr, length + 4);
        this.placeholderSize = LittleEndian.getUnsignedByte(bArr, length + 5);
    }
}
