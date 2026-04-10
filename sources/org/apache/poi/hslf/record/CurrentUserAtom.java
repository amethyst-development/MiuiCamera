package org.apache.poi.hslf.record;

import V1.A;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.POIXMLDocument;
import org.apache.poi.hslf.exceptions.CorruptPowerPointFileException;
import org.apache.poi.hslf.exceptions.EncryptedPowerPointFileException;
import org.apache.poi.hslf.exceptions.OldPowerPointFormatException;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CurrentUserAtom {
    private byte[] _contents;
    private long currentEditOffset;
    private int docFinalVersion;
    private byte docMajorNo;
    private byte docMinorNo;
    private String lastEditUser;
    private long releaseVersion;
    private static POILogger logger = POILogFactory.getLogger(CurrentUserAtom.class);
    public static final byte[] atomHeader = {0, 0, -10, 15};
    public static final byte[] headerToken = {95, -64, -111, -29};
    public static final byte[] encHeaderToken = {-33, -60, -47, -13};
    public static final byte[] ppt97FileVer = {8, 0, -13, 3, 3, 0};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CurrentUserAtom() {
        this._contents = new byte[0];
        this.docFinalVersion = 1012;
        this.docMajorNo = (byte) 3;
        this.docMinorNo = (byte) 0;
        this.releaseVersion = 8L;
        this.currentEditOffset = 0L;
        this.lastEditUser = POIXMLDocument.DOCUMENT_CREATOR;
    }

    private void init() {
        byte[] bArr = this._contents;
        byte b = bArr[12];
        byte[] bArr2 = encHeaderToken;
        if (b == bArr2[0] && bArr[13] == bArr2[1] && bArr[14] == bArr2[2] && bArr[15] == bArr2[3]) {
            throw new EncryptedPowerPointFileException("The CurrentUserAtom specifies that the document is encrypted");
        }
        this.currentEditOffset = LittleEndian.getUInt(bArr, 16);
        this.docFinalVersion = LittleEndian.getUShort(this._contents, 22);
        byte[] bArr3 = this._contents;
        this.docMajorNo = bArr3[24];
        this.docMinorNo = bArr3[25];
        long uShort = LittleEndian.getUShort(bArr3, 20);
        if (uShort > 512) {
            logger.log(5, A.d(uShort, "Warning - invalid username length ", " found, treating as if there was no username set"));
            uShort = 0;
        }
        byte[] bArr4 = this._contents;
        int i10 = (int) uShort;
        int i11 = i10 + 28;
        int i12 = i10 + 32;
        if (bArr4.length >= i12) {
            this.releaseVersion = LittleEndian.getUInt(bArr4, i11);
        } else {
            this.releaseVersion = 0L;
        }
        int i13 = i10 * 2;
        byte[] bArr5 = this._contents;
        if (bArr5.length >= i12 + i13) {
            byte[] bArr6 = new byte[i13];
            System.arraycopy(bArr5, i12, bArr6, 0, i13);
            this.lastEditUser = StringUtil.getFromUnicodeLE(bArr6);
        } else {
            byte[] bArr7 = new byte[i10];
            System.arraycopy(bArr5, 28, bArr7, 0, i10);
            this.lastEditUser = StringUtil.getFromCompressedUnicode(bArr7, 0, i10);
        }
    }

    public long getCurrentEditOffset() {
        return this.currentEditOffset;
    }

    public int getDocFinalVersion() {
        return this.docFinalVersion;
    }

    public byte getDocMajorNo() {
        return this.docMajorNo;
    }

    public byte getDocMinorNo() {
        return this.docMinorNo;
    }

    public String getLastEditUsername() {
        return this.lastEditUser;
    }

    public long getReleaseVersion() {
        return this.releaseVersion;
    }

    public void setCurrentEditOffset(long j10) {
        this.currentEditOffset = j10;
    }

    public void setLastEditUsername(String str) {
        this.lastEditUser = str;
    }

    public void setReleaseVersion(long j10) {
        this.releaseVersion = j10;
    }

    public void writeOut(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[(this.lastEditUser.length() * 3) + 32];
        this._contents = bArr;
        System.arraycopy(atomHeader, 0, bArr, 0, 4);
        LittleEndian.putInt(this._contents, 4, this.lastEditUser.length() + 24);
        LittleEndian.putInt(this._contents, 8, 20);
        System.arraycopy(headerToken, 0, this._contents, 12, 4);
        LittleEndian.putInt(this._contents, 16, (int) this.currentEditOffset);
        int length = this.lastEditUser.length();
        byte[] bArr2 = new byte[length];
        StringUtil.putCompressedUnicode(this.lastEditUser, bArr2, 0);
        LittleEndian.putShort(this._contents, 20, (short) length);
        LittleEndian.putShort(this._contents, 22, (short) this.docFinalVersion);
        byte[] bArr3 = this._contents;
        bArr3[24] = this.docMajorNo;
        bArr3[25] = this.docMinorNo;
        bArr3[26] = 0;
        bArr3[27] = 0;
        System.arraycopy(bArr2, 0, bArr3, 28, length);
        LittleEndian.putInt(this._contents, length + 28, (int) this.releaseVersion);
        int length2 = this.lastEditUser.length() * 2;
        byte[] bArr4 = new byte[length2];
        StringUtil.putUnicodeLE(this.lastEditUser, bArr4, 0);
        System.arraycopy(bArr4, 0, this._contents, length + 32, length2);
        outputStream.write(this._contents);
    }

    public void writeToFS(POIFSFileSystem pOIFSFileSystem) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        writeOut(byteArrayOutputStream);
        pOIFSFileSystem.createDocument(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), "Current User");
    }

    public CurrentUserAtom(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public CurrentUserAtom(DirectoryNode directoryNode) throws IOException {
        DocumentEntry documentEntry = (DocumentEntry) directoryNode.getEntry("Current User");
        if (documentEntry.getSize() <= 131072) {
            this._contents = new byte[documentEntry.getSize()];
            directoryNode.createDocumentInputStream("Current User").read(this._contents);
            byte[] bArr = this._contents;
            if (bArr.length < 28) {
                if (bArr.length >= 4 && LittleEndian.getInt(bArr) + 4 == this._contents.length) {
                    throw new OldPowerPointFormatException("Based on the Current User stream, you seem to have supplied a PowerPoint95 file, which isn't supported");
                }
                throw new CorruptPowerPointFileException("The Current User stream must be at least 28 bytes long, but was only " + this._contents.length);
            }
            init();
            return;
        }
        throw new CorruptPowerPointFileException("The Current User stream is implausably long. It's normally 28-200 bytes long, but was " + documentEntry.getSize() + " bytes");
    }

    public CurrentUserAtom(byte[] bArr) {
        this._contents = bArr;
        init();
    }
}
