package org.apache.poi.poifs.crypt;

import cj.C1471a;
import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes7.dex */
public class EncryptionVerifier {
    private final int algorithm;
    private final int cipherMode;
    private final byte[] encryptedKey;
    private final byte[] salt;
    private final int spinCount;
    private final byte[] verifier;
    private final byte[] verifierHash;
    private final int verifierHashSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EncryptionVerifier(String str) {
        NamedNodeMap attributes;
        try {
            NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes())).getElementsByTagName("keyEncryptor");
            int i10 = 0;
            NodeList childNodes = elementsByTagName.item(0).getChildNodes();
            while (true) {
                if (i10 >= childNodes.getLength()) {
                    attributes = null;
                    break;
                }
                Node nodeItem = childNodes.item(i10);
                if (nodeItem.getNodeName().equals("p:encryptedKey")) {
                    attributes = nodeItem.getAttributes();
                    break;
                }
                i10++;
            }
            if (attributes == null) {
                throw new EncryptedDocumentException("");
            }
            this.spinCount = Integer.parseInt(attributes.getNamedItem("spinCount").getNodeValue());
            this.verifier = C1471a.b(attributes.getNamedItem("encryptedVerifierHashInput").getNodeValue().getBytes());
            byte[] bArrB = C1471a.b(attributes.getNamedItem("saltValue").getNodeValue().getBytes());
            this.salt = bArrB;
            this.encryptedKey = C1471a.b(attributes.getNamedItem("encryptedKeyValue").getNodeValue().getBytes());
            if (Integer.parseInt(attributes.getNamedItem("saltSize").getNodeValue()) != bArrB.length) {
                throw new EncryptedDocumentException("Invalid salt size");
            }
            this.verifierHash = C1471a.b(attributes.getNamedItem("encryptedVerifierHashValue").getNodeValue().getBytes());
            int i11 = Integer.parseInt(attributes.getNamedItem("blockSize").getNodeValue());
            if (!"AES".equals(attributes.getNamedItem("cipherAlgorithm").getNodeValue())) {
                throw new EncryptedDocumentException("Unsupported cipher");
            }
            if (i11 == 16) {
                this.algorithm = EncryptionHeader.ALGORITHM_AES_128;
            } else if (i11 == 24) {
                this.algorithm = EncryptionHeader.ALGORITHM_AES_192;
            } else {
                if (i11 != 32) {
                    throw new EncryptedDocumentException("Unsupported block size");
                }
                this.algorithm = EncryptionHeader.ALGORITHM_AES_256;
            }
            String nodeValue = attributes.getNamedItem("cipherChaining").getNodeValue();
            if ("ChainingModeCBC".equals(nodeValue)) {
                this.cipherMode = 2;
            } else {
                if (!"ChainingModeCFB".equals(nodeValue)) {
                    throw new EncryptedDocumentException("Unsupported chaining mode");
                }
                this.cipherMode = 3;
            }
            this.verifierHashSize = Integer.parseInt(attributes.getNamedItem("hashSize").getNodeValue());
        } catch (Exception unused) {
            throw new EncryptedDocumentException("Unable to parse keyEncryptor");
        }
    }

    public int getAlgorithm() {
        return this.algorithm;
    }

    public int getCipherMode() {
        return this.cipherMode;
    }

    public byte[] getEncryptedKey() {
        return this.encryptedKey;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public int getSpinCount() {
        return this.spinCount;
    }

    public byte[] getVerifier() {
        return this.verifier;
    }

    public byte[] getVerifierHash() {
        return this.verifierHash;
    }

    public EncryptionVerifier(DocumentInputStream documentInputStream, int i10) {
        if (documentInputStream.readInt() == 16) {
            byte[] bArr = new byte[16];
            this.salt = bArr;
            documentInputStream.readFully(bArr);
            byte[] bArr2 = new byte[16];
            this.verifier = bArr2;
            documentInputStream.readFully(bArr2);
            this.verifierHashSize = documentInputStream.readInt();
            byte[] bArr3 = new byte[i10];
            this.verifierHash = bArr3;
            documentInputStream.readFully(bArr3);
            this.spinCount = 50000;
            this.algorithm = EncryptionHeader.ALGORITHM_AES_128;
            this.cipherMode = 1;
            this.encryptedKey = null;
            return;
        }
        throw new RuntimeException("Salt size != 16 !?");
    }
}
