package org.apache.poi.poifs.crypt;

import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.SecretKeySpec;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EcmaDecryptor extends Decryptor {
    private long _length = -1;
    private final EncryptionInfo info;
    private byte[] passwordHash;

    public EcmaDecryptor(EncryptionInfo encryptionInfo) {
        this.info = encryptionInfo;
    }

    private byte[] generateKey(int i10) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(this.passwordHash);
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, 0, i10);
        byte[] bArrDigest = messageDigest.digest(bArr);
        int keySize = this.info.getHeader().getKeySize() / 8;
        byte[] bArr2 = new byte[64];
        Arrays.fill(bArr2, (byte) 54);
        for (int i11 = 0; i11 < bArrDigest.length; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ bArrDigest[i11]);
        }
        messageDigest.reset();
        byte[] bArrDigest2 = messageDigest.digest(bArr2);
        Arrays.fill(bArr2, (byte) 92);
        for (int i12 = 0; i12 < bArrDigest.length; i12++) {
            bArr2[i12] = (byte) (bArr2[i12] ^ bArrDigest[i12]);
        }
        messageDigest.reset();
        byte[] bArrDigest3 = messageDigest.digest(bArr2);
        byte[] bArr3 = new byte[bArrDigest2.length + bArrDigest3.length];
        System.arraycopy(bArrDigest2, 0, bArr3, 0, bArrDigest2.length);
        System.arraycopy(bArrDigest3, 0, bArr3, bArrDigest2.length, bArrDigest3.length);
        return truncateOrPad(bArr3, keySize);
    }

    private Cipher getCipher() throws GeneralSecurityException {
        byte[] bArrGenerateKey = generateKey(0);
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(2, new SecretKeySpec(bArrGenerateKey, "AES"));
        return cipher;
    }

    private byte[] truncateOrPad(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(i10, bArr.length));
        if (i10 > bArr.length) {
            for (int length = bArr.length; length < i10; length++) {
                bArr2[length] = 0;
            }
        }
        return bArr2;
    }

    @Override // org.apache.poi.poifs.crypt.Decryptor
    public InputStream getDataStream(DirectoryNode directoryNode) throws GeneralSecurityException, IOException {
        DocumentInputStream documentInputStreamCreateDocumentInputStream = directoryNode.createDocumentInputStream("EncryptedPackage");
        this._length = documentInputStreamCreateDocumentInputStream.readLong();
        return new CipherInputStream(documentInputStreamCreateDocumentInputStream, getCipher());
    }

    @Override // org.apache.poi.poifs.crypt.Decryptor
    public long getLength() {
        long j10 = this._length;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("EcmaDecryptor.getDataStream() was not called");
    }

    @Override // org.apache.poi.poifs.crypt.Decryptor
    public boolean verifyPassword(String str) throws GeneralSecurityException {
        this.passwordHash = hashPassword(this.info, str);
        Cipher cipher = getCipher();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(cipher.doFinal(this.info.getVerifier().getVerifier()));
        return Arrays.equals(bArrDigest, truncateOrPad(cipher.doFinal(this.info.getVerifier().getVerifierHash()), bArrDigest.length));
    }
}
