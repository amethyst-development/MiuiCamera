package org.apache.poi.poifs.crypt;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Decryptor {
    public static final String DEFAULT_PASSWORD = "VelvetSweatshop";

    public static int getBlockSize(int i10) {
        switch (i10) {
            case EncryptionHeader.ALGORITHM_AES_128 /* 26126 */:
                return 16;
            case EncryptionHeader.ALGORITHM_AES_192 /* 26127 */:
                return 24;
            case EncryptionHeader.ALGORITHM_AES_256 /* 26128 */:
                return 32;
            default:
                throw new EncryptedDocumentException("Unknown block size");
        }
    }

    public static Decryptor getInstance(EncryptionInfo encryptionInfo) {
        int versionMajor = encryptionInfo.getVersionMajor();
        int versionMinor = encryptionInfo.getVersionMinor();
        if (versionMajor == 4 && versionMinor == 4) {
            return new AgileDecryptor(encryptionInfo);
        }
        if (versionMinor == 2 && (versionMajor == 3 || versionMajor == 4)) {
            return new EcmaDecryptor(encryptionInfo);
        }
        throw new EncryptedDocumentException("Unsupported version");
    }

    public abstract InputStream getDataStream(DirectoryNode directoryNode) throws GeneralSecurityException, IOException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InputStream getDataStream(NPOIFSFileSystem nPOIFSFileSystem) throws GeneralSecurityException, IOException {
        return getDataStream(nPOIFSFileSystem.getRoot());
    }

    public abstract long getLength();

    public byte[] hashPassword(EncryptionInfo encryptionInfo, String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        try {
            byte[] bytes = str.getBytes(C.UTF16LE_NAME);
            messageDigest.update(encryptionInfo.getVerifier().getSalt());
            byte[] bArrDigest = messageDigest.digest(bytes);
            byte[] bArr = new byte[4];
            for (int i10 = 0; i10 < encryptionInfo.getVerifier().getSpinCount(); i10++) {
                messageDigest.reset();
                LittleEndian.putInt(bArr, 0, i10);
                messageDigest.update(bArr);
                bArrDigest = messageDigest.digest(bArrDigest);
            }
            return bArrDigest;
        } catch (UnsupportedEncodingException unused) {
            throw new EncryptedDocumentException("UTF16 not supported");
        }
    }

    public abstract boolean verifyPassword(String str) throws GeneralSecurityException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public InputStream getDataStream(POIFSFileSystem pOIFSFileSystem) throws GeneralSecurityException, IOException {
        return getDataStream(pOIFSFileSystem.getRoot());
    }
}
