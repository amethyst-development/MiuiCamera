package net.majorkernelpanic.streaming.mp4;

import android.util.Base64;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes7.dex */
class StsdBox {
    private byte[] buffer = new byte[4];
    private RandomAccessFile fis;
    private long pos;
    private byte[] pps;
    private int ppsLength;
    private byte[] sps;
    private int spsLength;

    public StsdBox(RandomAccessFile randomAccessFile, long j10) {
        this.fis = randomAccessFile;
        this.pos = j10;
        findBoxAvcc();
        findSPSandPPS();
    }

    private boolean findBoxAvcc() {
        try {
            this.fis.seek(this.pos + 8);
            while (true) {
                if (this.fis.read() == 97 && this.fis.read(this.buffer, 0, 3) == 3) {
                    byte[] bArr = this.buffer;
                    if (bArr[0] == 118 && bArr[1] == 99 && bArr[2] == 67) {
                        return true;
                    }
                }
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private boolean findSPSandPPS() {
        try {
            this.fis.skipBytes(7);
            int i10 = this.fis.readByte() & 255;
            this.spsLength = i10;
            byte[] bArr = new byte[i10];
            this.sps = bArr;
            if (this.fis.read(bArr, 0, i10) != this.spsLength) {
                return false;
            }
            this.fis.skipBytes(2);
            int i11 = this.fis.readByte() & 255;
            this.ppsLength = i11;
            byte[] bArr2 = new byte[i11];
            this.pps = bArr2;
            return this.fis.read(bArr2, 0, i11) == this.ppsLength;
        } catch (IOException unused) {
            return false;
        }
    }

    public String getB64PPS() {
        return Base64.encodeToString(this.pps, 0, this.ppsLength, 2);
    }

    public String getB64SPS() {
        return Base64.encodeToString(this.sps, 0, this.spsLength, 2);
    }

    public String getProfileLevel() {
        return MP4Parser.toHexString(this.sps, 1, 3);
    }
}
