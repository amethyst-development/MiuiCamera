package org.apache.xmlbeans.impl.common;

import A.C0542c0;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import javax.xml.transform.OutputKeys;

/* JADX INFO: loaded from: classes7.dex */
public class SniffedXmlInputStream extends BufferedInputStream {
    static final /* synthetic */ boolean $assertionsDisabled;
    public static int MAX_SNIFFED_BYTES;
    private static char[] NOTNAME;
    private static char[] WHITESPACE;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$common$SniffedXmlInputStream;
    private static Charset dummy1;
    private static Charset dummy2;
    private static Charset dummy3;
    private static Charset dummy4;
    private static Charset dummy5;
    private static Charset dummy6;
    private static Charset dummy7;
    private String _encoding;

    public static class ScannedAttribute {
        public String name;
        public String value;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ScannedAttribute() {
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$common$SniffedXmlInputStream == null) {
            class$org$apache$xmlbeans$impl$common$SniffedXmlInputStream = class$("org.apache.xmlbeans.impl.common.SniffedXmlInputStream");
        }
        $assertionsDisabled = true;
        MAX_SNIFFED_BYTES = 192;
        dummy1 = Charset.forName("UTF-8");
        dummy2 = Charset.forName(C.UTF16_NAME);
        dummy3 = Charset.forName("UTF-16BE");
        dummy4 = Charset.forName(C.UTF16LE_NAME);
        dummy5 = Charset.forName(C.ISO88591_NAME);
        dummy6 = Charset.forName(C.ASCII_NAME);
        dummy7 = Charset.forName("Cp1252");
        WHITESPACE = new char[]{' ', '\r', '\t', '\n'};
        NOTNAME = new char[]{'=', ' ', '\r', '\t', '\n', '?', '>', '<', '\'', '\"'};
    }

