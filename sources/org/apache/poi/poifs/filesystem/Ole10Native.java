package org.apache.poi.poifs.filesystem;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class Ole10Native {
    public static final String OLE10_NATIVE = "\u0001Ole10Native";
    private final String command;
    private final byte[] dataBuffer;
    private final int dataSize;
    private final String fileName;
    private short flags1;
    private short flags2;
    private short flags3;
    private final String label;
    private final int totalSize;
    private byte[] unknown1;
    private byte[] unknown2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Ole10Native(byte[] bArr, int i10) throws Ole10NativeException {
        this(bArr, i10, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Ole10Native createFromEmbeddedOleObject(POIFSFileSystem pOIFSFileSystem) throws Ole10NativeException, IOException {
        return createFromEmbeddedOleObject(pOIFSFileSystem.getRoot());
    }

    private static int getStringLength(byte[] bArr, int i10) {
        int i11 = 0;
        while (true) {
            int i12 = i11 + i10;
            if (i12 >= bArr.length || bArr[i12] == 0) {
                break;
            }
            i11++;
        }
        return i11 + 1;
    }

    public String getCommand() {
        return this.command;
    }

    public byte[] getDataBuffer() {
        return this.dataBuffer;
    }

    public int getDataSize() {
        return this.dataSize;
    }

    public String getFileName() {
        return this.fileName;
    }

    public short getFlags1() {
        return this.flags1;
    }

    public short getFlags2() {
        return this.flags2;
    }

    public short getFlags3() {
        return this.flags3;
    }

    public String getLabel() {
        return this.label;
    }

    public int getTotalSize() {
        return this.totalSize;
    }

    public byte[] getUnknown1() {
        return this.unknown1;
    }

    public byte[] getUnknown2() {
        return this.unknown2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Ole10Native(byte[] bArr, int i10, boolean z4) throws Ole10NativeException {
        if (bArr.length < i10 + 2) {
            throw new Ole10NativeException("data is too small");
        }
        int i11 = LittleEndian.getInt(bArr, i10);
        this.totalSize = i11;
        int i12 = i10 + 4;
        if (z4) {
            byte[] bArr2 = new byte[i11 - 4];
            this.dataBuffer = bArr2;
            System.arraycopy(bArr, 4, bArr2, 0, bArr2.length);
            this.dataSize = i11 - 4;
            byte[] bArr3 = new byte[8];
            System.arraycopy(bArr2, 0, bArr3, 0, Math.min(bArr2.length, 8));
            String str = "ole-" + HexDump.toHex(bArr3);
            this.label = str;
            this.fileName = str;
            this.command = str;
            return;
        }
        this.flags1 = LittleEndian.getShort(bArr, i12);
        int i13 = i10 + 6;
        int stringLength = getStringLength(bArr, i13);
        this.label = StringUtil.getFromCompressedUnicode(bArr, i13, stringLength - 1);
        int i14 = i13 + stringLength;
        int stringLength2 = getStringLength(bArr, i14);
        this.fileName = StringUtil.getFromCompressedUnicode(bArr, i14, stringLength2 - 1);
        int i15 = i14 + stringLength2;
        this.flags2 = LittleEndian.getShort(bArr, i15);
        int i16 = i15 + 2;
        int uByte = LittleEndian.getUByte(bArr, i16);
        this.unknown1 = new byte[uByte];
        this.unknown2 = new byte[3];
        int i17 = i16 + uByte + 3;
        int stringLength3 = getStringLength(bArr, i17);
        this.command = StringUtil.getFromCompressedUnicode(bArr, i17, stringLength3 - 1);
        int i18 = i17 + stringLength3;
        if ((i11 + 4) - i18 <= 4) {
            throw new Ole10NativeException("Invalid Ole10Native");
        }
        int i19 = LittleEndian.getInt(bArr, i18);
        this.dataSize = i19;
        int i20 = i18 + 4;
        if (i19 > i11 || i19 < 0) {
            throw new Ole10NativeException("Invalid Ole10Native");
        }
        byte[] bArr4 = new byte[i19];
        this.dataBuffer = bArr4;
        System.arraycopy(bArr, i20, bArr4, 0, i19);
        int i21 = i20 + i19;
        if (this.unknown1.length > 0) {
            this.flags3 = LittleEndian.getShort(bArr, i21);
        } else {
            this.flags3 = (short) 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Ole10Native createFromEmbeddedOleObject(DirectoryNode directoryNode) throws Ole10NativeException, IOException {
        boolean z4;
        try {
            directoryNode.getEntry("\u0001Ole10ItemName");
            z4 = true;
        } catch (FileNotFoundException unused) {
            z4 = false;
        }
        DocumentEntry documentEntry = (DocumentEntry) directoryNode.getEntry(OLE10_NATIVE);
        byte[] bArr = new byte[documentEntry.getSize()];
        directoryNode.createDocumentInputStream(documentEntry).read(bArr);
        return new Ole10Native(bArr, 0, z4);
    }
}
