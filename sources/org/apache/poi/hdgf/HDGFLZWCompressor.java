package org.apache.poi.hdgf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.util.LZWDecompresser;

/* JADX INFO: loaded from: classes7.dex */
final class HDGFLZWCompressor {
    byte[] dict = new byte[4096];
    byte[] buffer = new byte[16];
    int bufferLen = 0;
    byte[] rawCode = new byte[18];
    int rawCodeLen = 0;
    int posInp = 0;
    int posOut = 0;
    int nextMask = 0;
    int maskBitsSet = 0;

    private int findRawCodeInBuffer() {
        for (int i10 = 4096 - this.rawCodeLen; i10 > 0; i10--) {
            boolean z4 = true;
            for (int i11 = 0; z4 && i11 < this.rawCodeLen; i11++) {
                if (this.dict[i10 + i11] != this.rawCode[i11]) {
                    z4 = false;
                }
            }
            if (z4) {
                return i10;
            }
        }
        return -1;
    }

    private void output8Codes(OutputStream outputStream) throws IOException {
        outputStream.write(new byte[]{LZWDecompresser.fromInt(this.nextMask)});
        outputStream.write(this.buffer, 0, this.bufferLen);
        this.nextMask = 0;
        this.maskBitsSet = 0;
        this.bufferLen = 0;
    }

    private void outputCompressed(OutputStream outputStream) throws IOException {
        int i10 = 0;
        if (this.rawCodeLen < 3) {
            while (i10 < this.rawCodeLen) {
                outputUncompressed(this.rawCode[i10], outputStream);
                i10++;
            }
            return;
        }
        int iFindRawCodeInBuffer = findRawCodeInBuffer();
        int i11 = iFindRawCodeInBuffer - 18;
        if (i11 < 0) {
            i11 = iFindRawCodeInBuffer + 4078;
        }
        this.maskBitsSet++;
        int i12 = i11 & 255;
        int i13 = (this.rawCodeLen - 3) + ((i11 - i12) >> 4);
        this.buffer[this.bufferLen] = LZWDecompresser.fromInt(i12);
        int i14 = this.bufferLen + 1;
        this.bufferLen = i14;
        this.buffer[i14] = LZWDecompresser.fromInt(i13);
        this.bufferLen++;
        while (i10 < this.rawCodeLen) {
            byte[] bArr = this.dict;
            int i15 = this.posOut;
            bArr[i15 & 4095] = this.rawCode[i10];
            this.posOut = i15 + 1;
            i10++;
        }
        if (this.maskBitsSet == 8) {
            output8Codes(outputStream);
        }
    }

    private void outputUncompressed(byte b, OutputStream outputStream) throws IOException {
        int i10 = this.nextMask;
        int i11 = this.maskBitsSet;
        this.nextMask = i10 + (1 << i11);
        int i12 = i11 + 1;
        this.maskBitsSet = i12;
        byte[] bArr = this.buffer;
        int i13 = this.bufferLen;
        bArr[i13] = b;
        this.bufferLen = i13 + 1;
        byte[] bArr2 = this.dict;
        int i14 = this.posOut;
        bArr2[i14 & 4095] = b;
        this.posOut = i14 + 1;
        if (i12 == 8) {
            output8Codes(outputStream);
        }
    }

    public void compress(InputStream inputStream, OutputStream outputStream) throws IOException {
        boolean z4 = true;
        while (z4) {
            int i10 = inputStream.read();
            this.posInp++;
            if (i10 == -1) {
                z4 = false;
            }
            byte bFromInt = LZWDecompresser.fromInt(i10);
            if (!z4) {
                if (this.rawCodeLen > 0) {
                    outputCompressed(outputStream);
                    if (this.maskBitsSet > 0) {
                        output8Codes(outputStream);
                        return;
                    }
                    return;
                }
                return;
            }
            byte[] bArr = this.rawCode;
            int i11 = this.rawCodeLen;
            bArr[i11] = bFromInt;
            this.rawCodeLen = i11 + 1;
            int iFindRawCodeInBuffer = findRawCodeInBuffer();
            int i12 = this.rawCodeLen;
            if (i12 == 18 && iFindRawCodeInBuffer > -1) {
                outputCompressed(outputStream);
                this.rawCodeLen = 0;
            } else if (iFindRawCodeInBuffer <= -1) {
                int i13 = i12 - 1;
                this.rawCodeLen = i13;
                if (i13 > 0) {
                    outputCompressed(outputStream);
                    this.rawCode[0] = bFromInt;
                    this.rawCodeLen = 1;
                    if (findRawCodeInBuffer() <= -1) {
                        outputUncompressed(bFromInt, outputStream);
                        this.rawCodeLen = 0;
                    }
                } else {
                    outputUncompressed(bFromInt, outputStream);
                }
            }
        }
    }
}