    public SniffedXmlInputStream(InputStream inputStream) throws IOException {
        String strSniffForXmlDecl;
        super(inputStream);
        String strSniffFourBytes = sniffFourBytes();
        this._encoding = strSniffFourBytes;
        if (strSniffFourBytes != null && strSniffFourBytes.equals("IBM037") && (strSniffForXmlDecl = sniffForXmlDecl(this._encoding)) != null) {
            this._encoding = strSniffForXmlDecl;
        }
        if (this._encoding == null) {
            this._encoding = sniffForXmlDecl("UTF-8");
        }
        if (this._encoding == null) {
            this._encoding = "UTF-8";
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static String extractXmlDeclEncoding(char[] cArr, int i10, int i11) {
        int i12 = i11 + i10;
        int iFirstIndexOf = firstIndexOf("<?xml", cArr, i10, i12);
        if (iFirstIndexOf >= 0) {
            int iScanAttribute = iFirstIndexOf + 5;
            ScannedAttribute scannedAttribute = new ScannedAttribute();
            while (iScanAttribute < i12) {
                iScanAttribute = scanAttribute(cArr, iScanAttribute, i12, scannedAttribute);
                if (iScanAttribute < 0) {
                    return null;
                }
                if (scannedAttribute.name.equals(OutputKeys.ENCODING)) {
                    return scannedAttribute.value;
                }
            }
        }
        return null;
    }

    private static int firstIndexOf(String str, char[] cArr, int i10, int i11) {
        if (!$assertionsDisabled && str.length() <= 0) {
            throw new AssertionError();
        }
        char[] charArray = str.toCharArray();
        char c6 = charArray[0];
        int length = i11 - charArray.length;
        while (i10 < length) {
            if (cArr[i10] == c6) {
                for (int i12 = 1; i12 < charArray.length; i12++) {
                    if (cArr[i10 + i12] != charArray[i12]) {
                        break;
                    }
                }
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int nextMatchingByte(char[] cArr, char[] cArr2, int i10, int i11) {
        while (i10 < i11) {
            char c6 = cArr2[i10];
            for (char c10 : cArr) {
                if (c6 == c10) {
                    return i10;
                }
            }
            i10++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
    
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int nextNonmatchingByte(char[] cArr, char[] cArr2, int i10, int i11) {
        while (i10 < i11) {
            char c6 = cArr2[i10];
            for (char c10 : cArr) {
                if (c6 == c10) {
                    break;
                }
            }
            return i10;
        }
        return -1;
    }

    private int readAsMuchAsPossible(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = read(bArr, i10 + i12, i11 - i12);
            if (i13 < 0) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }

    private static int scanAttribute(char[] cArr, int i10, int i11, ScannedAttribute scannedAttribute) {
        int iNextMatchingByte;
        int iNextNonmatchingByte;
        int i12;
        int iNextMatchingByte2;
        int iNextNonmatchingByte2 = nextNonmatchingByte(WHITESPACE, cArr, i10, i11);
        if (iNextNonmatchingByte2 < 0 || (iNextMatchingByte = nextMatchingByte(NOTNAME, cArr, iNextNonmatchingByte2, i11)) < 0 || (iNextNonmatchingByte = nextNonmatchingByte(WHITESPACE, cArr, iNextMatchingByte, i11)) < 0 || cArr[iNextNonmatchingByte] != '=') {
            return -1;
        }
        int iNextNonmatchingByte3 = nextNonmatchingByte(WHITESPACE, cArr, iNextNonmatchingByte + 1, i11);
        char c6 = cArr[iNextNonmatchingByte3];
        if ((c6 != '\'' && c6 != '\"') || (iNextMatchingByte2 = nextMatchingByte(c6, cArr, (i12 = iNextNonmatchingByte3 + 1), i11)) < 0) {
            return -1;
        }
        scannedAttribute.name = new String(cArr, iNextNonmatchingByte2, iNextMatchingByte - iNextNonmatchingByte2);
        scannedAttribute.value = new String(cArr, i12, (iNextMatchingByte2 - iNextNonmatchingByte3) - 1);
        return iNextMatchingByte2 + 1;
    }

    private String sniffForXmlDecl(String str) throws IOException {
        mark(MAX_SNIFFED_BYTES);
        try {
            int i10 = MAX_SNIFFED_BYTES;
            byte[] bArr = new byte[i10];
            int asMuchAsPossible = readAsMuchAsPossible(bArr, 0, i10);
            InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(bArr, 0, asMuchAsPossible), Charset.forName(str));
            char[] cArr = new char[asMuchAsPossible];
            int i11 = 0;
            while (i11 < asMuchAsPossible) {
                int i12 = inputStreamReader.read(cArr, i11, asMuchAsPossible - i11);
                if (i12 < 0) {
                    break;
                }
                i11 += i12;
            }
            String strExtractXmlDeclEncoding = extractXmlDeclEncoding(cArr, 0, i11);
            reset();
            return strExtractXmlDeclEncoding;
        } catch (Throwable th2) {
            reset();
            throw th2;
        }
    }

    private String sniffFourBytes() throws IOException {
        mark(4);
        try {
            byte[] bArr = new byte[4];
            if (readAsMuchAsPossible(bArr, 0, 4) < 4) {
                return null;
            }
            long j10 = ((bArr[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << 16) & 16711680) | ((bArr[2] << 8) & 65280) | (bArr[3] & 255);
            if (j10 == 65279) {
                return "UCS-4";
            }
            if (j10 == -131072) {
                return "UCS-4";
            }
            if (j10 == 60) {
                return "UCS-4BE";
            }
            if (j10 == 1006632960) {
                return "UCS-4LE";
            }
            if (j10 == 3932223) {
                return "UTF-16BE";
            }
            if (j10 == 1006649088) {
                return C.UTF16LE_NAME;
            }
            if (j10 == 1010792557) {
                return null;
            }
            if (j10 == 1282385812) {
                return "IBM037";
            }
            long j11 = (-65536) & j10;
            if (j11 == -16842752) {
                return C.UTF16_NAME;
            }
            if (j11 == -131072) {
                return C.UTF16_NAME;
            }
            if ((j10 & (-256)) == -272908544) {
                return "UTF-8";
            }
            return null;
        } finally {
            reset();
        }
    }

    public String getXmlEncoding() {
        return this._encoding;
    }

    private static int nextMatchingByte(char c6, char[] cArr, int i10, int i11) {
        while (i10 < i11) {
            if (cArr[i10] == c6) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
