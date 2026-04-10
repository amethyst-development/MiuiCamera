package org.apache.xmlbeans.impl.piccolo.xml;

import A.N2;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.primitives.UnsignedBytes;
import java.io.CharConversionException;
import okio.Utf8;
import org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder;
import org.apache.xmlbeans.impl.piccolo.io.IllegalCharException;

/* JADX INFO: loaded from: classes7.dex */
public final class UTF8XMLDecoder implements XMLDecoder {
    private boolean sawCR = false;

    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v25, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    @Override // org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void decode(byte[] bArr, int i10, int i11, char[] cArr, int i12, int i13, int[] iArr) throws CharConversionException {
        int i14;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i11 && i16 < i13) {
            int i17 = bArr[i10 + i15];
            if ((i17 & 128) != 0) {
                int i18 = i15 + 1;
                if (i18 >= i11) {
                    iArr[0] = i15;
                    iArr[1] = i16;
                    return;
                }
                int i19 = i10 + i18;
                char c6 = bArr[i19];
                if ((i17 & 224) != 192) {
                    int i20 = i17 & PsExtractor.VIDEO_STREAM_MASK;
                    if (i20 == 224) {
                        i18 = i15 + 2;
                        if (i18 >= i11) {
                            iArr[0] = i15;
                            iArr[1] = i16;
                            return;
                        }
                        int i21 = i10 + i18;
                        char c10 = bArr[i21];
                        if ((c6 & 128) != 128 || (c10 & 128) != 128) {
                            StringBuffer stringBuffer = new StringBuffer("Malformed UTF-8 character: 0x");
                            stringBuffer.append(Integer.toHexString(i17 & 255));
                            stringBuffer.append(" 0x");
                            stringBuffer.append(Integer.toHexString(c6 & 255));
                            stringBuffer.append(" 0x");
                            throw new CharConversionException(N2.i(stringBuffer, c10 & 255));
                        }
                        i17 = ((i17 & 15) << 12) | ((c6 & '?') << 6) | (c10 & '?');
                        if ((63488 & (i17 == true ? 1 : 0)) == 0) {
                            StringBuffer stringBuffer2 = new StringBuffer("3-byte UTF-8 character is overlong: 0x");
                            stringBuffer2.append(Integer.toHexString(bArr[i21 - 2] & 255));
                            stringBuffer2.append(" 0x");
                            stringBuffer2.append(Integer.toHexString(c6 & 255));
                            stringBuffer2.append(" 0x");
                            throw new CharConversionException(N2.i(stringBuffer2, c10 & 255));
                        }
                    } else {
                        if (i20 != 240) {
                            StringBuffer stringBuffer3 = new StringBuffer("Characters larger than 4 bytes are not supported: byte 0x");
                            stringBuffer3.append(Integer.toHexString(i17 & 255));
                            stringBuffer3.append(" implies a length of more than 4 bytes");
                            throw new CharConversionException(stringBuffer3.toString());
                        }
                        if (i15 + 3 >= i11) {
                            iArr[0] = i15 - 1;
                            iArr[1] = i16;
                            return;
                        }
                        char c11 = bArr[i15 + 2 + i10];
                        i15 += 3;
                        char c12 = bArr[i10 + i15];
                        if ((c6 & 128) != 128 || (c11 & 128) != 128 || (c12 & 128) != 128) {
                            StringBuffer stringBuffer4 = new StringBuffer("Malformed UTF-8 character: 0x");
                            stringBuffer4.append(Integer.toHexString(i17 & 255));
                            stringBuffer4.append(" 0x");
                            stringBuffer4.append(Integer.toHexString(c6 & 255));
                            stringBuffer4.append(" 0x");
                            stringBuffer4.append(Integer.toHexString(c11 & 255));
                            stringBuffer4.append(" 0x");
                            throw new CharConversionException(N2.i(stringBuffer4, c12 & 255));
                        }
                        int i22 = ((i17 & 7) << 18) | ((c6 & '?') << 12) | ((c11 & '?') << 6) | (c12 & '?');
                        if (i22 < 65536 || i22 > 1114111) {
                            throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML character: 0x"), i22));
                        }
                        int i23 = i22 - 65536;
                        int i24 = i16 + 1;
                        cArr[i12 + i16] = (char) ((i23 >> 10) | 55296);
                        i16 += 2;
                        cArr[i12 + i24] = (char) ((i23 & 1023) | Utf8.LOG_SURROGATE_HEADER);
                        this.sawCR = false;
                    }
                } else {
                    if ((c6 & 128) != 128) {
                        StringBuffer stringBuffer5 = new StringBuffer("Malformed UTF-8 character: 0x");
                        stringBuffer5.append(Integer.toHexString(i17 & 255));
                        stringBuffer5.append(" 0x");
                        throw new CharConversionException(N2.i(stringBuffer5, c6 & 255));
                    }
                    int i25 = ((i17 & 31) << 6) | (c6 & '?');
                    if ((i25 & 1920) == 0) {
                        StringBuffer stringBuffer6 = new StringBuffer("2-byte UTF-8 character is overlong: 0x");
                        stringBuffer6.append(Integer.toHexString(bArr[i19 - 1] & 255));
                        stringBuffer6.append(" 0x");
                        throw new CharConversionException(N2.i(stringBuffer6, c6 & 255));
                    }
                    i17 = i25;
                }
                i15 = i18;
                if ((i17 >= 55296 && i17 < 57344) || i17 == 65534 || i17 == 65535) {
                    throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML character: 0x"), i17));
                }
                if (i17 < 32) {
                    this.sawCR = false;
                    cArr[i12 + i16] = (char) i17;
                    i16++;
                } else {
                    if (i17 == 9) {
                        i14 = i16 + 1;
                        cArr[i12 + i16] = '\t';
                    } else if (i17 != 10) {
                        if (i17 != 13) {
                            throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML character: 0x"), i17));
                        }
                        this.sawCR = true;
                        i14 = i16 + 1;
                        cArr[i12 + i16] = '\n';
                    } else if (this.sawCR) {
                        this.sawCR = false;
                    } else {
                        i14 = i16 + 1;
                        cArr[i12 + i16] = '\n';
                    }
                    i16 = i14;
                }
            } else if (i17 < 32) {
            }
            i15++;
        }
        iArr[0] = i15;
        iArr[1] = i16;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.xml.XMLDecoder
    public void decodeXMLDecl(byte[] bArr, int i10, int i11, char[] cArr, int i12, int i13, int[] iArr) throws CharConversionException {
        int i14;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            if (i15 < i11 && i16 < i13) {
                byte b = bArr[i10 + i15];
                if ((b & UnsignedBytes.MAX_POWER_OF_TWO) != 0) {
                    break;
                }
                if (b >= 32) {
                    this.sawCR = false;
                    int i17 = i16 + 1;
                    cArr[i16 + i12] = (char) b;
                    if (b == 62) {
                        i15++;
                        i16 = i17;
                        break;
                    } else {
                        i16 = i17;
                        i15++;
                    }
                } else {
                    if (b == 9) {
                        i14 = i16 + 1;
                        cArr[i16 + i12] = '\t';
                    } else if (b != 10) {
                        if (b != 13) {
                            break;
                        }
                        this.sawCR = true;
                        i14 = i16 + 1;
                        cArr[i16 + i12] = '\n';
                    } else if (this.sawCR) {
                        this.sawCR = false;
                        i15++;
                    } else {
                        i14 = i16 + 1;
                        cArr[i16 + i12] = '\n';
                    }
                    i16 = i14;
                    i15++;
                }
            } else {
                break;
            }
        }
        iArr[0] = i15;
        iArr[1] = i16;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder
    public int maxBytesPerChar() {
        return 3;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder
    public int minBytesPerChar() {
        return 1;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder
    public CharsetDecoder newCharsetDecoder() {
        return newXMLDecoder();
    }

    @Override // org.apache.xmlbeans.impl.piccolo.xml.XMLDecoder
    public XMLDecoder newXMLDecoder() {
        return new UTF8XMLDecoder();
    }

    @Override // org.apache.xmlbeans.impl.piccolo.io.CharsetDecoder
    public void reset() {
        this.sawCR = false;
    }
}
