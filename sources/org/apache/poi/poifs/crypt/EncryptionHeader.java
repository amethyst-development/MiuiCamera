package org.apache.poi.poifs.crypt;

import cj.C1471a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.w3c.dom.NamedNodeMap;

/* JADX INFO: loaded from: classes7.dex */
public class EncryptionHeader {
    public static final int ALGORITHM_AES_128 = 26126;
    public static final int ALGORITHM_AES_192 = 26127;
    public static final int ALGORITHM_AES_256 = 26128;
    public static final int ALGORITHM_RC4 = 26625;
    public static final int HASH_SHA1 = 32772;
    public static final int MODE_CBC = 2;
    public static final int MODE_CFB = 3;
    public static final int MODE_ECB = 1;
    public static final int PROVIDER_AES = 24;
    public static final int PROVIDER_RC4 = 1;
    private final int algorithm;
    private final int cipherMode;
    private final String cspName;
    private final int flags;
    private final int hashAlgorithm;
    private final byte[] keySalt;
    private final int keySize;
    private final int providerType;
    private final int sizeExtra;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EncryptionHeader(DocumentInputStream documentInputStream) throws IOException {
        this.flags = documentInputStream.readInt();
        this.sizeExtra = documentInputStream.readInt();
        this.algorithm = documentInputStream.readInt();
        this.hashAlgorithm = documentInputStream.readInt();
        this.keySize = documentInputStream.readInt();
        this.providerType = documentInputStream.readInt();
        documentInputStream.readLong();
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            char c6 = (char) documentInputStream.readShort();
            if (c6 == 0) {
                this.cspName = sb2.toString();
                this.cipherMode = 1;
                this.keySalt = null;
                return;
            }
            sb2.append(c6);
        }
    }

    public int getAlgorithm() {
        return this.algorithm;
    }

    public int getCipherMode() {
        return this.cipherMode;
    }

    public String getCspName() {
        return this.cspName;
    }

    public int getFlags() {
        return this.flags;
    }

    public int getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public byte[] getKeySalt() {
        return this.keySalt;
    }

    public int getKeySize() {
        return this.keySize;
    }

    public int getProviderType() {
        return this.providerType;
    }

    public int getSizeExtra() {
        return this.sizeExtra;
    }

    public EncryptionHeader(String str) throws IOException {
        try {
            NamedNodeMap attributes = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes())).getElementsByTagName("keyData").item(0).getAttributes();
            this.keySize = Integer.parseInt(attributes.getNamedItem("keyBits").getNodeValue());
            this.flags = 0;
            this.sizeExtra = 0;
            this.cspName = null;
            int i10 = Integer.parseInt(attributes.getNamedItem("blockSize").getNodeValue());
            if ("AES".equals(attributes.getNamedItem("cipherAlgorithm").getNodeValue())) {
                this.providerType = 24;
                if (i10 == 16) {
                    this.algorithm = ALGORITHM_AES_128;
                } else if (i10 == 24) {
                    this.algorithm = ALGORITHM_AES_192;
                } else if (i10 == 32) {
                    this.algorithm = ALGORITHM_AES_256;
                } else {
                    throw new EncryptedDocumentException("Unsupported key length");
                }
                String nodeValue = attributes.getNamedItem("cipherChaining").getNodeValue();
                if ("ChainingModeCBC".equals(nodeValue)) {
                    this.cipherMode = 2;
                } else if ("ChainingModeCFB".equals(nodeValue)) {
                    this.cipherMode = 3;
                } else {
                    throw new EncryptedDocumentException("Unsupported chaining mode");
                }
                String nodeValue2 = attributes.getNamedItem("hashAlgorithm").getNodeValue();
                int i11 = Integer.parseInt(attributes.getNamedItem("hashSize").getNodeValue());
                if ("SHA1".equals(nodeValue2) && i11 == 20) {
                    this.hashAlgorithm = 32772;
                    String nodeValue3 = attributes.getNamedItem("saltValue").getNodeValue();
                    int i12 = Integer.parseInt(attributes.getNamedItem("saltSize").getNodeValue());
                    byte[] bArrB = C1471a.b(nodeValue3.getBytes());
                    this.keySalt = bArrB;
                    if (bArrB.length != i12) {
                        throw new EncryptedDocumentException("Invalid salt length");
                    }
                    return;
                }
                throw new EncryptedDocumentException("Unsupported hash algorithm");
            }
            throw new EncryptedDocumentException("Unsupported cipher");
        } catch (Exception unused) {
            throw new EncryptedDocumentException("Unable to parse keyData");
        }
    }
}
