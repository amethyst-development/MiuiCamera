package org.apache.poi.poifs.crypt;

import java.io.IOException;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class EncryptionInfo {
    private final int encryptionFlags;
    private final EncryptionHeader header;
    private final EncryptionVerifier verifier;
    private final int versionMajor;
    private final int versionMinor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EncryptionInfo(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public int getEncryptionFlags() {
        return this.encryptionFlags;
    }

    public EncryptionHeader getHeader() {
        return this.header;
    }

    public EncryptionVerifier getVerifier() {
        return this.verifier;
    }

    public int getVersionMajor() {
        return this.versionMajor;
    }

    public int getVersionMinor() {
        return this.versionMinor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public EncryptionInfo(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    public EncryptionInfo(DirectoryNode directoryNode) throws IOException {
        DocumentInputStream documentInputStreamCreateDocumentInputStream = directoryNode.createDocumentInputStream("EncryptionInfo");
        short s9 = documentInputStreamCreateDocumentInputStream.readShort();
        this.versionMajor = s9;
        short s10 = documentInputStreamCreateDocumentInputStream.readShort();
        this.versionMinor = s10;
        int i10 = documentInputStreamCreateDocumentInputStream.readInt();
        this.encryptionFlags = i10;
        if (s9 == 4 && s10 == 4 && i10 == 64) {
            StringBuilder sb2 = new StringBuilder();
            int iAvailable = documentInputStreamCreateDocumentInputStream.available();
            byte[] bArr = new byte[iAvailable];
            documentInputStreamCreateDocumentInputStream.read(bArr);
            for (int i11 = 0; i11 < iAvailable; i11++) {
                sb2.append((char) bArr[i11]);
            }
            String string = sb2.toString();
            this.header = new EncryptionHeader(string);
            this.verifier = new EncryptionVerifier(string);
            return;
        }
        documentInputStreamCreateDocumentInputStream.readInt();
        EncryptionHeader encryptionHeader = new EncryptionHeader(documentInputStreamCreateDocumentInputStream);
        this.header = encryptionHeader;
        if (encryptionHeader.getAlgorithm() == 26625) {
            this.verifier = new EncryptionVerifier(documentInputStreamCreateDocumentInputStream, 20);
        } else {
            this.verifier = new EncryptionVerifier(documentInputStreamCreateDocumentInputStream, 32);
        }
    }
}
